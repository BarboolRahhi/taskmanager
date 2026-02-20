-- Create board_column table for global column definitions
CREATE TABLE IF NOT EXISTS board_column (
    id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    `key` VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    color VARCHAR(20) NOT NULL,
    column_order INT NOT NULL,
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    is_system_default BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL,
    created_by VARCHAR(255),
    last_modified_by VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS board_column_seq (
    next_val BIGINT NOT NULL,
    PRIMARY KEY (next_val)
);

-- Create project_board_column_config table for per-project customizations
CREATE TABLE IF NOT EXISTS project_board_column_config (
    id BIGINT NOT NULL,
    project_id BIGINT NOT NULL,
    board_column_id BIGINT NOT NULL,
    custom_name VARCHAR(100),
    custom_color VARCHAR(20),
    custom_order INT,
    is_excluded BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL,
    created_by VARCHAR(255),
    last_modified_by VARCHAR(255),
    PRIMARY KEY (id),
    UNIQUE KEY unique_project_column (project_id, board_column_id),
    FOREIGN KEY (project_id) REFERENCES project (id) ON DELETE CASCADE,
    FOREIGN KEY (board_column_id) REFERENCES board_column (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS project_board_column_config_seq (
    next_val BIGINT NOT NULL,
    PRIMARY KEY (next_val)
);

-- Create priority table for global priority definitions
CREATE TABLE IF NOT EXISTS priority (
    id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    `key` VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    color VARCHAR(20) NOT NULL,
    priority_order INT NOT NULL,
    icon VARCHAR(50),
    is_system_default BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL,
    created_by VARCHAR(255),
    last_modified_by VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS priority_seq (
    next_val BIGINT NOT NULL,
    PRIMARY KEY (next_val)
);

-- Create project_priority_config table for per-project customizations
CREATE TABLE IF NOT EXISTS project_priority_config (
    id BIGINT NOT NULL,
    project_id BIGINT NOT NULL,
    priority_id BIGINT NOT NULL,
    custom_name VARCHAR(100),
    custom_color VARCHAR(20),
    custom_order INT,
    is_excluded BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL,
    created_by VARCHAR(255),
    last_modified_by VARCHAR(255),
    PRIMARY KEY (id),
    UNIQUE KEY unique_project_priority (project_id, priority_id),
    FOREIGN KEY (project_id) REFERENCES project (id) ON DELETE CASCADE,
    FOREIGN KEY (priority_id) REFERENCES priority (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS project_priority_config_seq (
    next_val BIGINT NOT NULL,
    PRIMARY KEY (next_val)
);

-- Insert default global board columns (system defaults)
INSERT INTO board_column (id, name, `key`, description, color, column_order, is_default, is_system_default, created_at, created_by)
VALUES 
    (1, 'To Do', 'TODO', 'Tasks that need to be started', '#6B7280', 1, TRUE, TRUE, NOW(), 'SYSTEM'),
    (2, 'In Progress', 'IN_PROGRESS', 'Tasks currently being worked on', '#3B82F6', 2, FALSE, TRUE, NOW(), 'SYSTEM'),
    (3, 'Done', 'DONE', 'Completed tasks', '#10B981', 3, FALSE, TRUE, NOW(), 'SYSTEM');

-- Insert default global priorities (system defaults)
INSERT INTO priority (id, name, `key`, description, color, priority_order, icon, is_system_default, created_at, created_by)
VALUES 
    (1, 'High', 'HIGH', 'High priority tasks', '#EF4444', 1, 'arrow-up', TRUE, NOW(), 'SYSTEM'),
    (2, 'Medium', 'MEDIUM', 'Medium priority tasks', '#F59E0B', 2, 'minus', TRUE, NOW(), 'SYSTEM'),
    (3, 'Low', 'LOW', 'Low priority tasks', '#10B981', 3, 'arrow-down', TRUE, NOW(), 'SYSTEM');

-- Initialize sequences
INSERT INTO board_column_seq (next_val) VALUES (4);
INSERT INTO project_board_column_config_seq (next_val) VALUES (1);
INSERT INTO priority_seq (next_val) VALUES (4);
INSERT INTO project_priority_config_seq (next_val) VALUES (1);

-- Add new columns to task table
ALTER TABLE task ADD COLUMN board_column_id BIGINT;
ALTER TABLE task ADD COLUMN priority_id BIGINT;

-- Migrate existing status data to board_column references
UPDATE task SET board_column_id = 1 WHERE status = 'TODO';
UPDATE task SET board_column_id = 2 WHERE status = 'IN_PROGRESS';
UPDATE task SET board_column_id = 3 WHERE status = 'DONE';

-- Migrate existing priority data to priority references
UPDATE task SET priority_id = 1 WHERE priority = 'HIGH';
UPDATE task SET priority_id = 2 WHERE priority = 'MEDIUM';
UPDATE task SET priority_id = 3 WHERE priority = 'LOW';

-- Make the new columns NOT NULL after migration
ALTER TABLE task MODIFY COLUMN board_column_id BIGINT NOT NULL;
ALTER TABLE task MODIFY COLUMN priority_id BIGINT NOT NULL;

-- Add foreign key constraints
ALTER TABLE task ADD CONSTRAINT fk_task_board_column 
    FOREIGN KEY (board_column_id) REFERENCES board_column (id);
ALTER TABLE task ADD CONSTRAINT fk_task_priority 
    FOREIGN KEY (priority_id) REFERENCES priority (id);

-- Drop old enum columns
ALTER TABLE task DROP COLUMN status;
ALTER TABLE task DROP COLUMN priority;
