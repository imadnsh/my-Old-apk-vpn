package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;

/* renamed from: bj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10331bj0 {

    /* renamed from: a */
    public final Yc2 f21968a;

    /* renamed from: b */
    public boolean f21969b;

    /* renamed from: c */
    public boolean f21970c;

    /* renamed from: d */
    public boolean f21971d;

    /* renamed from: e */
    public int f21972e;

    /* renamed from: f */
    public int f21973f;

    /* renamed from: g */
    public long f21974g;

    /* renamed from: h */
    public long f21975h;

    public C10331bj0(Yc2 yc2) {
        this.f21968a = yc2;
    }

    /* renamed from: a */
    public final void m10710a(int i, byte[] bArr, int i2) {
        if (this.f21970c) {
            int i3 = this.f21973f;
            int i4 = (i + 1) - i3;
            if (i4 >= i2) {
                this.f21973f = (i2 - i) + i3;
            } else {
                this.f21971d = ((bArr[i4] & 192) >> 6) == 0;
                this.f21970c = false;
            }
        }
    }

    /* renamed from: b */
    public final void m10711b(int i, long j, boolean z) {
        Assertions.checkState(this.f21975h != C1848C.TIME_UNSET);
        if (this.f21972e == 182 && z && this.f21969b) {
            this.f21968a.mo3878a(this.f21975h, this.f21971d ? 1 : 0, (int) (j - this.f21974g), i, null);
        }
        if (this.f21972e != 179) {
            this.f21974g = j;
        }
    }
}
