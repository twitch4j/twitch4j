package com.github.twitch4j.helix.interceptor;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.github.twitch4j.helix.domain.CustomPowerup;

/**
 * When serializing {@link CustomPowerup} for
 * {@link com.github.twitch4j.helix.TwitchHelix#createCustomPowerup(String, String, CustomPowerup)} or
 * {@link com.github.twitch4j.helix.TwitchHelix#updateCustomPowerup(String, String, String, CustomPowerup)},
 * Twitch requires MaxPerStreamSetting, MaxPerUserPerStreamSetting, and GlobalCooldownSetting
 * to be sent unwrapped (i.e., in the root of the object).
 * <p>
 * This departs from how CustomPowerup is to be deserialized, which motivates this MixIn.
 */
public interface CustomPowerupEncodeMixIn {

    @JsonUnwrapped
    CustomPowerup.MaxPerStreamSetting getMaxPerStreamSetting();

    @JsonUnwrapped
    CustomPowerup.MaxPerUserPerStreamSetting getMaxPerUserPerStreamSetting();

    @JsonUnwrapped
    CustomPowerup.GlobalCooldownSetting getGlobalCooldownSetting();

}
