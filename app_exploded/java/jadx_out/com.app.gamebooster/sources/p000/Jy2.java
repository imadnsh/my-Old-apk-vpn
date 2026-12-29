package p000;

import android.location.Location;
import android.location.LocationListener;
import com.speedchecker.android.sdk.Public.EDebug;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Jy2 implements LocationListener {

    /* renamed from: a */
    public final /* synthetic */ Ny2 f7540a;

    public Jy2(Ny2 ny2) {
        this.f7540a = ny2;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        Ny2 ny2 = this.f7540a;
        if (ny2.f10557h) {
            EDebug.m27038l("SCOldLocationManagerHelper::onLocationChanged::onLocationResult(): STOP!");
            ny2.mo5075a();
        } else if (Ny2.m5074e(location, ny2.f10551b, ny2.f10550a)) {
            Ny2.m5073d(ny2, location);
            EDebug.m27039l("SCOldLocationManagerHelper::locationCallback::onLocationResult(): %f %f acc = %f", Double.valueOf(ny2.f10552c.getLatitude()), Double.valueOf(ny2.f10552c.getLongitude()), Float.valueOf(ny2.f10552c.getAccuracy()));
        }
    }
}
