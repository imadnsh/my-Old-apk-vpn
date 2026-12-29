package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Util;

/* renamed from: br2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10357br2 implements InterfaceC10194ar2 {

    /* renamed from: a */
    public final InterfaceC12846r50 f22057a;

    /* renamed from: b */
    public final Yc2 f22058b;

    /* renamed from: c */
    public final C1970bj f22059c;

    /* renamed from: d */
    public final Format f22060d;

    /* renamed from: e */
    public final int f22061e;

    /* renamed from: f */
    public long f22062f;

    /* renamed from: g */
    public int f22063g;

    /* renamed from: h */
    public long f22064h;

    public C10357br2(InterfaceC12846r50 interfaceC12846r50, Yc2 yc2, C1970bj c1970bj, String str, int i) {
        this.f22057a = interfaceC12846r50;
        this.f22058b = yc2;
        this.f22059c = c1970bj;
        int i2 = c1970bj.f21963b;
        int i3 = c1970bj.f21964c;
        int i4 = (c1970bj.f21966e * i2) / 8;
        int i5 = c1970bj.f21965d;
        if (i5 != i4) {
            throw ParserException.createForMalformedContainer("Expected block size: " + i4 + "; got: " + i5, null);
        }
        int i6 = i3 * i4;
        int i7 = i6 * 8;
        int max = Math.max(i4, i6 / 10);
        this.f22061e = max;
        this.f22060d = new Format.Builder().setSampleMimeType(str).setAverageBitrate(i7).setPeakBitrate(i7).setMaxInputSize(max).setChannelCount(i2).setSampleRate(i3).setPcmEncoding(i).build();
    }

    @Override // p000.InterfaceC10194ar2
    /* renamed from: a */
    public final void mo9076a(int i, long j) {
        this.f22057a.mo4487h(new C10847er2(this.f22059c, 1, i, j));
        this.f22058b.mo3880c(this.f22060d);
    }

    @Override // p000.InterfaceC10194ar2
    /* renamed from: b */
    public final void mo9077b(long j) {
        this.f22062f = j;
        this.f22063g = 0;
        this.f22064h = 0L;
    }

    @Override // p000.InterfaceC10194ar2
    /* renamed from: c */
    public final boolean mo9078c(InterfaceC12520p50 interfaceC12520p50, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.f22063g) < (i2 = this.f22061e)) {
            int mo3881d = this.f22058b.mo3881d(interfaceC12520p50, (int) Math.min(i2 - i, j2), true);
            if (mo3881d == -1) {
                j2 = 0;
            } else {
                this.f22063g += mo3881d;
                j2 -= mo3881d;
            }
        }
        int i3 = this.f22059c.f21965d;
        int i4 = this.f22063g / i3;
        if (i4 > 0) {
            long scaleLargeTimestamp = this.f22062f + Util.scaleLargeTimestamp(this.f22064h, C1848C.MICROS_PER_SECOND, r1.f21964c);
            int i5 = i4 * i3;
            int i6 = this.f22063g - i5;
            this.f22058b.mo3878a(scaleLargeTimestamp, 1, i5, i6, null);
            this.f22064h += i4;
            this.f22063g = i6;
        }
        return j2 <= 0;
    }
}
