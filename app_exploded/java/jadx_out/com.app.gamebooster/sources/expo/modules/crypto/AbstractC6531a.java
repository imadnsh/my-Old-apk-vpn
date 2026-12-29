package expo.modules.crypto;

import expo.modules.crypto.DigestOptions;

/* renamed from: expo.modules.crypto.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract /* synthetic */ class AbstractC6531a {

    /* renamed from: a */
    public static final /* synthetic */ int[] f44499a;

    static {
        int[] iArr = new int[DigestOptions.Encoding.values().length];
        try {
            iArr[DigestOptions.Encoding.BASE64.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DigestOptions.Encoding.HEX.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f44499a = iArr;
    }
}
