package p000;

import android.location.GpsStatus;

/* renamed from: oz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12504oz2 implements GpsStatus.Listener {

    /* renamed from: a */
    public final /* synthetic */ Bz2 f54515a;

    public C12504oz2(Bz2 bz2) {
        this.f54515a = bz2;
    }

    @Override // android.location.GpsStatus.Listener
    public final void onGpsStatusChanged(int i) {
        Bz2 bz2 = this.f54515a;
        if (AbstractC6490eM.m29076n(bz2.f1470C, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        Bz2.m948c(bz2, bz2.f1471D.getGpsStatus(null));
    }
}
