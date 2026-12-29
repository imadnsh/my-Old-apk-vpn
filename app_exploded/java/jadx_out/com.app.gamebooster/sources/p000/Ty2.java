package p000;

import android.location.Location;
import com.google.android.gms.tasks.OnSuccessListener;
import com.speedchecker.android.sdk.Models.SimpleLocation;
import com.speedchecker.android.sdk.Public.EDebug;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class Ty2 implements OnSuccessListener {

    /* renamed from: a */
    public final /* synthetic */ int f15100a;

    /* renamed from: b */
    public final /* synthetic */ C11523iz2 f15101b;

    /* renamed from: c */
    public final /* synthetic */ Location f15102c;

    public /* synthetic */ Ty2(C11523iz2 c11523iz2, Location location, int i) {
        this.f15100a = i;
        this.f15101b = c11523iz2;
        this.f15102c = location;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        switch (this.f15100a) {
            case 0:
                C11523iz2 c11523iz2 = this.f15101b;
                c11523iz2.getClass();
                EDebug.m27038l("GeofenceHelper::registerBigGeofence::onSuccess");
                Dz2 m1692h = Dz2.m1692h(c11523iz2.f49678c);
                String m7080j = c11523iz2.f49679d.m7080j(SimpleLocation.create(this.f15102c));
                m1692h.getClass();
                EDebug.m27038l("PREF:setBigTestAreaLocationsJson: " + m7080j);
                m1692h.m1707q("TEST_BIG_AREA_LOCATION_JSON", m7080j);
                break;
            default:
                EDebug.m27038l("GeofenceHelper::registerGeofence::onSuccess");
                C11523iz2 c11523iz22 = this.f15101b;
                C9696Ti0 c9696Ti0 = c11523iz22.f49679d;
                Dz2 m1692h2 = Dz2.m1692h(c11523iz22.f49678c);
                SimpleLocation create = SimpleLocation.create(this.f15102c);
                m1692h2.getClass();
                EDebug.m27038l("PREF:getTestFirstLocationsJson");
                if (m1692h2.m1701i("TEST_FIRST_LOCATIONS_JSON", null) == null) {
                    String m7080j2 = c9696Ti0.m7080j(create);
                    EDebug.m27038l("PREF:setTestFirstLocationsJson: " + m7080j2);
                    m1692h2.m1707q("TEST_FIRST_LOCATIONS_JSON", m7080j2);
                }
                String m7080j3 = c9696Ti0.m7080j(create);
                EDebug.m27038l("PREF:setLastActiveTestGeofenceLocation: " + m7080j3);
                m1692h2.m1707q("LAST_ACTIVE_TEST_GEOFENCE_LOCATION", m7080j3);
                break;
        }
    }
}
