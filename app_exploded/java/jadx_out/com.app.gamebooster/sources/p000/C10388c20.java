package p000;

/* renamed from: c20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10388c20 implements InterfaceC10225b20 {

    /* renamed from: a */
    public final /* synthetic */ AbstractC10552d20 f22231a;

    public C10388c20(AbstractC10552d20 abstractC10552d20) {
        this.f22231a = abstractC10552d20;
    }

    @Override // p000.InterfaceC10225b20
    /* renamed from: a */
    public final boolean mo3676a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "eventNameRhs");
        AbstractC10552d20 abstractC10552d20 = this.f22231a;
        return abstractC10552d20.getViewTag() == i && AbstractC10379bz0.m10859k(abstractC10552d20.internal_getEventNameCompat(), str);
    }
}
