insert into users (id, username, password, email, bio, image)
values (
  'user-1',
  'testuser',
  '$2a$10$XsOn6f814C6CF8hLWpCfJ.nVCal.L.s0VRcX6fkqXR8ynSH9bqDM.',
  'test@example.com',
  'seed user',
  'https://example.com/profile.png'
);

insert into tags (id, name) values ('tag-1', 'test');
insert into tags (id, name) values ('tag-2', 'article');
insert into tags (id, name) values ('tag-3', 'spring');

insert into articles (id, user_id, slug, title, description, body, created_at, updated_at)
values ('article-1', 'user-1', 'seed-article-1', 'Seed Article 1', 'Seed description 1', 'Seed body 1', '2024-01-01 00:00:00.000', '2024-01-01 00:00:00.000');
insert into articles (id, user_id, slug, title, description, body, created_at, updated_at)
values ('article-2', 'user-1', 'seed-article-2', 'Seed Article 2', 'Seed description 2', 'Seed body 2', '2024-01-02 00:00:00.000', '2024-01-02 00:00:00.000');
insert into articles (id, user_id, slug, title, description, body, created_at, updated_at)
values ('article-3', 'user-1', 'seed-article-3', 'Seed Article 3', 'Seed description 3', 'Seed body 3', '2024-01-03 00:00:00.000', '2024-01-03 00:00:00.000');
insert into articles (id, user_id, slug, title, description, body, created_at, updated_at)
values ('article-4', 'user-1', 'seed-article-4', 'Seed Article 4', 'Seed description 4', 'Seed body 4', '2024-01-04 00:00:00.000', '2024-01-04 00:00:00.000');
insert into articles (id, user_id, slug, title, description, body, created_at, updated_at)
values ('article-5', 'user-1', 'seed-article-5', 'Seed Article 5', 'Seed description 5', 'Seed body 5', '2024-01-05 00:00:00.000', '2024-01-05 00:00:00.000');

insert into article_tags (article_id, tag_id) values ('article-1', 'tag-1');
insert into article_tags (article_id, tag_id) values ('article-1', 'tag-2');
insert into article_tags (article_id, tag_id) values ('article-2', 'tag-1');
insert into article_tags (article_id, tag_id) values ('article-3', 'tag-3');
insert into article_tags (article_id, tag_id) values ('article-4', 'tag-1');
insert into article_tags (article_id, tag_id) values ('article-5', 'tag-2');
