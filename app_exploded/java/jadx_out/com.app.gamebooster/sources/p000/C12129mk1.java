package p000;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lmk1;", "Ll11;", "Lqk1;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: mk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class C12129mk1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f52675a;

    /* renamed from: b */
    public final float f52676b;

    /* renamed from: c */
    public final float f52677c;

    /* renamed from: d */
    public final float f52678d;

    /* renamed from: e */
    public final Function1 f52679e;

    public C12129mk1(float f, float f2, float f3, float f4, Function1 function1) {
        this.f52675a = f;
        this.f52676b = f2;
        this.f52677c = f3;
        this.f52678d = f4;
        this.f52679e = function1;
        boolean z = true;
        boolean z2 = (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Float.isNaN(f)) & (f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Float.isNaN(f2)) & (f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Float.isNaN(f3));
        if (f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            AbstractC12819qw0.m33730a("Padding must be non-negative");
        }
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C12784qk1 c12784qk1 = new C12784qk1();
        c12784qk1.f55742a = this.f52675a;
        c12784qk1.f55743b = this.f52676b;
        c12784qk1.f55744c = this.f52677c;
        c12784qk1.f55745d = this.f52678d;
        c12784qk1.f55746e = true;
        return c12784qk1;
    }

    public final boolean equals(Object obj) {
        C12129mk1 c12129mk1 = obj instanceof C12129mk1 ? (C12129mk1) obj : null;
        return c12129mk1 != null && C0432GV.m2636b(this.f52675a, c12129mk1.f52675a) && C0432GV.m2636b(this.f52676b, c12129mk1.f52676b) && C0432GV.m2636b(this.f52677c, c12129mk1.f52677c) && C0432GV.m2636b(this.f52678d, c12129mk1.f52678d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC8432xM.m35716b(this.f52678d, AbstractC8432xM.m35716b(this.f52677c, AbstractC8432xM.m35716b(this.f52676b, Float.hashCode(this.f52675a) * 31, 31), 31), 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        this.f52679e.invoke(c10537cx0);
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C12784qk1 c12784qk1 = (C12784qk1) abstractC11039g11;
        c12784qk1.f55742a = this.f52675a;
        c12784qk1.f55743b = this.f52676b;
        c12784qk1.f55744c = this.f52677c;
        c12784qk1.f55745d = this.f52678d;
        c12784qk1.f55746e = true;
    }
}
