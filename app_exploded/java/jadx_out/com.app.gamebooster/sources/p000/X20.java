package p000;

import android.media.MediaDataSource;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class X20 extends MediaDataSource {

    /* renamed from: a */
    public long f17370a;

    /* renamed from: b */
    public final /* synthetic */ C10391c30 f17371b;

    public X20(C10391c30 c10391c30) {
        this.f17371b = c10391c30;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.f17370a;
            C10391c30 c10391c30 = this.f17371b;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + c10391c30.f18212a.available()) {
                    return -1;
                }
                c10391c30.m10940e(j);
                this.f17370a = j;
            }
            if (i2 > c10391c30.f18212a.available()) {
                i2 = c10391c30.f18212a.available();
            }
            int read = c10391c30.read(bArr, i, i2);
            if (read >= 0) {
                this.f17370a += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f17370a = -1L;
        return -1;
    }
}
