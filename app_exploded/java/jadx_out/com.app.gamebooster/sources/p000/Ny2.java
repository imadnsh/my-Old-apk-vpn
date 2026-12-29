package p000;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ny2 implements InterfaceC13313tx2 {

    /* renamed from: a */
    public long f10550a;

    /* renamed from: b */
    public int f10551b;

    /* renamed from: c */
    public Location f10552c;

    /* renamed from: d */
    public LocationManager f10553d;

    /* renamed from: e */
    public Dh2 f10554e;

    /* renamed from: f */
    public Nw2 f10555f;

    /* renamed from: g */
    public Context f10556g;

    /* renamed from: h */
    public boolean f10557h;

    /* renamed from: i */
    public Jy2 f10558i;

    /* renamed from: c */
    public static void m5072c(Ny2 ny2, Context context, long j) {
        Executor mainExecutor;
        Executor mainExecutor2;
        Jy2 jy2 = ny2.f10558i;
        EDebug.m27038l("SCOldLocationManagerHelper::requestLocationManagerLocation()");
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        ny2.f10553d = locationManager;
        boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean isProviderEnabled2 = ny2.f10553d.isProviderEnabled("network");
        EDebug.m27038l("SCOldLocationManagerHelper:: isGPSEnabled -> " + isProviderEnabled + " | isNetworkEnabled -> " + isProviderEnabled2);
        try {
            if (!isProviderEnabled && !isProviderEnabled2) {
                throw new Exception("Disabled GPS and/or Network provides");
            }
            if (Build.VERSION.SDK_INT < 30) {
                ny2.f10553d.requestLocationUpdates("gps", j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, jy2, Looper.getMainLooper());
                ny2.f10553d.requestLocationUpdates("network", j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, jy2, Looper.getMainLooper());
                return;
            }
            LocationManager locationManager2 = ny2.f10553d;
            mainExecutor = context.getMainExecutor();
            locationManager2.requestLocationUpdates("gps", j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mainExecutor, jy2);
            LocationManager locationManager3 = ny2.f10553d;
            mainExecutor2 = context.getMainExecutor();
            locationManager3.requestLocationUpdates("network", j, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, mainExecutor2, jy2);
        } catch (Exception e) {
            EDebug.m27040l(e);
            Nw2 nw2 = ny2.f10555f;
            if (nw2 != null) {
                nw2.mo1236a("FATAL ERROR: " + e.getMessage());
            }
            Dh2 dh2 = ny2.f10554e;
            if (dh2 != null) {
                dh2.mo1236a("FATAL ERROR: " + e.getMessage());
            }
            ny2.mo5075a();
        }
    }

    /* renamed from: d */
    public static void m5073d(Ny2 ny2, Location location) {
        synchronized (ny2) {
            EDebug.m27038l("==== NEW LOCATION! ====");
            EDebug.m27038l("Location -> " + location);
            ny2.f10552c = location;
            Nw2 nw2 = ny2.f10555f;
            if (nw2 != null) {
                nw2.mo1250n(location);
            }
        }
    }

    /* renamed from: e */
    public static boolean m5074e(Location location, int i, long j) {
        if (location == null) {
            return false;
        }
        return location.getAccuracy() < ((float) i) && ((location.getElapsedRealtimeNanos() > 0L ? 1 : (location.getElapsedRealtimeNanos() == 0L ? 0 : -1)) != 0 ? TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos(), TimeUnit.NANOSECONDS) : System.currentTimeMillis() - location.getTime()) < j;
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5076a(long j, Nw2 nw2) {
        new Thread(new RunnableC10948fV1(this, nw2, j, 3)).start();
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: b */
    public final void mo5077b(Dh2 dh2) {
        EDebug.m27038l("SCOldLocationManagerHelper:requestOneTimeLocation()");
        this.f10554e = dh2;
        mo5076a(2000L, new CY1(this));
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5075a() {
        EDebug.m27038l("SCOldLocationManagerHelper:stopLocationUpdates()");
        this.f10554e = null;
        this.f10555f = null;
        this.f10557h = true;
        LocationManager locationManager = this.f10553d;
        if (locationManager != null) {
            locationManager.removeUpdates(this.f10558i);
        }
    }
}
