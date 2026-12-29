package p000;

import android.net.ConnectivityManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class J71 {
    /* renamed from: a */
    public static final void m3743a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        AbstractC10379bz0.m10865q(connectivityManager, "<this>");
        AbstractC10379bz0.m10865q(networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
