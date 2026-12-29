package p000;

import android.location.Location;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ex2 extends LocationCallback {

    /* renamed from: a */
    public final /* synthetic */ int f3869a;

    /* renamed from: b */
    public final /* synthetic */ Location[] f3870b;

    /* renamed from: c */
    public final /* synthetic */ int f3871c;

    public Ex2(int i, Location[] locationArr, int i2) {
        this.f3869a = i;
        this.f3870b = locationArr;
        this.f3871c = i2;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        super.onLocationResult(locationResult);
        for (Location location : locationResult.getLocations()) {
            float accuracy = location.getAccuracy();
            float f = this.f3869a;
            Location[] locationArr = this.f3870b;
            if (accuracy <= f) {
                locationArr[0] = location;
            }
            if (location.getAccuracy() <= this.f3871c) {
                locationArr[1] = location;
            }
        }
    }
}
