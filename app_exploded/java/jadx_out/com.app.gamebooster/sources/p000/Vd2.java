package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vd2 {

    /* renamed from: a */
    public final C12278nf2 f16384a;

    /* renamed from: b */
    public final C9433Ol1 f16385b = AbstractC11621je0.m31648I(null);

    /* renamed from: c */
    public final /* synthetic */ C10645de2 f16386c;

    public Vd2(C10645de2 c10645de2, C12278nf2 c12278nf2, String str) {
        this.f16386c = c10645de2;
        this.f16384a = c12278nf2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final Ud2 m7692a(Function1 function1, Function1 function12) {
        C9433Ol1 c9433Ol1 = this.f16385b;
        Ud2 ud2 = (Ud2) c9433Ol1.getValue();
        C10645de2 c10645de2 = this.f16386c;
        if (ud2 == null) {
            Object invoke = function12.invoke(c10645de2.m28847c());
            Object invoke2 = function12.invoke(c10645de2.m28847c());
            C12278nf2 c12278nf2 = this.f16384a;
            AbstractC7902pd abstractC7902pd = (AbstractC7902pd) c12278nf2.f53374a.invoke(invoke2);
            abstractC7902pd.mo32241d();
            Zd2 zd2 = new Zd2(c10645de2, invoke, abstractC7902pd, c12278nf2);
            ud2 = new Ud2(this, zd2, function1, function12);
            c9433Ol1.setValue(ud2);
            c10645de2.f43509i.add(zd2);
        }
        ud2.f15609c = (EI0) function12;
        ud2.f15608b = function1;
        ud2.m7375b(c10645de2.m28850f());
        return ud2;
    }
}
