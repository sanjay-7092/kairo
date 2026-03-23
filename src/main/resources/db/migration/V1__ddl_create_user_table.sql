CREATE table `users`(
    `id` BIGINT AUTO_INCREMENT,
    `user_name` VARCHAR(100),
    `first_name`  VARCHAR(100) NOT NULL,
    `last_name`  VARCHAR(100),
    `email` VARCHAR(200) NOT NULL,
    `password` VARCHAR(100) NOT NULL,
    `status` VARCHAR(100) NOT NULL,
    `user_role` VARCHAR(100) NOT NULL,
    PRIMARY KEY (`id`),
    CONSTRAINT `uk_unique_email` UNIQUE (`email`)
);