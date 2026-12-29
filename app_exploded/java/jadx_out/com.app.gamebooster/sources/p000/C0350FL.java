package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: FL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0350FL extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f4162i = 1;

    /* renamed from: j */
    public final /* synthetic */ int f4163j;

    /* renamed from: k */
    public final /* synthetic */ Object f4164k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0350FL(int i, InterfaceC13899xb2 interfaceC13899xb2) {
        super(0);
        this.f4163j = i;
        this.f4164k = interfaceC13899xb2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f4162i) {
            case 0:
                ((Function1) this.f4164k).invoke(Integer.valueOf(this.f4163j));
                break;
            default:
                InterfaceC13899xb2 interfaceC13899xb2 = (InterfaceC13899xb2) this.f4164k;
                int mo2094c = interfaceC13899xb2.mo2094c();
                int i = this.f4163j;
                if (i != mo2094c) {
                    interfaceC13899xb2.mo2093b(i);
                }
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0350FL(Function1 function1, int i) {
        super(0);
        this.f4164k = function1;
        this.f4163j = i;
    }
}
