package p000;

import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: wl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C13766wl2 extends AbstractC0239Dc {

    /* renamed from: e */
    public double f59943e;

    /* renamed from: f */
    public double f59944f;

    /* renamed from: g */
    public C13659w41 f59945g;

    public C13766wl2(ReadableMap readableMap) {
        this.f59943e = readableMap != null ? readableMap.getDouble("value") : Double.NaN;
        this.f59944f = readableMap != null ? readableMap.getDouble("offset") : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public String mo256c() {
        return "ValueAnimatedNode[" + this.f2785d + "]: value: " + this.f59943e + " offset: " + this.f59944f;
    }

    /* renamed from: e */
    public Object mo1429e() {
        return null;
    }

    /* renamed from: f */
    public final double m35503f() {
        if (Double.isNaN(this.f59944f + this.f59943e)) {
            mo1428d();
        }
        return this.f59944f + this.f59943e;
    }
}
