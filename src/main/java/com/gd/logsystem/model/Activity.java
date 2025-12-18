package com.gd.logsystem.model;

import lombok.Data;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.Table;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import java.time.Instant;

@Data
@Table("user_logs")
public class Activity {

    @PrimaryKeyColumn(name = "user_id", type = PrimaryKeyType.PARTITIONED)
    private String userId;

    @PrimaryKeyColumn(name = "activity_time", type = PrimaryKeyType.CLUSTERED)
    private Instant activityTime;

    @Column("activity_id")
    private String activityId;

    @Column("activity_type")
    private String activityType;
}
