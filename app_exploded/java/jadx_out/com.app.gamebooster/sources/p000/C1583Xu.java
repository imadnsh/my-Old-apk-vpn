package p000;

import androidx.media3.common.util.Assertions;

/* renamed from: Xu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1583Xu {

    /* renamed from: a */
    public final /* synthetic */ int f18096a;

    /* renamed from: b */
    public byte[] f18097b;

    /* renamed from: c */
    public int f18098c;

    /* renamed from: d */
    public int f18099d;

    /* renamed from: e */
    public int f18100e;

    public C1583Xu(byte[] bArr) {
        this.f18096a = 2;
        this.f18097b = bArr;
        this.f18098c = bArr.length;
    }

    /* renamed from: a */
    public void m8293a() {
        int i;
        int i2 = this.f18099d;
        Assertions.checkState(i2 >= 0 && (i2 < (i = this.f18098c) || (i2 == i && this.f18100e == 0)));
    }

    /* renamed from: b */
    public boolean m8294b(int i) {
        int i2 = this.f18099d;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.f18100e + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f18098c) {
                break;
            }
            if (m8300h(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f18098c;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    /* renamed from: c */
    public boolean m8295c() {
        int i = this.f18099d;
        int i2 = this.f18100e;
        int i3 = 0;
        while (this.f18099d < this.f18098c && !m8296d()) {
            i3++;
        }
        boolean z = this.f18099d == this.f18098c;
        this.f18099d = i;
        this.f18100e = i2;
        return !z && m8294b((i3 * 2) + 1);
    }

    /* renamed from: d */
    public boolean m8296d() {
        switch (this.f18096a) {
            case 1:
                boolean z = (this.f18097b[this.f18099d] & (128 >> this.f18100e)) != 0;
                m8301i();
                return z;
            default:
                boolean z2 = (((this.f18097b[this.f18099d] & 255) >> this.f18100e) & 1) == 1;
                m8302j(1);
                return z2;
        }
    }

    /* renamed from: e */
    public int m8297e(int i) {
        switch (this.f18096a) {
            case 1:
                this.f18100e += i;
                int i2 = 0;
                while (true) {
                    int i3 = this.f18100e;
                    if (i3 <= 8) {
                        byte[] bArr = this.f18097b;
                        int i4 = this.f18099d;
                        int i5 = ((-1) >>> (32 - i)) & (i2 | ((bArr[i4] & 255) >> (8 - i3)));
                        if (i3 == 8) {
                            this.f18100e = 0;
                            this.f18099d = i4 + (m8300h(i4 + 1) ? 2 : 1);
                        }
                        m8293a();
                        return i5;
                    }
                    int i6 = i3 - 8;
                    this.f18100e = i6;
                    byte[] bArr2 = this.f18097b;
                    int i7 = this.f18099d;
                    i2 |= (bArr2[i7] & 255) << i6;
                    if (!m8300h(i7 + 1)) {
                        r3 = 1;
                    }
                    this.f18099d = i7 + r3;
                }
            default:
                int i8 = this.f18099d;
                int min = Math.min(i, 8 - this.f18100e);
                byte[] bArr3 = this.f18097b;
                int i9 = i8 + 1;
                int i10 = ((bArr3[i8] & 255) >> this.f18100e) & (255 >> (8 - min));
                while (min < i) {
                    i10 |= (bArr3[i9] & 255) << min;
                    min += 8;
                    i9++;
                }
                int i11 = i10 & ((-1) >>> (32 - i));
                m8302j(i);
                return i11;
        }
    }

    /* renamed from: f */
    public int m8298f() {
        int i = 0;
        while (!m8296d()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m8297e(i) : 0);
    }

    /* renamed from: g */
    public int m8299g() {
        int m8298f = m8298f();
        return ((m8298f + 1) / 2) * (m8298f % 2 == 0 ? -1 : 1);
    }

    /* renamed from: h */
    public boolean m8300h(int i) {
        if (2 > i || i >= this.f18098c) {
            return false;
        }
        byte[] bArr = this.f18097b;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    /* renamed from: i */
    public void m8301i() {
        int i = this.f18100e + 1;
        this.f18100e = i;
        if (i == 8) {
            this.f18100e = 0;
            int i2 = this.f18099d;
            this.f18099d = i2 + (m8300h(i2 + 1) ? 2 : 1);
        }
        m8293a();
    }

    /* renamed from: j */
    public void m8302j(int i) {
        int i2;
        switch (this.f18096a) {
            case 1:
                int i3 = this.f18099d;
                int i4 = i / 8;
                int i5 = i3 + i4;
                this.f18099d = i5;
                int i6 = (i - (i4 * 8)) + this.f18100e;
                this.f18100e = i6;
                if (i6 > 7) {
                    this.f18099d = i5 + 1;
                    this.f18100e = i6 - 8;
                }
                while (true) {
                    i3++;
                    if (i3 > this.f18099d) {
                        m8293a();
                        break;
                    } else if (m8300h(i3)) {
                        this.f18099d++;
                        i3 += 2;
                    }
                }
            default:
                int i7 = i / 8;
                int i8 = this.f18099d + i7;
                this.f18099d = i8;
                int i9 = (i - (i7 * 8)) + this.f18100e;
                this.f18100e = i9;
                boolean z = true;
                if (i9 > 7) {
                    this.f18099d = i8 + 1;
                    this.f18100e = i9 - 8;
                }
                int i10 = this.f18099d;
                if (i10 < 0 || (i10 >= (i2 = this.f18098c) && (i10 != i2 || this.f18100e != 0))) {
                    z = false;
                }
                Assertions.checkState(z);
                break;
        }
    }

    public C1583Xu(byte[] bArr, int i, int i2) {
        this.f18096a = 1;
        this.f18097b = bArr;
        this.f18099d = i;
        this.f18098c = i2;
        this.f18100e = 0;
        m8293a();
    }

    public C1583Xu(int i, int i2) {
        this.f18096a = 0;
        this.f18098c = i;
        this.f18099d = i2;
        this.f18097b = new byte[(i2 * 2) - 1];
        this.f18100e = 0;
    }
}
