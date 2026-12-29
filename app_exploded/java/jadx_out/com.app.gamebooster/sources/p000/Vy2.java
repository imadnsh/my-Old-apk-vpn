package p000;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.speedchecker.android.sdk.Public.EDebug;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Vy2 implements LocationListener {

    /* renamed from: a */
    public final /* synthetic */ C11686jz2 f16601a;

    public Vy2(C11686jz2 c11686jz2) {
        this.f16601a = c11686jz2;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location == null) {
            EDebug.m27038l("! PassiveLocationHelper::useLocationManager: Location == NULL");
            return;
        }
        C11686jz2 c11686jz2 = this.f16601a;
        if (Ur2.m7436e(location, c11686jz2.f50519b, c11686jz2.f50518a)) {
            C11686jz2.m31831c(c11686jz2, location);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
