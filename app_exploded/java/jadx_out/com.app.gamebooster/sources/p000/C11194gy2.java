package p000;

import android.location.Location;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.List;

/* renamed from: gy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11194gy2 extends LocationCallback {

    /* renamed from: a */
    public final /* synthetic */ int f45959a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC13313tx2 f45960b;

    public /* synthetic */ C11194gy2(InterfaceC13313tx2 interfaceC13313tx2, int i) {
        this.f45959a = i;
        this.f45960b = interfaceC13313tx2;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        switch (this.f45959a) {
            case 0:
                C13479uy2 c13479uy2 = (C13479uy2) this.f45960b;
                if (c13479uy2.f58769i) {
                    EDebug.m27038l("SCLocationHelper::locationCallback::onLocationResult(): STOP!");
                    c13479uy2.mo5075a();
                    break;
                } else {
                    List<Location> locations = locationResult.getLocations();
                    if (!locations.isEmpty()) {
                        for (Location location : locations) {
                            if (Ur2.m7436e(location, c13479uy2.f58762b, c13479uy2.f58761a)) {
                                C13479uy2.m35019e(c13479uy2, location);
                                EDebug.m27039l("SCLocationHelper::locationCallback::onLocationResult(): %f %f acc = %f", Double.valueOf(c13479uy2.f58763c.getLatitude()), Double.valueOf(c13479uy2.f58763c.getLongitude()), Float.valueOf(c13479uy2.f58763c.getAccuracy()));
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                C11686jz2 c11686jz2 = (C11686jz2) this.f45960b;
                EDebug.m27038l("PassiveLocationHelper::fusedLocationCallback::onLocationResult()");
                List<Location> locations2 = locationResult.getLocations();
                if (!locations2.isEmpty()) {
                    for (Location location2 : locations2) {
                        if (Ur2.m7436e(location2, c11686jz2.f50519b, c11686jz2.f50518a)) {
                            C11686jz2.m31831c(c11686jz2, location2);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
