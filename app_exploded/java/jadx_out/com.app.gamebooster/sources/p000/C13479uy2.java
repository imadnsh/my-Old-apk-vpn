package p000;

import android.content.Context;
import android.location.Location;
import android.os.HandlerThread;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.Task;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: uy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13479uy2 implements InterfaceC13313tx2 {

    /* renamed from: a */
    public long f58761a;

    /* renamed from: b */
    public int f58762b;

    /* renamed from: c */
    public Location f58763c;

    /* renamed from: d */
    public FusedLocationProviderClient f58764d;

    /* renamed from: e */
    public Dh2 f58765e;

    /* renamed from: f */
    public Nw2 f58766f;

    /* renamed from: g */
    public Context f58767g;

    /* renamed from: h */
    public HandlerThread f58768h;

    /* renamed from: i */
    public boolean f58769i;

    /* renamed from: j */
    public C11194gy2 f58770j;

    /* renamed from: d */
    public static void m35018d(C13479uy2 c13479uy2, Context context, long j) {
        int i = !Sw2.m6824I(context) ? 100 : 102;
        EDebug.m27038l("SCLocationHelper::startWithFusedLocationMethod: priority -> ".concat(i == 100 ? "PRIORITY_HIGH_ACCURACY" : "PRIORITY_BALANCED_POWER_ACCURACY"));
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setInterval(j).setFastestInterval(j).setPriority(i);
        LocationRequest locationRequest2 = new LocationRequest();
        locationRequest2.setPriority(102);
        Task<LocationSettingsResponse> checkLocationSettings = LocationServices.getSettingsClient(context).checkLocationSettings(new LocationSettingsRequest.Builder().addLocationRequest(locationRequest2).build());
        int i2 = 0;
        while (!checkLocationSettings.isComplete()) {
            EDebug.m27038l("SCLocationHelper::startWithFusedLocationMethod(): LocationSettings task is working...");
            Sw2.m6848m(1000L);
            i2++;
            if (i2 <= 5) {
            }
        }
        try {
            if (checkLocationSettings.isComplete()) {
                checkLocationSettings.getResult(ApiException.class);
                EDebug.m27038l("SCLocationHelper::startWithFusedLocationMethod(): All location settings are satisfied.");
            } else {
                EDebug.m27038l("@ SCLocationHelper::startWithFusedLocationMethod(): Task not complete. Can't get device settings but let's try to get location...");
            }
            try {
                HandlerThread handlerThread = new HandlerThread("SDK_location_helper_request_thread");
                c13479uy2.f58768h = handlerThread;
                handlerThread.start();
                FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
                c13479uy2.f58764d = fusedLocationProviderClient;
                fusedLocationProviderClient.requestLocationUpdates(locationRequest, c13479uy2.f58770j, c13479uy2.f58768h.getLooper());
            } catch (Throwable th) {
                EDebug.m27040l(new Exception(th));
            }
        } catch (ApiException e) {
            int statusCode = e.getStatusCode();
            if (statusCode == 6) {
                EDebug.m27038l("@ SCLocationHelper::startWithFusedLocationMethod(): Location settings are not satisfied. But could be fixed");
                Nw2 nw2 = c13479uy2.f58766f;
                if (nw2 != null) {
                    nw2.mo1236a("Location settings are not satisfied. But could be fixed");
                }
            } else if (statusCode == 8502) {
                EDebug.m27038l("@ SCLocationHelper::startWithFusedLocationMethod(): Location settings are not satisfied. We have no way to fix this");
                Nw2 nw22 = c13479uy2.f58766f;
                if (nw22 != null) {
                    nw22.mo1236a("Location settings are not satisfied. We have no way to fix this");
                }
            }
            c13479uy2.mo5075a();
        } catch (Exception e2) {
            EDebug.m27040l(e2);
            Nw2 nw23 = c13479uy2.f58766f;
            if (nw23 != null) {
                nw23.mo1236a("FATAL ERROR: " + e2.getMessage());
            }
            c13479uy2.mo5075a();
        }
    }

    /* renamed from: e */
    public static void m35019e(C13479uy2 c13479uy2, Location location) {
        synchronized (c13479uy2) {
            Dz2.m1692h(c13479uy2.f58767g).m1702k(location);
            EDebug.m27038l("==== NEW LOCATION! ====");
            EDebug.m27038l("Location -> " + location);
            new Thread(new RunnableC11357hy2(c13479uy2, false, location, 1)).start();
            c13479uy2.f58763c = location;
            Nw2 nw2 = c13479uy2.f58766f;
            if (nw2 != null) {
                nw2.mo1250n(location);
            }
        }
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5076a(long j, Nw2 nw2) {
        new Thread(new RunnableC10948fV1(this, nw2, j, 2)).start();
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: b */
    public final void mo5077b(Dh2 dh2) {
        EDebug.m27038l("SCLocationHelper:requestOneTimeLocation()");
        this.f58765e = dh2;
        mo5076a(2000L, new Q22(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.location.Location m35020c(android.content.Context r9) {
        /*
            r8 = this;
            Dz2 r9 = p000.Dz2.m1692h(r9)
            r9.getClass()
            r0 = 0
            java.lang.String r1 = "SPROBE_LOCATION_LAT_KEY"
            java.lang.String r1 = r9.m1701i(r1, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "SPROBE_LOCATION_LON_KEY"
            java.lang.String r2 = r9.m1701i(r2, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "SPROBE_LOCATION_ACC_KEY"
            java.lang.String r3 = r9.m1701i(r3, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = "SPROBE_LOCATION_PROVIDER_KEY"
            java.lang.String r4 = r9.m1701i(r4, r0)     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "SPROBE_LOCATION_TIME_KEY"
            java.lang.String r9 = r9.m1701i(r5, r0)     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L55
            if (r2 == 0) goto L55
            if (r3 == 0) goto L55
            if (r4 == 0) goto L55
            if (r9 != 0) goto L31
            goto L55
        L31:
            android.location.Location r5 = new android.location.Location     // Catch: java.lang.Throwable -> L53
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L53
            double r6 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Throwable -> L53
            r5.setLatitude(r6)     // Catch: java.lang.Throwable -> L53
            double r1 = java.lang.Double.parseDouble(r2)     // Catch: java.lang.Throwable -> L53
            r5.setLongitude(r1)     // Catch: java.lang.Throwable -> L53
            float r1 = java.lang.Float.parseFloat(r3)     // Catch: java.lang.Throwable -> L53
            r5.setAccuracy(r1)     // Catch: java.lang.Throwable -> L53
            long r1 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> L53
            r5.setTime(r1)     // Catch: java.lang.Throwable -> L53
            goto L5b
        L53:
            r9 = move-exception
            goto L57
        L55:
            r5 = r0
            goto L5b
        L57:
            p000.Dz2.m1694l(r9)
            goto L55
        L5b:
            int r9 = r8.f58762b
            long r1 = r8.f58761a
            boolean r9 = p000.Ur2.m7436e(r5, r9, r1)
            if (r9 != 0) goto L66
            goto L67
        L66:
            r0 = r5
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13479uy2.m35020c(android.content.Context):android.location.Location");
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5075a() {
        EDebug.m27038l("SCLocationHelper:stopLocationUpdates()");
        this.f58765e = null;
        this.f58766f = null;
        this.f58769i = true;
        HandlerThread handlerThread = this.f58768h;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        FusedLocationProviderClient fusedLocationProviderClient = this.f58764d;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this.f58770j);
        }
    }
}
