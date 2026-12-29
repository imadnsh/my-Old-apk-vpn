package p000;

import android.os.Build;
import kotlin.jvm.functions.Function1;

/* renamed from: t82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C13183t82 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f57576a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC2015cR f57577b;

    /* renamed from: c */
    public final /* synthetic */ V31 f57578c;

    public /* synthetic */ C13183t82(InterfaceC2015cR interfaceC2015cR, V31 v31, int i) {
        this.f57576a = i;
        this.f57577b = interfaceC2015cR;
        this.f57578c = v31;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f57576a) {
            case 0:
                C1689ZV c1689zv = new C1689ZV((InterfaceC13254te0) obj, 5);
                C13183t82 c13183t82 = new C13183t82(this.f57577b, this.f57578c, 1);
                if (AbstractC11436iV0.m30291a()) {
                    return AbstractC11436iV0.m30291a() ? new C10784eV0(c1689zv, c13183t82, Build.VERSION.SDK_INT == 28 ? C14261zo1.f62034b : C14261zo1.f62035c) : C10713e11.f43760a;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            default:
                float m3802b = C0625JV.m3802b(((C0625JV) obj).f7193a);
                InterfaceC2015cR interfaceC2015cR = this.f57577b;
                this.f57578c.setValue(new C9024Gx0((interfaceC2015cR.mo1649G(m3802b) << 32) | (interfaceC2015cR.mo1649G(C0625JV.m3801a(r7.f7193a)) & 4294967295L)));
                return Ti2.f14964a;
        }
    }
}
