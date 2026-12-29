package p000;

/* renamed from: pL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12561pL1 implements LL1, InterfaceC13529vG1 {

    /* renamed from: a */
    public KL1 f54738a;

    /* renamed from: b */
    public InterfaceC13213tL1 f54739b;

    /* renamed from: c */
    public String f54740c;

    /* renamed from: d */
    public Object f54741d;

    /* renamed from: e */
    public Object[] f54742e;

    /* renamed from: f */
    public InterfaceC13050sL1 f54743f;

    /* renamed from: g */
    public final C6552fG f54744g = new C6552fG(this, 26);

    public C12561pL1(KL1 kl1, InterfaceC13213tL1 interfaceC13213tL1, String str, Object obj, Object[] objArr) {
        this.f54738a = kl1;
        this.f54739b = interfaceC13213tL1;
        this.f54740c = str;
        this.f54741d = obj;
        this.f54742e = objArr;
    }

    /* renamed from: a */
    public final void m33214a() {
        String m1057I;
        InterfaceC13213tL1 interfaceC13213tL1 = this.f54739b;
        if (this.f54743f != null) {
            throw new IllegalArgumentException(("entry(" + this.f54743f + ") is not null").toString());
        }
        if (interfaceC13213tL1 != null) {
            C6552fG c6552fG = this.f54744g;
            Object invoke = c6552fG.invoke();
            if (invoke == null || interfaceC13213tL1.mo1166c(invoke)) {
                this.f54743f = interfaceC13213tL1.mo1164a(this.f54740c, c6552fG);
                return;
            }
            if (invoke instanceof ZW1) {
                ZW1 zw1 = (ZW1) invoke;
                if (zw1.mo4178c() == Y81.f18282g || zw1.mo4178c() == U81.f15242l || zw1.mo4178c() == C6505eZ.f44224h) {
                    m1057I = "MutableState containing " + zw1.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    m1057I = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                m1057I = C90.m1057I(invoke);
            }
            throw new IllegalArgumentException(m1057I);
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
        m33214a();
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
        InterfaceC13050sL1 interfaceC13050sL1 = this.f54743f;
        if (interfaceC13050sL1 != null) {
            ((C12555pI1) interfaceC13050sL1).m33206r();
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
        InterfaceC13050sL1 interfaceC13050sL1 = this.f54743f;
        if (interfaceC13050sL1 != null) {
            ((C12555pI1) interfaceC13050sL1).m33206r();
        }
    }
}
