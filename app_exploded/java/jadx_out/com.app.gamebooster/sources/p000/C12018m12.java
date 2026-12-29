package p000;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: m12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12018m12 extends ByteArrayOutputStream {

    /* renamed from: a */
    public final /* synthetic */ C12181n12 f52030a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12018m12(C12181n12 c12181n12, int i) {
        super(i);
        this.f52030a = c12181n12;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
            i--;
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.f52030a.f52878b.name());
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
