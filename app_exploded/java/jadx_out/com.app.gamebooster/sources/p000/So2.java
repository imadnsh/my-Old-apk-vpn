package p000;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class So2 extends ByteArrayOutputStream {
    public So2(byte[] bArr) {
        super(0);
        ((ByteArrayOutputStream) this).buf = bArr;
    }

    /* renamed from: c */
    public final ByteBuffer m6787c(int i) {
        byte[] bArr = ((ByteArrayOutputStream) this).buf;
        if (bArr.length < i) {
            int length = bArr.length << 1;
            if (length - i < 0) {
                length = i;
            }
            if (length - 2147483639 > 0) {
                if (i < 0) {
                    throw new OutOfMemoryError();
                }
                length = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            ((ByteArrayOutputStream) this).buf = Arrays.copyOf(bArr, length);
        }
        return ByteBuffer.wrap(((ByteArrayOutputStream) this).buf);
    }

    /* renamed from: e */
    public final byte[] m6788e() {
        return ((ByteArrayOutputStream) this).buf;
    }

    /* renamed from: g */
    public final void m6789g(int i) {
        ((ByteArrayOutputStream) this).count = i;
    }
}
