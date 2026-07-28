package gg.supervisor.sdk.models;

import com.fasterxml.jackson.annotation.JsonValue;

/** Subscription tiers. */
public enum Tier {
    FREE("free"),
    /** Legacy plan, closed to new subscribers; kept so existing subscriptions resolve. */
    @Deprecated
    BASIC("basic"),
    /** Legacy plan, closed to new subscribers; kept so existing subscriptions resolve. */
    @Deprecated
    STANDARD("standard"),
    PREMIUM("premium");

    private final String value;

    Tier(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
