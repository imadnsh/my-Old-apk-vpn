package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: pL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7883pL extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f54734i;

    /* renamed from: j */
    public final /* synthetic */ Function1 f54735j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7883pL(Function1 function1, int i) {
        super(0);
        this.f54734i = i;
        this.f54735j = function1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f54734i) {
            case 0:
                this.f54735j.invoke(new C0770LU(1));
                break;
            default:
                this.f54735j.invoke(new C0770LU(0));
                break;
        }
        return Ti2.f14964a;
    }
}
