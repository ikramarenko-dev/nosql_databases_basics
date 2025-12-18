// Connect to the keyspace
USE user_activity;

// Define 7 unique user IDs
//DEFINE user_1 = '11111111-1111-1111-1111-111111111111';
//DEFINE user_2 = '22222222-2222-2222-2222-222222222222';
//DEFINE user_3 = '33333333-3333-3333-3333-333333333333';
//DEFINE user_4 = '44444444-4444-4444-4444-444444444444';
//DEFINE user_5 = '55555555-5555-5555-5555-555555555555';
//DEFINE user_6 = '66666666-6666-6666-6666-666666666666';
//DEFINE user_7 = '77777777-7777-7777-7777-777777777777';
//
//-- Define 7 static UUIDs for each activity type
//DEFINE act_login    = 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa';
//DEFINE act_logout   = 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb';
//DEFINE act_view     = 'cccccccc-cccc-cccc-cccc-cccccccccccc';
//DEFINE act_cart     = 'dddddddd-dddd-dddd-dddd-dddddddddddd';
//DEFINE act_checkout = 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee';
//DEFINE act_profile  = 'ffffffff-ffff-ffff-ffff-ffffffffffff';
//DEFINE act_delete   = '00000000-0000-0000-0000-000000000000';


// User 1: Activities from 10:00 to 10:06
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T10:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T10:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T10:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T10:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T10:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T10:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('11111111-1111-1111-1111-111111111111', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T10:06:00Z');
APPLY BATCH;


// User 2: Activities from 11:00 to 11:06
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T11:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T11:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T11:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T11:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T11:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T11:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('22222222-2222-2222-2222-222222222222', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T11:06:00Z');
APPLY BATCH;

// User 3: Activities from 12:00 to 12:06
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T12:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T12:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T12:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T12:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T12:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T12:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('33333333-3333-3333-3333-333333333333', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T12:06:00Z');
APPLY BATCH;

// User 4: Activities from 13:00 to 13:06
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T13:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T13:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T13:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T13:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T13:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T13:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('44444444-4444-4444-4444-444444444444', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T13:06:00Z');
APPLY BATCH;

// User 5: Activities from 14:00 to 14:06 (FIXED typo from last time)
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T14:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T14:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T14:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T14:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T14:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T14:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('55555555-5555-5555-5555-555555555555', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T14:06:00Z');
APPLY BATCH;

// User 6: Activities from 15:00 to 15:06
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-30T15:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-30T15:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-30T15:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-30T15:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-30T15:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-30T15:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('66666666-6666-6666-6666-666666666666', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-30T15:06:00Z');
APPLY BATCH;

// User 7: Activities from *yesterday*
BEGIN BATCH
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'LOGIN', '2025-10-29T16:00:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'cccccccc-cccc-cccc-cccc-cccccccccccc', 'VIEW_PAGE', '2025-10-29T16:01:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'dddddddd-dddd-dddd-dddd-dddddddddddd', 'ADD_TO_CART', '2025-10-29T16:02:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'CHECKOUT', '2025-10-29T16:03:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'ffffffff-ffff-ffff-ffff-ffffffffffff', 'UPDATE_PROFILE', '2025-10-29T16:04:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', 'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', 'LOGOUT', '2025-10-29T16:05:00Z');
    INSERT INTO user_logs (user_id, activity_id, activity_type, activity_time) VALUES ('77777777-7777-7777-7777-777777777777', '00000000-0000-0000-0000-000000000000', 'DELETE_ACCOUNT', '2025-10-29T16:06:00Z');
APPLY BATCH;

// Confirm data insertion (should be 49)
SELECT COUNT(*) FROM user_logs;