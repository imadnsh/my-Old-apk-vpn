package p000;

import java.io.InputStream;

/* renamed from: c30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10391c30 extends Y20 {
    public C10391c30(byte[] bArr) {
        super(bArr);
        this.f18212a.mark(Integer.MAX_VALUE);
    }

    /* renamed from: e */
    public final void m10940e(long j) {
        int i = this.f18214c;
        if (i > j) {
            this.f18214c = 0;
            this.f18212a.reset();
        } else {
            j -= i;
        }
        m8380c((int) j);
    }

    public C10391c30(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f18212a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
