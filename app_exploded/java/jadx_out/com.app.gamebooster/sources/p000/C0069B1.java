package p000;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: B1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0069B1 extends FilterInputStream {

    /* renamed from: a */
    public final /* synthetic */ int f765a;

    /* renamed from: b */
    public int f766b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0069B1(InputStream inputStream, int i, int i2) {
        super(inputStream);
        this.f765a = i2;
        this.f766b = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.f765a) {
            case 0:
                return Math.min(super.available(), this.f766b);
            case 1:
                return Math.min(super.available(), this.f766b);
            default:
                int i = this.f766b;
                return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
        }
    }

    /* renamed from: c */
    public long m426c(long j) {
        int i = this.f766b;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    /* renamed from: e */
    public void m427e(long j) {
        int i = this.f766b;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.f766b = (int) (i - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        switch (this.f765a) {
            case 2:
                synchronized (this) {
                    super.mark(i);
                    this.f766b = i;
                }
                return;
            default:
                super.mark(i);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        switch (this.f765a) {
            case 0:
                if (this.f766b <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read < 0) {
                    return read;
                }
                this.f766b--;
                return read;
            case 1:
                if (this.f766b <= 0) {
                    return -1;
                }
                int read2 = super.read();
                if (read2 < 0) {
                    return read2;
                }
                this.f766b--;
                return read2;
            default:
                if (m426c(1L) == -1) {
                    return -1;
                }
                int read3 = super.read();
                m427e(1L);
                return read3;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        switch (this.f765a) {
            case 2:
                synchronized (this) {
                    super.reset();
                    this.f766b = Integer.MIN_VALUE;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        switch (this.f765a) {
            case 0:
                long skip = super.skip(Math.min(j, this.f766b));
                if (skip >= 0) {
                    this.f766b = (int) (this.f766b - skip);
                }
                return skip;
            case 1:
                int skip2 = (int) super.skip(Math.min(j, this.f766b));
                if (skip2 >= 0) {
                    this.f766b -= skip2;
                }
                return skip2;
            default:
                long m426c = m426c(j);
                if (m426c == -1) {
                    return 0L;
                }
                long skip3 = super.skip(m426c);
                m427e(skip3);
                return skip3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0069B1(I20 i20) {
        super(i20);
        this.f765a = 2;
        this.f766b = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        switch (this.f765a) {
            case 0:
                int i3 = this.f766b;
                if (i3 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i, Math.min(i2, i3));
                if (read < 0) {
                    return read;
                }
                this.f766b -= read;
                return read;
            case 1:
                int i4 = this.f766b;
                if (i4 <= 0) {
                    return -1;
                }
                int read2 = super.read(bArr, i, Math.min(i2, i4));
                if (read2 < 0) {
                    return read2;
                }
                this.f766b -= read2;
                return read2;
            default:
                int m426c = (int) m426c(i2);
                if (m426c == -1) {
                    return -1;
                }
                int read3 = super.read(bArr, i, m426c);
                m427e(read3);
                return read3;
        }
    }
}
