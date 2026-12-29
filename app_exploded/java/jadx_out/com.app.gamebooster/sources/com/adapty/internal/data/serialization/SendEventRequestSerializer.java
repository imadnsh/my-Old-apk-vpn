package com.adapty.internal.data.serialization;

import com.adapty.internal.data.models.requests.SendEventRequest;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C11071gC0;
import p000.GU1;
import p000.InterfaceC12867rC0;
import p000.InterfaceC13030sC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/SendEventRequestSerializer;", "LsC0;", "Lcom/adapty/internal/data/models/requests/SendEventRequest;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "LrC0;", "context", "LPB0;", "serialize", "(Lcom/adapty/internal/data/models/requests/SendEventRequest;Ljava/lang/reflect/Type;LrC0;)LPB0;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SendEventRequestSerializer implements InterfaceC13030sC0 {

    @Deprecated
    public static final String ATTRS = "attributes";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DATA = "data";

    @Deprecated
    public static final String EVENTS = "events";

    @Deprecated
    public static final String TYPE = "type";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/SendEventRequestSerializer$Companion;", "", "()V", "ATTRS", "", "DATA", "EVENTS", "TYPE", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // p000.InterfaceC13030sC0
    public PB0 serialize(SendEventRequest src, Type typeOfSrc, InterfaceC12867rC0 context) {
        AbstractC10379bz0.m10865q(src, "src");
        AbstractC10379bz0.m10865q(typeOfSrc, "typeOfSrc");
        AbstractC10379bz0.m10865q(context, "context");
        C11071gC0 c11071gC0 = new C11071gC0();
        c11071gC0.m29749o("events", ((GU1) context).m2633c(src.getEvents()));
        C11071gC0 c11071gC02 = new C11071gC0();
        c11071gC02.m29752s("type", "sdk_background_event");
        c11071gC02.m29749o("attributes", c11071gC0);
        C11071gC0 c11071gC03 = new C11071gC0();
        c11071gC03.m29749o("data", c11071gC02);
        return c11071gC03;
    }
}
