package com.ironsource;

import com.ironsource.C5449z0;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.I */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3430I {

    /* renamed from: a */
    private C5449z0.a f28597a;

    public C3430I(C5449z0.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "performance");
        this.f28597a = aVar;
    }

    /* renamed from: a */
    public final C5449z0.a m18554a() {
        return this.f28597a;
    }

    /* renamed from: b */
    public final C5449z0.a m18555b() {
        return this.f28597a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3430I) && this.f28597a == ((C3430I) obj).f28597a;
    }

    public int hashCode() {
        return this.f28597a.hashCode();
    }

    public String toString() {
        return "AdInstancePerformance(performance=" + this.f28597a + ")";
    }

    /* renamed from: a */
    public final C3430I m18553a(C5449z0.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "performance");
        return new C3430I(aVar);
    }

    /* renamed from: b */
    public final void m18556b(C5449z0.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "<set-?>");
        this.f28597a = aVar;
    }

    /* renamed from: a */
    public static /* synthetic */ C3430I m18552a(C3430I c3430i, C5449z0.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = c3430i.f28597a;
        }
        return c3430i.m18553a(aVar);
    }
}
