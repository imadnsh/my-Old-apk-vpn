package p000;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class H71 {
    /* renamed from: a */
    public static final NetworkCapabilities m2974a(ConnectivityManager connectivityManager, Network network) {
        AbstractC10379bz0.m10865q(connectivityManager, "<this>");
        return connectivityManager.getNetworkCapabilities(network);
    }

    /* renamed from: b */
    public static final boolean m2975b(NetworkCapabilities networkCapabilities, int i) {
        AbstractC10379bz0.m10865q(networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(i);
    }

    /* renamed from: c */
    public static final void m2976c(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        AbstractC10379bz0.m10865q(connectivityManager, "<this>");
        AbstractC10379bz0.m10865q(networkCallback, "networkCallback");
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
