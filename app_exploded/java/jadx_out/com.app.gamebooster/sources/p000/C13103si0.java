package p000;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lsi0;", "Ll11;", "LBU1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: si0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final /* data */ class C13103si0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f57150a;

    /* renamed from: b */
    public final float f57151b;

    /* renamed from: c */
    public final float f57152c;

    /* renamed from: d */
    public final float f57153d;

    /* renamed from: e */
    public final float f57154e;

    /* renamed from: f */
    public final long f57155f;

    /* renamed from: g */
    public final AS1 f57156g;

    /* renamed from: h */
    public final boolean f57157h;

    /* renamed from: i */
    public final long f57158i;

    /* renamed from: j */
    public final long f57159j;

    public C13103si0(float f, float f2, float f3, float f4, float f5, long j, AS1 as1, boolean z, long j2, long j3) {
        this.f57150a = f;
        this.f57151b = f2;
        this.f57152c = f3;
        this.f57153d = f4;
        this.f57154e = f5;
        this.f57155f = j;
        this.f57156g = as1;
        this.f57157h = z;
        this.f57158i = j2;
        this.f57159j = j3;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        BU1 bu1 = new BU1();
        bu1.f1092a = this.f57150a;
        bu1.f1093b = this.f57151b;
        bu1.f1094c = this.f57152c;
        bu1.f1095d = this.f57153d;
        bu1.f1096e = this.f57154e;
        bu1.f1097f = 8.0f;
        bu1.f1098g = this.f57155f;
        bu1.f1099h = this.f57156g;
        bu1.f1100i = this.f57157h;
        bu1.f1101j = this.f57158i;
        bu1.f1102k = this.f57159j;
        bu1.f1103l = 3;
        bu1.f1104m = new C9739Uc1(bu1, 8);
        return bu1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13103si0)) {
            return false;
        }
        C13103si0 c13103si0 = (C13103si0) obj;
        return Float.compare(this.f57150a, c13103si0.f57150a) == 0 && Float.compare(this.f57151b, c13103si0.f57151b) == 0 && Float.compare(this.f57152c, c13103si0.f57152c) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(this.f57153d, c13103si0.f57153d) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) == 0 && Float.compare(this.f57154e, c13103si0.f57154e) == 0 && Float.compare(8.0f, 8.0f) == 0 && Gd2.m2741a(this.f57155f, c13103si0.f57155f) && AbstractC10379bz0.m10859k(this.f57156g, c13103si0.f57156g) && this.f57157h == c13103si0.f57157h && C8604zz.m36409c(this.f57158i, c13103si0.f57158i) && C8604zz.m36409c(this.f57159j, c13103si0.f57159j);
    }

    public final int hashCode() {
        int m35716b = AbstractC8432xM.m35716b(8.0f, AbstractC8432xM.m35716b(this.f57154e, AbstractC8432xM.m35716b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC8432xM.m35716b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC8432xM.m35716b(this.f57153d, AbstractC8432xM.m35716b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC8432xM.m35716b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC8432xM.m35716b(this.f57152c, AbstractC8432xM.m35716b(this.f57151b, Float.hashCode(this.f57150a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = Gd2.f5154c;
        int m34587e = AbstractC13186t92.m34587e((this.f57156g.hashCode() + AbstractC9327Mm1.m4799f(m35716b, 31, this.f57155f)) * 31, 961, this.f57157h);
        int i2 = C8604zz.f62155h;
        return GD0.m2519a(3, GD0.m2519a(0, AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(m34587e, 31, this.f57158i), 31, this.f57159j), 31), 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "graphicsLayer";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Float.valueOf(this.f57150a), "scaleX");
        c7826oi.m33063c(Float.valueOf(this.f57151b), "scaleY");
        c7826oi.m33063c(Float.valueOf(this.f57152c), "alpha");
        Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        c7826oi.m33063c(valueOf, "translationX");
        c7826oi.m33063c(valueOf, "translationY");
        c7826oi.m33063c(Float.valueOf(this.f57153d), "shadowElevation");
        c7826oi.m33063c(valueOf, "rotationX");
        c7826oi.m33063c(valueOf, "rotationY");
        c7826oi.m33063c(Float.valueOf(this.f57154e), "rotationZ");
        c7826oi.m33063c(Float.valueOf(8.0f), "cameraDistance");
        c7826oi.m33063c(new Gd2(this.f57155f), "transformOrigin");
        c7826oi.m33063c(this.f57156g, "shape");
        c7826oi.m33063c(Boolean.valueOf(this.f57157h), "clip");
        c7826oi.m33063c(null, "renderEffect");
        c7826oi.m33063c(new C8604zz(this.f57158i), "ambientShadowColor");
        c7826oi.m33063c(new C8604zz(this.f57159j), "spotShadowColor");
        c7826oi.m33063c(new C8156tC(), "compositingStrategy");
        c7826oi.m33063c(new C0989Oo(), "blendMode");
        c7826oi.m33063c(null, "colorFilter");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f57150a);
        sb.append(", scaleY=");
        sb.append(this.f57151b);
        sb.append(", alpha=");
        sb.append(this.f57152c);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f57153d);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.f57154e);
        sb.append(", cameraDistance=8.0, transformOrigin=");
        sb.append((Object) Gd2.m2744d(this.f57155f));
        sb.append(", shape=");
        sb.append(this.f57156g);
        sb.append(", clip=");
        sb.append(this.f57157h);
        sb.append(", renderEffect=null, ambientShadowColor=");
        GD0.m2536r(this.f57158i, ", spotShadowColor=", sb);
        sb.append((Object) C8604zz.m36415i(this.f57159j));
        sb.append(", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb.append((Object) C0989Oo.m5384a(3));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        AbstractC11715k91 abstractC11715k91;
        BU1 bu1 = (BU1) abstractC11039g11;
        bu1.f1092a = this.f57150a;
        bu1.f1093b = this.f57151b;
        bu1.f1094c = this.f57152c;
        bu1.f1095d = this.f57153d;
        bu1.f1096e = this.f57154e;
        bu1.f1097f = 8.0f;
        bu1.f1098g = this.f57155f;
        bu1.f1099h = this.f57156g;
        bu1.f1100i = this.f57157h;
        bu1.f1101j = this.f57158i;
        bu1.f1102k = this.f57159j;
        bu1.f1103l = 3;
        C9739Uc1 c9739Uc1 = bu1.f1104m;
        if (bu1.getNode().isAttached() && (abstractC11715k91 = IK1.m3492q0(bu1, 2).f50654p) != null) {
            abstractC11715k91.m31880s1(c9739Uc1, true);
        }
    }
}
