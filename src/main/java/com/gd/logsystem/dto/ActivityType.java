package com.gd.logsystem.dto;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum ActivityType {

    LOGIN(UUID.fromString("aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa")),
    VIEW_PAGE(UUID.fromString("cccccccc-cccc-cccc-cccc-cccccccccccc")),
    ADD_TO_CART(UUID.fromString("dddddddd-dddd-dddd-dddd-dddddddddddd")),
    CHECKOUT(UUID.fromString("eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee")),
    UPDATE_PROFILE(UUID.fromString("ffffffff-ffff-ffff-ffff-ffffffffffff")),
    LOGOUT(UUID.fromString("bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb")),
    DELETE_ACCOUNT(UUID.fromString("00000000-0000-0000-0000-000000000000"));

    private final UUID uuid;

    private static final Map<String, ActivityType> NAME_LOOKUP = Arrays.stream(values())
            .collect(Collectors.toUnmodifiableMap(
                    activity -> activity.name().toUpperCase(),
                    Function.identity()
            ));

    public static boolean isValidType(String type) {
        if (type == null) {
            return false;
        }
        return NAME_LOOKUP.containsKey(type.toUpperCase());
    }

    public static String getUuidByActivityType(String type) {
        if (type == null) {
            return null;
        }
        ActivityType activity = NAME_LOOKUP.get(type.toUpperCase());
        return (activity != null) ? activity.getUuid() : null;
    }

    ActivityType(UUID uuid) {
        this.uuid = uuid;
    }

    public String getUuid() {
        return uuid.toString();
    }
}
