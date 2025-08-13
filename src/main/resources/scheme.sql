CREATE DATABASE IF NOT EXISTS postandcomment;

USE postandcomment;

CREATE TABLE post (
                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                      description VARCHAR(255)
);

CREATE TABLE comment (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         description VARCHAR(255),
                         post_id BIGINT,
                         CONSTRAINT fk_post FOREIGN KEY (post_id) REFERENCES post(id) ON DELETE CASCADE
);