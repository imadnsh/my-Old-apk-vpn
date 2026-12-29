package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Y8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1598Y8 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f18274a = 1;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC11202h11 f18275b;

    /* renamed from: c */
    public final /* synthetic */ int f18276c;

    public /* synthetic */ C1598Y8(InterfaceC11202h11 interfaceC11202h11, int i) {
        this.f18275b = interfaceC11202h11;
        this.f18276c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f18274a;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                AbstractC1933b9.m10589b(this.f18275b, interfaceC1537XB, Cg2.m1345r0(1), this.f18276c);
                break;
            default:
                AbstractC1977bq.m10732a(this.f18275b, interfaceC1537XB, Cg2.m1345r0(this.f18276c | 1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C1598Y8(InterfaceC11202h11 interfaceC11202h11, int i, int i2) {
        this.f18275b = interfaceC11202h11;
        this.f18276c = i2;
    }
}
