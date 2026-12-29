package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʄ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3990 {

    /* renamed from: ﾒ */
    public final byte[] f31354;

    public C3990(byte[] bArr) {
        this.f31354 = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3990) {
            return Arrays.equals(this.f31354, ((C3990) obj).f31354);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31354);
    }

    public final String toString() {
        return StringFog.decrypt("HYETN4Yb2OMwkAkwvQ7D8y6QFyugKcLiNLATNOk=\n", "XORyU9R+q5Y=\n") + Arrays.toString(this.f31354) + '}';
    }
}
