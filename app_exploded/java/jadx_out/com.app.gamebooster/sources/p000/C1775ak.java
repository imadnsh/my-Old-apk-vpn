package p000;

import android.media.AudioTrack;

/* renamed from: ak */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1775ak {

    /* renamed from: a */
    public final C1704Zj f20298a;

    /* renamed from: b */
    public int f20299b;

    /* renamed from: c */
    public long f20300c;

    /* renamed from: d */
    public long f20301d;

    /* renamed from: e */
    public long f20302e;

    /* renamed from: f */
    public long f20303f;

    public C1775ak(AudioTrack audioTrack) {
        this.f20298a = new C1704Zj(audioTrack);
        m9351a();
    }

    /* renamed from: a */
    public final void m9351a() {
        if (this.f20298a != null) {
            m9352b(0);
        }
    }

    /* renamed from: b */
    public final void m9352b(int i) {
        this.f20299b = i;
        if (i == 0) {
            this.f20302e = 0L;
            this.f20303f = -1L;
            this.f20300c = System.nanoTime() / 1000;
            this.f20301d = 10000L;
            return;
        }
        if (i == 1) {
            this.f20301d = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f20301d = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.f20301d = 500000L;
        }
    }
}
