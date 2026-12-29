package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* renamed from: uy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8271uy implements InterfaceC12094mY0, InterfaceC11931lY0 {

    /* renamed from: a */
    public final InterfaceC12094mY0 f58748a;

    /* renamed from: b */
    public InterfaceC11931lY0 f58749b;

    /* renamed from: c */
    public C8206ty[] f58750c = new C8206ty[0];

    /* renamed from: d */
    public long f58751d;

    /* renamed from: e */
    public long f58752e;

    /* renamed from: f */
    public long f58753f;

    /* renamed from: g */
    public ClippingMediaSource$IllegalClippingException f58754g;

    public C8271uy(InterfaceC12094mY0 interfaceC12094mY0, boolean z, long j, long j2) {
        this.f58748a = interfaceC12094mY0;
        this.f58751d = z ? j : C1848C.TIME_UNSET;
        this.f58752e = j;
        this.f58753f = j2;
    }

    /* renamed from: a */
    public final boolean m35017a() {
        return this.f58751d != C1848C.TIME_UNSET;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r10 > r2) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo5004b(p000.InterfaceC10558d40[] r15, boolean[] r16, p000.InterfaceC12397oL1[] r17, boolean[] r18, long r19) {
        /*
            r14 = this;
            r0 = r17
            int r1 = r0.length
            ty[] r1 = new p000.C8206ty[r1]
            r14.f58750c = r1
            int r1 = r0.length
            oL1[] r5 = new p000.InterfaceC12397oL1[r1]
            r1 = 0
            r2 = r1
        Lc:
            int r3 = r0.length
            r9 = 0
            if (r2 >= r3) goto L21
            ty[] r3 = r14.f58750c
            r4 = r0[r2]
            ty r4 = (p000.C8206ty) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            oL1 r9 = r4.f58091a
        L1c:
            r5[r2] = r9
            int r2 = r2 + 1
            goto Lc
        L21:
            mY0 r2 = r14.f58748a
            r3 = r15
            r4 = r16
            r6 = r18
            r7 = r19
            long r10 = r2.mo5004b(r3, r4, r5, r6, r7)
            boolean r2 = r14.m35017a()
            if (r2 == 0) goto L5b
            long r6 = r14.f58752e
            int r2 = (r19 > r6 ? 1 : (r19 == r6 ? 0 : -1))
            if (r2 != 0) goto L5b
            r12 = 0
            int r2 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r2 == 0) goto L5b
            int r2 = r15.length
            r4 = r1
        L42:
            if (r4 >= r2) goto L5b
            r6 = r15[r4]
            if (r6 == 0) goto L58
            androidx.media3.common.Format r6 = r6.mo4792p()
            java.lang.String r7 = r6.sampleMimeType
            java.lang.String r6 = r6.codecs
            boolean r6 = androidx.media3.common.MimeTypes.allSamplesAreSyncSamples(r7, r6)
            if (r6 != 0) goto L58
            r2 = r10
            goto L60
        L58:
            int r4 = r4 + 1
            goto L42
        L5b:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L60:
            r14.f58751d = r2
            int r15 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r15 == 0) goto L7b
            long r2 = r14.f58752e
            int r15 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r15 < 0) goto L79
            long r2 = r14.f58753f
            r6 = -9223372036854775808
            int r15 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r15 == 0) goto L7b
            int r15 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r15 > 0) goto L79
            goto L7b
        L79:
            r15 = r1
            goto L7c
        L7b:
            r15 = 1
        L7c:
            androidx.media3.common.util.Assertions.checkState(r15)
        L7f:
            int r15 = r0.length
            if (r1 >= r15) goto La5
            r15 = r5[r1]
            if (r15 != 0) goto L8b
            ty[] r15 = r14.f58750c
            r15[r1] = r9
            goto L9c
        L8b:
            ty[] r2 = r14.f58750c
            r3 = r2[r1]
            if (r3 == 0) goto L95
            oL1 r3 = r3.f58091a
            if (r3 == r15) goto L9c
        L95:
            ty r3 = new ty
            r3.<init>(r14, r15)
            r2[r1] = r3
        L9c:
            ty[] r15 = r14.f58750c
            r15 = r15[r1]
            r0[r1] = r15
            int r1 = r1 + 1
            goto L7f
        La5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8271uy.mo5004b(d40[], boolean[], oL1[], boolean[], long):long");
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        long mo4485c = this.f58748a.mo4485c();
        if (mo4485c != Long.MIN_VALUE) {
            long j = this.f58753f;
            if (j == Long.MIN_VALUE || mo4485c < j) {
                return mo4485c;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        long j2 = this.f58752e;
        if (j == j2) {
            return j2;
        }
        long constrainValue = Util.constrainValue(wo1.f16932a, 0L, j - j2);
        long j3 = wo1.f16933b;
        long j4 = this.f58753f;
        long constrainValue2 = Util.constrainValue(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (constrainValue != wo1.f16932a || constrainValue2 != wo1.f16933b) {
            wo1 = new WO1(constrainValue, constrainValue2);
        }
        return this.f58748a.mo5005d(j, wo1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo5006f(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f58751d = r0
            ty[] r0 = r5.f58750c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.f58092b = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            mY0 r0 = r5.f58748a
            long r0 = r0.mo5006f(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.f58752e
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r6 = r5.f58753f
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L34
        L33:
            r2 = 1
        L34:
            androidx.media3.common.util.Assertions.checkState(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8271uy.mo5006f(long):long");
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        if (m35017a()) {
            long j = this.f58751d;
            this.f58751d = C1848C.TIME_UNSET;
            long mo5007g = mo5007g();
            return mo5007g != C1848C.TIME_UNSET ? mo5007g : j;
        }
        long mo5007g2 = this.f58748a.mo5007g();
        if (mo5007g2 == C1848C.TIME_UNSET) {
            return C1848C.TIME_UNSET;
        }
        Assertions.checkState(mo5007g2 >= this.f58752e);
        long j2 = this.f58753f;
        Assertions.checkState(j2 == Long.MIN_VALUE || mo5007g2 <= j2);
        return mo5007g2;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f58748a.isLoading();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.f58754g;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.f58748a.mo5008j();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        this.f58749b = interfaceC11931lY0;
        this.f58748a.mo5009l(this, j);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return this.f58748a.mo5010m();
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        return this.f58748a.mo4491o(c12733qQ0);
    }

    @Override // p000.InterfaceC13060sQ1
    public final void onContinueLoadingRequested(InterfaceC13223tQ1 interfaceC13223tQ1) {
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f58749b)).onContinueLoadingRequested(this);
    }

    @Override // p000.InterfaceC11931lY0
    public final void onPrepared(InterfaceC12094mY0 interfaceC12094mY0) {
        if (this.f58754g != null) {
            return;
        }
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f58749b)).onPrepared(this);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        long mo4492p = this.f58748a.mo4492p();
        if (mo4492p != Long.MIN_VALUE) {
            long j = this.f58753f;
            if (j == Long.MIN_VALUE || mo4492p < j) {
                return mo4492p;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        this.f58748a.mo5011r(j, z);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        this.f58748a.mo4495t(j);
    }
}
