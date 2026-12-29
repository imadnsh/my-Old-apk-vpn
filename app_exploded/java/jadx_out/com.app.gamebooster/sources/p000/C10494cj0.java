package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: cj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10494cj0 implements InterfaceC7746nZ {

    /* renamed from: l */
    public static final float[] f22735l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a */
    public final Lk2 f22736a;

    /* renamed from: b */
    public final ParsableByteArray f22737b;

    /* renamed from: c */
    public final boolean[] f22738c = new boolean[4];

    /* renamed from: d */
    public final C10168aj0 f22739d;

    /* renamed from: e */
    public final CO0 f22740e;

    /* renamed from: f */
    public C10331bj0 f22741f;

    /* renamed from: g */
    public long f22742g;

    /* renamed from: h */
    public String f22743h;

    /* renamed from: i */
    public Yc2 f22744i;

    /* renamed from: j */
    public boolean f22745j;

    /* renamed from: k */
    public long f22746k;

    public C10494cj0(Lk2 lk2) {
        this.f22736a = lk2;
        C10168aj0 c10168aj0 = new C10168aj0();
        c10168aj0.f20292e = new byte[128];
        this.f22739d = c10168aj0;
        this.f22746k = C1848C.TIME_UNSET;
        this.f22740e = new CO0(178);
        this.f22737b = new ParsableByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0148  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r19) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10494cj0.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        C10987fk0.m29573k(this.f22738c);
        C10168aj0 c10168aj0 = this.f22739d;
        c10168aj0.f20289b = false;
        c10168aj0.f20290c = 0;
        c10168aj0.f20288a = 0;
        C10331bj0 c10331bj0 = this.f22741f;
        if (c10331bj0 != null) {
            c10331bj0.f21969b = false;
            c10331bj0.f21970c = false;
            c10331bj0.f21971d = false;
            c10331bj0.f21972e = -1;
        }
        CO0 co0 = this.f22740e;
        if (co0 != null) {
            co0.m1174f();
        }
        this.f22742g = 0L;
        this.f22746k = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        Assertions.checkStateNotNull(this.f22741f);
        if (z) {
            this.f22741f.m10711b(0, this.f22742g, this.f22745j);
            C10331bj0 c10331bj0 = this.f22741f;
            c10331bj0.f21969b = false;
            c10331bj0.f21970c = false;
            c10331bj0.f21971d = false;
            c10331bj0.f21972e = -1;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f22743h = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 2);
        this.f22744i = mo4490n;
        this.f22741f = new C10331bj0(mo4490n);
        this.f22736a.m4501b(interfaceC12846r50, c1350ul);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f22746k = j;
    }
}
