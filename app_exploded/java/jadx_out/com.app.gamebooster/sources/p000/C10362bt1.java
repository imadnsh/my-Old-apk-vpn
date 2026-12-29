package p000;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: bt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10362bt1 implements InterfaceC12094mY0, InterfaceC12846r50, InterfaceC10447cQ0, InterfaceC11263hQ0, InterfaceC12069mL1 {

    /* renamed from: O */
    public static final Map f22087O;

    /* renamed from: P */
    public static final Format f22088P;

    /* renamed from: A */
    public VO1 f22089A;

    /* renamed from: B */
    public long f22090B;

    /* renamed from: C */
    public boolean f22091C;

    /* renamed from: E */
    public boolean f22093E;

    /* renamed from: F */
    public boolean f22094F;

    /* renamed from: G */
    public int f22095G;

    /* renamed from: H */
    public boolean f22096H;

    /* renamed from: I */
    public long f22097I;

    /* renamed from: K */
    public boolean f22099K;

    /* renamed from: L */
    public int f22100L;

    /* renamed from: M */
    public boolean f22101M;

    /* renamed from: N */
    public boolean f22102N;

    /* renamed from: a */
    public final Uri f22103a;

    /* renamed from: b */
    public final InterfaceC0955OJ f22104b;

    /* renamed from: c */
    public final InterfaceC8308vX f22105c;

    /* renamed from: d */
    public final C1550XO f22106d;

    /* renamed from: e */
    public final C13727wY0 f22107e;

    /* renamed from: f */
    public final C8030rX f22108f;

    /* renamed from: g */
    public final C10852et1 f22109g;

    /* renamed from: h */
    public final C1091QM f22110h;

    /* renamed from: i */
    public final String f22111i;

    /* renamed from: j */
    public final long f22112j;

    /* renamed from: k */
    public final long f22113k;

    /* renamed from: m */
    public final C0495HS f22115m;

    /* renamed from: r */
    public InterfaceC11931lY0 f22120r;

    /* renamed from: s */
    public C13942xq0 f22121s;

    /* renamed from: v */
    public boolean f22124v;

    /* renamed from: w */
    public boolean f22125w;

    /* renamed from: x */
    public boolean f22126x;

    /* renamed from: y */
    public boolean f22127y;

    /* renamed from: z */
    public C10199at1 f22128z;

    /* renamed from: l */
    public final C0495HS f22114l = new C0495HS("ProgressiveMediaPeriod");

    /* renamed from: n */
    public final ConditionVariable f22116n = new ConditionVariable();

    /* renamed from: o */
    public final RunnableC9825Vs1 f22117o = new RunnableC9825Vs1(this, 1);

    /* renamed from: p */
    public final RunnableC9825Vs1 f22118p = new RunnableC9825Vs1(this, 2);

    /* renamed from: q */
    public final Handler f22119q = Util.createHandlerForCurrentLooper();

    /* renamed from: u */
    public C10041Zs1[] f22123u = new C10041Zs1[0];

    /* renamed from: t */
    public C12232nL1[] f22122t = new C12232nL1[0];

    /* renamed from: J */
    public long f22098J = C1848C.TIME_UNSET;

    /* renamed from: D */
    public int f22092D = 1;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f22087O = Collections.unmodifiableMap(hashMap);
        f22088P = new Format.Builder().setId("icy").setSampleMimeType(MimeTypes.APPLICATION_ICY).build();
    }

    public C10362bt1(Uri uri, InterfaceC0955OJ interfaceC0955OJ, C0495HS c0495hs, InterfaceC8308vX interfaceC8308vX, C8030rX c8030rX, C1550XO c1550xo, C13727wY0 c13727wY0, C10852et1 c10852et1, C1091QM c1091qm, String str, int i, long j) {
        this.f22103a = uri;
        this.f22104b = interfaceC0955OJ;
        this.f22105c = interfaceC8308vX;
        this.f22108f = c8030rX;
        this.f22106d = c1550xo;
        this.f22107e = c13727wY0;
        this.f22109g = c10852et1;
        this.f22110h = c1091qm;
        this.f22111i = str;
        this.f22112j = i;
        this.f22115m = c0495hs;
        this.f22113k = j;
    }

    /* renamed from: A */
    public final void m10746A(int i) {
        m10750u();
        boolean[] zArr = this.f22128z.f21559b;
        if (this.f22099K && zArr[i] && !this.f22122t[i].m32687p(false)) {
            this.f22098J = 0L;
            this.f22099K = false;
            this.f22094F = true;
            this.f22097I = 0L;
            this.f22100L = 0;
            for (C12232nL1 c12232nL1 : this.f22122t) {
                c12232nL1.m32692u(false);
            }
            ((InterfaceC11931lY0) Assertions.checkNotNull(this.f22120r)).onContinueLoadingRequested(this);
        }
    }

    /* renamed from: B */
    public final Yc2 m10747B(C10041Zs1 c10041Zs1) {
        int length = this.f22122t.length;
        for (int i = 0; i < length; i++) {
            if (c10041Zs1.equals(this.f22123u[i])) {
                return this.f22122t[i];
            }
        }
        if (this.f22124v) {
            Log.m10132w("ProgressiveMediaPeriod", "Extractor added new track (id=" + c10041Zs1.f19657a + ") after finishing tracks.");
            return new C6500eU();
        }
        C12232nL1 c12232nL1 = new C12232nL1(this.f22110h, (InterfaceC8308vX) Assertions.checkNotNull(this.f22105c), (C8030rX) Assertions.checkNotNull(this.f22108f));
        c12232nL1.f53144f = this;
        int i2 = length + 1;
        C10041Zs1[] c10041Zs1Arr = (C10041Zs1[]) Arrays.copyOf(this.f22123u, i2);
        c10041Zs1Arr[length] = c10041Zs1;
        this.f22123u = (C10041Zs1[]) Util.castNonNullTypeArray(c10041Zs1Arr);
        C12232nL1[] c12232nL1Arr = (C12232nL1[]) Arrays.copyOf(this.f22122t, i2);
        c12232nL1Arr[length] = c12232nL1;
        this.f22122t = (C12232nL1[]) Util.castNonNullTypeArray(c12232nL1Arr);
        return c12232nL1;
    }

    /* renamed from: C */
    public final void m10748C() {
        C9933Xs1 c9933Xs1 = new C9933Xs1(this, this.f22103a, this.f22104b, this.f22115m, this, this.f22116n);
        if (this.f22125w) {
            Assertions.checkState(m10753x());
            long j = this.f22090B;
            if (j != C1848C.TIME_UNSET && this.f22098J > j) {
                this.f22101M = true;
                this.f22098J = C1848C.TIME_UNSET;
                return;
            }
            long j2 = ((VO1) Assertions.checkNotNull(this.f22089A)).mo383d(this.f22098J).f15387a.f17640b;
            long j3 = this.f22098J;
            c9933Xs1.f18049f.f3157a = j2;
            c9933Xs1.f18052i = j3;
            c9933Xs1.f18051h = true;
            c9933Xs1.f18055l = false;
            for (C12232nL1 c12232nL1 : this.f22122t) {
                c12232nL1.f53158t = this.f22098J;
            }
            this.f22098J = C1848C.TIME_UNSET;
        }
        this.f22100L = m10751v();
        this.f22114l.m3174X(c9933Xs1, this, this.f22106d.m8201b(this.f22092D));
        this.f22107e.m35468h(new YP0(c9933Xs1.f18053j), 1, -1, null, 0, null, c9933Xs1.f18052i, this.f22090B);
    }

    /* renamed from: D */
    public final boolean m10749D() {
        return this.f22094F || m10753x();
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: a */
    public final void mo4484a(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, boolean z) {
        C9933Xs1 c9933Xs1 = (C9933Xs1) interfaceC10774eQ0;
        Uri uri = c9933Xs1.f18045b.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f22106d.getClass();
        this.f22107e.m35462b(yp0, 1, -1, null, 0, null, c9933Xs1.f18052i, this.f22090B);
        if (z) {
            return;
        }
        for (C12232nL1 c12232nL1 : this.f22122t) {
            c12232nL1.m32692u(false);
        }
        if (this.f22095G > 0) {
            ((InterfaceC11931lY0) Assertions.checkNotNull(this.f22120r)).onContinueLoadingRequested(this);
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        InterfaceC10558d40 interfaceC10558d40;
        m10750u();
        C10199at1 c10199at1 = this.f22128z;
        Vc2 vc2 = c10199at1.f21558a;
        boolean[] zArr3 = c10199at1.f21560c;
        int i = this.f22095G;
        int i2 = 0;
        for (int i3 = 0; i3 < interfaceC10558d40Arr.length; i3++) {
            InterfaceC12397oL1 interfaceC12397oL1 = interfaceC12397oL1Arr[i3];
            if (interfaceC12397oL1 != null && (interfaceC10558d40Arr[i3] == null || !zArr[i3])) {
                int i4 = ((C9987Ys1) interfaceC12397oL1).f18877a;
                Assertions.checkState(zArr3[i4]);
                this.f22095G--;
                zArr3[i4] = false;
                interfaceC12397oL1Arr[i3] = null;
            }
        }
        boolean z = !this.f22093E ? j == 0 || this.f22127y : i != 0;
        for (int i5 = 0; i5 < interfaceC10558d40Arr.length; i5++) {
            if (interfaceC12397oL1Arr[i5] == null && (interfaceC10558d40 = interfaceC10558d40Arr[i5]) != null) {
                Assertions.checkState(interfaceC10558d40.length() == 1);
                Assertions.checkState(interfaceC10558d40.mo4785e(0) == 0);
                int m7691b = vc2.m7691b(interfaceC10558d40.mo4789l());
                Assertions.checkState(!zArr3[m7691b]);
                this.f22095G++;
                zArr3[m7691b] = true;
                interfaceC12397oL1Arr[i5] = new C9987Ys1(this, m7691b);
                zArr2[i5] = true;
                if (!z) {
                    C12232nL1 c12232nL1 = this.f22122t[m7691b];
                    z = (c12232nL1.m32683l() == 0 || c12232nL1.m32694w(j, true)) ? false : true;
                }
            }
        }
        if (this.f22095G == 0) {
            this.f22099K = false;
            this.f22094F = false;
            C0495HS c0495hs = this.f22114l;
            if (c0495hs.m3160I()) {
                C12232nL1[] c12232nL1Arr = this.f22122t;
                int length = c12232nL1Arr.length;
                while (i2 < length) {
                    c12232nL1Arr[i2].m32679g();
                    i2++;
                }
                c0495hs.m3186s();
            } else {
                this.f22101M = false;
                for (C12232nL1 c12232nL12 : this.f22122t) {
                    c12232nL12.m32692u(false);
                }
            }
        } else if (z) {
            j = mo5006f(j);
            while (i2 < interfaceC12397oL1Arr.length) {
                if (interfaceC12397oL1Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f22093E = true;
        return j;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return mo4492p();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        m10750u();
        if (!this.f22089A.mo384g()) {
            return 0L;
        }
        UO1 mo383d = this.f22089A.mo383d(j);
        return wo1.m7933a(j, mo383d.f15387a.f17639a, mo383d.f15388b.f17639a);
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: e */
    public final void mo4486e(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2) {
        VO1 vo1;
        C9933Xs1 c9933Xs1 = (C9933Xs1) interfaceC10774eQ0;
        if (this.f22090B == C1848C.TIME_UNSET && (vo1 = this.f22089A) != null) {
            boolean mo384g = vo1.mo384g();
            long m10752w = m10752w(true);
            long j3 = m10752w == Long.MIN_VALUE ? 0L : m10752w + 10000;
            this.f22090B = j3;
            this.f22109g.m29214w(j3, mo384g, this.f22091C);
        }
        Uri uri = c9933Xs1.f18045b.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f22106d.getClass();
        this.f22107e.m35464d(yp0, 1, -1, null, 0, null, c9933Xs1.f18052i, this.f22090B);
        this.f22101M = true;
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f22120r)).onContinueLoadingRequested(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r0 != false) goto L42;
     */
    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo5006f(long r8) {
        /*
            r7 = this;
            r7.m10750u()
            at1 r0 = r7.f22128z
            boolean[] r0 = r0.f21559b
            VO1 r1 = r7.f22089A
            boolean r1 = r1.mo384g()
            if (r1 == 0) goto L10
            goto L12
        L10:
            r8 = 0
        L12:
            r1 = 0
            r7.f22094F = r1
            r7.f22097I = r8
            boolean r2 = r7.m10753x()
            if (r2 == 0) goto L20
            r7.f22098J = r8
            return r8
        L20:
            int r2 = r7.f22092D
            r3 = 7
            HS r4 = r7.f22114l
            if (r2 == r3) goto L5d
            boolean r2 = r7.f22101M
            if (r2 != 0) goto L31
            boolean r2 = r4.m3160I()
            if (r2 == 0) goto L5d
        L31:
            nL1[] r2 = r7.f22122t
            int r2 = r2.length
            r3 = r1
        L35:
            if (r3 >= r2) goto L59
            nL1[] r5 = r7.f22122t
            r5 = r5[r3]
            boolean r6 = r7.f22127y
            if (r6 == 0) goto L46
            int r6 = r5.f53155q
            boolean r5 = r5.m32693v(r6)
            goto L4a
        L46:
            boolean r5 = r5.m32694w(r8, r1)
        L4a:
            if (r5 != 0) goto L56
            boolean r5 = r0[r3]
            if (r5 != 0) goto L54
            boolean r5 = r7.f22126x
            if (r5 != 0) goto L56
        L54:
            r0 = r1
            goto L5a
        L56:
            int r3 = r3 + 1
            goto L35
        L59:
            r0 = 1
        L5a:
            if (r0 == 0) goto L5d
            goto L8b
        L5d:
            r7.f22099K = r1
            r7.f22098J = r8
            r7.f22101M = r1
            boolean r0 = r4.m3160I()
            if (r0 == 0) goto L7a
            nL1[] r0 = r7.f22122t
            int r2 = r0.length
        L6c:
            if (r1 >= r2) goto L76
            r3 = r0[r1]
            r3.m32679g()
            int r1 = r1 + 1
            goto L6c
        L76:
            r4.m3186s()
            return r8
        L7a:
            r0 = 0
            r4.f5795c = r0
            nL1[] r0 = r7.f22122t
            int r2 = r0.length
            r3 = r1
        L81:
            if (r3 >= r2) goto L8b
            r4 = r0[r3]
            r4.m32692u(r1)
            int r3 = r3 + 1
            goto L81
        L8b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10362bt1.mo5006f(long):long");
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        if (!this.f22094F) {
            return C1848C.TIME_UNSET;
        }
        if (!this.f22101M && m10751v() <= this.f22100L) {
            return C1848C.TIME_UNSET;
        }
        this.f22094F = false;
        return this.f22097I;
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: h */
    public final void mo4487h(VO1 vo1) {
        this.f22119q.post(new RunnableC10383c01(17, this, vo1));
    }

    @Override // p000.InterfaceC11263hQ0
    /* renamed from: i */
    public final void mo4488i() {
        for (C12232nL1 c12232nL1 : this.f22122t) {
            c12232nL1.m32692u(true);
            InterfaceC7815oX interfaceC7815oX = c12232nL1.f53146h;
            if (interfaceC7815oX != null) {
                interfaceC7815oX.mo6569d(c12232nL1.f53143e);
                c12232nL1.f53146h = null;
                c12232nL1.f53145g = null;
            }
        }
        C0495HS c0495hs = this.f22115m;
        InterfaceC12354o50 interfaceC12354o50 = (InterfaceC12354o50) c0495hs.f5794b;
        if (interfaceC12354o50 != null) {
            interfaceC12354o50.release();
            c0495hs.f5794b = null;
        }
        c0495hs.f5795c = null;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f22114l.m3160I() && this.f22116n.isOpen();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        int m8201b = this.f22106d.m8201b(this.f22092D);
        C0495HS c0495hs = this.f22114l;
        IOException iOException = (IOException) c0495hs.f5795c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) c0495hs.f5794b;
        if (handlerC10611dQ0 != null) {
            if (m8201b == Integer.MIN_VALUE) {
                m8201b = handlerC10611dQ0.f43352a;
            }
            IOException iOException2 = handlerC10611dQ0.f43356e;
            if (iOException2 != null && handlerC10611dQ0.f43357f > m8201b) {
                throw iOException2;
            }
        }
        if (this.f22101M && !this.f22125w) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: k */
    public final void mo4489k() {
        this.f22124v = true;
        this.f22119q.post(this.f22117o);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        this.f22120r = interfaceC11931lY0;
        this.f22116n.open();
        m10748C();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        m10750u();
        return this.f22128z.f21558a;
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: n */
    public final Yc2 mo4490n(int i, int i2) {
        return m10747B(new C10041Zs1(i, false));
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        if (this.f22101M) {
            return false;
        }
        C0495HS c0495hs = this.f22114l;
        if (((IOException) c0495hs.f5795c) != null || this.f22099K) {
            return false;
        }
        if (this.f22125w && this.f22095G == 0) {
            return false;
        }
        boolean open = this.f22116n.open();
        if (c0495hs.m3160I()) {
            return open;
        }
        m10748C();
        return true;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        long j;
        boolean z;
        long j2;
        m10750u();
        if (this.f22101M || this.f22095G == 0) {
            return Long.MIN_VALUE;
        }
        if (m10753x()) {
            return this.f22098J;
        }
        if (this.f22126x) {
            int length = this.f22122t.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                C10199at1 c10199at1 = this.f22128z;
                if (c10199at1.f21559b[i] && c10199at1.f21560c[i]) {
                    C12232nL1 c12232nL1 = this.f22122t[i];
                    synchronized (c12232nL1) {
                        z = c12232nL1.f53161w;
                    }
                    if (z) {
                        continue;
                    } else {
                        C12232nL1 c12232nL12 = this.f22122t[i];
                        synchronized (c12232nL12) {
                            j2 = c12232nL12.f53160v;
                        }
                        j = Math.min(j, j2);
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = m10752w(false);
        }
        return j == Long.MIN_VALUE ? this.f22097I : j;
    }

    @Override // p000.InterfaceC12069mL1
    /* renamed from: q */
    public final void mo4493q() {
        this.f22119q.post(this.f22117o);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        if (this.f22127y) {
            return;
        }
        m10750u();
        if (m10753x()) {
            return;
        }
        boolean[] zArr = this.f22128z.f21560c;
        int length = this.f22122t.length;
        for (int i = 0; i < length; i++) {
            this.f22122t[i].m32678f(j, z, zArr[i]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    @Override // p000.InterfaceC10447cQ0
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.XP0 mo4494s(p000.InterfaceC10774eQ0 r15, long r16, long r18, java.io.IOException r20, int r21) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10362bt1.mo4494s(eQ0, long, long, java.io.IOException, int):XP0");
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
    }

    /* renamed from: u */
    public final void m10750u() {
        Assertions.checkState(this.f22125w);
        Assertions.checkNotNull(this.f22128z);
        Assertions.checkNotNull(this.f22089A);
    }

    /* renamed from: v */
    public final int m10751v() {
        int i = 0;
        for (C12232nL1 c12232nL1 : this.f22122t) {
            i += c12232nL1.f53155q + c12232nL1.f53154p;
        }
        return i;
    }

    /* renamed from: w */
    public final long m10752w(boolean z) {
        long j;
        long j2 = Long.MIN_VALUE;
        for (int i = 0; i < this.f22122t.length; i++) {
            if (z || ((C10199at1) Assertions.checkNotNull(this.f22128z)).f21560c[i]) {
                C12232nL1 c12232nL1 = this.f22122t[i];
                synchronized (c12232nL1) {
                    j = c12232nL1.f53160v;
                }
                j2 = Math.max(j2, j);
            }
        }
        return j2;
    }

    /* renamed from: x */
    public final boolean m10753x() {
        return this.f22098J != C1848C.TIME_UNSET;
    }

    /* renamed from: y */
    public final void m10754y() {
        long j;
        if (this.f22102N || this.f22125w || !this.f22124v || this.f22089A == null) {
            return;
        }
        for (C12232nL1 c12232nL1 : this.f22122t) {
            if (c12232nL1.m32686o() == null) {
                return;
            }
        }
        this.f22116n.close();
        int length = this.f22122t.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        int i = 0;
        while (true) {
            j = this.f22113k;
            if (i >= length) {
                break;
            }
            Format format = (Format) Assertions.checkNotNull(this.f22122t[i].m32686o());
            String str = format.sampleMimeType;
            boolean isAudio = MimeTypes.isAudio(str);
            boolean z = isAudio || MimeTypes.isVideo(str);
            zArr[i] = z;
            this.f22126x = z | this.f22126x;
            this.f22127y = j != C1848C.TIME_UNSET && length == 1 && MimeTypes.isImage(str);
            C13942xq0 c13942xq0 = this.f22121s;
            if (c13942xq0 != null) {
                int i2 = c13942xq0.f60661a;
                if (isAudio || this.f22123u[i].f19658b) {
                    Metadata metadata = format.metadata;
                    format = format.buildUpon().setMetadata(metadata == null ? new Metadata(c13942xq0) : metadata.copyWithAppendedEntries(c13942xq0)).build();
                }
                if (isAudio && format.averageBitrate == -1 && format.peakBitrate == -1 && i2 != -1) {
                    format = format.buildUpon().setAverageBitrate(i2).build();
                }
            }
            trackGroupArr[i] = new TrackGroup(Integer.toString(i), format.copyWithCryptoType(this.f22105c.mo9254d(format)));
            i++;
        }
        this.f22128z = new C10199at1(new Vc2(trackGroupArr), zArr);
        if (this.f22127y && this.f22090B == C1848C.TIME_UNSET) {
            this.f22090B = j;
            this.f22089A = new C9879Ws1(this, this.f22089A);
        }
        this.f22109g.m29214w(this.f22090B, this.f22089A.mo384g(), this.f22091C);
        this.f22125w = true;
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f22120r)).onPrepared(this);
    }

    /* renamed from: z */
    public final void m10755z(int i) {
        m10750u();
        C10199at1 c10199at1 = this.f22128z;
        boolean[] zArr = c10199at1.f21561d;
        if (zArr[i]) {
            return;
        }
        Format format = c10199at1.f21558a.m7690a(i).getFormat(0);
        this.f22107e.m35461a(new C11279hY0(1, MimeTypes.getTrackType(format.sampleMimeType), format, 0, null, Util.usToMs(this.f22097I), C1848C.TIME_UNSET));
        zArr[i] = true;
    }
}
