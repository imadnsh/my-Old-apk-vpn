package p000;

/* renamed from: bV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10294bV0 extends XU0 {

    /* renamed from: d */
    public S00 f21816d;

    @Override // p000.XU0
    /* renamed from: d */
    public final int mo8215d(Object obj) {
        JH1 jh1 = (JH1) obj;
        if (jh1 == null) {
            return 1;
        }
        return jh1.getSize();
    }

    @Override // p000.XU0
    /* renamed from: e */
    public final void mo6157e(Object obj, Object obj2) {
        JH1 jh1 = (JH1) obj2;
        S00 s00 = this.f21816d;
        if (s00 == null || jh1 == null) {
            return;
        }
        s00.f13582e.m5406u(jh1, true);
    }
}
