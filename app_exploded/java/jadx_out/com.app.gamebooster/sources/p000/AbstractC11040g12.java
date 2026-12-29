package p000;

import androidx.media3.common.util.ParsableByteArray;

/* renamed from: g12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11040g12 {

    /* renamed from: b */
    public Yc2 f45341b;

    /* renamed from: c */
    public InterfaceC12846r50 f45342c;

    /* renamed from: d */
    public InterfaceC8823Dd1 f45343d;

    /* renamed from: e */
    public long f45344e;

    /* renamed from: f */
    public long f45345f;

    /* renamed from: g */
    public long f45346g;

    /* renamed from: h */
    public int f45347h;

    /* renamed from: i */
    public int f45348i;

    /* renamed from: k */
    public long f45350k;

    /* renamed from: l */
    public boolean f45351l;

    /* renamed from: m */
    public boolean f45352m;

    /* renamed from: a */
    public final C8715Bd1 f45340a = new C8715Bd1();

    /* renamed from: j */
    public HU1 f45349j = new HU1();

    /* renamed from: a */
    public void mo7106a(long j) {
        this.f45346g = j;
    }

    /* renamed from: b */
    public abstract long mo1285b(ParsableByteArray parsableByteArray);

    /* renamed from: c */
    public abstract boolean mo1286c(ParsableByteArray parsableByteArray, long j, HU1 hu1);

    /* renamed from: d */
    public void mo1287d(boolean z) {
        if (z) {
            this.f45349j = new HU1();
            this.f45345f = 0L;
            this.f45347h = 0;
        } else {
            this.f45347h = 1;
        }
        this.f45344e = -1L;
        this.f45346g = 0L;
    }
}
