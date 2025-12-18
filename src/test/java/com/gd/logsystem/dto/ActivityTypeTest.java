package com.gd.logsystem.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class ActivityTypeTest {

@Test
    void getUuidByActivityType_shouldReturnCorrectUuid_whenTypeExists() {
        String inputType = "LOGIN";
        String expectedUuid = "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa";

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isEqualTo(expectedUuid);
    }

    @ParameterizedTest
    @ValueSource(strings = {"logout", "LOGOUT", "Logout", "lOgOuT"})
    void getUuidByActivityType_shouldBeCaseInsensitive(String inputType) {
        String expectedUuid = "bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb";

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isEqualTo(expectedUuid);
    }

    @Test
    void getUuidByActivityType_shouldReturnNull_whenTypeDoesNotExist() {
        String inputType = "NON_EXISTENT_TYPE";

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isNull();
    }

    @Test
    void getUuidByActivityType_shouldReturnNull_whenTypeIsNull() {
        String inputType = null;

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isNull();
    }

    @Test
    void getUuidByActivityType_shouldReturnNull_whenTypeIsEmpty() {
        String inputType = "";

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isNull();
    }

    @Test
    void getUuidByActivityType_shouldReturnCorrectUuid_forLastItem() {
        String inputType = "DELETE_ACCOUNT";
        String expectedUuid = "00000000-0000-0000-0000-000000000000";

        String actualUuid = ActivityType.getUuidByActivityType(inputType);

        assertThat(actualUuid).isEqualTo(expectedUuid);
    }
}