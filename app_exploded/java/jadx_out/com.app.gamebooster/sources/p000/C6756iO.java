package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.DataReader;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* renamed from: iO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6756iO implements InterfaceC12520p50 {

    /* renamed from: b */
    public final DataReader f47090b;

    /* renamed from: c */
    public final long f47091c;

    /* renamed from: d */
    public long f47092d;

    /* renamed from: f */
    public int f47094f;

    /* renamed from: g */
    public int f47095g;

    /* renamed from: e */
    public byte[] f47093e = new byte[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE];

    /* renamed from: a */
    public final byte[] f47089a = new byte[4096];

    static {
        MediaLibraryInfo.registerModule("media3.extractor");
    }

    public C6756iO(DataReader dataReader, long j, long j2) {
        this.f47090b = dataReader;
        this.f47092d = j;
        this.f47091c = j2;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: a */
    public final boolean mo5271a(byte[] bArr, int i, int i2, boolean z) {
        if (!m30285j(i2, z)) {
            return false;
        }
        System.arraycopy(this.f47093e, this.f47094f - i2, bArr, i, i2);
        return true;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: b */
    public final void mo5272b() {
        this.f47094f = 0;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: c */
    public final boolean mo5273c(byte[] bArr, int i, int i2, boolean z) {
        int min;
        int i3 = this.f47095g;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.f47093e, 0, bArr, i, min);
            m30288m(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = m30287l(bArr, i, i2, i4, z);
        }
        if (i4 != -1) {
            this.f47092d += i4;
        }
        return i4 != -1;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: d */
    public final void mo5274d(int i, byte[] bArr, int i2) {
        mo5271a(bArr, i, i2, false);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: e */
    public final long mo5275e() {
        return this.f47092d + this.f47094f;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: f */
    public final void mo5276f(int i) {
        m30285j(i, false);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: g */
    public final int mo5277g(int i, byte[] bArr, int i2) {
        C6756iO c6756iO;
        int min;
        m30286k(i2);
        int i3 = this.f47095g;
        int i4 = this.f47094f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            c6756iO = this;
            min = c6756iO.m30287l(this.f47093e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            c6756iO.f47095g += min;
        } else {
            c6756iO = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(c6756iO.f47093e, c6756iO.f47094f, bArr, i, min);
        c6756iO.f47094f += min;
        return min;
    }

    @Override // p000.InterfaceC12520p50
    public final long getLength() {
        return this.f47091c;
    }

    @Override // p000.InterfaceC12520p50
    public final long getPosition() {
        return this.f47092d;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: h */
    public final int mo5278h(int i) {
        C6756iO c6756iO;
        int min = Math.min(this.f47095g, i);
        m30288m(min);
        if (min == 0) {
            byte[] bArr = this.f47089a;
            c6756iO = this;
            min = c6756iO.m30287l(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            c6756iO = this;
        }
        if (min != -1) {
            c6756iO.f47092d += min;
        }
        return min;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: i */
    public final void mo5279i(int i) {
        int min = Math.min(this.f47095g, i);
        m30288m(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            byte[] bArr = this.f47089a;
            i2 = m30287l(bArr, -i2, Math.min(i, bArr.length + i2), i2, false);
        }
        if (i2 != -1) {
            this.f47092d += i2;
        }
    }

    /* renamed from: j */
    public final boolean m30285j(int i, boolean z) {
        m30286k(i);
        int i2 = this.f47095g - this.f47094f;
        while (i2 < i) {
            int i3 = i;
            boolean z2 = z;
            i2 = m30287l(this.f47093e, this.f47094f, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            this.f47095g = this.f47094f + i2;
            i = i3;
            z = z2;
        }
        this.f47094f += i;
        return true;
    }

    /* renamed from: k */
    public final void m30286k(int i) {
        int i2 = this.f47094f + i;
        byte[] bArr = this.f47093e;
        if (i2 > bArr.length) {
            this.f47093e = Arrays.copyOf(this.f47093e, Util.constrainValue(bArr.length * 2, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE + i2, i2 + 524288));
        }
    }

    /* renamed from: l */
    public final int m30287l(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.f47090b.read(bArr, i + i3, i2 - i3);
        if (read != -1) {
            return i3 + read;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: m */
    public final void m30288m(int i) {
        int i2 = this.f47095g - i;
        this.f47095g = i2;
        this.f47094f = 0;
        byte[] bArr = this.f47093e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f47093e = bArr2;
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        C6756iO c6756iO;
        int i3 = this.f47095g;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.f47093e, 0, bArr, i, min);
            m30288m(min);
            i4 = min;
        }
        if (i4 == 0) {
            c6756iO = this;
            i4 = c6756iO.m30287l(bArr, i, i2, 0, true);
        } else {
            c6756iO = this;
        }
        if (i4 != -1) {
            c6756iO.f47092d += i4;
        }
        return i4;
    }

    @Override // p000.InterfaceC12520p50
    public final void readFully(byte[] bArr, int i, int i2) {
        mo5273c(bArr, i, i2, false);
    }
}
