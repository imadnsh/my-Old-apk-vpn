package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ṟ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4595 {

    /* renamed from: ﾒ */
    public final byte[] f33495;

    public C4595(byte[] bArr) {
        if (bArr.length == 65) {
            if (bArr[0] != 4) {
                throw new IllegalArgumentException(StringFog.decrypt("CMb9dvYF/vA9yr936hWquyvH/mjrRqnyLNu/KudW6rtwxvF58Auu6T3A7H/7Rq70Md3rMw==\n", "WLOfGp9m3ps=\n"));
            }
            this.f33495 = Arrays.copyOf(bArr, bArr.length);
        } else {
            throw new IllegalArgumentException(StringFog.decrypt("3ADIxEGGst7pDIrFXZbmle4Qip4dxfDM+BDZiACQ/NbjGNraTZbh0OhV+e1r1LuZrBLF3Ag=\n", "jHWqqCjlkrU=\n") + Integer.valueOf(bArr.length));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4595)) {
            return false;
        }
        C4595 c4595 = (C4595) obj;
        c4595.getClass();
        return Arrays.equals(this.f33495, c4595.f33495);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f33495) + 31;
    }

    public final String toString() {
        return StringFog.decrypt("IEVKU8jDVfUOWXpkkA==\n", "ayAzAK23Lp4=\n") + 1 + StringFog.decrypt("swnzYZiZmwTUTPpWg4GXFKI=\n", "nymDFPr18mc=\n") + Arrays.toString(this.f33495) + '}';
    }

    /* renamed from: ﾒ */
    public final byte[] m20889() {
        byte[] bArr = this.f33495;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* renamed from: ﾒ */
    public static C4595 m20888(String str) {
        if (str.startsWith(StringFog.decrypt("FxE=\n", "J2kyAS35GnU=\n")) || str.startsWith(StringFog.decrypt("auk=\n", "WrHslWbzdrc=\n"))) {
            str = str.substring(2);
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException(StringFog.decrypt("1o7D9YESeK/wjJu4hxV+5vaKzbDSA3yj8MvXsJwBfq4=\n", "nuu71fJmCsY=\n"));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return new C4595(bArr);
    }
}
