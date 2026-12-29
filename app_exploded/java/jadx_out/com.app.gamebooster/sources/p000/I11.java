package p000;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I11 extends C13766wl2 {

    /* renamed from: h */
    public final L41 f6154h;

    /* renamed from: i */
    public final int f6155i;

    /* renamed from: j */
    public final double f6156j;

    public I11(ReadableMap readableMap, L41 l41) {
        super(null);
        this.f6154h = l41;
        this.f6155i = readableMap.getInt("input");
        this.f6156j = readableMap.getDouble("modulus");
    }

    @Override // p000.C13766wl2, p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        int i = this.f2785d;
        String mo256c = super.mo256c();
        StringBuilder m2533o = GD0.m2533o(i, "NativeAnimatedNodesManager[", this.f6155i, "] inputNode: ", " modulus: ");
        m2533o.append(this.f6156j);
        m2533o.append(" super: ");
        m2533o.append(mo256c);
        return m2533o.toString();
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: d */
    public final void mo1428d() {
        AbstractC0239Dc m4250i = this.f6154h.m4250i(this.f6155i);
        if (!(m4250i instanceof C13766wl2)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double m35503f = ((C13766wl2) m4250i).m35503f();
        double d = this.f6156j;
        this.f59943e = ((m35503f % d) + d) % d;
    }
}
