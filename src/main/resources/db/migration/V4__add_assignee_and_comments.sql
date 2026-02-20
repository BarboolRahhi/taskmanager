-- Add assignee_id to task table
ALTER TABLE task
ADD COLUMN assignee_id BIGINT DEFAULT NULL;

ALTER TABLE task
ADD CONSTRAINT fk_task_assignee
FOREIGN KEY (assignee_id) REFERENCES task_user(id);

-- Create comment table
CREATE TABLE comment (
    id BIGINT NOT NULL AUTO_INCREMENT,
    text TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    task_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_comment_task FOREIGN KEY (task_id) REFERENCES task(id) ON DELETE CASCADE,
    CONSTRAINT fk_comment_user FOREIGN KEY (user_id) REFERENCES task_user(id)
);
