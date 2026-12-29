package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.Qe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3589Qe {

    /* renamed from: a */
    private final String f29626a;

    /* renamed from: b */
    private final String f29627b;

    /* renamed from: c */
    private final List<IronSource.EnumC5137a> f29628c;

    public C3589Qe(String str, String str2, List<IronSource.EnumC5137a> list) {
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(list, "legacyAdFormats");
        this.f29626a = str;
        this.f29627b = str2;
        this.f29628c = list;
    }

    /* renamed from: a */
    public final String m19414a() {
        return this.f29626a;
    }

    /* renamed from: b */
    public final String m19416b() {
        return this.f29627b;
    }

    /* renamed from: c */
    public final List<IronSource.EnumC5137a> m19417c() {
        return this.f29628c;
    }

    /* renamed from: d */
    public final String m19418d() {
        return this.f29626a;
    }

    /* renamed from: e */
    public final List<IronSource.EnumC5137a> m19419e() {
        return this.f29628c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3589Qe)) {
            return false;
        }
        C3589Qe c3589Qe = (C3589Qe) obj;
        return AbstractC10379bz0.m10859k(this.f29626a, c3589Qe.f29626a) && AbstractC10379bz0.m10859k(this.f29627b, c3589Qe.f29627b) && AbstractC10379bz0.m10859k(this.f29628c, c3589Qe.f29628c);
    }

    /* renamed from: f */
    public final String m19420f() {
        return this.f29627b;
    }

    public int hashCode() {
        int hashCode = this.f29626a.hashCode() * 31;
        String str = this.f29627b;
        return this.f29628c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.f29626a;
        String str2 = this.f29627b;
        List<IronSource.EnumC5137a> list = this.f29628c;
        StringBuilder m34593k = AbstractC13186t92.m34593k("SdkInitRequest(appKey=", str, ", userId=", str2, ", legacyAdFormats=");
        m34593k.append(list);
        m34593k.append(")");
        return m34593k.toString();
    }

    /* renamed from: a */
    public final C3589Qe m19413a(String str, String str2, List<IronSource.EnumC5137a> list) {
        AbstractC10379bz0.m10865q(str, "appKey");
        AbstractC10379bz0.m10865q(list, "legacyAdFormats");
        return new C3589Qe(str, str2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C3589Qe m19412a(C3589Qe c3589Qe, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3589Qe.f29626a;
        }
        if ((i & 2) != 0) {
            str2 = c3589Qe.f29627b;
        }
        if ((i & 4) != 0) {
            list = c3589Qe.f29628c;
        }
        return c3589Qe.m19413a(str, str2, list);
    }

    /* renamed from: a */
    public final void m19415a(List<? extends IronSource.EnumC5137a> list) {
        AbstractC10379bz0.m10865q(list, "adFormats");
        this.f29628c.clear();
        this.f29628c.addAll(list);
    }

    public /* synthetic */ C3589Qe(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, list);
    }
}
