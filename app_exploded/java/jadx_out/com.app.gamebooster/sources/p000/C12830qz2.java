package p000;

import android.location.GnssStatus;
import android.location.GpsStatus;
import android.os.Build;

/* renamed from: qz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12830qz2 extends GnssStatus.Callback {

    /* renamed from: a */
    public final /* synthetic */ Bz2 f55883a;

    public C12830qz2(Bz2 bz2) {
        this.f55883a = bz2;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        Bz2 bz2 = this.f55883a;
        if (bz2.f1470C.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        Bz2.m948c(bz2, Build.VERSION.SDK_INT >= 30 ? GpsStatus.create(gnssStatus, 0) : null);
    }
}
