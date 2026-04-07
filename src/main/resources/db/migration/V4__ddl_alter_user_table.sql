ALTER TABLE `users`
    ADD COLUMN `auth_provider` VARCHAR(50) NOT NULL,
    MODIFY COLUMN `first_name` VARCHAR(50),
    MODIFY COLUMN `status` VARCHAR(50),
    MODIFY COLUMN `user_role` VARCHAR(50);