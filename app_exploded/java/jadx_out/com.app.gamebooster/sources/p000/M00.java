package p000;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class M00 {

    /* renamed from: a */
    public final byte[] f9098a;

    /* renamed from: b */
    public final String f9099b;

    /* renamed from: c */
    public final byte[] f9100c;

    public M00(byte[] bArr, String str, byte[] bArr2) {
        this.f9098a = bArr;
        this.f9099b = str;
        this.f9100c = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M00)) {
            return false;
        }
        M00 m00 = (M00) obj;
        return Arrays.equals(this.f9098a, m00.f9098a) && this.f9099b.contentEquals(m00.f9099b) && Arrays.equals(this.f9100c, m00.f9100c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(Arrays.hashCode(this.f9098a)), this.f9099b, Integer.valueOf(Arrays.hashCode(this.f9100c)));
    }

    public final String toString() {
        return AbstractC8323vk.m35202m("EncryptedTopic { ", "EncryptedTopic=" + E12.m1723j0(this.f9098a) + ", KeyIdentifier=" + this.f9099b + ", EncapsulatedKey=" + E12.m1723j0(this.f9100c) + " }");
    }
}
