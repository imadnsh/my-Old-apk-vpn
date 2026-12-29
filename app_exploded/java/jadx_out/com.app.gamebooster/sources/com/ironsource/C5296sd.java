package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.sd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5296sd {

    /* renamed from: a */
    private final long f37284a;

    /* renamed from: b */
    private final EnumC3685W3 f37285b;

    public C5296sd(long j, EnumC3685W3 enumC3685W3) {
        AbstractC10379bz0.m10865q(enumC3685W3, "unit");
        this.f37284a = j;
        this.f37285b = enumC3685W3;
    }

    /* renamed from: a */
    public final long m23710a() {
        return this.f37284a;
    }

    /* renamed from: b */
    public final EnumC3685W3 m23711b() {
        return this.f37285b;
    }

    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.f37284a + " unit=" + this.f37285b + ")";
    }

    public /* synthetic */ C5296sd(long j, EnumC3685W3 enumC3685W3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? EnumC3685W3.f30106f : enumC3685W3);
    }
}
