package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: uB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8220uB implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f58266a;

    /* renamed from: b */
    public final /* synthetic */ int f58267b;

    /* renamed from: c */
    public final /* synthetic */ Object f58268c;

    /* renamed from: d */
    public final /* synthetic */ Object f58269d;

    /* renamed from: e */
    public final /* synthetic */ Object f58270e;

    /* renamed from: f */
    public final /* synthetic */ Object f58271f;

    public /* synthetic */ C8220uB(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f58266a = i2;
        this.f58268c = obj;
        this.f58269d = obj2;
        this.f58270e = obj3;
        this.f58271f = obj4;
        this.f58267b = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58266a) {
            case 0:
                ((Integer) obj2).intValue();
                ((C8352wB) this.f58268c).m35336f(this.f58269d, this.f58270e, this.f58271f, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f58267b) | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m1345r0 = Cg2.m1345r0(7);
                AbstractC12843r40.m33755g((InterfaceC11202h11) this.f58268c, (String) this.f58269d, this.f58267b, (Function1) this.f58270e, (C8754Bx0) this.f58271f, (InterfaceC1537XB) obj, m1345r0);
                break;
            default:
                ((Integer) obj2).getClass();
                R81.m6230f((InterfaceC11202h11) this.f58268c, (String) this.f58269d, (String) this.f58270e, (String) this.f58271f, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f58267b | 1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C8220uB(InterfaceC11202h11 interfaceC11202h11, String str, int i, Function1 function1, C8754Bx0 c8754Bx0, int i2) {
        this.f58266a = 1;
        this.f58268c = interfaceC11202h11;
        this.f58269d = str;
        this.f58267b = i;
        this.f58270e = function1;
        this.f58271f = c8754Bx0;
    }
}
