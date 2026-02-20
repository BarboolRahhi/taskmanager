-- Change description column to TEXT to support Markdown content
ALTER TABLE task
MODIFY COLUMN description TEXT;
