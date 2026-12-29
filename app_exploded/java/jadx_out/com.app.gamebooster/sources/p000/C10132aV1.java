package p000;

import android.net.Uri;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: aV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10132aV1 implements InterfaceC12094mY0, InterfaceC10447cQ0 {

    /* renamed from: a */
    public final C1221SJ f20093a;

    /* renamed from: b */
    public final InterfaceC0826MJ f20094b;

    /* renamed from: c */
    public final InterfaceC13416ud2 f20095c;

    /* renamed from: d */
    public final C1550XO f20096d;

    /* renamed from: e */
    public final C13727wY0 f20097e;

    /* renamed from: f */
    public final Vc2 f20098f;

    /* renamed from: h */
    public final long f20100h;

    /* renamed from: j */
    public final Format f20102j;

    /* renamed from: k */
    public final boolean f20103k;

    /* renamed from: l */
    public boolean f20104l;

    /* renamed from: m */
    public byte[] f20105m;

    /* renamed from: n */
    public int f20106n;

    /* renamed from: g */
    public final ArrayList f20099g = new ArrayList();

    /* renamed from: i */
    public final C0495HS f20101i = new C0495HS("SingleSampleMediaPeriod");

    public C10132aV1(C1221SJ c1221sj, InterfaceC0826MJ interfaceC0826MJ, InterfaceC13416ud2 interfaceC13416ud2, Format format, long j, C1550XO c1550xo, C13727wY0 c13727wY0, boolean z) {
        this.f20093a = c1221sj;
        this.f20094b = interfaceC0826MJ;
        this.f20095c = interfaceC13416ud2;
        this.f20102j = format;
        this.f20100h = j;
        this.f20096d = c1550xo;
        this.f20097e = c13727wY0;
        this.f20103k = z;
        this.f20098f = new Vc2(new TrackGroup(format));
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: a */
    public final void mo4484a(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, boolean z) {
        Uri uri = ((ZU1) interfaceC10774eQ0).f19298b.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f20096d.getClass();
        this.f20097e.m35462b(yp0, 1, -1, null, 0, null, 0L, this.f20100h);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        for (int i = 0; i < interfaceC10558d40Arr.length; i++) {
            InterfaceC12397oL1 interfaceC12397oL1 = interfaceC12397oL1Arr[i];
            ArrayList arrayList = this.f20099g;
            if (interfaceC12397oL1 != null && (interfaceC10558d40Arr[i] == null || !zArr[i])) {
                arrayList.remove(interfaceC12397oL1);
                interfaceC12397oL1Arr[i] = null;
            }
            if (interfaceC12397oL1Arr[i] == null && interfaceC10558d40Arr[i] != null) {
                YU1 yu1 = new YU1(this);
                arrayList.add(yu1);
                interfaceC12397oL1Arr[i] = yu1;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return (this.f20104l || this.f20101i.m3160I()) ? Long.MIN_VALUE : 0L;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        return j;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: e */
    public final void mo4486e(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2) {
        ZU1 zu1 = (ZU1) interfaceC10774eQ0;
        this.f20106n = (int) zu1.f19298b.f6152b;
        this.f20105m = (byte[]) Assertions.checkNotNull(zu1.f19299c);
        this.f20104l = true;
        Uri uri = zu1.f19298b.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f20096d.getClass();
        this.f20097e.m35464d(yp0, 1, -1, this.f20102j, 0, null, 0L, this.f20100h);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f20099g;
            if (i >= arrayList.size()) {
                return j;
            }
            YU1 yu1 = (YU1) arrayList.get(i);
            if (yu1.f18595a == 2) {
                yu1.f18595a = 1;
            }
            i++;
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        return C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f20101i.m3160I();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        interfaceC11931lY0.onPrepared(this);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return this.f20098f;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        if (this.f20104l) {
            return false;
        }
        C0495HS c0495hs = this.f20101i;
        if (c0495hs.m3160I() || ((IOException) c0495hs.f5795c) != null) {
            return false;
        }
        InterfaceC0955OJ createDataSource = this.f20094b.createDataSource();
        InterfaceC13416ud2 interfaceC13416ud2 = this.f20095c;
        if (interfaceC13416ud2 != null) {
            createDataSource.addTransferListener(interfaceC13416ud2);
        }
        C1221SJ c1221sj = this.f20093a;
        ZU1 zu1 = new ZU1(createDataSource, c1221sj);
        this.f20096d.getClass();
        c0495hs.m3174X(zu1, this, 3);
        this.f20097e.m35468h(new YP0(c1221sj), 1, -1, this.f20102j, 0, null, 0L, this.f20100h);
        return true;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        return this.f20104l ? Long.MIN_VALUE : 0L;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // p000.InterfaceC10447cQ0
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.XP0 mo4494s(p000.InterfaceC10774eQ0 r14, long r15, long r17, java.io.IOException r19, int r20) {
        /*
            r13 = this;
            r11 = r19
            r0 = r20
            ZU1 r14 = (p000.ZU1) r14
            I02 r14 = r14.f19298b
            YP0 r1 = new YP0
            android.net.Uri r14 = r14.f6153c
            r2 = r17
            r1.<init>(r2)
            long r2 = r13.f20100h
            androidx.media3.common.util.Util.usToMs(r2)
            XO r14 = r13.f20096d
            r14.getClass()
            boolean r14 = r11 instanceof androidx.media3.common.ParserException
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r14 != 0) goto L54
            boolean r14 = r11 instanceof java.io.FileNotFoundException
            if (r14 != 0) goto L54
            boolean r14 = r11 instanceof androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
            if (r14 != 0) goto L54
            boolean r14 = r11 instanceof androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException
            if (r14 != 0) goto L54
            int r14 = androidx.media3.datasource.DataSourceException.f21178b
            r14 = r11
        L33:
            if (r14 == 0) goto L48
            boolean r4 = r14 instanceof androidx.media3.datasource.DataSourceException
            if (r4 == 0) goto L43
            r4 = r14
            androidx.media3.datasource.DataSourceException r4 = (androidx.media3.datasource.DataSourceException) r4
            int r4 = r4.f21179a
            r5 = 2008(0x7d8, float:2.814E-42)
            if (r4 != r5) goto L43
            goto L54
        L43:
            java.lang.Throwable r14 = r14.getCause()
            goto L33
        L48:
            int r14 = r0 + (-1)
            int r14 = r14 * 1000
            r4 = 5000(0x1388, float:7.006E-42)
            int r14 = java.lang.Math.min(r14, r4)
            long r4 = (long) r14
            goto L55
        L54:
            r4 = r2
        L55:
            int r14 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r14 == 0) goto L61
            r6 = 3
            if (r0 < r6) goto L5f
            goto L61
        L5f:
            r0 = r3
            goto L62
        L61:
            r0 = r2
        L62:
            boolean r6 = r13.f20103k
            if (r6 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.String r14 = "SingleSampleMediaPeriod"
            java.lang.String r0 = "Loading failed, treating as end-of-stream."
            androidx.media3.common.util.Log.m10133w(r14, r0, r11)
            r13.f20104l = r2
            XP0 r14 = p000.C0495HS.f5790h
            goto L7e
        L74:
            if (r14 == 0) goto L7c
            XP0 r14 = new XP0
            r14.<init>(r3, r4, r3)
            goto L7e
        L7c:
            XP0 r14 = p000.C0495HS.f5791i
        L7e:
            int r0 = r14.f17643a
            if (r0 == 0) goto L84
            if (r0 != r2) goto L85
        L84:
            r3 = r2
        L85:
            r12 = r3 ^ 1
            r7 = 0
            long r9 = r13.f20100h
            wY0 r0 = r13.f20097e
            r2 = 1
            r3 = -1
            androidx.media3.common.Format r4 = r13.f20102j
            r5 = 0
            r6 = 0
            r0.m35466f(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10132aV1.mo4494s(eQ0, long, long, java.io.IOException, int):XP0");
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
    }
}
