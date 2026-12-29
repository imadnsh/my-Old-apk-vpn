package p000;

/* renamed from: wq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8393wq extends AbstractC11039g11 {

    /* renamed from: a */
    public C8182tb f59981a;

    /* renamed from: b */
    public final C8150t7 f59982b = new C8150t7(this, 9);

    public C8393wq(C8182tb c8182tb) {
        this.f59981a = c8182tb;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        this.f59981a.invoke(this.f59982b);
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        this.f59981a.invoke(null);
    }
}
