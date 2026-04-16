CREATE TABLE `refresh_tokens` (
    `id`  BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `token` VARCHAR(500) NOT NULL UNIQUE,
    `device_id` VARCHAR(255) NOT NULL,
    `device_name` VARCHAR(255),
    `expiry_date` TIMESTAMP NOT NULL,
    `revoked` BOOLEAN,
    `created_at` TIMESTAMP NOT NULL,
    `last_used_at` TIMESTAMP,
     CONSTRAINT `fk_userId_refresh_token` FOREIGN KEY(user_id) REFERENCES users(`id`)
);