-- Fix sequence tables for Hibernate 7 compatibility
-- Hibernate 7 expects sequence tables to have nullable next_val columns

ALTER TABLE task_user_seq MODIFY next_val BIGINT NULL;
ALTER TABLE project_seq MODIFY next_val BIGINT NULL;
ALTER TABLE task_seq MODIFY next_val BIGINT NULL;
ALTER TABLE password_reset_token_seq MODIFY next_val BIGINT NULL;
