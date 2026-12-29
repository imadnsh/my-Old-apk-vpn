package p000;

import android.os.SystemClock;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import java.util.List;

/* renamed from: Mm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0855Mm implements InterfaceC10558d40 {

    /* renamed from: a */
    public final TrackGroup f9621a;

    /* renamed from: b */
    public final int f9622b;

    /* renamed from: c */
    public final int[] f9623c;

    /* renamed from: d */
    public final Format[] f9624d;

    /* renamed from: e */
    public final long[] f9625e;

    /* renamed from: f */
    public int f9626f;

    public AbstractC0855Mm(TrackGroup trackGroup, int[] iArr) {
        int i = 0;
        Assertions.checkState(iArr.length > 0);
        this.f9621a = (TrackGroup) Assertions.checkNotNull(trackGroup);
        int length = iArr.length;
        this.f9622b = length;
        this.f9624d = new Format[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f9624d[i2] = trackGroup.getFormat(iArr[i2]);
        }
        Arrays.sort(this.f9624d, new C8579za(1));
        this.f9623c = new int[this.f9622b];
        while (true) {
            int i3 = this.f9622b;
            if (i >= i3) {
                this.f9625e = new long[i3];
                return;
            } else {
                this.f9623c[i] = trackGroup.indexOf(this.f9624d[i]);
                i++;
            }
        }
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: a */
    public final boolean mo4783a(int i, long j) {
        return this.f9625e[i] > j;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: d */
    public final Format mo4784d(int i) {
        return this.f9624d[i];
    }

    @Override // p000.InterfaceC10558d40
    public void disable() {
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: e */
    public final int mo4785e(int i) {
        return this.f9623c[i];
    }

    @Override // p000.InterfaceC10558d40
    public void enable() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC0855Mm abstractC0855Mm = (AbstractC0855Mm) obj;
            if (this.f9621a.equals(abstractC0855Mm.f9621a) && Arrays.equals(this.f9623c, abstractC0855Mm.f9623c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: f */
    public final boolean mo4786f(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean mo4783a = mo4783a(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f9622b && !mo4783a) {
            mo4783a = (i2 == i || mo4783a(i2, elapsedRealtime)) ? false : true;
            i2++;
        }
        if (!mo4783a) {
            return false;
        }
        long[] jArr = this.f9625e;
        jArr[i] = Math.max(jArr[i], Util.addWithOverflowDefault(elapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: g */
    public void mo4787g(float f) {
    }

    public final int hashCode() {
        if (this.f9626f == 0) {
            this.f9626f = Arrays.hashCode(this.f9623c) + (System.identityHashCode(this.f9621a) * 31);
        }
        return this.f9626f;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: j */
    public final int mo4788j(int i) {
        for (int i2 = 0; i2 < this.f9622b; i2++) {
            if (this.f9623c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: l */
    public final TrackGroup mo4789l() {
        return this.f9621a;
    }

    @Override // p000.InterfaceC10558d40
    public final int length() {
        return this.f9623c.length;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: n */
    public int mo4790n(long j, List list) {
        return list.size();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: o */
    public final int mo4791o() {
        return this.f9623c[mo101b()];
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: p */
    public final Format mo4792p() {
        return this.f9624d[mo101b()];
    }
}
