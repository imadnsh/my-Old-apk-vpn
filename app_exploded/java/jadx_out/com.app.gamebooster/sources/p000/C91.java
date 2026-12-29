package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C91 extends AbstractC0962OQ {

    /* renamed from: c */
    public final /* synthetic */ int f1667c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C91(KU1 ku1, int i) {
        super(ku1);
        this.f1667c = i;
    }

    @Override // p000.AbstractC0897NQ
    /* renamed from: D0 */
    public final AbstractC0897NQ mo1114D0(KU1 ku1) {
        switch (this.f1667c) {
            case 0:
                return new C91(ku1, 0);
            default:
                return new C91(ku1, 1);
        }
    }

    @Override // p000.AbstractC0897NQ, p000.AbstractC13206tI0
    /* renamed from: t0 */
    public final boolean mo363t0() {
        switch (this.f1667c) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
