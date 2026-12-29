package p000;

import android.app.KeyguardManager;
import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class XG0 {
    /* renamed from: a */
    public static KeyguardManager m8175a(Context context) {
        return (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    /* renamed from: b */
    public static boolean m8176b(KeyguardManager keyguardManager) {
        return keyguardManager.isDeviceSecure();
    }
}
