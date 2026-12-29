package p000;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QR1 extends AbstractC7997r0 implements InterfaceC0823MG {

    /* renamed from: a */
    public final /* synthetic */ C9413Ob2 f12470a;

    /* renamed from: b */
    public final /* synthetic */ C1437Vg f12471b;

    /* renamed from: c */
    public final /* synthetic */ Context f12472c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QR1(C9413Ob2 c9413Ob2, C1437Vg c1437Vg, Context context) {
        super(C0756LG.f8560a);
        this.f12470a = c9413Ob2;
        this.f12471b = c1437Vg;
        this.f12472c = context;
    }

    @Override // p000.InterfaceC0823MG
    public final void handleException(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        Context context = this.f12472c;
        C1437Vg c1437Vg = this.f12471b;
        C9413Ob2 c9413Ob2 = this.f12470a;
        AbstractC13263th0.m34687G(c9413Ob2, null, null, new XR1(c1437Vg, context, th, c9413Ob2, null), 3);
    }
}
