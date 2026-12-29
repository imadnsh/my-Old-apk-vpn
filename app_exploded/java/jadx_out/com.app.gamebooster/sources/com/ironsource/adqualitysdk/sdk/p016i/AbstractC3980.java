package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ɬ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC3980 {
    /* renamed from: ﾇ */
    public static byte[] m20603(byte[] bArr) {
        int read;
        if (bArr.length == 0) {
            return bArr;
        }
        if (bArr.length < 4) {
            throw new IOException(StringFog.decrypt("mcBTadklTzmS1Vt92SFBL97JUnaLIQ40kZpZeIsnV2CfmlZ8lzJaKN7OSHiQOUsy\n", "/ro6GflVLkA=\n"));
        }
        int length = bArr.length;
        long j = (bArr[length - 4] & 255) | ((bArr[length - 3] & 255) << 8) | ((bArr[length - 2] & 255) << 16) | ((255 & bArr[length - 1]) << 24);
        if (j > 67108864) {
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("sz+ylIkuB/WzMbPE3TAD8rggqcTALxL3tTCojcsuB6H0\n", "1EXb5KlCYps=\n"));
            sb.append(j);
            throw new IOException(AbstractC4697.m20998("e9+wTbd1\n", "W73JOdIG/hk=\n", sb));
        }
        int i = (int) j;
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        try {
            byte[] bArr2 = new byte[i];
            int i2 = 0;
            while (i2 < i && (read = gZIPInputStream.read(bArr2, i2, i - i2)) != -1) {
                i2 += read;
            }
            if (i2 >= i && gZIPInputStream.read() == -1) {
                gZIPInputStream.close();
                return bArr2;
            }
            throw new IOException(StringFog.decrypt("dUUi4gLIHsJ+UCr2AtwQ3mEfJf1WmBLaZlwjskvMDJt+WiX1VtBfz2BeIv5Hyl+T\n", "Ej9LkiK4f7s=\n") + i2 + StringFog.decrypt("elIbYw==\n", "Wj19QzzDN7Q=\n") + i + StringFog.decrypt("wbKzbRO83g==\n", "4dDKGXbP9yI=\n"));
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: ﾒ */
    public static byte[] m20604(byte[] bArr) {
        if (bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
