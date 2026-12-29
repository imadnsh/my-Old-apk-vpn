package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.nio.charset.Charset;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.וּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4724 {

    /* renamed from: ﾒ */
    public static final Charset f33939 = Charset.forName(StringFog.decrypt("XhglWSI=\n", "C0xjdBorAMo=\n"));

    /* renamed from: ﾒ */
    public static byte[] m21000(byte[] bArr, C4736 c4736, C4640 c4640) {
        if (bArr.length < 29) {
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("/6me+G6aJX2NuILnIYc+d9+416g=\n", "rcztiAH0Vhg=\n"));
            sb.append(bArr.length);
            throw new IllegalArgumentException(AbstractC4697.m20998("ylXMm3O+\n", "6je17xbNkxM=\n", sb));
        }
        int i = (bArr[0] & 255) + 1;
        if (i > bArr.length) {
            throw new IllegalArgumentException(StringFog.decrypt("mXybiark7bHrbZqMq+n/oK59yJixqvC7pXqN\n", "yxno+cWKntQ=\n"));
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 1, i);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i, bArr.length);
        if (copyOfRange2.length < 16) {
            throw new IllegalArgumentException(StringFog.decrypt("gLVPLDoHu0rypE4pOwqpW7e0HD0hSatGorhZLiEMsFs=\n", "0tA8XFVpyC8=\n"));
        }
        c4640.getClass();
        byte[] bArr2 = C4640.f33632;
        byte[] bArr3 = new byte[bArr2.length + 3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        bArr3[bArr2.length] = (byte) 0;
        bArr3[bArr2.length + 1] = (byte) 1;
        bArr3[bArr2.length + 2] = (byte) 2;
        return c4640.m20944(c4640.m20943(c4736.f34049, copyOfRange, bArr3), copyOfRange, copyOfRange2, c4736.f34050.getBytes(f33939));
    }
}
