package p000;

import android.widget.Magnifier;

/* renamed from: yo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C14099yo1 implements InterfaceC13774wo1 {

    /* renamed from: a */
    public final Magnifier f61427a;

    public C14099yo1(Magnifier magnifier) {
        this.f61427a = magnifier;
    }

    @Override // p000.InterfaceC13774wo1
    /* renamed from: a */
    public void mo315a(long j, long j2) {
        this.f61427a.show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* renamed from: b */
    public final void m36216b() {
        this.f61427a.dismiss();
    }

    /* renamed from: c */
    public final long m36217c() {
        return (this.f61427a.getHeight() & 4294967295L) | (this.f61427a.getWidth() << 32);
    }

    /* renamed from: d */
    public final void m36218d() {
        this.f61427a.update();
    }
}
