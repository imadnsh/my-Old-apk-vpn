package com.adapty.internal.data.serialization;

import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C11886lC0;
import p000.GU1;
import p000.InterfaceC12867rC0;
import p000.InterfaceC13030sC0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter;", "LMB0;", "Lcom/adapty/internal/data/models/AnalyticsEvent;", "LsC0;", "<init>", "()V", "LgC0;", "eventJson", "", "paramKey", "getEventParam", "(LgC0;Ljava/lang/String;)Ljava/lang/String;", "LPB0;", "jsonElement", "Ljava/lang/reflect/Type;", "type", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsEvent;", "src", "typeOfSrc", "LrC0;", "serialize", "(Lcom/adapty/internal/data/models/AnalyticsEvent;Ljava/lang/reflect/Type;LrC0;)LPB0;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AnalyticsEventTypeAdapter implements MB0, InterfaceC13030sC0 {

    @Deprecated
    public static final String DATA = "Data";

    @Deprecated
    public static final String EVENT_ID = "event_id";

    @Deprecated
    public static final String PARTITION_KEY = "PartitionKey";

    @Deprecated
    public static final String PLATFORM = "platform";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String EVENT_NAME = "event_name";

    @Deprecated
    public static final String PROFILE_ID = "profile_id";

    @Deprecated
    public static final String SESSION_ID = "session_id";

    @Deprecated
    public static final String DEVICE_ID = "device_id";

    @Deprecated
    public static final String DEVICE_ID_OLD = "profile_installation_meta_id";

    @Deprecated
    public static final String CREATED_AT = "created_at";

    @Deprecated
    public static final String COUNTER = "counter";

    @Deprecated
    private static final Set<String> defaultKeys = AbstractC7626li.m32280R0(new String[]{"event_id", EVENT_NAME, PROFILE_ID, SESSION_ID, DEVICE_ID, DEVICE_ID_OLD, CREATED_AT, "platform", COUNTER});

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/AnalyticsEventTypeAdapter$Companion;", "", "()V", "COUNTER", "", "CREATED_AT", "DATA", "DEVICE_ID", "DEVICE_ID_OLD", "EVENT_ID", "EVENT_NAME", "PARTITION_KEY", "PLATFORM", CacheKeysKt.PROFILE_ID, CacheKeysKt.SESSION_ID, "defaultKeys", "", "getDefaultKeys", "()Ljava/util/Set;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getDefaultKeys() {
            return AnalyticsEventTypeAdapter.defaultKeys;
        }

        private Companion() {
        }
    }

    private final String getEventParam(C11071gC0 eventJson, String paramKey) {
        Object m34972o;
        try {
            m34972o = eventJson.m29756w(paramKey).mo5561n();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (String) m34972o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (r10 == null) goto L74;
     */
    @Override // p000.MB0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.adapty.internal.data.models.AnalyticsEvent deserialize(p000.PB0 r10, java.lang.reflect.Type r11, p000.LB0 r12) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter.deserialize(PB0, java.lang.reflect.Type, LB0):com.adapty.internal.data.models.AnalyticsEvent");
    }

    @Override // p000.InterfaceC13030sC0
    public PB0 serialize(AnalyticsEvent src, Type typeOfSrc, InterfaceC12867rC0 context) {
        AbstractC10379bz0.m10865q(src, "src");
        AbstractC10379bz0.m10865q(typeOfSrc, "typeOfSrc");
        AbstractC10379bz0.m10865q(context, "context");
        C11071gC0 c11071gC0 = new C11071gC0();
        c11071gC0.m29752s("event_id", src.getEventId());
        c11071gC0.m29752s(EVENT_NAME, src.getEventName());
        c11071gC0.m29752s(PROFILE_ID, src.getProfileId());
        c11071gC0.m29752s(SESSION_ID, src.getSessionId());
        c11071gC0.m29752s(DEVICE_ID, src.getDeviceId());
        c11071gC0.m29752s(CREATED_AT, src.getCreatedAt());
        c11071gC0.m29752s("platform", src.getPlatform());
        c11071gC0.m29750q(Long.valueOf(src.getOrdinal()), COUNTER);
        for (Map.Entry<String, Object> entry : src.getOther().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof PB0) {
                c11071gC0.m29749o(key, (PB0) value);
            } else if (value instanceof Number) {
                c11071gC0.m29749o(key, new C11886lC0((Number) value));
            } else if (value instanceof String) {
                c11071gC0.m29749o(key, new C11886lC0((String) value));
            } else if (value instanceof Boolean) {
                c11071gC0.m29749o(key, new C11886lC0((Boolean) value));
            } else if (value instanceof Map) {
                c11071gC0.m29749o(key, ((GU1) context).m2633c(value));
            }
        }
        return c11071gC0;
    }
}
