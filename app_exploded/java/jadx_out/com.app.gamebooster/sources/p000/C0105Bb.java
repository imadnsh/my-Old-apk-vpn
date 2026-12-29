package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Bb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0105Bb extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f1160i;

    /* renamed from: j */
    public final /* synthetic */ int f1161j;

    /* renamed from: k */
    public final /* synthetic */ Object f1162k;

    /* renamed from: l */
    public final /* synthetic */ Object f1163l;

    /* renamed from: m */
    public final /* synthetic */ Object f1164m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0105Bb(InterfaceC10978fh0 interfaceC10978fh0, C7785o7 c7785o7, C8352wB c8352wB, int i, int i2) {
        super(2);
        this.f1160i = 1;
        this.f1162k = interfaceC10978fh0;
        this.f1163l = c7785o7;
        this.f1164m = c8352wB;
        this.f1161j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1160i) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC12602pe0.m33351a((Function1) this.f1162k, (InterfaceC11202h11) this.f1164m, (Function1) this.f1163l, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f1161j | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC0492HP.m3119a((InterfaceC10978fh0) this.f1162k, (C7785o7) this.f1163l, (C8352wB) this.f1164m, (InterfaceC1537XB) obj, 385, this.f1161j);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC10369bv2.m10784f((Y12) this.f1162k, (InterfaceC11202h11) this.f1164m, (Function2) this.f1163l, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f1161j | 1));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0105Bb(Object obj, InterfaceC11202h11 interfaceC11202h11, InterfaceC8986Ge0 interfaceC8986Ge0, int i, int i2) {
        super(2);
        this.f1160i = i2;
        this.f1162k = obj;
        this.f1164m = interfaceC11202h11;
        this.f1163l = interfaceC8986Ge0;
        this.f1161j = i;
    }
}
