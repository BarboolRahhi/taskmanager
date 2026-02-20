-- Insert default board columns if they don't exist
INSERT IGNORE INTO board_column (id, name, `key`, description, color, column_order, is_default, is_system_default, created_at, created_by)
VALUES 
    (1, 'To Do', 'TODO', 'Tasks that need to be started', '#6B7280', 1, TRUE, TRUE, NOW(), 'SYSTEM'),
    (2, 'In Progress', 'IN_PROGRESS', 'Tasks currently being worked on', '#3B82F6', 2, FALSE, TRUE, NOW(), 'SYSTEM'),
    (3, 'Done', 'DONE', 'Completed tasks', '#10B981', 3, FALSE, TRUE, NOW(), 'SYSTEM');

-- Insert default priorities if they don't exist
INSERT IGNORE INTO priority (id, name, `key`, description, color, priority_order, icon, is_system_default, created_at, created_by)
VALUES 
    (1, 'High', 'HIGH', 'High priority tasks', '#EF4444', 1, 'arrow-up', TRUE, NOW(), 'SYSTEM'),
    (2, 'Medium', 'MEDIUM', 'Medium priority tasks', '#F59E0B', 2, 'minus', TRUE, NOW(), 'SYSTEM'),
    (3, 'Low', 'LOW', 'Low priority tasks', '#10B981', 3, 'arrow-down', TRUE, NOW(), 'SYSTEM');

-- Initialize sequences if they don't exist
INSERT IGNORE INTO board_column_seq (next_val) VALUES (4);
INSERT IGNORE INTO priority_seq (next_val) VALUES (4);
INSERT IGNORE INTO project_board_column_config_seq (next_val) VALUES (1);
INSERT IGNORE INTO project_priority_config_seq (next_val) VALUES (1);

SELECT 'Board columns and priorities inserted successfully!' as status;
