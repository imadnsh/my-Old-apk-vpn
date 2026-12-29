package p000;

import java.util.Arrays;

/* renamed from: a12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10061a12 {

    /* renamed from: a */
    public final String f19777a;

    /* renamed from: b */
    public final byte[] f19778b;

    public C10061a12(String str, byte[] bArr) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(bArr, "bytes");
        this.f19777a = str;
        this.f19778b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10061a12)) {
            return false;
        }
        C10061a12 c10061a12 = (C10061a12) obj;
        return AbstractC10379bz0.m10859k(this.f19777a, c10061a12.f19777a) && Arrays.equals(this.f19778b, c10061a12.f19778b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19778b) + (this.f19777a.hashCode() * 31);
    }

    public final String toString() {
        return "StoredLogFile(id=" + this.f19777a + ", bytes=" + Arrays.toString(this.f19778b) + ')';
    }
}
