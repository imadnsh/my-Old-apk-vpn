package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JI0 implements InterfaceC13529vG1, InterfaceC0823MG {

    /* renamed from: a */
    public final InterfaceC0481HG f7013a;

    /* renamed from: b */
    public final Function2 f7014b;

    /* renamed from: c */
    public final C8224uF f7015c;

    /* renamed from: d */
    public C14217zZ1 f7016d;

    public JI0(InterfaceC0481HG interfaceC0481HG, Function2 function2) {
        this.f7013a = interfaceC0481HG;
        this.f7014b = function2;
        this.f7015c = AbstractC1676ZI.m8923b(interfaceC0481HG.plus(this));
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
        C14217zZ1 c14217zZ1 = this.f7016d;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(AbstractC0492HP.m3120b("Old job was still running!", null));
        }
        this.f7016d = AbstractC13263th0.m34687G(this.f7015c, null, null, this.f7014b, 3);
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
        C14217zZ1 c14217zZ1 = this.f7016d;
        if (c14217zZ1 != null) {
            c14217zZ1.mo32635u(new TM0());
        }
        this.f7016d = null;
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
        C14217zZ1 c14217zZ1 = this.f7016d;
        if (c14217zZ1 != null) {
            c14217zZ1.mo32635u(new TM0());
        }
        this.f7016d = null;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public final InterfaceC0409GG getKey() {
        return C0756LG.f8560a;
    }

    @Override // p000.InterfaceC0823MG
    public final void handleException(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        C0606JC c0606jc = (C0606JC) interfaceC0481HG.get(C0606JC.f6952b);
        if (c0606jc != null) {
            AbstractC13263th0.m34707a0(th, new C1401V9(8, c0606jc, this));
        }
        InterfaceC0823MG interfaceC0823MG = (InterfaceC0823MG) this.f7013a.get(C0756LG.f8560a);
        if (interfaceC0823MG == null) {
            throw th;
        }
        interfaceC0823MG.handleException(interfaceC0481HG, th);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
