-- Add audit columns to task table
ALTER TABLE task
ADD COLUMN created_by VARCHAR(255),
ADD COLUMN last_modified_by VARCHAR(255);

-- Add audit columns to project table
ALTER TABLE project
ADD COLUMN created_by VARCHAR(255),
ADD COLUMN last_modified_by VARCHAR(255);
