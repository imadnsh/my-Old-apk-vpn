package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* renamed from: kf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7549kf extends AbstractC0595J2 {

    /* renamed from: c */
    public final /* synthetic */ int f51050c = 0;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C7823of f51051d;

    /* renamed from: e */
    public final Object f51052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7549kf(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of, C12555pI1 c12555pI1) {
        super(layoutInflaterFactory2C7823of);
        this.f51051d = layoutInflaterFactory2C7823of;
        this.f51052e = c12555pI1;
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: d */
    public final IntentFilter mo3726d() {
        switch (this.f51050c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: f */
    public final int mo3728f() {
        Location location;
        boolean z;
        long j;
        Location location2;
        switch (this.f51050c) {
            case 0:
                return AbstractC6511ef.m29164a((PowerManager) this.f51052e) ? 2 : 1;
            default:
                C12555pI1 c12555pI1 = (C12555pI1) this.f51052e;
                W22 w22 = (W22) c12555pI1.f54708d;
                LocationManager locationManager = (LocationManager) c12555pI1.f54707c;
                if (w22.f16680b > System.currentTimeMillis()) {
                    z = w22.f16679a;
                } else {
                    Context context = (Context) c12555pI1.f54706b;
                    Location location3 = null;
                    if (AbstractC12937rh0.m33921o(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (AbstractC12937rh0.m33921o(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (C1053Pn.f11883e == null) {
                            C1053Pn.f11883e = new C1053Pn();
                        }
                        C1053Pn c1053Pn = C1053Pn.f11883e;
                        c1053Pn.m5694a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        c1053Pn.m5694a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = c1053Pn.f11886c == 1;
                        long j2 = c1053Pn.f11885b;
                        long j3 = c1053Pn.f11884a;
                        c1053Pn.m5694a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = c1053Pn.f11885b;
                        if (j2 == -1 || j3 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        w22.f16679a = z;
                        w22.f16680b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                return z ? 2 : 1;
        }
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: j */
    public final void mo3732j() {
        switch (this.f51050c) {
            case 0:
                this.f51051d.m33042o(true, true);
                break;
            default:
                this.f51051d.m33042o(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7549kf(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of, Context context) {
        super(layoutInflaterFactory2C7823of);
        this.f51051d = layoutInflaterFactory2C7823of;
        this.f51052e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
