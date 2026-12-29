package p000;

import android.location.LocationManager;
import android.os.Build;
import java.util.WeakHashMap;

/* renamed from: aR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10123aR0 {
    static {
        new WeakHashMap();
    }

    /* renamed from: a */
    public static boolean m9268a(LocationManager locationManager) {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC7595lF.m32181q(locationManager) : locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }
}
