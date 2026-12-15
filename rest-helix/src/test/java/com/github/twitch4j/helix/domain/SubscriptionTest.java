package com.github.twitch4j.helix.domain;

import com.github.twitch4j.common.util.TypeConvert;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("unittest")
class SubscriptionTest {

    @Test
    void deserializeFreeTrial() {
        String json = "{"
            + "\"broadcaster_id\":\"1337\","
            + "\"broadcaster_login\":\"cooler_user\","
            + "\"broadcaster_name\":\"cooler_user\","
            + "\"is_gift\":false,"
            + "\"is_free_trial\":true,"
            + "\"tier\":\"1000\","
            + "\"plan_name\":\"Channel Subscription (cooler_user)\","
            + "\"user_id\":\"1234\","
            + "\"user_login\":\"cool_user\","
            + "\"user_name\":\"cool_user\""
            + "}";

        Subscription subscription = TypeConvert.jsonToObject(json, Subscription.class);
        assertEquals("1337", subscription.getBroadcasterId());
        assertEquals("1234", subscription.getUserId());
        assertEquals("1000", subscription.getTier());
        assertFalse(subscription.getIsGift());
        assertTrue(subscription.getIsFreeTrial());
    }

    @Test
    void deserializeOmitsFreeTrialWhenAbsent() {
        String json = "{"
            + "\"broadcaster_id\":\"1337\","
            + "\"broadcaster_login\":\"cooler_user\","
            + "\"broadcaster_name\":\"cooler_user\","
            + "\"is_gift\":false,"
            + "\"tier\":\"1000\","
            + "\"plan_name\":\"Channel Subscription (cooler_user)\","
            + "\"user_id\":\"1234\","
            + "\"user_login\":\"cool_user\","
            + "\"user_name\":\"cool_user\""
            + "}";

        Subscription subscription = TypeConvert.jsonToObject(json, Subscription.class);
        assertFalse(subscription.getIsGift());
        assertNull(subscription.getIsFreeTrial());
    }

}
