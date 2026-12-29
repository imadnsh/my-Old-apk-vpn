package io.sentry.clientreport;

import com.google.firebase.messaging.Constants;

/* renamed from: io.sentry.clientreport.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC7149d {
    QUEUE_OVERFLOW("queue_overflow"),
    CACHE_OVERFLOW("cache_overflow"),
    RATELIMIT_BACKOFF("ratelimit_backoff"),
    NETWORK_ERROR("network_error"),
    SEND_ERROR(Constants.MessageTypes.SEND_ERROR),
    SAMPLE_RATE("sample_rate"),
    BEFORE_SEND("before_send"),
    EVENT_PROCESSOR("event_processor"),
    BACKPRESSURE("backpressure");

    private final String reason;

    EnumC7149d(String str) {
        this.reason = str;
    }

    public String getReason() {
        return this.reason;
    }
}
