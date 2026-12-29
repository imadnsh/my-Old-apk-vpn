package p000;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* renamed from: p81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12530p81 {

    /* renamed from: a */
    public static final String f54601a;

    static {
        String m35990l = C13996y80.m35990l("NetworkStateTracker");
        AbstractC10379bz0.m10864p(m35990l, "tagWithPrefix(\"NetworkStateTracker\")");
        f54601a = m35990l;
    }

    /* renamed from: a */
    public static final C12201n81 m33147a(ConnectivityManager connectivityManager) {
        boolean z;
        NetworkCapabilities m2974a;
        AbstractC10379bz0.m10865q(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            m2974a = H71.m2974a(connectivityManager, I71.m3432a(connectivityManager));
        } catch (SecurityException e) {
            C13996y80.m35989h().m35993g(f54601a, "Unable to validate active network", e);
        }
        if (m2974a != null) {
            z = H71.m2975b(m2974a, 16);
            return new C12201n81(z2, z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
        }
        z = false;
        return new C12201n81(z2, z, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
    }
}
