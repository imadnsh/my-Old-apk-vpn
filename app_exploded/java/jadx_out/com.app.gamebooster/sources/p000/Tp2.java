package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tp2 extends AbstractC11040g12 {

    /* renamed from: n */
    public Sp2 f15003n;

    /* renamed from: o */
    public int f15004o;

    /* renamed from: p */
    public boolean f15005p;

    /* renamed from: q */
    public C21 f15006q;

    /* renamed from: r */
    public GU1 f15007r;

    @Override // p000.AbstractC11040g12
    /* renamed from: a */
    public final void mo7106a(long j) {
        this.f45346g = j;
        this.f15005p = j != 0;
        C21 c21 = this.f15006q;
        this.f15004o = c21 != null ? c21.f1550e : 0;
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: b */
    public final long mo1285b(ParsableByteArray parsableByteArray) {
        if ((parsableByteArray.getData()[0] & 1) == 1) {
            return -1L;
        }
        byte b = parsableByteArray.getData()[0];
        Sp2 sp2 = (Sp2) Assertions.checkStateNotNull(this.f15003n);
        int i = sp2.f14153e;
        C21 c21 = sp2.f14149a;
        int i2 = !sp2.f14152d[(b >> 1) & (255 >>> (8 - i))].f1940a ? c21.f1550e : c21.f1551f;
        long j = this.f15005p ? (this.f15004o + i2) / 4 : 0;
        if (parsableByteArray.capacity() < parsableByteArray.limit() + 4) {
            parsableByteArray.reset(Arrays.copyOf(parsableByteArray.getData(), parsableByteArray.limit() + 4));
        } else {
            parsableByteArray.setLimit(parsableByteArray.limit() + 4);
        }
        byte[] data = parsableByteArray.getData();
        data[parsableByteArray.limit() - 4] = (byte) (j & 255);
        data[parsableByteArray.limit() - 3] = (byte) ((j >>> 8) & 255);
        data[parsableByteArray.limit() - 2] = (byte) ((j >>> 16) & 255);
        data[parsableByteArray.limit() - 1] = (byte) ((j >>> 24) & 255);
        this.f15005p = true;
        this.f15004o = i2;
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x03ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x03d1  */
    /* JADX WARN: Type inference failed for: r1v65, types: [byte[], java.io.Serializable] */
    @Override // p000.AbstractC11040g12
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo1286c(androidx.media3.common.util.ParsableByteArray r24, long r25, p000.HU1 r27) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Tp2.mo1286c(androidx.media3.common.util.ParsableByteArray, long, HU1):boolean");
    }

    @Override // p000.AbstractC11040g12
    /* renamed from: d */
    public final void mo1287d(boolean z) {
        super.mo1287d(z);
        if (z) {
            this.f15003n = null;
            this.f15006q = null;
            this.f15007r = null;
        }
        this.f15004o = 0;
        this.f15005p = false;
    }
}
