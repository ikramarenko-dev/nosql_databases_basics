package com.gd.logsystem.repository;

import com.gd.logsystem.model.Activity;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import java.time.Instant;

@Repository
public interface ActivityRepository extends CassandraRepository<Activity, String> {

    List<Activity> findByUserIdAndActivityTimeBetween(String userId, Instant from, Instant to);

    List<Activity> findByUserId(String userId);

    @Query("SELECT * FROM user_logs WHERE user_id = ?0 ORDER BY activity_time DESC LIMIT ?1")
    List<Activity> findRecentByUserIdWithLimit(String userId, int limit);
}
