package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0366Fa implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f4372a = 0;

    /* renamed from: b */
    public final /* synthetic */ boolean f4373b;

    /* renamed from: c */
    public final /* synthetic */ int f4374c;

    /* renamed from: d */
    public final /* synthetic */ Object f4375d;

    /* renamed from: e */
    public final /* synthetic */ Object f4376e;

    public /* synthetic */ C0366Fa(InterfaceC11202h11 interfaceC11202h11, InterfaceC13254te0 interfaceC13254te0, boolean z, int i) {
        this.f4375d = interfaceC11202h11;
        this.f4376e = interfaceC13254te0;
        this.f4373b = z;
        this.f4374c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4372a) {
            case 0:
                ((Integer) obj2).getClass();
                int m1345r0 = Cg2.m1345r0(this.f4374c | 1);
                Cg2.m1321f((InterfaceC11202h11) this.f4375d, (InterfaceC13254te0) this.f4376e, this.f4373b, (InterfaceC1537XB) obj, m1345r0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m1345r02 = Cg2.m1345r0(this.f4374c | 1);
                Y51.m8419b(this.f4373b, (IH1) this.f4375d, (C12694q82) this.f4376e, (InterfaceC1537XB) obj, m1345r02);
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C0366Fa(boolean z, IH1 ih1, C12694q82 c12694q82, int i) {
        this.f4373b = z;
        this.f4375d = ih1;
        this.f4376e = c12694q82;
        this.f4374c = i;
    }
}
