package p000;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.HandlerThread;
import androidx.media3.common.C1848C;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: jz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11686jz2 implements InterfaceC13313tx2 {

    /* renamed from: a */
    public long f50518a;

    /* renamed from: b */
    public int f50519b;

    /* renamed from: c */
    public Context f50520c;

    /* renamed from: d */
    public HandlerThread f50521d;

    /* renamed from: e */
    public FusedLocationProviderClient f50522e;

    /* renamed from: f */
    public LocationManager f50523f;

    /* renamed from: g */
    public Nw2 f50524g;

    /* renamed from: h */
    public long f50525h;

    /* renamed from: i */
    public C11194gy2 f50526i;

    /* renamed from: j */
    public Vy2 f50527j;

    /* renamed from: c */
    public static void m31831c(C11686jz2 c11686jz2, Location location) {
        String sb;
        EDebug.m27038l("====================================================");
        StringBuilder sb2 = new StringBuilder("PassiveLocationHelper::notifySubscriber(): ");
        if (location == null) {
            EDebug.m27038l("LocationUtils::convertLocation2String:: location == null");
            sb = null;
        } else {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w("Time: " + location.getTime() + " | Latitude: " + location.getLatitude() + " | Longitude: " + location.getLongitude() + " | Accuracy: " + location.getAccuracy() + " | Provider: " + location.getProvider() + " | Speed: " + location.getSpeed() + " | ", "SpeedAccuracyMetersPerSecond: ");
            m4816w.append(location.getSpeedAccuracyMetersPerSecond());
            sb = m4816w.toString();
        }
        sb2.append(sb);
        EDebug.m27038l(sb2.toString());
        EDebug.m27038l("====================================================");
        if (c11686jz2.f50524g == null) {
            EDebug.m27038l("@ subscriber == null");
            return;
        }
        if (!Ur2.m7436e(location, c11686jz2.f50519b, c11686jz2.f50518a)) {
            EDebug.m27038l("! PassiveLocationHelper::notifySubscriber:: Location is NOT valid");
            return;
        }
        if (System.currentTimeMillis() - c11686jz2.f50525h < C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS) {
            EDebug.m27038l("! PassiveLocationHelper::notifySubscriber:: PREVENT SPAM LOCATION");
            return;
        }
        c11686jz2.f50525h = System.currentTimeMillis();
        new Thread(new RunnableC11357hy2(c11686jz2, false, location, 4)).start();
        new Location(location);
        c11686jz2.f50524g.mo1250n(location);
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5076a(long j, Nw2 nw2) {
        new Thread(new RunnableC10948fV1(this, nw2, j, 4)).start();
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: b */
    public final void mo5077b(Dh2 dh2) {
        mo5076a(1000L, new C11250hJ1(this, dh2));
    }

    @Override // p000.InterfaceC13313tx2
    /* renamed from: a */
    public final void mo5075a() {
        Vy2 vy2;
        EDebug.m27038l("PassiveLocationHelper:stopLocationUpdates()");
        FusedLocationProviderClient fusedLocationProviderClient = this.f50522e;
        if (fusedLocationProviderClient != null) {
            fusedLocationProviderClient.removeLocationUpdates(this.f50526i);
        }
        LocationManager locationManager = this.f50523f;
        if (locationManager != null && (vy2 = this.f50527j) != null) {
            locationManager.removeUpdates(vy2);
        }
        HandlerThread handlerThread = this.f50521d;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }
}
