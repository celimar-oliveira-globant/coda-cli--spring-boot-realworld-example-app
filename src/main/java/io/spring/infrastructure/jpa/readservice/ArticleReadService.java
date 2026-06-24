package io.spring.infrastructure.jpa.readservice;

import io.spring.application.CursorPageParameter;
import io.spring.application.Page;
import io.spring.application.data.ArticleData;
import io.spring.application.data.ProfileData;
import io.spring.application.data.UserData;
import io.spring.infrastructure.jpa.entity.JpaArticleEntity;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.joda.time.DateTime;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * JPA-based implementation of ArticleReadService. Provides optimized read operations for articles.
 */
@Service
public class ArticleReadService {
  private final JpaArticleEntityRepository articleRepository;
  private final UserReadService userReadService;

  public ArticleReadService(
      JpaArticleEntityRepository articleRepository, UserReadService userReadService) {
    this.articleRepository = articleRepository;
    this.userReadService = userReadService;
  }

  public ArticleData findById(String id) {
    return articleRepository.findById(id).map(this::toArticleData).orElse(null);
  }

  public ArticleData findBySlug(String slug) {
    return articleRepository.findBySlug(slug).map(this::toArticleData).orElse(null);
  }

  public List<String> findArticlesWithCursor(
      String tag, String author, String favoritedBy, CursorPageParameter<DateTime> page) {
    Pageable pageable = PageRequest.of(0, page.getLimit());
    List<JpaArticleEntity> articles;

    if (tag != null) {
      articles = articleRepository.findByTagName(tag, pageable);
    } else if (author != null) {
      String authorId = resolveUserId(author);
      if (authorId == null) {
        return new ArrayList<>();
      }
      articles = articleRepository.findByUserId(authorId, pageable);
    } else if (favoritedBy != null) {
      String favoritedUserId = resolveUserId(favoritedBy);
      if (favoritedUserId == null) {
        return new ArrayList<>();
      }
      articles = articleRepository.findFavoritedByUserId(favoritedUserId, pageable);
    } else {
      articles = articleRepository.findAll(pageable).getContent();
    }

    if (page.getCursor() != null) {
      if (page.isNext()) {
        articles =
            articles.stream()
                .filter(article -> article.getCreatedAt().isBefore(page.getCursor()))
                .collect(Collectors.toList());
      } else {
        articles =
            articles.stream()
                .filter(article -> article.getCreatedAt().isAfter(page.getCursor()))
                .collect(Collectors.toList());
      }
    }

    return articles.stream().map(JpaArticleEntity::getId).collect(Collectors.toList());
  }

  public List<ArticleData> findArticles(List<String> articleIds) {
    List<JpaArticleEntity> articleEntities = articleRepository.findAllById(articleIds);
    Map<String, Integer> positionsByArticleId = new HashMap<>();

    for (int index = 0; index < articleIds.size(); index++) {
      positionsByArticleId.put(articleIds.get(index), index);
    }

    articleEntities.sort(
        Comparator.comparingInt(
            entity -> positionsByArticleId.getOrDefault(entity.getId(), Integer.MAX_VALUE)));

    return articleEntities.stream().map(this::toArticleData).collect(Collectors.toList());
  }

  public List<ArticleData> findArticlesOfAuthorsWithCursor(
      List<String> authorIds, CursorPageParameter<DateTime> page) {
    Pageable pageable = PageRequest.of(0, page.getLimit());
    List<ArticleData> result = new ArrayList<>();

    for (String authorId : authorIds) {
      result.addAll(
          articleRepository.findByUserId(authorId, pageable).stream()
              .map(this::toArticleData)
              .collect(Collectors.toList()));
    }

    return result;
  }

  public List<String> queryArticles(String tag, String author, String favoritedBy, Page page) {
    Pageable pageable = PageRequest.of(page.getOffset(), page.getLimit());

    if (tag != null) {
      return articleRepository.findByTagName(tag, pageable).stream()
          .map(JpaArticleEntity::getId)
          .collect(Collectors.toList());
    }

    if (author != null) {
      String authorId = resolveUserId(author);
      if (authorId == null) {
        return new ArrayList<>();
      }
      return articleRepository.findByUserId(authorId, pageable).stream()
          .map(JpaArticleEntity::getId)
          .collect(Collectors.toList());
    }

    if (favoritedBy != null) {
      String favoritedUserId = resolveUserId(favoritedBy);
      if (favoritedUserId == null) {
        return new ArrayList<>();
      }
      return articleRepository.findFavoritedByUserId(favoritedUserId, pageable).stream()
          .map(JpaArticleEntity::getId)
          .collect(Collectors.toList());
    }

    return articleRepository.findAll(pageable).getContent().stream()
        .map(JpaArticleEntity::getId)
        .collect(Collectors.toList());
  }

  public int countArticle(String tag, String author, String favoritedBy) {
    if (tag != null) {
      return (int) articleRepository.countByTagName(tag);
    }

    if (author != null) {
      String authorId = resolveUserId(author);
      if (authorId == null) {
        return 0;
      }
      return (int) articleRepository.countByUserId(authorId);
    }

    if (favoritedBy != null) {
      String favoritedUserId = resolveUserId(favoritedBy);
      if (favoritedUserId == null) {
        return 0;
      }
      return (int) articleRepository.countFavoritedByUserId(favoritedUserId);
    }

    return (int) articleRepository.count();
  }

  public List<ArticleData> findArticlesOfAuthors(List<String> authorIds, Page page) {
    Pageable pageable = PageRequest.of(page.getOffset(), page.getLimit());
    List<ArticleData> result = new ArrayList<>();

    for (String authorId : authorIds) {
      result.addAll(
          articleRepository.findByUserId(authorId, pageable).stream()
              .map(this::toArticleData)
              .collect(Collectors.toList()));
    }

    return result;
  }

  public int countFeedSize(List<String> authorIds) {
    return (int) articleRepository.countByUserIdIn(authorIds);
  }

  private String resolveUserId(String username) {
    UserData userData = userReadService.findByUsername(username);
    if (userData == null) {
      return null;
    }
    return userData.getId();
  }

  private ArticleData toArticleData(JpaArticleEntity entity) {
    ArticleData data = new ArticleData();
    data.setId(entity.getId());
    data.setSlug(entity.getSlug());
    data.setTitle(entity.getTitle());
    data.setDescription(entity.getDescription());
    data.setBody(entity.getBody());
    data.setCreatedAt(entity.getCreatedAt());
    data.setUpdatedAt(entity.getUpdatedAt());

    if (entity.getTags() != null) {
      data.setTagList(entity.getTags().stream().map(t -> t.getName()).collect(Collectors.toList()));
    } else {
      data.setTagList(new ArrayList<>());
    }

    UserData authorData = userReadService.findById(entity.getUserId());
    if (authorData != null) {
      data.setProfileData(
          new ProfileData(
              authorData.getId(),
              authorData.getUsername(),
              authorData.getBio(),
              authorData.getImage(),
              false));
    } else {
      data.setProfileData(new ProfileData(entity.getUserId(), null, null, null, false));
    }

    return data;
  }
}
