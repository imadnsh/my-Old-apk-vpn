package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﹱ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4782 {

    /* renamed from: ﾒ */
    public static final /* synthetic */ int f34207 = 0;

    static {
        StringFog.decrypt("SZbw6+cuBphknfDr+Bg5lmuY9O/5LxiWdorS7uocAJJ3\n", "BfmTiotsdPc=\n");
    }

    /* renamed from: ﾒ */
    public static Object m21021(Context context) {
        Class<?> cls;
        try {
            String decrypt = StringFog.decrypt("5AwzNQdV7LSrDjgkCVDqvuoDMyQJT/yh5Aw2IA1Opq/qDCMiBkimgOoBNisqTuet4QE2NBxx6aLk\nBTI1\n", "hWJXR2g8iMw=\n");
            String str = AbstractC4492.f33021;
            try {
                cls = Class.forName(decrypt);
            } catch (Throwable unused) {
                cls = null;
            }
            return AbstractC4492.m20864(cls, StringFog.decrypt("6SCKlvLmqDHgJps=\n", "jkX+35yV3FA=\n"), Arrays.asList(context)).invoke(null, context);
        } catch (IllegalAccessException | InvocationTargetException unused2) {
            return null;
        }
    }
}
