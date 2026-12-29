package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ɜ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3972 {

    /* renamed from: ﾇ */
    public final byte[] f31334;

    /* renamed from: ﾒ */
    public final byte[] f31335;

    public C3972(byte[] bArr, byte[] bArr2) {
        this.f31335 = bArr;
        this.f31334 = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3972)) {
            return false;
        }
        C3972 c3972 = (C3972) obj;
        return Arrays.equals(this.f31335, c3972.f31335) && Arrays.equals(this.f31334, c3972.f31334);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31334) + (Arrays.hashCode(this.f31335) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("E2pVWljY60Q6UVhGZdzwVy1qT1ZD3O1AHX9EfUzJ/FZr\n", "Vho9PzW9mSU=\n") + Arrays.toString(this.f31335) + StringFog.decrypt("bR17dlzy1UYKWHJBR+rZVnw=\n", "QT0LAz6evCU=\n") + Arrays.toString(this.f31334) + '}';
    }
}
