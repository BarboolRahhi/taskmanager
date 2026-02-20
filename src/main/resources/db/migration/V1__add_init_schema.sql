CREATE TABLE IF NOT EXISTS task_user (
  id BIGINT NOT NULL,
  email varchar(255) NOT NULL,
  image_url varchar(255) DEFAULT NULL,
  password varchar(255) NOT NULL,
  username varchar(255) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (email)
);

CREATE TABLE IF NOT EXISTS task_user_seq (
  next_val BIGINT NOT NULL,
  PRIMARY KEY (next_val)
);

CREATE TABLE IF NOT EXISTS project (
  id BIGINT NOT NULL,
  name varchar(255) NOT NULL,
  project_key varchar(50) NOT NULL,
  description varchar(255) DEFAULT NULL,
  due_date date DEFAULT NULL,
  start_date date DEFAULT NULL,
  created_at datetime(6) NOT NULL,
  is_completed bit(1) DEFAULT NULL,
  user_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY (project_key),
  FOREIGN KEY (user_id) REFERENCES task_user (id)
);

CREATE TABLE IF NOT EXISTS project_seq (
  next_val BIGINT NOT NULL,
  PRIMARY KEY (next_val)
);

CREATE TABLE IF NOT EXISTS task (
  id BIGINT NOT NULL,
  title varchar(255) NOT NULL,
  description TEXT DEFAULT NULL,
  priority varchar(50) NOT NULL,
  status varchar(50) NOT NULL,
  issue_type varchar(50) DEFAULT NULL,
  created_at datetime(6) NOT NULL,
  updated_at datetime(6) NOT NULL,
  start_date date DEFAULT NULL,
  due_date date DEFAULT NULL,
  completion_date date DEFAULT NULL,
  project_id BIGINT NOT NULL,
  user_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  FOREIGN KEY (user_id) REFERENCES task_user (id),
  FOREIGN KEY (project_id) REFERENCES project (id)
);

CREATE TABLE IF NOT EXISTS task_seq (
  next_val BIGINT NOT NULL,
  PRIMARY KEY (next_val)
);

CREATE TABLE IF NOT EXISTS password_reset_token (
  id BIGINT NOT NULL,
  expires_at datetime(6) NOT NULL,
  token varchar(255) NOT NULL,
  user_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  KEY (user_id),
  FOREIGN KEY (user_id) REFERENCES task_user (id)
);

CREATE TABLE IF NOT EXISTS password_reset_token_seq (
  next_val BIGINT NOT NULL,
  PRIMARY KEY (next_val)
);
