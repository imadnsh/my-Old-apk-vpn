package p000;

import com.vungle.ads.internal.protos.Sdk;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: t2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC8142t2 {

    /* renamed from: a */
    public static final int[] f57514a = {1, 2, 3, 6};

    /* renamed from: b */
    public static final int[] f57515b = {48000, 44100, 32000};

    /* renamed from: c */
    public static final int[] f57516c = {24000, 22050, 16000};

    /* renamed from: d */
    public static final int[] f57517d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e */
    public static final int[] f57518e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};

    /* renamed from: f */
    public static final int[] f57519f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, TelnetCommand.BREAK, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: a */
    public static int m34548a(int i, int i2) {
        int i3 = i2 / 2;
        if (i < 0 || i >= 3 || i2 < 0 || i3 >= 19) {
            return -1;
        }
        int i4 = f57515b[i];
        if (i4 == 44100) {
            return ((i2 % 2) + f57519f[i3]) * 2;
        }
        int i5 = f57518e[i3];
        return i4 == 32000 ? i5 * 6 : i5 * 4;
    }
}
