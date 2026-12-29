package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m32050d2 = {"Ldh;", "Ll11;", "LaG;", "LMP1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: dh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6449dh extends AbstractC11854l11 implements MP1 {

    /* renamed from: a */
    public final boolean f43524a;

    /* renamed from: b */
    public final Function1 f43525b;

    public C6449dh(Function1 function1, boolean z) {
        this.f43524a = z;
        this.f43525b = function1;
    }

    @Override // p000.MP1
    /* renamed from: b */
    public final KP1 mo2043b() {
        KP1 kp1 = new KP1();
        kp1.f7902c = this.f43524a;
        this.f43525b.invoke(kp1);
        return kp1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C1740aG(this.f43524a, false, this.f43525b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6449dh)) {
            return false;
        }
        C6449dh c6449dh = (C6449dh) obj;
        return this.f43524a == c6449dh.f43524a && this.f43525b == c6449dh.f43525b;
    }

    public final int hashCode() {
        return this.f43525b.hashCode() + (Boolean.hashCode(this.f43524a) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "semantics";
        c10537cx0.f42951c.m33063c(Boolean.valueOf(this.f43524a), "mergeDescendants");
        NP1.m4971a(c10537cx0, mo2043b());
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C1740aG c1740aG = (C1740aG) abstractC11039g11;
        c1740aG.f19909a = this.f43524a;
        c1740aG.f19911c = this.f43525b;
    }
}
