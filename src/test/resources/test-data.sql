-- Test Data for Integration Tests

-- Users
INSERT INTO users (id, username, password, email, bio, image, created_at, updated_at)
VALUES 
  ('user-1', 'johndoe', 'password123', 'john@example.com', 'Software developer', 'https://i.stack.imgur.com/xHkG0.jpg', NOW(), NOW()),
  ('user-2', 'janedoe', 'password456', 'jane@example.com', 'Data scientist', 'https://i.stack.imgur.com/xHkG0.jpg', NOW(), NOW()),
  ('user-3', 'bobsmith', 'password789', 'bob@example.com', 'DevOps engineer', 'https://i.stack.imgur.com/xHkG0.jpg', NOW(), NOW());

-- Tags
INSERT INTO tags (id, name, created_at, updated_at)
VALUES 
  ('tag-1', 'java', NOW(), NOW()),
  ('tag-2', 'spring', NOW(), NOW()),
  ('tag-3', 'database', NOW(), NOW()),
  ('tag-4', 'testing', NOW(), NOW());

-- Articles
INSERT INTO articles (id, slug, title, description, body, user_id, created_at, updated_at, favorites_count)
VALUES 
  ('article-1', 'how-to-build-spring-boot-app', 'How to Build a Spring Boot App', 
   'A comprehensive guide to building Spring Boot applications', 
   'This is the body of the article...', 'user-1', NOW(), NOW(), 0),
  ('article-2', 'java-best-practices', 'Java Best Practices', 
   'Learn the best practices for writing Java code', 
   'This is the body of the article...', 'user-2', NOW(), NOW(), 0),
  ('article-3', 'database-optimization', 'Database Optimization Tips', 
   'Optimize your database queries for better performance', 
   'This is the body of the article...', 'user-3', NOW(), NOW(), 0);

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
  ('comment-1', 'Great article!', 'article-1', 'user-2', NOW(), NOW()),
  ('comment-2', 'Thanks for sharing', 'article-1', 'user-3', NOW(), NOW()),
  ('comment-3', 'Very helpful', 'article-2', 'user-1', NOW(), NOW());

-- Favorites
INSERT INTO article_favorites (article_id, user_id)
VALUES 
  ('article-1', 'user-2'),
  ('article-1', 'user-3'),
  ('article-2', 'user-1');

-- Follow relationships
INSERT INTO follow_relations (follower_id, following_id)
VALUES 
  ('user-1', 'user-2'),
  ('user-2', 'user-3'),
  ('user-3', 'user-1');
