package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C12400oN0;

/* renamed from: com.ironsource.C0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3323C0 {

    /* renamed from: a */
    private final AbstractC5431y0 f28188a;

    /* renamed from: b */
    private final C12400oN0 f28189b;

    public C3323C0(AbstractC5431y0 abstractC5431y0, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(abstractC5431y0, "adUnit");
        this.f28188a = abstractC5431y0;
        this.f28189b = c12400oN0;
    }

    /* renamed from: a */
    public final AbstractC5431y0 m17870a() {
        return this.f28188a;
    }

    /* renamed from: b */
    public final C12400oN0 m17871b() {
        return this.f28189b;
    }

    /* renamed from: c */
    public final C12400oN0 m17872c() {
        return this.f28189b;
    }

    /* renamed from: d */
    public final AbstractC5431y0 m17873d() {
        return this.f28188a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3323C0)) {
            return false;
        }
        C3323C0 c3323c0 = (C3323C0) obj;
        return AbstractC10379bz0.m10859k(this.f28188a, c3323c0.f28188a) && AbstractC10379bz0.m10859k(this.f28189b, c3323c0.f28189b);
    }

    public int hashCode() {
        int hashCode = this.f28188a.hashCode() * 31;
        C12400oN0 c12400oN0 = this.f28189b;
        return hashCode + (c12400oN0 == null ? 0 : c12400oN0.hashCode());
    }

    public String toString() {
        return "AdUnitCallback(adUnit=" + this.f28188a + ", adInfo=" + this.f28189b + ")";
    }

    public /* synthetic */ C3323C0(AbstractC5431y0 abstractC5431y0, C12400oN0 c12400oN0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC5431y0, (i & 2) != 0 ? null : c12400oN0);
    }

    /* renamed from: a */
    public final C3323C0 m17869a(AbstractC5431y0 abstractC5431y0, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(abstractC5431y0, "adUnit");
        return new C3323C0(abstractC5431y0, c12400oN0);
    }

    /* renamed from: a */
    public static /* synthetic */ C3323C0 m17868a(C3323C0 c3323c0, AbstractC5431y0 abstractC5431y0, C12400oN0 c12400oN0, int i, Object obj) {
        if ((i & 1) != 0) {
            abstractC5431y0 = c3323c0.f28188a;
        }
        if ((i & 2) != 0) {
            c12400oN0 = c3323c0.f28189b;
        }
        return c3323c0.m17869a(abstractC5431y0, c12400oN0);
    }
}
