package p000;

/* renamed from: Py0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9512Py0 {

    /* renamed from: a */
    public final int f12069a;

    /* renamed from: b */
    public final int f12070b;

    /* renamed from: c */
    public final InterfaceC13864xL0 f12071c;

    public C9512Py0(int i, int i2, InterfaceC13864xL0 interfaceC13864xL0) {
        this.f12069a = i;
        this.f12070b = i2;
        this.f12071c = interfaceC13864xL0;
        if (i < 0) {
            AbstractC13634vw0.m35244a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        AbstractC13634vw0.m35244a("size should be > 0");
    }
}
