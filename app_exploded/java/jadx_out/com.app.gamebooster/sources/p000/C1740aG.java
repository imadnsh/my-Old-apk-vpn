package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: aG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1740aG extends AbstractC11039g11 implements OP1 {

    /* renamed from: a */
    public boolean f19909a;

    /* renamed from: b */
    public final boolean f19910b;

    /* renamed from: c */
    public Function1 f19911c;

    public C1740aG(boolean z, boolean z2, Function1 function1) {
        this.f19909a = z;
        this.f19910b = z2;
        this.f19911c = function1;
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        this.f19911c.invoke(yp1);
    }

    @Override // p000.OP1
    /* renamed from: q0 */
    public final boolean mo5200q0() {
        return this.f19909a;
    }

    @Override // p000.OP1
    /* renamed from: t */
    public final boolean mo5201t() {
        return this.f19910b;
    }
}
