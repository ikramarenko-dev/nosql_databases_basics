CREATE KEYSPACE IF NOT EXISTS user_activity
WITH replication = {
  'class': 'SimpleStrategy',
  'replication_factor': 1
};

USE user_activity;

DROP TABLE IF EXISTS user_logs;

CREATE TABLE IF NOT EXISTS user_logs (
    user_id TEXT,
    activity_id TEXT,
    activity_type TEXT,
    activity_time TIMESTAMP,
    PRIMARY KEY ((user_id), activity_time, activity_id)
)
WITH CLUSTERING ORDER BY (activity_time DESC)
  AND default_time_to_live = 2592000; // 30 days