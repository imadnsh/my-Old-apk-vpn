package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* renamed from: io.sentry.vendor.gson.stream.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7413c implements Closeable, Flushable {

    /* renamed from: i */
    public static final String[] f49468i = new String[128];

    /* renamed from: a */
    public final Writer f49469a;

    /* renamed from: b */
    public int[] f49470b;

    /* renamed from: c */
    public int f49471c;

    /* renamed from: d */
    public String f49472d;

    /* renamed from: e */
    public String f49473e;

    /* renamed from: f */
    public boolean f49474f;

    /* renamed from: g */
    public String f49475g;

    /* renamed from: h */
    public final boolean f49476h;

    static {
        for (int i = 0; i <= 31; i++) {
            f49468i[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f49468i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C7413c(Writer writer) {
        int[] iArr = new int[8];
        this.f49470b = iArr;
        this.f49471c = 0;
        if (iArr.length == 0) {
            this.f49470b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f49470b;
        int i = this.f49471c;
        this.f49471c = i + 1;
        iArr2[i] = 6;
        this.f49473e = ":";
        this.f49476h = true;
        this.f49469a = writer;
    }

    /* renamed from: A */
    public final void m31325A() {
        if (this.f49475g != null) {
            int m31330i = m31330i();
            if (m31330i == 5) {
                this.f49469a.write(44);
            } else if (m31330i != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m31328g();
            this.f49470b[this.f49471c - 1] = 4;
            m31331p(this.f49475g);
            this.f49475g = null;
        }
    }

    /* renamed from: c */
    public final void m31326c() {
        int m31330i = m31330i();
        if (m31330i == 1) {
            this.f49470b[this.f49471c - 1] = 2;
            m31328g();
            return;
        }
        Writer writer = this.f49469a;
        if (m31330i == 2) {
            writer.append(',');
            m31328g();
        } else {
            if (m31330i == 4) {
                writer.append((CharSequence) this.f49473e);
                this.f49470b[this.f49471c - 1] = 5;
                return;
            }
            if (m31330i != 6) {
                if (m31330i != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f49474f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f49470b[this.f49471c - 1] = 7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49469a.close();
        int i = this.f49471c;
        if (i > 1 || (i == 1 && this.f49470b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f49471c = 0;
    }

    /* renamed from: e */
    public final void m31327e(int i, int i2, char c) {
        int m31330i = m31330i();
        if (m31330i != i2 && m31330i != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f49475g != null) {
            throw new IllegalStateException("Dangling name: " + this.f49475g);
        }
        this.f49471c--;
        if (m31330i == i2) {
            m31328g();
        }
        this.f49469a.write(c);
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f49471c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f49469a.flush();
    }

    /* renamed from: g */
    public final void m31328g() {
        if (this.f49472d == null) {
            return;
        }
        Writer writer = this.f49469a;
        writer.write(10);
        int i = this.f49471c;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.f49472d);
        }
    }

    /* renamed from: h */
    public final void m31329h() {
        if (this.f49475g != null) {
            if (!this.f49476h) {
                this.f49475g = null;
                return;
            }
            m31325A();
        }
        m31326c();
        this.f49469a.write("null");
    }

    /* renamed from: i */
    public final int m31330i() {
        int i = this.f49471c;
        if (i != 0) {
            return this.f49470b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31331p(java.lang.String r8) {
        /*
            r7 = this;
            java.io.Writer r0 = r7.f49469a
            r1 = 34
            r0.write(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L3a
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1e
            java.lang.String[] r6 = io.sentry.vendor.gson.stream.C7413c.f49468i
            r5 = r6[r5]
            if (r5 != 0) goto L2b
            goto L37
        L1e:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L25
            java.lang.String r5 = "\\u2028"
            goto L2b
        L25:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L37
            java.lang.String r5 = "\\u2029"
        L2b:
            if (r4 >= r3) goto L32
            int r6 = r3 - r4
            r0.write(r8, r4, r6)
        L32:
            r0.write(r5)
            int r4 = r3 + 1
        L37:
            int r3 = r3 + 1
            goto Ld
        L3a:
            if (r4 >= r2) goto L40
            int r2 = r2 - r4
            r0.write(r8, r4, r2)
        L40:
            r0.write(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.gson.stream.C7413c.m31331p(java.lang.String):void");
    }
}
