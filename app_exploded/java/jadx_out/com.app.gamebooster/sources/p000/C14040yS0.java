package p000;

import android.util.Log;
import java.io.Writer;

/* renamed from: yS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14040yS0 extends Writer {

    /* renamed from: b */
    public final StringBuilder f61151b = new StringBuilder(128);

    /* renamed from: a */
    public final String f61150a = "FragmentManager";

    /* renamed from: c */
    public final void m36095c() {
        StringBuilder sb = this.f61151b;
        if (sb.length() > 0) {
            Log.d(this.f61150a, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m36095c();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m36095c();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m36095c();
            } else {
                this.f61151b.append(c);
            }
        }
    }
}
