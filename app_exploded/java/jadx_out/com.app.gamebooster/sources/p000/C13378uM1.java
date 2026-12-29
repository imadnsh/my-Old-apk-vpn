package p000;

/* renamed from: uM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13378uM1 extends AbstractC12305no2 {

    /* renamed from: a */
    public C13052sM1 f58389a;

    @Override // p000.AbstractC12305no2
    public final void onCleared() {
        super.onCleared();
        C13052sM1 c13052sM1 = this.f58389a;
        if (c13052sM1 != null && !c13052sM1.f56936i) {
            ((Z81) c13052sM1.f56931d.f50022d).m8828u("Closing scope " + this.f58389a);
            C0372Fg c0372Fg = new C0372Fg(c13052sM1, 1);
            synchronized (c13052sM1) {
                c0372Fg.invoke();
            }
        }
        this.f58389a = null;
    }
}
