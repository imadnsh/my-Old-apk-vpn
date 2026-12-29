package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: or0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12478or0 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f54318i = 0;

    /* renamed from: j */
    public final /* synthetic */ Object f54319j;

    /* renamed from: k */
    public final /* synthetic */ int f54320k;

    /* renamed from: l */
    public final /* synthetic */ int f54321l;

    /* renamed from: m */
    public final /* synthetic */ int f54322m;

    /* renamed from: n */
    public final /* synthetic */ Object f54323n;

    /* renamed from: o */
    public final /* synthetic */ Object f54324o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12478or0(InterfaceC8796Cr0 interfaceC8796Cr0, InterfaceC10978fh0 interfaceC10978fh0, int i, C0196Cz c0196Cz, int i2, int i3) {
        super(2);
        this.f54323n = interfaceC8796Cr0;
        this.f54319j = interfaceC10978fh0;
        this.f54320k = i;
        this.f54324o = c0196Cz;
        this.f54321l = i2;
        this.f54322m = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f54318i) {
            case 0:
                ((Number) obj2).intValue();
                InterfaceC8796Cr0 interfaceC8796Cr0 = (InterfaceC8796Cr0) this.f54323n;
                InterfaceC10978fh0 interfaceC10978fh0 = (InterfaceC10978fh0) this.f54319j;
                C0196Cz c0196Cz = (C0196Cz) this.f54324o;
                AbstractC0492HP.m3122d(interfaceC8796Cr0, interfaceC10978fh0, this.f54320k, c0196Cz, (InterfaceC1537XB) obj, this.f54321l | 1, this.f54322m);
                break;
            case 1:
                ((Number) obj2).intValue();
                String str = (String) this.f54323n;
                InterfaceC10978fh0 interfaceC10978fh02 = (InterfaceC10978fh0) this.f54319j;
                E92 e92 = (E92) this.f54324o;
                AbstractC8978Ga2.m2692e(str, interfaceC10978fh02, e92, this.f54320k, (InterfaceC1537XB) obj, this.f54321l | 1, this.f54322m);
                break;
            default:
                ((Number) obj2).intValue();
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) this.f54323n;
                InterfaceC13899xb2 interfaceC13899xb2 = (InterfaceC13899xb2) this.f54319j;
                C9896Xa2 c9896Xa2 = (C9896Xa2) this.f54324o;
                AbstractC13573vb2.m35166o(interfaceC11202h11, this.f54320k, interfaceC13899xb2, this.f54321l, c9896Xa2, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f54322m | 1));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12478or0(InterfaceC11202h11 interfaceC11202h11, int i, InterfaceC13899xb2 interfaceC13899xb2, int i2, C9896Xa2 c9896Xa2, int i3) {
        super(2);
        this.f54323n = interfaceC11202h11;
        this.f54320k = i;
        this.f54319j = interfaceC13899xb2;
        this.f54321l = i2;
        this.f54324o = c9896Xa2;
        this.f54322m = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12478or0(String str, InterfaceC10978fh0 interfaceC10978fh0, E92 e92, int i, int i2, int i3) {
        super(2);
        this.f54323n = str;
        this.f54319j = interfaceC10978fh0;
        this.f54324o = e92;
        this.f54320k = i;
        this.f54321l = i2;
        this.f54322m = i3;
    }
}
