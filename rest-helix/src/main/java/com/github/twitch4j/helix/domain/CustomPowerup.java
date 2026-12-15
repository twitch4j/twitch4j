package com.github.twitch4j.helix.domain;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.github.twitch4j.eventsub.domain.Reward;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.With;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import org.jetbrains.annotations.Nullable;

import java.time.Instant;

@Data
@With
@Builder(toBuilder = true)
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Jacksonized
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomPowerup {

    /**
     * The ID that uniquely identifies the broadcaster.
     */
    private String broadcasterId;

    /**
     * The broadcaster's login name.
     */
    private String broadcasterLogin;

    /**
     * The broadcaster's display name.
     */
    private String broadcasterName;

    /**
     * The ID that uniquely identifies this custom Power-up.
     */
    private String id;

    /**
     * The title of the custom Power-up.
     */
    private String title;

    /**
     * The prompt shown to the viewer when they redeem the custom Power-up if user input is required.
     *
     * @see #isUserInputRequired()
     */
    private String prompt;

    /**
     * The amount of Bits for the custom Power-up.
     */
    private Integer bits;

    /**
     * A set of custom images for the custom Power-up.
     * This field is null if the broadcaster didn't upload images.
     */
    @Nullable
    private Reward.Image image;

    /**
     * A set of default images for the custom Power-up.
     */
    private Reward.Image defaultImage;

    /**
     * The background color to use for the custom Power-up.
     * <p>
     * Format: Hex with {@literal #} prefix, ideally in ALL CAPS.
     */
    private String backgroundColor;

    /**
     * Indicates whether the custom Power-up is enabled.
     */
    @Accessors(fluent = true)
    @JsonProperty("is_enabled")
    private Boolean isEnabled;

    /**
     * Indicates whether the user must enter information when redeeming the custom Power-up.
     */
    @Accessors(fluent = true)
    @JsonProperty("is_user_input_required")
    private Boolean isUserInputRequired;

    /**
     * The settings used to determine whether to apply a maximum to the number of redemptions allowed per live stream.
     */
    private MaxPerStreamSetting maxPerStreamSetting;

    /**
     * The settings used to determine whether to apply a maximum to the number of redemptions allowed per user per live stream.
     */
    private MaxPerUserPerStreamSetting maxPerUserPerStreamSetting;

    /**
     * The settings used to determine whether to apply a cooldown period between redemptions and the length of the cooldown.
     */
    private GlobalCooldownSetting globalCooldownSetting;

    /**
     * Indicates whether the custom Power-up is currently paused.
     * Viewers can’t redeem paused custom Power-ups.
     */
    @Accessors(fluent = true)
    @JsonProperty("is_paused")
    private Boolean isPaused;

    /**
     * Indicates whether the custom Power-up is currently in stock.
     * Viewers can’t redeem out of stock custom Power-ups.
     */
    @Accessors(fluent = true)
    @JsonProperty("is_in_stock")
    private Boolean isInStock;

    /**
     * The number of redemptions redeemed during the current live stream.
     * The number counts against the max_per_stream_setting limit.
     * This field is null if the broadcaster’s stream isn’t live or max_per_stream_setting isn’t enabled.
     *
     * @see #getMaxPerStreamSetting()
     */
    @Nullable
    private Integer redemptionsRedeemedCurrentStream;

    /**
     * The timestamp of when the cooldown period expires.
     * Is null if the custom Power-up isn’t in a cooldown state.
     *
     * @see #getGlobalCooldownSetting()
     */
    @Nullable
    private Instant cooldownExpiresAt;

    @Data
    @Setter(AccessLevel.PRIVATE)
    @NoArgsConstructor
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @SuperBuilder(toBuilder = true)
    @Jacksonized
    @EqualsAndHashCode(callSuper = false)
    public static class MaxPerStreamSetting extends Setting {

        @Getter(onMethod_ = { @JsonIgnore })
        @Accessors(fluent = true)
        @JsonAlias("is_enabled")
        @JsonProperty("is_max_per_stream_enabled")
        private Boolean isEnabled;

        private Integer maxPerStream;

    }

    @Data
    @Setter(AccessLevel.PRIVATE)
    @NoArgsConstructor
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @SuperBuilder(toBuilder = true)
    @Jacksonized
    @EqualsAndHashCode(callSuper = false)
    public static class MaxPerUserPerStreamSetting extends Setting {

        @Getter(onMethod_ = { @JsonIgnore })
        @Accessors(fluent = true)
        @JsonAlias("is_enabled")
        @JsonProperty("is_max_per_user_per_stream_enabled")
        private Boolean isEnabled;

        private Integer maxPerUserPerStream;

    }

    @Data
    @Setter(AccessLevel.PRIVATE)
    @NoArgsConstructor
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @SuperBuilder(toBuilder = true)
    @Jacksonized
    @EqualsAndHashCode(callSuper = false)
    public static class GlobalCooldownSetting extends Setting {

        @Getter(onMethod_ = { @JsonIgnore })
        @Accessors(fluent = true)
        @JsonAlias("is_enabled")
        @JsonProperty("is_global_cooldown_enabled")
        private Boolean isEnabled;

        private Integer globalCooldownSeconds;

    }

    @NoArgsConstructor
    @SuperBuilder(toBuilder = true)
    public static abstract class Setting {
        abstract Boolean isEnabled();
    }

}
