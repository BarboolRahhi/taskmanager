-- Add task key fields for Jira-style task identifiers
-- Each task will have a unique key like "TMT-1", "TMT-2" etc.

ALTER TABLE task ADD COLUMN task_key VARCHAR(50) NULL;
ALTER TABLE task ADD COLUMN task_sequence BIGINT NULL;

-- Add unique constraint on task_key
ALTER TABLE task ADD CONSTRAINT uk_task_key UNIQUE (task_key);

-- Add unique constraint on (project_id, task_sequence) to prevent duplicate sequences per project
ALTER TABLE task ADD CONSTRAINT uk_project_task_sequence UNIQUE (project_id, task_sequence);
