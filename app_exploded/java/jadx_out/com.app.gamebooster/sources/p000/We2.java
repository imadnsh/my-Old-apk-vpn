package p000;

import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class We2 {

    /* renamed from: a */
    public final byte[] f17084a = new byte[10];

    /* renamed from: b */
    public boolean f17085b;

    /* renamed from: c */
    public int f17086c;

    /* renamed from: d */
    public long f17087d;

    /* renamed from: e */
    public int f17088e;

    /* renamed from: f */
    public int f17089f;

    /* renamed from: g */
    public int f17090g;

    /* renamed from: a */
    public final void m7979a(Yc2 yc2, Xc2 xc2) {
        if (this.f17086c > 0) {
            yc2.mo3878a(this.f17087d, this.f17088e, this.f17089f, this.f17090g, xc2);
            this.f17086c = 0;
        }
    }

    /* renamed from: b */
    public final void m7980b(Yc2 yc2, long j, int i, int i2, int i3, Xc2 xc2) {
        Assertions.checkState(this.f17090g <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f17085b) {
            int i4 = this.f17086c;
            int i5 = i4 + 1;
            this.f17086c = i5;
            if (i4 == 0) {
                this.f17087d = j;
                this.f17088e = i;
                this.f17089f = 0;
            }
            this.f17089f += i2;
            this.f17090g = i3;
            if (i5 >= 16) {
                m7979a(yc2, xc2);
            }
        }
    }

    /* renamed from: c */
    public final void m7981c(InterfaceC12520p50 interfaceC12520p50) {
        if (this.f17085b) {
            return;
        }
        byte[] bArr = this.f17084a;
        interfaceC12520p50.mo5274d(0, bArr, 10);
        interfaceC12520p50.mo5272b();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                r1 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (r1 == 0) {
            return;
        }
        this.f17085b = true;
    }
}
