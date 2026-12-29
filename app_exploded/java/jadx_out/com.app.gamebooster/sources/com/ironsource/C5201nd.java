package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.nd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5201nd {

    /* renamed from: a */
    private final String f36747a;

    /* renamed from: b */
    private final String f36748b;

    public C5201nd(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "url");
        this.f36747a = str;
        this.f36748b = str2;
    }

    /* renamed from: a */
    public final String m23153a() {
        return this.f36747a;
    }

    /* renamed from: b */
    public final String m23154b() {
        return this.f36748b;
    }

    /* renamed from: c */
    public final String m23155c() {
        return this.f36748b;
    }

    /* renamed from: d */
    public final String m23156d() {
        return this.f36747a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5201nd)) {
            return false;
        }
        C5201nd c5201nd = (C5201nd) obj;
        return AbstractC10379bz0.m10859k(this.f36747a, c5201nd.f36747a) && AbstractC10379bz0.m10859k(this.f36748b, c5201nd.f36748b);
    }

    public int hashCode() {
        int hashCode = this.f36747a.hashCode() * 31;
        String str = this.f36748b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return AbstractC0804Lz.m4594k("OpenUrl(url=", this.f36747a, ", packageName=", this.f36748b, ")");
    }

    public /* synthetic */ C5201nd(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    /* renamed from: a */
    public final C5201nd m23152a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "url");
        return new C5201nd(str, str2);
    }

    /* renamed from: a */
    public static /* synthetic */ C5201nd m23151a(C5201nd c5201nd, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5201nd.f36747a;
        }
        if ((i & 2) != 0) {
            str2 = c5201nd.f36748b;
        }
        return c5201nd.m23152a(str, str2);
    }
}
