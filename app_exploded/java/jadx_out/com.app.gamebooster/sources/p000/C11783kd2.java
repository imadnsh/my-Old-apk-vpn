package p000;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: kd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11783kd2 extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f51032e;

    /* renamed from: f */
    public final JavaOnlyMap f51033f;

    /* renamed from: g */
    public final int f51034g;

    /* renamed from: h */
    public final int f51035h;

    /* renamed from: i */
    public final int f51036i;

    public C11783kd2(ReadableMap readableMap, L41 l41) {
        this.f51032e = l41;
        this.f51033f = JavaOnlyMap.INSTANCE.deepClone(readableMap.getMap("animationConfig"));
        this.f51034g = readableMap.getInt("animationId");
        this.f51035h = readableMap.getInt("toValue");
        this.f51036i = readableMap.getInt("value");
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        StringBuilder m2533o = GD0.m2533o(this.f2785d, "TrackingAnimatedNode[", this.f51034g, "]: animationID: ", " toValueNode: ");
        AbstractC0804Lz.m4601r(this.f51035h, this.f51036i, " valueNode: ", " animationConfig: ", m2533o);
        m2533o.append(this.f51033f);
        return m2533o.toString();
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: d */
    public final void mo1428d() {
        int i = this.f51035h;
        L41 l41 = this.f51032e;
        AbstractC0239Dc m4250i = l41.m4250i(i);
        C13766wl2 c13766wl2 = m4250i instanceof C13766wl2 ? (C13766wl2) m4250i : null;
        JavaOnlyMap javaOnlyMap = this.f51033f;
        if (c13766wl2 != null) {
            javaOnlyMap.putDouble("toValue", c13766wl2.m35503f());
        } else {
            javaOnlyMap.putNull("toValue");
        }
        l41.m4258q(this.f51034g, javaOnlyMap, null, this.f51036i);
    }
}
