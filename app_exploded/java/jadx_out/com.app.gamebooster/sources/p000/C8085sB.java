package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: sB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C8085sB implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f56785a = 2;

    /* renamed from: b */
    public final /* synthetic */ Object f56786b;

    /* renamed from: c */
    public final /* synthetic */ int f56787c;

    /* renamed from: d */
    public final /* synthetic */ Object f56788d;

    /* renamed from: e */
    public final /* synthetic */ Object f56789e;

    /* renamed from: f */
    public final /* synthetic */ Object f56790f;

    /* renamed from: g */
    public final /* synthetic */ Object f56791g;

    public /* synthetic */ C8085sB(C8352wB c8352wB, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f56786b = c8352wB;
        this.f56788d = obj;
        this.f56789e = obj2;
        this.f56790f = obj3;
        this.f56791g = obj4;
        this.f56787c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f56785a) {
            case 0:
                ((Integer) obj2).intValue();
                ((C8352wB) this.f56786b).m35337g(this.f56788d, this.f56789e, this.f56790f, this.f56791g, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f56787c) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC11621je0.m31668b((InterfaceC11202h11) this.f56788d, (InterfaceC0573Ih) this.f56789e, (InterfaceC0719Kh) this.f56790f, (C8652Aa0) this.f56791g, (C8352wB) this.f56786b, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f56787c | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC10971fe2.m29497a((C10645de2) this.f56786b, (Zd2) this.f56790f, this.f56788d, this.f56789e, (InterfaceC10896f80) this.f56791g, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f56787c | 1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C8085sB(InterfaceC11202h11 interfaceC11202h11, InterfaceC0573Ih interfaceC0573Ih, InterfaceC0719Kh interfaceC0719Kh, C8652Aa0 c8652Aa0, C8352wB c8352wB, int i) {
        this.f56788d = interfaceC11202h11;
        this.f56789e = interfaceC0573Ih;
        this.f56790f = interfaceC0719Kh;
        this.f56791g = c8652Aa0;
        this.f56786b = c8352wB;
        this.f56787c = i;
    }

    public /* synthetic */ C8085sB(C10645de2 c10645de2, Zd2 zd2, Object obj, Object obj2, InterfaceC10896f80 interfaceC10896f80, int i) {
        this.f56786b = c10645de2;
        this.f56790f = zd2;
        this.f56788d = obj;
        this.f56789e = obj2;
        this.f56791g = interfaceC10896f80;
        this.f56787c = i;
    }
}
