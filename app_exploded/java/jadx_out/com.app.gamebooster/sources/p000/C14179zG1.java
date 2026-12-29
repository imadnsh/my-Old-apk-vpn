package p000;

/* renamed from: zG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14179zG1 implements InterfaceC1218SG, InterfaceC13529vG1 {

    /* renamed from: d */
    public static final C8133su f61747d = new C8133su(0);

    /* renamed from: a */
    public final InterfaceC0481HG f61748a;

    /* renamed from: b */
    public final C14179zG1 f61749b = this;

    /* renamed from: c */
    public volatile InterfaceC0481HG f61750c;

    public C14179zG1(InterfaceC0481HG interfaceC0481HG) {
        this.f61748a = interfaceC0481HG;
    }

    /* renamed from: a */
    public final void m36303a() {
        synchronized (this.f61749b) {
            try {
                InterfaceC0481HG interfaceC0481HG = this.f61750c;
                if (interfaceC0481HG == null) {
                    this.f61750c = f61747d;
                } else {
                    AbstractC13426uh0.m34967j(interfaceC0481HG, new C14062yc0());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
        m36303a();
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
        m36303a();
    }

    @Override // p000.InterfaceC1218SG
    public final InterfaceC0481HG getCoroutineContext() {
        InterfaceC0481HG interfaceC0481HG;
        InterfaceC0481HG interfaceC0481HG2 = this.f61750c;
        if (interfaceC0481HG2 == null || interfaceC0481HG2 == f61747d) {
            C0606JC c0606jc = (C0606JC) this.f61748a.get(C0606JC.f6952b);
            InterfaceC0481HG c14017yG1 = c0606jc != null ? new C14017yG1(c0606jc, this) : C12505p00.f54523a;
            synchronized (this.f61749b) {
                try {
                    InterfaceC0481HG interfaceC0481HG3 = this.f61750c;
                    if (interfaceC0481HG3 == null) {
                        InterfaceC0481HG interfaceC0481HG4 = this.f61748a;
                        interfaceC0481HG = interfaceC0481HG4.plus(new C10089aB0((ZA0) interfaceC0481HG4.get(V81.f16067h))).plus(C12505p00.f54523a).plus(c14017yG1);
                    } else if (interfaceC0481HG3 == f61747d) {
                        InterfaceC0481HG interfaceC0481HG5 = this.f61748a;
                        C10089aB0 c10089aB0 = new C10089aB0((ZA0) interfaceC0481HG5.get(V81.f16067h));
                        c10089aB0.m32634t(new C14062yc0());
                        interfaceC0481HG = interfaceC0481HG5.plus(c10089aB0).plus(C12505p00.f54523a).plus(c14017yG1);
                    } else {
                        interfaceC0481HG = interfaceC0481HG3;
                    }
                    this.f61750c = interfaceC0481HG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            interfaceC0481HG2 = interfaceC0481HG;
        }
        AbstractC10379bz0.m10862n(interfaceC0481HG2);
        return interfaceC0481HG2;
    }
}
