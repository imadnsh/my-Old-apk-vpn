package p000;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Sx2 {

    /* renamed from: b */
    public static volatile Sx2 f14277b;

    /* renamed from: a */
    public Context f14278a;

    /* renamed from: a */
    public static long m6879a(Location location) {
        if (location == null) {
            return 0L;
        }
        return (location.getElapsedRealtimeNanos() != 0 ? TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos(), TimeUnit.NANOSECONDS) : System.currentTimeMillis() - location.getTime()) / 1000;
    }

    /* renamed from: e */
    public static Sx2 m6880e(Context context) {
        if (f14277b == null) {
            synchronized (Sx2.class) {
                Context applicationContext = context.getApplicationContext();
                Sx2 sx2 = new Sx2();
                sx2.f14278a = applicationContext;
                f14277b = sx2;
            }
        }
        return f14277b;
    }

    /* renamed from: b */
    public final Location m6881b() {
        Location m7432a;
        Context context = this.f14278a;
        Location location = null;
        if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        if (Sw2.m6824I(context) && (m7432a = Ur2.m7432a(context)) != null) {
            return m7432a;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        if (locationManager != null) {
            List<String> allProviders = locationManager.getAllProviders();
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = allProviders.iterator();
            while (it.hasNext()) {
                arrayList.add(locationManager.getLastKnownLocation(it.next()));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Location location2 = (Location) it2.next();
                if (location2 != null && (location == null || m6879a(location) > m6879a(location2))) {
                    location = location2;
                }
            }
            if (location != null && "fused".equals(location.getProvider())) {
                location.setTime(System.currentTimeMillis());
                location.setElapsedRealtimeNanos(0L);
            }
        }
        return location;
    }

    /* renamed from: c */
    public final Location m6882c(int i, int i2, long j, long j2) {
        Location m6883d;
        Context context = this.f14278a;
        if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
            return m6881b();
        }
        Location[] locationArr = {null, null};
        try {
            m6883d = m6883d(i, j2);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (m6883d != null) {
            return m6883d;
        }
        LocationRequest build = new LocationRequest.Builder(100L).setIntervalMillis(2000L).setDurationMillis(j).setMaxUpdateAgeMillis(j2).build();
        Ex2 ex2 = new Ex2(i, locationArr, i2);
        HandlerThread handlerThread = new HandlerThread("LocationManager");
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
        handlerThread.start();
        fusedLocationProviderClient.requestLocationUpdates(build, ex2, handlerThread.getLooper());
        for (int i3 = 0; i3 < j / 100 && locationArr[0] == null; i3++) {
            Sw2.m6848m(100L);
        }
        handlerThread.quit();
        fusedLocationProviderClient.removeLocationUpdates(ex2);
        Location location = locationArr[0];
        if (location == null && (location = locationArr[1]) == null) {
            location = m6883d(i2, j2);
        }
        if (Sw2.m6824I(context)) {
            if (location != null) {
                Ur2.m7439h(context, location);
            } else {
                Location m7432a = Ur2.m7432a(context);
                if (m7432a != null) {
                    return m7432a;
                }
            }
        }
        return location;
    }

    /* renamed from: d */
    public final Location m6883d(int i, long j) {
        Context context = this.f14278a;
        Location location = null;
        if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return null;
        }
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        if (locationManager != null) {
            List<String> allProviders = locationManager.getAllProviders();
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = allProviders.iterator();
            while (it.hasNext()) {
                arrayList.add(locationManager.getLastKnownLocation(it.next()));
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Location location2 = (Location) it2.next();
                if (location2 != null) {
                    long convert = location2.getElapsedRealtimeNanos() != 0 ? TimeUnit.MILLISECONDS.convert(SystemClock.elapsedRealtimeNanos() - location2.getElapsedRealtimeNanos(), TimeUnit.NANOSECONDS) : System.currentTimeMillis() - location2.getTime();
                    if (location2.getAccuracy() <= i && convert < j && (location == null || location.getAccuracy() > location2.getAccuracy())) {
                        location = location2;
                    }
                }
            }
        }
        return location;
    }
}
