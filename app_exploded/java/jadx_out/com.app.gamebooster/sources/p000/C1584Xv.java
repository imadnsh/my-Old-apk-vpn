package p000;

import com.vungle.ads.internal.protos.Sdk;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Xv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1584Xv {

    /* renamed from: a */
    public static final char[] f18109a = new char[Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE];

    /* renamed from: b */
    public static final byte[] f18110b = new byte[126];

    static {
        for (int i = 0; i < 32; i++) {
        }
        m8304a(8, 'b');
        m8304a(9, 't');
        m8304a(10, 'n');
        m8304a(12, 'f');
        m8304a(13, 'r');
        m8304a(47, IOUtils.DIR_SEPARATOR_UNIX);
        m8304a(34, '\"');
        m8304a(92, IOUtils.DIR_SEPARATOR_WINDOWS);
        byte[] bArr = f18110b;
        for (int i2 = 0; i2 < 33; i2++) {
            bArr[i2] = Byte.MAX_VALUE;
        }
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }

    /* renamed from: a */
    public static void m8304a(int i, char c) {
        if (c != 'u') {
            f18109a[c] = (char) i;
        }
    }
}
