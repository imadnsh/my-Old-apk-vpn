package p000;

import android.location.Location;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import p000.C9532Qh0;

/* renamed from: mf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12113mf0 implements InterfaceC13441um0 {
    /* renamed from: a */
    public final void m32501a(GoogleApiClient googleApiClient, C9532Qh0.C1118d c1118d) {
        try {
            if (googleApiClient.isConnected()) {
                LocationServices.FusedLocationApi.removeLocationUpdates(googleApiClient, c1118d);
            } else {
                PS0.m5640g("GoogleApiClient is not connected. Unable to cancel location updates.", null);
            }
        } catch (Throwable th) {
            PS0.m5640g("FusedLocationApi.cancelLocationUpdates failed!", th);
        }
    }

    /* renamed from: b */
    public final Location m32502b(GoogleApiClient googleApiClient) {
        try {
            if (googleApiClient.isConnected()) {
                return LocationServices.FusedLocationApi.getLastLocation(googleApiClient);
            }
            return null;
        } catch (Throwable th) {
            PS0.m5640g("FusedLocationApi.getLastLocation failed!", th);
            return null;
        }
    }
}
