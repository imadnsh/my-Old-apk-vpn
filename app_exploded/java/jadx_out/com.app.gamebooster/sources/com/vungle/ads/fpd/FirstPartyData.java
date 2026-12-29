package com.vungle.ads.fpd;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3378F1;
import com.ironsource.C4933c7;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.C13488v12;
import p000.C8726Bj0;
import p000.GQ1;
import p000.HQ1;
import p000.IF1;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7592lC;
import p000.InterfaceC7607lR;

@GQ1
@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bo\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0001\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0002\u0010\u0014J(\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018HÇ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u0003R\u0011\u0010\"\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010%\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010(\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010+\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00108F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, m32050d2 = {"Lcom/vungle/ads/fpd/FirstPartyData;", "", "<init>", "()V", "", "seen1", "", "modelVersion", "Lcom/vungle/ads/fpd/SessionContext;", "_sessionContext", "Lcom/vungle/ads/fpd/Demographic;", "_demographic", "Lcom/vungle/ads/fpd/Location;", "_location", "Lcom/vungle/ads/fpd/Revenue;", "_revenue", "", "_customData", "LHQ1;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/vungle/ads/fpd/SessionContext;Lcom/vungle/ads/fpd/Demographic;Lcom/vungle/ads/fpd/Location;Lcom/vungle/ads/fpd/Revenue;Ljava/util/Map;LHQ1;)V", C3378F1.f28376o, "LlC;", "output", "LAQ1;", "serialDesc", "LTi2;", "write$Self", "(Lcom/vungle/ads/fpd/FirstPartyData;LlC;LAQ1;)V", "debug", "()Ljava/lang/String;", "clearAll", "getSessionContext", "()Lcom/vungle/ads/fpd/SessionContext;", "sessionContext", "getDemographic", "()Lcom/vungle/ads/fpd/Demographic;", "demographic", "getLocation", "()Lcom/vungle/ads/fpd/Location;", FirebaseAnalytics.Param.LOCATION, "getRevenue", "()Lcom/vungle/ads/fpd/Revenue;", "revenue", "getCustomData", "()Ljava/util/Map;", "customData", "Companion", "$serializer", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FirstPartyData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final AbstractC13190tB0 f41578g = AbstractC12586pY0.m33275c(FirstPartyData$Companion$JSON$1.INSTANCE);

    /* renamed from: a */
    public final String f41579a;

    /* renamed from: b */
    public volatile SessionContext f41580b;

    /* renamed from: c */
    public volatile Demographic f41581c;

    /* renamed from: d */
    public volatile Location f41582d;

    /* renamed from: e */
    public volatile Revenue f41583e;

    /* renamed from: f */
    public Map f41584f;

    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/vungle/ads/fpd/FirstPartyData$Companion;", "", "LyF0;", "Lcom/vungle/ads/fpd/FirstPartyData;", "serializer", "()LyF0;", "LtB0;", "JSON", "LtB0;", "", "MODEL_VERSION", "Ljava/lang/String;", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC14014yF0 serializer() {
            return FirstPartyData$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public FirstPartyData() {
        this.f41579a = C4933c7.f34706k0;
    }

    public static final void write$Self(FirstPartyData self, InterfaceC7592lC output, AQ1 serialDesc) {
        AbstractC10379bz0.m10865q(self, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(output, "output");
        AbstractC10379bz0.m10865q(serialDesc, "serialDesc");
        if (output.mo3509e(serialDesc) || !AbstractC10379bz0.m10859k(self.f41579a, C4933c7.f34706k0)) {
            output.mo3516p(serialDesc, 0, self.f41579a);
        }
        if (output.mo3509e(serialDesc) || self.f41580b != null) {
            output.mo3517q(serialDesc, 1, SessionContext$$serializer.INSTANCE, self.f41580b);
        }
        if (output.mo3509e(serialDesc) || self.f41581c != null) {
            output.mo3517q(serialDesc, 2, Demographic$$serializer.INSTANCE, self.f41581c);
        }
        if (output.mo3509e(serialDesc) || self.f41582d != null) {
            output.mo3517q(serialDesc, 3, Location$$serializer.INSTANCE, self.f41582d);
        }
        if (output.mo3509e(serialDesc) || self.f41583e != null) {
            output.mo3517q(serialDesc, 4, Revenue$$serializer.INSTANCE, self.f41583e);
        }
        if (!output.mo3509e(serialDesc) && self.f41584f == null) {
            return;
        }
        C13488v12 c13488v12 = C13488v12.f58779a;
        output.mo3517q(serialDesc, 5, new C8726Bj0(c13488v12, c13488v12, 1), self.f41584f);
    }

    public final synchronized void clearAll() {
        try {
            this.f41580b = null;
            this.f41581c = null;
            this.f41583e = null;
            this.f41582d = null;
            Map map = this.f41584f;
            if (map != null) {
                map.clear();
            }
            this.f41584f = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String debug() {
        AbstractC13190tB0 abstractC13190tB0 = f41578g;
        return abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(FirstPartyData.class)), this);
    }

    public final synchronized Map<String, String> getCustomData() {
        Map<String, String> map;
        map = this.f41584f;
        if (map == null) {
            map = new ConcurrentHashMap<>();
            this.f41584f = map;
        }
        return map;
    }

    public final synchronized Demographic getDemographic() {
        Demographic demographic;
        demographic = this.f41581c;
        if (demographic == null) {
            demographic = new Demographic();
            this.f41581c = demographic;
        }
        return demographic;
    }

    public final synchronized Location getLocation() {
        Location location;
        location = this.f41582d;
        if (location == null) {
            location = new Location();
            this.f41582d = location;
        }
        return location;
    }

    public final synchronized Revenue getRevenue() {
        Revenue revenue;
        revenue = this.f41583e;
        if (revenue == null) {
            revenue = new Revenue();
            this.f41583e = revenue;
        }
        return revenue;
    }

    public final synchronized SessionContext getSessionContext() {
        SessionContext sessionContext;
        sessionContext = this.f41580b;
        if (sessionContext == null) {
            sessionContext = new SessionContext();
            this.f41580b = sessionContext;
        }
        return sessionContext;
    }

    @InterfaceC7607lR
    public /* synthetic */ FirstPartyData(int i, String str, SessionContext sessionContext, Demographic demographic, Location location, Revenue revenue, Map map, HQ1 hq1) {
        this.f41579a = (i & 1) == 0 ? C4933c7.f34706k0 : str;
        if ((i & 2) == 0) {
            this.f41580b = null;
        } else {
            this.f41580b = sessionContext;
        }
        if ((i & 4) == 0) {
            this.f41581c = null;
        } else {
            this.f41581c = demographic;
        }
        if ((i & 8) == 0) {
            this.f41582d = null;
        } else {
            this.f41582d = location;
        }
        if ((i & 16) == 0) {
            this.f41583e = null;
        } else {
            this.f41583e = revenue;
        }
        if ((i & 32) == 0) {
            this.f41584f = null;
        } else {
            this.f41584f = map;
        }
    }
}
