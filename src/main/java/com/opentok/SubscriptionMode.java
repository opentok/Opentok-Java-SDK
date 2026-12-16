/**
 * OpenTok Java SDK
 * Copyright (C) 2026 Vonage.
 * http://www.tokbox.com
 *
 * Licensed under The MIT License (MIT). See LICENSE file for more information.
 */
package com.opentok;

/**
 * Defines the subscription modes for an Audio Connector connection.
 */
public enum SubscriptionMode {
    /** Subscribe to the streams selected in the Audio Connector properties. */
    SELECTED,

    /** Subscribe to all streams in the session. */
    ALL,

    /** Do not subscribe to streams in the session. */
    NONE;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
