package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K12 {

    /* renamed from: a */
    public final double f7556a;

    /* renamed from: b */
    public final double f7557b;

    /* renamed from: c */
    public final double f7558c;

    /* renamed from: d */
    public final double f7559d;

    /* renamed from: e */
    public final double f7560e;

    public /* synthetic */ K12() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, -1.0d);
    }

    /* renamed from: a */
    public final WritableMap m3947a() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("tiltX", this.f7556a);
        createMap.putDouble("tiltY", this.f7557b);
        createMap.putDouble("altitudeAngle", this.f7558c);
        createMap.putDouble("azimuthAngle", this.f7559d);
        createMap.putDouble("pressure", this.f7560e);
        return createMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K12)) {
            return false;
        }
        K12 k12 = (K12) obj;
        return Double.compare(this.f7556a, k12.f7556a) == 0 && Double.compare(this.f7557b, k12.f7557b) == 0 && Double.compare(this.f7558c, k12.f7558c) == 0 && Double.compare(this.f7559d, k12.f7559d) == 0 && Double.compare(this.f7560e, k12.f7560e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7560e) + AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(AbstractC13186t92.m34584b(Double.hashCode(this.f7556a) * 31, 31, this.f7557b), 31, this.f7558c), 31, this.f7559d);
    }

    public final String toString() {
        return "StylusData(tiltX=" + this.f7556a + ", tiltY=" + this.f7557b + ", altitudeAngle=" + this.f7558c + ", azimuthAngle=" + this.f7559d + ", pressure=" + this.f7560e + ")";
    }

    public K12(double d, double d2, double d3, double d4, double d5) {
        this.f7556a = d;
        this.f7557b = d2;
        this.f7558c = d3;
        this.f7559d = d4;
        this.f7560e = d5;
    }
}
