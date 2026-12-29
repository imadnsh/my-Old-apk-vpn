package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ud2 implements InterfaceC10548d02 {

    /* renamed from: a */
    public final Zd2 f15607a;

    /* renamed from: b */
    public Function1 f15608b;

    /* renamed from: c */
    public EI0 f15609c;

    /* renamed from: d */
    public final /* synthetic */ Vd2 f15610d;

    /* JADX WARN: Multi-variable type inference failed */
    public Ud2(Vd2 vd2, Zd2 zd2, Function1 function1, Function1 function12) {
        this.f15610d = vd2;
        this.f15607a = zd2;
        this.f15608b = function1;
        this.f15609c = (EI0) function12;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [EI0, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v5, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: b */
    public final void m7375b(Xd2 xd2) {
        Object invoke = this.f15609c.invoke(xd2.mo8230a());
        boolean m28851g = this.f15610d.f16386c.m28851g();
        Zd2 zd2 = this.f15607a;
        if (m28851g) {
            zd2.m9022f(this.f15609c.invoke(xd2.mo8232c()), invoke, (InterfaceC10896f80) this.f15608b.invoke(xd2));
        } else {
            zd2.m9023g(invoke, (InterfaceC10896f80) this.f15608b.invoke(xd2));
        }
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        m7375b(this.f15610d.f16386c.m28850f());
        return this.f15607a.f19458h.getValue();
    }
}
