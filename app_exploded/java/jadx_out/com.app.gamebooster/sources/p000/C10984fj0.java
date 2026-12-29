package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: fj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10984fj0 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final C10773eP1 f45138a;

    /* renamed from: b */
    public final boolean f45139b;

    /* renamed from: c */
    public final boolean f45140c;

    /* renamed from: g */
    public long f45144g;

    /* renamed from: i */
    public String f45146i;

    /* renamed from: j */
    public Yc2 f45147j;

    /* renamed from: k */
    public C10821ej0 f45148k;

    /* renamed from: l */
    public boolean f45149l;

    /* renamed from: n */
    public boolean f45151n;

    /* renamed from: h */
    public final boolean[] f45145h = new boolean[3];

    /* renamed from: d */
    public final CO0 f45141d = new CO0(7);

    /* renamed from: e */
    public final CO0 f45142e = new CO0(8);

    /* renamed from: f */
    public final CO0 f45143f = new CO0(6);

    /* renamed from: m */
    public long f45150m = C1848C.TIME_UNSET;

    /* renamed from: o */
    public final ParsableByteArray f45152o = new ParsableByteArray();

    public C10984fj0(C10773eP1 c10773eP1, boolean z, boolean z2) {
        this.f45138a = c10773eP1;
        this.f45139b = z;
        this.f45140c = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0228, code lost:
    
        if (r4.f43557j == r5.f43557j) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0232, code lost:
    
        if (r10 != 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0246, code lost:
    
        if (r4.f43561n == r5.f43561n) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0259, code lost:
    
        if (r4.f43563p == r5.f43563p) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0267, code lost:
    
        if (r4.f43559l == r5.f43559l) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0285  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r30) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10984fj0.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29526b(int r17, byte[] r18, int r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10984fj0.m29526b(int, byte[], int):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f45144g = 0L;
        this.f45151n = false;
        this.f45150m = C1848C.TIME_UNSET;
        C10987fk0.m29573k(this.f45145h);
        this.f45141d.m1174f();
        this.f45142e.m1174f();
        this.f45143f.m1174f();
        C10821ej0 c10821ej0 = this.f45148k;
        if (c10821ej0 != null) {
            c10821ej0.f44349k = false;
            c10821ej0.f44353o = false;
            C10658dj0 c10658dj0 = c10821ej0.f44352n;
            c10658dj0.f43549b = false;
            c10658dj0.f43548a = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        Assertions.checkStateNotNull(this.f45147j);
        Util.castNonNull(this.f45148k);
        if (z) {
            C10821ej0 c10821ej0 = this.f45148k;
            long j = this.f45144g;
            c10821ej0.m29182a();
            c10821ej0.f44348j = j;
            long j2 = c10821ej0.f44355q;
            if (j2 != C1848C.TIME_UNSET) {
                boolean z2 = c10821ej0.f44356r;
                c10821ej0.f44339a.mo3878a(j2, z2 ? 1 : 0, (int) (j - c10821ej0.f44354p), 0, null);
            }
            c10821ej0.f44353o = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f45146i = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 2);
        this.f45147j = mo4490n;
        this.f45148k = new C10821ej0(mo4490n, this.f45139b, this.f45140c);
        this.f45138a.m29110a(interfaceC12846r50, c1350ul);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f45150m = j;
        this.f45151n = ((i & 2) != 0) | this.f45151n;
    }
}
