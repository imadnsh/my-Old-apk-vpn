package com.ironsource;

import java.util.Calendar;
import java.util.Map;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

/* renamed from: com.ironsource.p1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5227p1 {

    /* renamed from: a */
    private final EnumC3356Df f36982a;

    /* renamed from: b */
    private final EnumC5051i8 f36983b;

    /* renamed from: c */
    private final String f36984c;

    /* renamed from: d */
    private final long f36985d;

    public C5227p1(EnumC3356Df enumC3356Df, EnumC5051i8 enumC5051i8, String str) {
        AbstractC10379bz0.m10865q(enumC3356Df, "recordType");
        AbstractC10379bz0.m10865q(enumC5051i8, "adProvider");
        AbstractC10379bz0.m10865q(str, "adInstanceId");
        this.f36982a = enumC3356Df;
        this.f36983b = enumC5051i8;
        this.f36984c = str;
        this.f36985d = Calendar.getInstance().getTimeInMillis() / 1000;
    }

    /* renamed from: a */
    public final String m23385a() {
        return this.f36984c;
    }

    /* renamed from: b */
    public final EnumC5051i8 m23386b() {
        return this.f36983b;
    }

    /* renamed from: c */
    public final Map<String, Object> m23387c() {
        return AbstractC10949fW0.m29437j0(new Pair(C3531Na.f29021c, Integer.valueOf(this.f36983b.m22021c())), new Pair("ts", String.valueOf(this.f36985d)));
    }

    /* renamed from: d */
    public final Map<String, Object> m23388d() {
        return AbstractC10949fW0.m29437j0(new Pair(C3531Na.f29020b, this.f36984c), new Pair(C3531Na.f29021c, Integer.valueOf(this.f36983b.m22021c())), new Pair("ts", String.valueOf(this.f36985d)), new Pair("rt", Integer.valueOf(this.f36982a.ordinal())));
    }

    /* renamed from: e */
    public final EnumC3356Df m23389e() {
        return this.f36982a;
    }

    /* renamed from: f */
    public final long m23390f() {
        return this.f36985d;
    }
}
