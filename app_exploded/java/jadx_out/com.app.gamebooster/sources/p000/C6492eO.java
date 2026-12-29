package p000;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* renamed from: eO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6492eO extends V81 {
    @Override // p000.V81
    /* renamed from: n */
    public final Signature[] mo7581n(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
