package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: NU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0901NU implements InterfaceC13529vG1 {

    /* renamed from: a */
    public final Function1 f10150a;

    /* renamed from: b */
    public InterfaceC0966OU f10151b;

    public C0901NU(Function1 function1) {
        this.f10150a = function1;
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
        this.f10151b = (InterfaceC0966OU) this.f10150a.invoke(AbstractC9028Gz0.f5404b);
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
        InterfaceC0966OU interfaceC0966OU = this.f10151b;
        if (interfaceC0966OU != null) {
            interfaceC0966OU.dispose();
        }
        this.f10151b = null;
    }
}
