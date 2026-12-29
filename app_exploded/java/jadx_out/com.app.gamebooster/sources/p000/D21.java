package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D21 implements InterfaceC7746nZ {

    /* renamed from: e */
    public String f2370e;

    /* renamed from: f */
    public Yc2 f2371f;

    /* renamed from: i */
    public boolean f2374i;

    /* renamed from: k */
    public int f2376k;

    /* renamed from: l */
    public int f2377l;

    /* renamed from: n */
    public int f2379n;

    /* renamed from: o */
    public int f2380o;

    /* renamed from: s */
    public int f2384s;

    /* renamed from: u */
    public boolean f2386u;

    /* renamed from: d */
    public int f2369d = 0;

    /* renamed from: a */
    public final ParsableByteArray f2366a = new ParsableByteArray(new byte[15], 2);

    /* renamed from: b */
    public final ParsableBitArray f2367b = new ParsableBitArray();

    /* renamed from: c */
    public final ParsableByteArray f2368c = new ParsableByteArray();

    /* renamed from: p */
    public final E21 f2381p = new E21();

    /* renamed from: q */
    public int f2382q = C1848C.RATE_UNSET_INT;

    /* renamed from: r */
    public int f2383r = -1;

    /* renamed from: t */
    public long f2385t = -1;

    /* renamed from: j */
    public boolean f2375j = true;

    /* renamed from: m */
    public boolean f2378m = true;

    /* renamed from: g */
    public double f2372g = -9.223372036854776E18d;

    /* renamed from: h */
    public double f2373h = -9.223372036854776E18d;

    /* renamed from: b */
    public static void m1451b(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
        int position = parsableByteArray.getPosition();
        int min = Math.min(parsableByteArray.bytesLeft(), parsableByteArray2.bytesLeft());
        parsableByteArray.readBytes(parsableByteArray2.getData(), parsableByteArray2.getPosition(), min);
        parsableByteArray2.skipBytes(min);
        if (z) {
            parsableByteArray.setPosition(position);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x045f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0444 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03f7  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r24) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D21.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f2369d = 0;
        this.f2377l = 0;
        this.f2366a.reset(2);
        this.f2379n = 0;
        this.f2380o = 0;
        this.f2382q = C1848C.RATE_UNSET_INT;
        this.f2383r = -1;
        this.f2384s = 0;
        this.f2385t = -1L;
        this.f2386u = false;
        this.f2374i = false;
        this.f2378m = true;
        this.f2375j = true;
        this.f2372g = -9.223372036854776E18d;
        this.f2373h = -9.223372036854776E18d;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f2370e = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f2371f = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f2376k = i;
        if (!this.f2375j && (this.f2380o != 0 || !this.f2378m)) {
            this.f2374i = true;
        }
        if (j != C1848C.TIME_UNSET) {
            if (this.f2374i) {
                this.f2373h = j;
            } else {
                this.f2372g = j;
            }
        }
    }
}
