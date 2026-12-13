package com.github.twitch4j.helix.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.twitch4j.common.util.TypeConvert;
import com.github.twitch4j.helix.interceptor.CustomPowerupEncodeMixIn;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("unittest")
class CustomPowerupTest {

    @Test
    void deserializeListItem() {
        String json = "{"
            + "\"id\":\"pu-1\","
            + "\"title\":\"Game analysis\","
            + "\"prompt\":\"What should we review?\","
            + "\"bits\":100,"
            + "\"background_color\":\"#00FF00\","
            + "\"is_enabled\":true,"
            + "\"is_user_input_required\":true,"
            + "\"is_paused\":false,"
            + "\"is_in_stock\":true,"
            + "\"max_per_stream_setting\":{\"is_enabled\":true,\"max_per_stream\":5},"
            + "\"max_per_user_per_stream_setting\":{\"is_enabled\":false,\"max_per_user_per_stream\":0},"
            + "\"global_cooldown_setting\":{\"is_enabled\":true,\"global_cooldown_seconds\":30},"
            + "\"default_image\":{\"url_1x\":\"a.png\",\"url_2x\":\"b.png\",\"url_4x\":\"c.png\"}"
            + "}";

        CustomPowerup powerup = TypeConvert.jsonToObject(json, CustomPowerup.class);
        assertEquals("pu-1", powerup.getId());
        assertEquals("Game analysis", powerup.getTitle());
        assertEquals("What should we review?", powerup.getPrompt());
        assertEquals(100, powerup.getBits());
        assertEquals("#00FF00", powerup.getBackgroundColor());
        assertTrue(powerup.isEnabled());
        assertTrue(powerup.isUserInputRequired());
        assertFalse(powerup.isPaused());
        assertTrue(powerup.isInStock());
        assertNotNull(powerup.getMaxPerStreamSetting());
        assertTrue(powerup.getMaxPerStreamSetting().isEnabled());
        assertEquals(5, powerup.getMaxPerStreamSetting().getMaxPerStream());
        assertNotNull(powerup.getMaxPerUserPerStreamSetting());
        assertFalse(powerup.getMaxPerUserPerStreamSetting().isEnabled());
        assertNotNull(powerup.getGlobalCooldownSetting());
        assertTrue(powerup.getGlobalCooldownSetting().isEnabled());
        assertEquals(30, powerup.getGlobalCooldownSetting().getGlobalCooldownSeconds());
        assertNotNull(powerup.getDefaultImage());
        assertEquals("b.png", powerup.getDefaultImage().getUrl2x());
        assertNull(powerup.getImage());
    }

    @Test
    void serializeCreateBodyUnwrapsLimitSettings() throws Exception {
        CustomPowerup powerup = CustomPowerup.builder()
            .title("Game analysis")
            .bits(250)
            .prompt("What should we review?")
            .isUserInputRequired(true)
            .isEnabled(true)
            .backgroundColor("#9147FF")
            .maxPerStreamSetting(CustomPowerup.MaxPerStreamSetting.builder()
                .isEnabled(true)
                .maxPerStream(5)
                .build())
            .maxPerUserPerStreamSetting(CustomPowerup.MaxPerUserPerStreamSetting.builder()
                .isEnabled(false)
                .maxPerUserPerStream(0)
                .build())
            .globalCooldownSetting(CustomPowerup.GlobalCooldownSetting.builder()
                .isEnabled(true)
                .globalCooldownSeconds(30)
                .build())
            .build();

        ObjectMapper serializer = TypeConvert.getObjectMapper().copy()
            .addMixIn(CustomPowerup.class, CustomPowerupEncodeMixIn.class);
        String json = serializer.writeValueAsString(powerup);

        assertTrue(json.contains("\"title\":\"Game analysis\""));
        assertTrue(json.contains("\"bits\":250"));
        assertTrue(json.contains("\"is_user_input_required\":true"));
        assertTrue(json.contains("\"is_enabled\":true"));
        assertTrue(json.contains("\"is_max_per_stream_enabled\":true"));
        assertTrue(json.contains("\"max_per_stream\":5"));
        assertTrue(json.contains("\"is_max_per_user_per_stream_enabled\":false"));
        assertTrue(json.contains("\"is_global_cooldown_enabled\":true"));
        assertTrue(json.contains("\"global_cooldown_seconds\":30"));
        assertFalse(json.contains("max_per_stream_setting"));
        assertFalse(json.contains("global_cooldown_setting"));
    }

}
