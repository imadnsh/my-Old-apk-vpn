package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;

/* renamed from: com.ironsource.O3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3542O3 implements InterfaceC3348D7 {

    /* renamed from: a */
    private final Boolean f29071a;

    /* renamed from: b */
    private final Integer f29072b;

    /* renamed from: c */
    private final EnumC3685W3 f29073c;

    public C3542O3(Boolean bool, Integer num, EnumC3685W3 enumC3685W3) {
        this.f29071a = bool;
        this.f29072b = num;
        this.f29073c = enumC3685W3;
    }

    /* renamed from: a */
    private final Object m19226a(EnumC3685W3 enumC3685W3) {
        return new C3560P3(this.f29071a, this.f29072b, enumC3685W3).mo18201a();
    }

    @Override // com.ironsource.InterfaceC3348D7
    /* renamed from: b */
    public Object mo18110b() {
        Integer num;
        EnumC3685W3 enumC3685W3 = EnumC3685W3.f30106f;
        Throwable m31478a = C11574jI1.m31478a(m19226a(enumC3685W3));
        if (m31478a != null) {
            return AbstractC13426uh0.m34972o(m31478a);
        }
        if (!AbstractC10379bz0.m10859k(this.f29071a, Boolean.TRUE) || (num = this.f29072b) == null) {
            return null;
        }
        return new C5296sd(enumC3685W3.m20033a(num), null, 2, null);
    }

    @Override // com.ironsource.InterfaceC3348D7
    /* renamed from: c */
    public Object mo18111c() {
        Integer num;
        Throwable m31478a = C11574jI1.m31478a(m19226a(this.f29073c));
        if (m31478a != null) {
            return AbstractC13426uh0.m34972o(m31478a);
        }
        if (!AbstractC10379bz0.m10859k(this.f29071a, Boolean.TRUE) || (num = this.f29072b) == null) {
            return null;
        }
        int intValue = num.intValue();
        EnumC3685W3 enumC3685W3 = this.f29073c;
        if (enumC3685W3 != null) {
            return new C3482Kf(intValue, enumC3685W3);
        }
        return null;
    }

    /* renamed from: d */
    public final Boolean m19227d() {
        return this.f29071a;
    }

    /* renamed from: e */
    public final Integer m19228e() {
        return this.f29072b;
    }

    /* renamed from: f */
    public final EnumC3685W3 m19229f() {
        return this.f29073c;
    }

    @Override // com.ironsource.InterfaceC3348D7
    /* renamed from: a */
    public Object mo18109a() {
        Throwable m31478a = C11574jI1.m31478a(new C3759a5(this.f29071a).mo18201a());
        if (m31478a != null) {
            return AbstractC13426uh0.m34972o(m31478a);
        }
        Boolean bool = this.f29071a;
        if (bool != null) {
            return new C3740Z4(bool.booleanValue());
        }
        return null;
    }

    public /* synthetic */ C3542O3(Boolean bool, Integer num, EnumC3685W3 enumC3685W3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : enumC3685W3);
    }
}
