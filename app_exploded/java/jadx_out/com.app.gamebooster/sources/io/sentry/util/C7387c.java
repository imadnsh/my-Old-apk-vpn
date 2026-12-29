package io.sentry.util;

import java.io.Writer;

/* renamed from: io.sentry.util.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7387c extends Writer {

    /* renamed from: a */
    public long f49415a = 0;

    /* renamed from: c */
    public static int m31286c(char c) {
        if (c <= 127) {
            return 1;
        }
        return (c > 2047 && !Character.isSurrogate(c)) ? 3 : 2;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            this.f49415a += m31286c(cArr[i3]);
        }
    }

    @Override // java.io.Writer
    public final void write(int i) {
        this.f49415a += m31286c((char) i);
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            this.f49415a += m31286c(str.charAt(i3));
        }
    }
}
