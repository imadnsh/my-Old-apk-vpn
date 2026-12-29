package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: JC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0606JC implements InterfaceC9691Tf1, InterfaceC0344FG {

    /* renamed from: b */
    public static final TA1 f6952b = new TA1(15);

    /* renamed from: a */
    public final C6548fC f6953a;

    public C0606JC(C6548fC c6548fC) {
        this.f6953a = c6548fC;
    }

    @Override // p000.InterfaceC9691Tf1
    /* renamed from: b */
    public final List mo3753b(Integer num) {
        return this.f6953a.m29318E();
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final /* bridge */ InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public final InterfaceC0409GG getKey() {
        return f6952b;
    }

    @Override // p000.InterfaceC0481HG
    public final /* bridge */ InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final /* bridge */ InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
