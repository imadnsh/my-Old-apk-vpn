package p000;

import java.util.Arrays;

/* renamed from: Yi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9966Yi0 {

    /* renamed from: e */
    public static final byte[] f18783e = {0, 0, 1};

    /* renamed from: a */
    public boolean f18784a;

    /* renamed from: b */
    public int f18785b;

    /* renamed from: c */
    public int f18786c;

    /* renamed from: d */
    public byte[] f18787d;

    /* renamed from: a */
    public final void m8670a(int i, byte[] bArr, int i2) {
        if (this.f18784a) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f18787d;
            int length = bArr2.length;
            int i4 = this.f18785b + i3;
            if (length < i4) {
                this.f18787d = Arrays.copyOf(bArr2, i4 * 2);
            }
            System.arraycopy(bArr, i, this.f18787d, this.f18785b, i3);
            this.f18785b += i3;
        }
    }
}
