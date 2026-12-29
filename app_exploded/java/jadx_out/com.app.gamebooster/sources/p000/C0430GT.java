package p000;

import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: GT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0430GT extends C13766wl2 {

    /* renamed from: h */
    public final L41 f5018h;

    /* renamed from: i */
    public final int f5019i;

    /* renamed from: j */
    public final double f5020j;

    /* renamed from: k */
    public final double f5021k;

    /* renamed from: l */
    public double f5022l;

    public C0430GT(ReadableMap readableMap, L41 l41) {
        super(null);
        this.f5018h = l41;
        this.f5019i = readableMap.getInt("input");
        this.f5020j = readableMap.getDouble("min");
        this.f5021k = readableMap.getDouble(AppLovinMediationProvider.MAX);
        this.f59943e = this.f5022l;
    }

    @Override // p000.C13766wl2, p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        int i = this.f2785d;
        double d = this.f5022l;
        String mo256c = super.mo256c();
        StringBuilder m2533o = GD0.m2533o(i, "DiffClampAnimatedNode[", this.f5019i, "]: InputNodeTag: ", " min: ");
        m2533o.append(this.f5020j);
        m2533o.append(" max: ");
        m2533o.append(this.f5021k);
        m2533o.append(" lastValue: ");
        m2533o.append(d);
        m2533o.append(" super: ");
        m2533o.append(mo256c);
        return m2533o.toString();
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: d */
    public final void mo1428d() {
        AbstractC0239Dc m4250i = this.f5018h.m4250i(this.f5019i);
        if (m4250i == null || !(m4250i instanceof C13766wl2)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        double m35503f = ((C13766wl2) m4250i).m35503f();
        double d = m35503f - this.f5022l;
        this.f5022l = m35503f;
        this.f59943e = Math.min(Math.max(this.f59943e + d, this.f5020j), this.f5021k);
    }
}
