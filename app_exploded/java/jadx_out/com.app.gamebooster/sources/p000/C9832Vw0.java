package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Vw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C9832Vw0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f16583a;

    /* renamed from: b */
    public final /* synthetic */ M42 f16584b;

    public /* synthetic */ C9832Vw0(M42 m42, int i) {
        this.f16583a = i;
        this.f16584b = m42;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) obj;
        switch (this.f16583a) {
            case 0:
                AbstractC10379bz0.m10863o(interfaceC14232ze2, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                M42 m42 = (M42) interfaceC14232ze2;
                InterfaceC11994lt2 interfaceC11994lt2 = this.f16584b.f9161b;
                if (!AbstractC10379bz0.m10859k(m42.f9160a, interfaceC11994lt2)) {
                    m42.f9160a = interfaceC11994lt2;
                    m42.m4620r0();
                }
                return EnumC14070ye2.f61312b;
            default:
                AbstractC10379bz0.m10863o(interfaceC14232ze2, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                this.f16584b.f9160a = ((M42) interfaceC14232ze2).f9161b;
                return Boolean.FALSE;
        }
    }
}
