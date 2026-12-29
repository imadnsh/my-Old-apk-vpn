package p000;

import android.system.ErrnoException;
import android.system.OsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class R60 {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m6199b(Throwable th) {
        return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
    }
}
