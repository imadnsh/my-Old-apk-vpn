package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YN0 {

    /* renamed from: a */
    public FN0 f18513a;

    /* renamed from: b */
    public PN0 f18514b;

    /* renamed from: a */
    public final void m8595a(XN0 xn0, EN0 en0) {
        FN0 m1874a = en0.m1874a();
        FN0 fn0 = this.f18513a;
        AbstractC10379bz0.m10865q(fn0, "state1");
        if (m1874a.compareTo(fn0) < 0) {
            fn0 = m1874a;
        }
        this.f18513a = fn0;
        this.f18514b.onStateChanged(xn0, en0);
        this.f18513a = m1874a;
    }
}
