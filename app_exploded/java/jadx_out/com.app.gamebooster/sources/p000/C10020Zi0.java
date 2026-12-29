package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: Zi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10020Zi0 implements InterfaceC7746nZ {

    /* renamed from: q */
    public static final double[] f19514q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f19515a;

    /* renamed from: b */
    public Yc2 f19516b;

    /* renamed from: c */
    public final Lk2 f19517c;

    /* renamed from: d */
    public final ParsableByteArray f19518d;

    /* renamed from: e */
    public final CO0 f19519e;

    /* renamed from: f */
    public final boolean[] f19520f = new boolean[4];

    /* renamed from: g */
    public final C9966Yi0 f19521g;

    /* renamed from: h */
    public long f19522h;

    /* renamed from: i */
    public boolean f19523i;

    /* renamed from: j */
    public boolean f19524j;

    /* renamed from: k */
    public long f19525k;

    /* renamed from: l */
    public long f19526l;

    /* renamed from: m */
    public long f19527m;

    /* renamed from: n */
    public long f19528n;

    /* renamed from: o */
    public boolean f19529o;

    /* renamed from: p */
    public boolean f19530p;

    public C10020Zi0(Lk2 lk2) {
        this.f19517c = lk2;
        C9966Yi0 c9966Yi0 = new C9966Yi0();
        c9966Yi0.f18787d = new byte[128];
        this.f19521g = c9966Yi0;
        if (lk2 != null) {
            this.f19519e = new CO0(178);
            this.f19518d = new ParsableByteArray();
        } else {
            this.f19519e = null;
            this.f19518d = null;
        }
        this.f19526l = C1848C.TIME_UNSET;
        this.f19528n = C1848C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fd  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r29) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10020Zi0.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        C10987fk0.m29573k(this.f19520f);
        C9966Yi0 c9966Yi0 = this.f19521g;
        c9966Yi0.f18784a = false;
        c9966Yi0.f18785b = 0;
        c9966Yi0.f18786c = 0;
        CO0 co0 = this.f19519e;
        if (co0 != null) {
            co0.m1174f();
        }
        this.f19522h = 0L;
        this.f19523i = false;
        this.f19526l = C1848C.TIME_UNSET;
        this.f19528n = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        Assertions.checkStateNotNull(this.f19516b);
        if (z) {
            boolean z2 = this.f19529o;
            this.f19516b.mo3878a(this.f19528n, z2 ? 1 : 0, (int) (this.f19522h - this.f19527m), 0, null);
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f19515a = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f19516b = interfaceC12846r50.mo4490n(c1350ul.f15341c, 2);
        Lk2 lk2 = this.f19517c;
        if (lk2 != null) {
            lk2.m4501b(interfaceC12846r50, c1350ul);
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f19526l = j;
    }
}
