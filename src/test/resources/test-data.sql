-- Test data compatible with JPA create-drop schema

-- Users
INSERT INTO users (id, email, username, password, bio, image)
VALUES
  ('user-1', 'john@example.com', 'johndoe', 'password123', 'Software developer', 'https://i.stack.imgur.com/xHkG0.jpg'),
  ('user-2', 'jane@example.com', 'janedoe', 'password456', 'Data scientist', 'https://i.stack.imgur.com/xHkG0.jpg'),
  ('user-3', 'bob@example.com', 'bobsmith', 'password789', 'DevOps engineer', 'https://i.stack.imgur.com/xHkG0.jpg');

-- Tags
INSERT INTO tags (id, name)
VALUES
  ('tag-1', 'java'),
  ('tag-2', 'spring'),
  ('tag-3', 'database'),
  ('tag-4', 'testing');

-- Articles
INSERT INTO articles (id, slug, title, description, body, user_id, created_at, updated_at)
VALUES
  (
    'article-1',
    'how-to-build-spring-boot-app',
    'How to Build a Spring Boot App',
    'A comprehensive guide to building Spring Boot applications',
    'This is the body of the article...',
    'user-1',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
  ),
  (
    'article-2',
    'java-best-practices',
    'Java Best Practices',
    'Learn the best practices for writing Java code',
    'This is the body of the article...',
    'user-2',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
  ),
  (
    'article-3',
    'database-optimization',
    'Database Optimization Tips',
    'Optimize your database queries for better performance',
    'This is the body of the article...',
    'user-3',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
  );

-- Article-Tag relationships
INSERT INTO article_tags (article_id, tag_id)
VALUES
  ('article-1', 'tag-1'),
  ('article-1', 'tag-2'),
  ('article-2', 'tag-1'),
  ('article-3', 'tag-3'),
  ('article-3', 'tag-4');

-- Comments
INSERT INTO comments (id, body, article_id, user_id, created_at, updated_at)
VALUES
  ('comment-1', 'Great article!', 'article-1', 'user-2', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  ('comment-2', 'Thanks for sharing', 'article-1', 'user-3', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  ('comment-3', 'Very helpful', 'article-2', 'user-1', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Favorites
INSERT INTO article_favorites (article_id, user_id)
VALUES
  ('article-1', 'user-2'),
  ('article-1', 'user-3'),
  ('article-2', 'user-1');

-- Follow relationships
INSERT INTO follows (user_id, follow_id)
VALUES
  ('user-1', 'user-2'),
  ('user-2', 'user-3'),
  ('user-3', 'user-1');
