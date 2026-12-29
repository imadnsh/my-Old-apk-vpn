package com.adapty.internal.data.serialization;

import com.adapty.internal.data.models.AnalyticsData;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C14167zB0;
import p000.C9696Ti0;
import p000.De2;
import p000.EC0;
import p000.GU1;
import p000.InterfaceC12867rC0;
import p000.InterfaceC13030sC0;
import p000.LB0;
import p000.MB0;
import p000.PB0;
import p000.Rg2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter;", "LMB0;", "Lcom/adapty/internal/data/models/AnalyticsData;", "LsC0;", "<init>", "()V", "LPB0;", "jsonElement", "Ljava/lang/reflect/Type;", "type", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/AnalyticsData;", "src", "typeOfSrc", "LrC0;", "serialize", "(Lcom/adapty/internal/data/models/AnalyticsData;Ljava/lang/reflect/Type;LrC0;)LPB0;", "kotlin.jvm.PlatformType", "eventsListType", "Ljava/lang/reflect/Type;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AnalyticsDataTypeAdapter implements MB0, InterfaceC13030sC0 {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String EVENTS = "events";

    @Deprecated
    public static final String PREV_ORDINAL = "prev_ordinal";
    private final Type eventsListType = new Rg2<ArrayList<AnalyticsEvent>>() { // from class: com.adapty.internal.data.serialization.AnalyticsDataTypeAdapter$eventsListType$1
    }.getType();

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/AnalyticsDataTypeAdapter$Companion;", "", "()V", "EVENTS", "", "PREV_ORDINAL", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // p000.MB0
    public AnalyticsData deserialize(PB0 jsonElement, Type type, LB0 context) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        AbstractC10379bz0.m10865q(type, "type");
        AbstractC10379bz0.m10865q(context, "context");
        if (jsonElement instanceof C11071gC0) {
            try {
                m34972o = ((C11071gC0) jsonElement).m29754u("events");
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            C14167zB0 c14167zB0 = (C14167zB0) m34972o;
            ArrayList arrayList = c14167zB0 != null ? (ArrayList) ((GU1) context).m2632b(c14167zB0, this.eventsListType) : null;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            try {
                m34972o2 = Long.valueOf(((C11071gC0) jsonElement).m29756w(PREV_ORDINAL).mo5559l());
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            Long l = (Long) (m34972o2 instanceof C11411iI1 ? null : m34972o2);
            return new AnalyticsData(arrayList, l != null ? l.longValue() : 0L);
        }
        if (!(jsonElement instanceof C14167zB0)) {
            return null;
        }
        Iterable iterable = (Iterable) ((GU1) context).m2632b(jsonElement, this.eventsListType);
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            ((AnalyticsEvent) obj).setOrdinal(i2);
            i = i2;
        }
        ArrayList arrayList2 = (ArrayList) iterable;
        AnalyticsEvent analyticsEvent = (AnalyticsEvent) AbstractC8207tz.m34806b1(arrayList2);
        return new AnalyticsData(arrayList2, analyticsEvent != null ? analyticsEvent.getOrdinal() : 0L);
    }

    @Override // p000.InterfaceC13030sC0
    public PB0 serialize(AnalyticsData src, Type typeOfSrc, InterfaceC12867rC0 context) {
        AbstractC10379bz0.m10865q(src, "src");
        AbstractC10379bz0.m10865q(typeOfSrc, "typeOfSrc");
        AbstractC10379bz0.m10865q(context, "context");
        C11071gC0 c11071gC0 = new C11071gC0();
        List<AnalyticsEvent> events = src.getEvents();
        Type type = this.eventsListType;
        C9696Ti0 c9696Ti0 = ((De2) ((GU1) context).f5026a).f2800c;
        c9696Ti0.getClass();
        EC0 ec0 = new EC0();
        c9696Ti0.m7082l(events, type, ec0);
        c11071gC0.m29749o("events", ec0.m1837i0());
        c11071gC0.m29750q(Long.valueOf(src.getPrevOrdinal()), PREV_ORDINAL);
        return c11071gC0;
    }
}
