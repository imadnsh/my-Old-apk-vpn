package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.Q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3576Q1 {

    /* renamed from: a */
    private final String f29603a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3576Q1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final String m19374a() {
        return this.f29603a;
    }

    /* renamed from: b */
    public final String m19375b() {
        return this.f29603a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3576Q1) && AbstractC10379bz0.m10859k(this.f29603a, ((C3576Q1) obj).f29603a);
    }

    public int hashCode() {
        return this.f29603a.hashCode();
    }

    public String toString() {
        return AbstractC8323vk.m35203n("ApplicationAuctionSettings(auctionData=", this.f29603a, ")");
    }

    public C3576Q1(String str) {
        AbstractC10379bz0.m10865q(str, "auctionData");
        this.f29603a = str;
    }

    /* renamed from: a */
    public final C3576Q1 m19373a(String str) {
        AbstractC10379bz0.m10865q(str, "auctionData");
        return new C3576Q1(str);
    }

    public /* synthetic */ C3576Q1(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    /* renamed from: a */
    public static /* synthetic */ C3576Q1 m19372a(C3576Q1 c3576q1, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3576q1.f29603a;
        }
        return c3576q1.m19373a(str);
    }
}
