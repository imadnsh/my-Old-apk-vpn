package p000;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* renamed from: n12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12181n12 implements Closeable {

    /* renamed from: a */
    public final InputStream f52877a;

    /* renamed from: b */
    public final Charset f52878b;

    /* renamed from: c */
    public byte[] f52879c;

    /* renamed from: d */
    public int f52880d;

    /* renamed from: e */
    public int f52881e;

    public C12181n12(FileInputStream fileInputStream, Charset charset) {
        if (fileInputStream == null || charset == null) {
            throw null;
        }
        if (!charset.equals(AbstractC11155gl2.f45811a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f52877a = fileInputStream;
        this.f52878b = charset;
        this.f52879c = new byte[8192];
    }

    /* renamed from: c */
    public final String m32573c() {
        int i;
        synchronized (this.f52877a) {
            try {
                byte[] bArr = this.f52879c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f52880d >= this.f52881e) {
                    int read = this.f52877a.read(bArr, 0, bArr.length);
                    if (read == -1) {
                        throw new EOFException();
                    }
                    this.f52880d = 0;
                    this.f52881e = read;
                }
                for (int i2 = this.f52880d; i2 != this.f52881e; i2++) {
                    byte[] bArr2 = this.f52879c;
                    if (bArr2[i2] == 10) {
                        int i3 = this.f52880d;
                        if (i2 != i3) {
                            i = i2 - 1;
                            if (bArr2[i] == 13) {
                                String str = new String(bArr2, i3, i - i3, this.f52878b.name());
                                this.f52880d = i2 + 1;
                                return str;
                            }
                        }
                        i = i2;
                        String str2 = new String(bArr2, i3, i - i3, this.f52878b.name());
                        this.f52880d = i2 + 1;
                        return str2;
                    }
                }
                C12018m12 c12018m12 = new C12018m12(this, (this.f52881e - this.f52880d) + 80);
                while (true) {
                    byte[] bArr3 = this.f52879c;
                    int i4 = this.f52880d;
                    c12018m12.write(bArr3, i4, this.f52881e - i4);
                    this.f52881e = -1;
                    InputStream inputStream = this.f52877a;
                    byte[] bArr4 = this.f52879c;
                    int read2 = inputStream.read(bArr4, 0, bArr4.length);
                    if (read2 == -1) {
                        throw new EOFException();
                    }
                    this.f52880d = 0;
                    this.f52881e = read2;
                    for (int i5 = 0; i5 != this.f52881e; i5++) {
                        byte[] bArr5 = this.f52879c;
                        if (bArr5[i5] == 10) {
                            int i6 = this.f52880d;
                            if (i5 != i6) {
                                c12018m12.write(bArr5, i6, i5 - i6);
                            }
                            this.f52880d = i5 + 1;
                            return c12018m12.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f52877a) {
            try {
                if (this.f52879c != null) {
                    this.f52879c = null;
                    this.f52877a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
