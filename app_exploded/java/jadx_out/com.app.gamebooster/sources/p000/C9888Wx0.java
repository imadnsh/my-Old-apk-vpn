package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Wx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9888Wx0 implements N11 {

    /* renamed from: a */
    public final InterfaceC1218SG f17319a;

    /* renamed from: b */
    public final C7685mb f17320b = new C7685mb(new C7684ma(this, 15));

    /* renamed from: c */
    public final Object f17321c = new Object();

    /* renamed from: d */
    public int f17322d = 5;

    /* renamed from: e */
    public long f17323e;

    /* renamed from: f */
    public C7770nu f17324f;

    public C9888Wx0(C9413Ob2 c9413Ob2) {
        this.f17319a = c9413Ob2;
    }

    /* renamed from: a */
    public final void m8086a() {
        synchronized (this.f17321c) {
            C7770nu c7770nu = this.f17324f;
            if (c7770nu != null) {
                c7770nu.mo30169j(null);
            }
        }
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.N11
    /* renamed from: i */
    public final Object mo4880i(Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        return this.f17320b.mo4880i(function1, interfaceC8489yF);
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
