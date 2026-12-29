package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class H00 {

    /* renamed from: a */
    public final L00 f5421a;

    /* renamed from: b */
    public final byte[] f5422b;

    public H00(L00 l00, byte[] bArr) {
        if (l00 == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f5421a = l00;
        this.f5422b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H00)) {
            return false;
        }
        H00 h00 = (H00) obj;
        if (this.f5421a.equals(h00.f5421a)) {
            return Arrays.equals(this.f5422b, h00.f5422b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5421a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5422b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f5421a + ", bytes=[...]}";
    }
}
