package io.sentry.android.core;

import java.io.BufferedInputStream;
import java.io.InputStream;
import p000.C11437iV1;

/* renamed from: io.sentry.android.core.i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6959i0 extends InputStream {

    /* renamed from: a */
    public final BufferedInputStream f47974a;

    /* renamed from: b */
    public long f47975b;

    public C6959i0(BufferedInputStream bufferedInputStream, int i) {
        this.f47974a = bufferedInputStream;
        this.f47975b = i;
    }

    @Override // java.io.InputStream
    public final int available() {
        return Math.min(this.f47974a.available(), (int) this.f47975b);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C11437iV1.m30294p(this.f47974a, this.f47975b);
        this.f47975b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f47975b <= 0) {
            return -1;
        }
        int read = this.f47974a.read();
        if (read != -1) {
            this.f47975b--;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        long skip = this.f47974a.skip(Math.min(j, this.f47975b));
        this.f47975b -= skip;
        return skip;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        long j = this.f47975b;
        if (j <= 0) {
            return -1;
        }
        int read = this.f47974a.read(bArr, i, Math.min(i2, (int) j));
        if (read > 0) {
            this.f47975b -= read;
        }
        return read;
    }
}
