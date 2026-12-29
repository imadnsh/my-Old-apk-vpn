package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: FP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0354FP implements InterfaceC10608dO1 {

    /* renamed from: a */
    public final Function1 f4201a;

    /* renamed from: b */
    public final C0289EP f4202b = new C0289EP(this);

    /* renamed from: c */
    public final C11048g41 f4203c = new C11048g41();

    /* renamed from: d */
    public final C9433Ol1 f4204d;

    /* renamed from: e */
    public final C9433Ol1 f4205e;

    /* renamed from: f */
    public final C9433Ol1 f4206f;

    public C0354FP(Function1 function1) {
        this.f4201a = function1;
        Boolean bool = Boolean.FALSE;
        this.f4204d = AbstractC11621je0.m31648I(bool);
        this.f4205e = AbstractC11621je0.m31648I(bool);
        this.f4206f = AbstractC11621je0.m31648I(bool);
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: a */
    public final boolean mo2271a() {
        return ((Boolean) this.f4204d.getValue()).booleanValue();
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: b */
    public final Object mo2272b(Z31 z31, Function2 function2, AbstractC0017AF abstractC0017AF) {
        Object m8934m = AbstractC1676ZI.m8934m(new C0226DP(this, z31, function2, null), abstractC0017AF);
        return m8934m == EnumC1281TG.f14601a ? m8934m : Ti2.f14964a;
    }

    @Override // p000.InterfaceC10608dO1
    /* renamed from: e */
    public final float mo2273e(float f) {
        return ((Number) this.f4201a.invoke(Float.valueOf(f))).floatValue();
    }
}
