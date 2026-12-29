package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: f9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6545f9 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f44670i;

    /* renamed from: j */
    public final /* synthetic */ int f44671j;

    /* renamed from: k */
    public final /* synthetic */ int f44672k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC8986Ge0 f44673l;

    /* renamed from: m */
    public final /* synthetic */ Object f44674m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC8986Ge0 f44675n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6545f9(InterfaceC8986Ge0 interfaceC8986Ge0, Object obj, InterfaceC8986Ge0 interfaceC8986Ge02, int i, int i2, int i3) {
        super(2);
        this.f44670i = i3;
        this.f44673l = interfaceC8986Ge0;
        this.f44674m = obj;
        this.f44675n = interfaceC8986Ge02;
        this.f44671j = i;
        this.f44672k = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44670i) {
            case 0:
                ((Number) obj2).intValue();
                U51.m7243b((InterfaceC13254te0) this.f44673l, (C0164CT) this.f44674m, (C8352wB) this.f44675n, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f44671j | 1), this.f44672k);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC12602pe0.m33353b((Function1) this.f44673l, (InterfaceC11202h11) this.f44674m, (Function1) this.f44675n, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f44671j | 1), this.f44672k);
                break;
        }
        return Ti2.f14964a;
    }
}
