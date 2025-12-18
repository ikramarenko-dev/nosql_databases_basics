## Capstone project: Simple User Activity Log System

### Task
Build a Simple User Activity Log System Using Cassandra

### Objective
Create a basic User Activity Log System  App that stores a user’s activity logs (e.g., login, page view, etc.) and retrieves the most recent activities.

### Requirements
#### Data Modeling
Design a Cassandra schema to store the user activity logs. <br>
Each activity log should include:
- `user_id`: A unique identifier for the user (e.g., string or UUID)
- `activity_id`: A unique identifier for the activity (e.g., UUID)
- `activity_type`: Type of activity (e.g., “login”, “view”)
- `timestamp`: Timestamp of the activity

Optimize the schema for fast retrieval of user activities by different queries:
- Get all activities for a user
- Get activities within a time range for a user
- Get recent activities for a user
 
#### Data Insertion:
1. Implement functionality to insert activity logs into the Cassandra database.
2. Each log entry should be inserted with its corresponding activity type and timestamp.

#### Data Retrieval:
1. Implement a query to retrieve the most recent activities for a specific user.
2. Retrieve all activities of a specific user within a time range.
3. Add a simple TTL (Time-to-Live) feature to automatically expire old activity logs after a specified time (e.g., 30 days).

#### Consistency and Fault Tolerance:
1. Choose the right replication strategy to ensure fault tolerance and be ready to explain your choice.
2. Choose the right consistency level for reads and writes to balance consistency and performance.
---


### Activities
| # | Activity Type    | UUID                                   |
| - | ---------------- | -------------------------------------- |
| 1 | `LOGIN`          | `aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa` |
| 2 | `LOGOUT`         | `bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb` |
| 3 | `VIEW_PAGE`      | `cccccccc-cccc-cccc-cccc-cccccccccccc` |
| 4 | `ADD_TO_CART`    | `dddddddd-dddd-dddd-dddd-dddddddddddd` |
| 5 | `CHECKOUT`       | `eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee` |
| 6 | `UPDATE_PROFILE` | `ffffffff-ffff-ffff-ffff-ffffffffffff` |
| 7 | `DELETE_ACCOUNT` | `00000000-0000-0000-0000-000000000000` |
---

### API description

![()](https://img.shields.io/static/v1?label=&message=POST&color=30c030) ```/v1/activities``` **Create new activity**

```json
{
    "userId": "11111111-1111-1111-1111-111111111111",
    "type": "LOGOUT"
}
```
#### response **<font color='30c030'>201</font>** Created
```json
{
    "userId": "11111111-1111-1111-1111-111111111111",
    "activityId": "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb",
    "type": "LOGOUT",
    "activityTime": "2025-10-30T09:41:12.253756Z"
}
```
#### response **<font color='f93e3e'>400</font>**  Bad Request

---
![()](https://img.shields.io/static/v1?label=&message=GET&color=0c90ff) ```/v1/activities/:userId``` **Get all activities by user id**

#### path variable `userId`
#### response **<font color='30c030'>200</font>**  OK
```json
{
    "activities": [
        {
            "type": "DELETE_ACCOUNT",
            "activityTime": "2025-10-30T10:06:00Z"
        },
        {
            "type": "LOGOUT",
            "activityTime": "2025-10-30T10:05:00Z"
        },
        {
            "type": "UPDATE_PROFILE",
            "activityTime": "2025-10-30T10:04:00Z"
        }
    ]
}
```
#### response **<font color='f93e3e'>400</font>**  Bad Request

---
![()](https://img.shields.io/static/v1?label=&message=GET&color=0c90ff) ```/v1/activities/:userId/all?from=2025-10-28T12:00:00Z&to=2025-10-30T19:30:00Z``` **Get all activities by user id for datetime range**

#### path variable `userId`
#### query parameters `from`, `to`
#### response **<font color='30c030'>200</font>**  OK
```json
{
    "activities": [
        {
            "type": "DELETE_ACCOUNT",
            "activityTime": "2025-10-30T10:06:00Z"
        },
        {
            "type": "LOGOUT",
            "activityTime": "2025-10-30T10:05:00Z"
        },
        {
            "type": "UPDATE_PROFILE",
            "activityTime": "2025-10-30T10:04:00Z"
        }
    ]
}
```

---
![()](https://img.shields.io/static/v1?label=&message=GET&color=0c90ff) ```/v1/activities/:userId/recent?limit=1``` **Get recent activities by user id with limit**
#### path variable `userId`
#### query parameter `limit`
#### response **<font color='30c030'>200</font>**  OK
```json
{
    "activities": [
        {
            "type": "DELETE_ACCOUNT",
            "activityTime": "2025-10-30T10:06:00Z"
        }
    ]
}
```
---
### Project run

1. Install and run docker and docker-compose
2. ```docker compose up -d```
3. ```./mvnw clean package```
4. ```docker cp src/main/resources/db/migration/scheme.cql cassandra:/```
4. ```docker cp src/main/resources/db/migration/fill_db.cql cassandra:/```
5. ```docker exec -it cassandra cqlsh```
6. ```SOURCE 'scheme.cql';```
7. ```SOURCE 'fill_db.cql';```
8. ```java -jar target/*SNAPSHOT.jar```

### Q&A

#### TTL <br>
1. Per-Query (with ```USING TTL```)
2. Table-Level (Using default_time_to_live) ✅
---
#### Consistency and Fault Tolerance
1. Replication Strategy: `SimpleStrategy with replication factor 3` (for local development and testing). ✅<br>
In production, `NetworkTopologyStrategy` would be more appropriate to ensure data is replicated across multiple data centers for fault tolerance.
2. Consistency Level:
- Writes: `QUORUM` - Ensures that a majority of replicas acknowledge the write, balancing durability and performance.
- Reads: `QUORUM` - Ensures that the read data is up-to-date by reading from a majority of replicas, providing a good balance between consistency and latency. <br>
A quorum is the minimum number of nodes that must acknowledge an operation (a read or a write) for it to be considered successful.


#### The Magic Formula: W + R > N <br>
Strong Consistency (R=2, W=2, N=3) <br>
##### The Trade-Offs
- Tuning for Writes (W=N, R=1): Not fault-tolerant for writes. If one node is down, all writes fail.
- Tuning for Reads (W=1, R=N): Not fault-tolerant for reads. If one node is down, all reads fail.
- Tuning for Availability (Eventual Consistency) (W=1, R=1) Extremely fault-tolerant. <br> The system stays up for both reads and writes even if two nodes are down. <br>
Sacrificing consistency for maximum availability.
