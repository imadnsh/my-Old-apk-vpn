package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.List;

/* renamed from: T5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1270T5 extends AbstractC0855Mm {

    /* renamed from: g */
    public final InterfaceC1376Ul f14377g;

    /* renamed from: h */
    public final long f14378h;

    /* renamed from: i */
    public final long f14379i;

    /* renamed from: j */
    public final long f14380j;

    /* renamed from: k */
    public final int f14381k;

    /* renamed from: l */
    public final int f14382l;

    /* renamed from: m */
    public final float f14383m;

    /* renamed from: n */
    public final float f14384n;

    /* renamed from: o */
    public final AbstractC12315ns0 f14385o;

    /* renamed from: p */
    public final Clock f14386p;

    /* renamed from: q */
    public float f14387q;

    /* renamed from: r */
    public int f14388r;

    /* renamed from: s */
    public int f14389s;

    /* renamed from: t */
    public long f14390t;

    /* renamed from: u */
    public EX0 f14391u;

    public C1270T5(TrackGroup trackGroup, int[] iArr, InterfaceC1376Ul interfaceC1376Ul, long j, long j2, long j3, int i, int i2, float f, float f2, AbstractC12315ns0 abstractC12315ns0, Clock clock) {
        super(trackGroup, iArr);
        if (j3 < j) {
            Log.m10132w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.f14377g = interfaceC1376Ul;
        this.f14378h = j * 1000;
        this.f14379i = j2 * 1000;
        this.f14380j = j3 * 1000;
        this.f14381k = i;
        this.f14382l = i2;
        this.f14383m = f;
        this.f14384n = f2;
        this.f14385o = AbstractC12315ns0.m32843q(abstractC12315ns0);
        this.f14386p = clock;
        this.f14387q = 1.0f;
        this.f14389s = 0;
        this.f14390t = C1848C.TIME_UNSET;
    }

    /* renamed from: s */
    public static void m6930s(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            C11500is0 c11500is0 = (C11500is0) arrayList.get(i);
            if (c11500is0 != null) {
                c11500is0.m29208a(new C1142R5(j, jArr[i]));
            }
        }
    }

    /* renamed from: u */
    public static long m6931u(List list) {
        if (!list.isEmpty()) {
            EX0 ex0 = (EX0) AbstractC13032sC2.m34149C(list);
            long j = ex0.f62129g;
            if (j != C1848C.TIME_UNSET) {
                long j2 = ex0.f62130h;
                if (j2 != C1848C.TIME_UNSET) {
                    return j2 - j;
                }
            }
        }
        return C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: b */
    public final int mo101b() {
        return this.f14388r;
    }

    @Override // p000.AbstractC0855Mm, p000.InterfaceC10558d40
    public final void disable() {
        this.f14391u = null;
    }

    @Override // p000.AbstractC0855Mm, p000.InterfaceC10558d40
    public final void enable() {
        this.f14390t = C1848C.TIME_UNSET;
        this.f14391u = null;
    }

    @Override // p000.AbstractC0855Mm, p000.InterfaceC10558d40
    /* renamed from: g */
    public final void mo4787g(float f) {
        this.f14387q = f;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: h */
    public final Object mo102h() {
        return null;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: k */
    public final void mo103k(long j, long j2, long j3, List list, FX0[] fx0Arr) {
        long m6931u;
        long elapsedRealtime = this.f14386p.elapsedRealtime();
        int i = this.f14388r;
        int i2 = 0;
        if (i >= fx0Arr.length || !fx0Arr[i].next()) {
            int length = fx0Arr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    m6931u = m6931u(list);
                    break;
                }
                FX0 fx0 = fx0Arr[i3];
                if (fx0.next()) {
                    m6931u = fx0.mo2303e() - fx0.mo2302c();
                    break;
                }
                i3++;
            }
        } else {
            FX0 fx02 = fx0Arr[this.f14388r];
            m6931u = fx02.mo2303e() - fx02.mo2302c();
        }
        int i4 = this.f14389s;
        if (i4 == 0) {
            this.f14389s = 1;
            this.f14388r = m6932t(elapsedRealtime);
            return;
        }
        int i5 = this.f14388r;
        boolean isEmpty = list.isEmpty();
        Format[] formatArr = this.f9624d;
        if (!isEmpty) {
            Format format = ((EX0) AbstractC13032sC2.m34149C(list)).f62126d;
            while (i2 < this.f9622b) {
                if (formatArr[i2] == format) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        i2 = -1;
        if (i2 != -1) {
            i4 = ((EX0) AbstractC13032sC2.m34149C(list)).f62127e;
            i5 = i2;
        }
        int m6932t = m6932t(elapsedRealtime);
        if (m6932t != i5 && !mo4783a(i5, elapsedRealtime)) {
            Format format2 = formatArr[i5];
            Format format3 = formatArr[m6932t];
            long j4 = this.f14378h;
            if (j3 != C1848C.TIME_UNSET) {
                j4 = Math.min((long) ((m6931u != C1848C.TIME_UNSET ? j3 - m6931u : j3) * this.f14384n), j4);
            }
            int i6 = format3.bitrate;
            int i7 = format2.bitrate;
            if ((i6 > i7 && j2 < j4) || (i6 < i7 && j2 >= this.f14379i)) {
                m6932t = i5;
            }
        }
        if (m6932t != i5) {
            i4 = 3;
        }
        this.f14389s = i4;
        this.f14388r = m6932t;
    }

    @Override // p000.AbstractC0855Mm, p000.InterfaceC10558d40
    /* renamed from: n */
    public final int mo4790n(long j, List list) {
        int i;
        int i2;
        long elapsedRealtime = this.f14386p.elapsedRealtime();
        long j2 = this.f14390t;
        if (j2 != C1848C.TIME_UNSET && elapsedRealtime - j2 < 1000 && (list.isEmpty() || ((EX0) AbstractC13032sC2.m34149C(list)).equals(this.f14391u))) {
            return list.size();
        }
        this.f14390t = elapsedRealtime;
        this.f14391u = list.isEmpty() ? null : (EX0) AbstractC13032sC2.m34149C(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(((EX0) list.get(size - 1)).f62129g - j, this.f14387q);
        long j3 = this.f14380j;
        if (playoutDurationForMediaDuration >= j3) {
            m6931u(list);
            Format format = this.f9624d[m6932t(elapsedRealtime)];
            for (int i3 = 0; i3 < size; i3++) {
                EX0 ex0 = (EX0) list.get(i3);
                Format format2 = ex0.f62126d;
                if (Util.getPlayoutDurationForMediaDuration(ex0.f62129g - j, this.f14387q) >= j3 && format2.bitrate < format.bitrate && (i = format2.height) != -1 && i <= this.f14382l && (i2 = format2.width) != -1 && i2 <= this.f14381k && i < format.height) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: q */
    public final int mo104q() {
        return this.f14389s;
    }

    /* renamed from: t */
    public final int m6932t(long j) {
        long j2;
        C7885pN c7885pN = (C7885pN) this.f14377g;
        synchronized (c7885pN) {
            j2 = c7885pN.f54780k;
        }
        long j3 = (long) (j2 * this.f14383m);
        this.f14377g.getClass();
        long j4 = (long) (j3 / this.f14387q);
        if (!this.f14385o.isEmpty()) {
            int i = 1;
            while (i < this.f14385o.size() - 1 && ((C1142R5) this.f14385o.get(i)).f12884a < j4) {
                i++;
            }
            C1142R5 c1142r5 = (C1142R5) this.f14385o.get(i - 1);
            C1142R5 c1142r52 = (C1142R5) this.f14385o.get(i);
            long j5 = c1142r5.f12884a;
            long j6 = c1142r5.f12885b;
            j4 = j6 + ((long) (((j4 - j5) / (c1142r52.f12884a - j5)) * (c1142r52.f12885b - j6)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f9622b; i3++) {
            if (j == Long.MIN_VALUE || !mo4783a(i3, j)) {
                if (this.f9624d[i3].bitrate <= j4) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }
}
