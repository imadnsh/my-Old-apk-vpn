package p000;

import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;

/* renamed from: Im */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0578Im implements TG1, UG1 {

    /* renamed from: b */
    public final int f6582b;

    /* renamed from: d */
    public VG1 f6584d;

    /* renamed from: e */
    public int f6585e;

    /* renamed from: f */
    public C13451up1 f6586f;

    /* renamed from: g */
    public Clock f6587g;

    /* renamed from: h */
    public int f6588h;

    /* renamed from: i */
    public InterfaceC12397oL1 f6589i;

    /* renamed from: j */
    public Format[] f6590j;

    /* renamed from: k */
    public long f6591k;

    /* renamed from: l */
    public long f6592l;

    /* renamed from: n */
    public boolean f6594n;

    /* renamed from: o */
    public boolean f6595o;

    /* renamed from: q */
    public C7804oQ f6597q;

    /* renamed from: a */
    public final Object f6581a = new Object();

    /* renamed from: c */
    public final C11197gz2 f6583c = new C11197gz2(14, (char) 0);

    /* renamed from: m */
    public long f6593m = Long.MIN_VALUE;

    /* renamed from: p */
    public Timeline f6596p = Timeline.EMPTY;

    public AbstractC0578Im(int i) {
        this.f6582b = i;
    }

    @Override // p000.InterfaceC13777wp1
    public void handleMessage(int i, Object obj) {
    }

    @Override // p000.UG1
    /* renamed from: i */
    public int mo3664i() {
        return 0;
    }

    @Override // p000.TG1
    public boolean isEnded() {
        return m3669o();
    }

    @Override // p000.TG1
    /* renamed from: k */
    public GX0 mo3665k() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.media3.exoplayer.ExoPlaybackException m3666l(java.lang.Exception r11, androidx.media3.common.Format r12, boolean r13, int r14) {
        /*
            r10 = this;
            r0 = 4
            if (r12 == 0) goto L1a
            boolean r1 = r10.f6595o
            if (r1 != 0) goto L1a
            r1 = 1
            r10.f6595o = r1
            r1 = 0
            int r2 = r10.mo2423e(r12)     // Catch: java.lang.Throwable -> L14 androidx.media3.exoplayer.ExoPlaybackException -> L18
            r2 = r2 & 7
            r10.f6595o = r1
            goto L1b
        L14:
            r0 = move-exception
            r10.f6595o = r1
            throw r0
        L18:
            r10.f6595o = r1
        L1a:
            r2 = r0
        L1b:
            java.lang.String r5 = r10.getName()
            int r6 = r10.f6585e
            androidx.media3.exoplayer.ExoPlaybackException r1 = new androidx.media3.exoplayer.ExoPlaybackException
            if (r12 != 0) goto L27
            r8 = r0
            goto L28
        L27:
            r8 = r2
        L28:
            r2 = 1
            r3 = r11
            r7 = r12
            r9 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0578Im.m3666l(java.lang.Exception, androidx.media3.common.Format, boolean, int):androidx.media3.exoplayer.ExoPlaybackException");
    }

    /* renamed from: m */
    public final Clock m3667m() {
        return (Clock) Assertions.checkNotNull(this.f6587g);
    }

    /* renamed from: n */
    public final VG1 m3668n() {
        return (VG1) Assertions.checkNotNull(this.f6584d);
    }

    /* renamed from: o */
    public final boolean m3669o() {
        return this.f6593m == Long.MIN_VALUE;
    }

    /* renamed from: p */
    public abstract void mo2425p();

    /* renamed from: q */
    public void mo2426q(boolean z, boolean z2) {
    }

    /* renamed from: r */
    public abstract void mo2427r(long j, boolean z);

    /* renamed from: s */
    public void mo2428s() {
    }

    /* renamed from: t */
    public void mo2429t() {
    }

    /* renamed from: u */
    public void mo3670u() {
    }

    /* renamed from: v */
    public void mo3671v() {
    }

    /* renamed from: w */
    public abstract void mo2430w(Format[] formatArr, long j, long j2);

    /* renamed from: x */
    public final int m3672x(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        int mo3313b = ((InterfaceC12397oL1) Assertions.checkNotNull(this.f6589i)).mo3313b(c11197gz2, c0616jm, i);
        if (mo3313b != -4) {
            if (mo3313b == -5) {
                Format format = (Format) Assertions.checkNotNull((Format) c11197gz2.f45980c);
                if (format.subsampleOffsetUs != Long.MAX_VALUE) {
                    c11197gz2.f45980c = format.buildUpon().setSubsampleOffsetUs(format.subsampleOffsetUs + this.f6591k).build();
                }
            }
            return mo3313b;
        }
        if (c0616jm.m7988i(4)) {
            this.f6593m = Long.MIN_VALUE;
            return this.f6594n ? -4 : -3;
        }
        long j = c0616jm.f7067g + this.f6591k;
        c0616jm.f7067g = j;
        this.f6593m = Math.max(this.f6593m, j);
        return mo3313b;
    }

    /* renamed from: y */
    public final void m3673y(Format[] formatArr, InterfaceC12397oL1 interfaceC12397oL1, long j, long j2, C12912rY0 c12912rY0) {
        Assertions.checkState(!this.f6594n);
        this.f6589i = interfaceC12397oL1;
        if (this.f6593m == Long.MIN_VALUE) {
            this.f6593m = j;
        }
        this.f6590j = formatArr;
        this.f6591k = j2;
        mo2430w(formatArr, j, j2);
    }

    /* renamed from: z */
    public final void m3674z() {
        Assertions.checkState(this.f6588h == 0);
        this.f6583c.m29962k();
        mo2429t();
    }
}
