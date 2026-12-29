package p000;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I20 extends InputStream {

    /* renamed from: c */
    public static final ArrayDeque f6159c;

    /* renamed from: a */
    public C12547pE1 f6160a;

    /* renamed from: b */
    public IOException f6161b;

    static {
        char[] cArr = AbstractC10992fl2.f45181a;
        f6159c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f6160a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6160a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f6160a.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f6160a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        try {
            return this.f6160a.read();
        } catch (IOException e) {
            this.f6161b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f6160a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        try {
            return this.f6160a.skip(j);
        } catch (IOException e) {
            this.f6161b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        try {
            return this.f6160a.read(bArr);
        } catch (IOException e) {
            this.f6161b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        try {
            return this.f6160a.read(bArr, i, i2);
        } catch (IOException e) {
            this.f6161b = e;
            throw e;
        }
    }
}
