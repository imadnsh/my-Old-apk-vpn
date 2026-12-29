package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;
import com.speedchecker.android.sdk.BroadcastReceivers.GeofenceBroadcastReceiver;
import com.speedchecker.android.sdk.Models.SimpleLocation;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: iz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11523iz2 {

    /* renamed from: e */
    public static final float f49675e = (float) (Math.sqrt(2.0d) * 50.0d);

    /* renamed from: a */
    public GeofencingClient f49676a;

    /* renamed from: c */
    public final Context f49678c;

    /* renamed from: b */
    public PendingIntent f49677b = null;

    /* renamed from: d */
    public final C9696Ti0 f49679d = new C9696Ti0();

    public C11523iz2(Context context) {
        this.f49678c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static Geofence m31390a(Location location, float f, String str) {
        return new Geofence.Builder().setRequestId(str).setCircularRegion(location.getLatitude(), location.getLongitude(), f).setNotificationResponsiveness(5000).setExpirationDuration(-1L).setTransitionTypes(7).setLoiteringDelay(180000).build();
    }

    /* renamed from: b */
    public final void m31391b() {
        Context context = this.f49678c;
        this.f49676a = LocationServices.getGeofencingClient(context);
        Location m6881b = Sx2.m6880e(context).m6881b();
        if (m6881b != null) {
            m31395f(m6881b);
            if (m31393d() == null) {
                EDebug.m27038l("GeofenceHelper::requestLocationAndRegisterGeofence: register BIG geofence");
                m31394e(m6881b);
            }
        }
    }

    /* renamed from: c */
    public final void m31392c(Location location) {
        if (location == null) {
            m31391b();
            return;
        }
        this.f49676a = LocationServices.getGeofencingClient(this.f49678c);
        if (m31393d() == null) {
            EDebug.m27038l("GeofenceHelper::addGeofence: register BIG geofence");
            m31394e(location);
        }
        m31395f(location);
    }

    /* renamed from: d */
    public final Location m31393d() {
        Dz2 m1692h = Dz2.m1692h(this.f49678c);
        m1692h.getClass();
        EDebug.m27038l("PREF:getBigTestAreaLocationsJson");
        String m1701i = m1692h.m1701i("TEST_BIG_AREA_LOCATION_JSON", null);
        if (m1701i != null) {
            return ((SimpleLocation) this.f49679d.m7074d(m1701i, SimpleLocation.class)).generateLocation();
        }
        EDebug.m27038l("GeofenceHelper::setBigTestAreaLocationsJson == NULL");
        return null;
    }

    /* renamed from: e */
    public final void m31394e(Location location) {
        if (AbstractC6490eM.m29076n(this.f49678c, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        GeofencingClient geofencingClient = this.f49676a;
        Geofence m31390a = m31390a(location, 100000.0f, "BigArea");
        GeofencingRequest.Builder builder = new GeofencingRequest.Builder();
        builder.addGeofence(m31390a);
        GeofencingRequest build = builder.build();
        PendingIntent pendingIntent = this.f49677b;
        if (pendingIntent == null) {
            Context context = this.f49678c;
            pendingIntent = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) GeofenceBroadcastReceiver.class), 167772160);
            this.f49677b = pendingIntent;
        }
        geofencingClient.addGeofences(build, pendingIntent).addOnSuccessListener(new Ty2(this, location, 0)).addOnFailureListener(new C9701Tk1(11));
    }

    /* renamed from: f */
    public final void m31395f(Location location) {
        Context context = this.f49678c;
        try {
            if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                return;
            }
            Dz2 m1692h = Dz2.m1692h(context);
            m1692h.getClass();
            EDebug.m27038l("PREF:getTestFirstLocationsJson");
            String m1701i = m1692h.m1701i("TEST_FIRST_LOCATIONS_JSON", null);
            int i = 1;
            if (m1701i != null) {
                Location generateLocation = ((SimpleLocation) this.f49679d.m7074d(m1701i, SimpleLocation.class)).generateLocation();
                double latitude = generateLocation.getLatitude();
                long[] jArr = {Math.round(((location.getLatitude() - latitude) / 57.29577951308232d) * 6378137.0d), Math.round(((location.getLongitude() - generateLocation.getLongitude()) / (57.29577951308232d / Math.cos((latitude * 3.141592653589793d) / 180.0d))) * 6378137.0d)};
                long j = jArr[0];
                boolean z = j < 0;
                boolean z2 = jArr[1] < 0;
                jArr[0] = Math.abs(j) + 50;
                long abs = Math.abs(jArr[1]) + 50;
                jArr[1] = abs;
                if (z) {
                    jArr[0] = jArr[0] * (-1);
                }
                if (z2) {
                    jArr[1] = abs * (-1);
                }
                int i2 = (int) (jArr[0] / 100);
                int i3 = (int) (jArr[1] / 100);
                double latitude2 = generateLocation.getLatitude();
                double[] dArr = {((((i2 * 100) * 1.0d) / 6378137.0d) * 57.29577951308232d) + latitude2, (((((i3 * 100) * 1.0d) / 6378137.0d) * 57.29577951308232d) / Math.cos((latitude2 * 3.141592653589793d) / 180.0d)) + generateLocation.getLongitude()};
                location.setLatitude(dArr[0]);
                location.setLongitude(dArr[1]);
            }
            GeofencingClient geofencingClient = this.f49676a;
            Geofence m31390a = m31390a(location, f49675e, "MainArea");
            GeofencingRequest.Builder builder = new GeofencingRequest.Builder();
            builder.addGeofence(m31390a);
            GeofencingRequest build = builder.build();
            PendingIntent pendingIntent = this.f49677b;
            if (pendingIntent == null) {
                pendingIntent = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) GeofenceBroadcastReceiver.class), 167772160);
                this.f49677b = pendingIntent;
            }
            geofencingClient.addGeofences(build, pendingIntent).addOnSuccessListener(new Ty2(this, location, i)).addOnFailureListener(new C10084a91());
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }
}
