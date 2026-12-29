package androidx.compose.foundation.layout;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.AbstractC13186t92;
import p000.C10537cx0;
import p000.C7826oi;
import p000.Cv2;
import p000.EnumC1955bU;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Landroidx/compose/foundation/layout/d;", "Ll11;", "LCv2;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: androidx.compose.foundation.layout.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C1785d extends AbstractC11854l11 {

    /* renamed from: a */
    public final EnumC1955bU f20576a;

    /* renamed from: b */
    public final boolean f20577b;

    /* renamed from: c */
    public final Function2 f20578c;

    /* renamed from: d */
    public final Object f20579d;

    /* renamed from: e */
    public final String f20580e;

    public C1785d(EnumC1955bU enumC1955bU, boolean z, Function2 function2, Object obj, String str) {
        this.f20576a = enumC1955bU;
        this.f20577b = z;
        this.f20578c = function2;
        this.f20579d = obj;
        this.f20580e = str;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        Cv2 cv2 = new Cv2();
        cv2.f2305a = this.f20576a;
        cv2.f2306b = this.f20577b;
        cv2.f2307c = this.f20578c;
        return cv2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1785d.class != obj.getClass()) {
            return false;
        }
        C1785d c1785d = (C1785d) obj;
        return this.f20576a == c1785d.f20576a && this.f20577b == c1785d.f20577b && AbstractC10379bz0.m10859k(this.f20579d, c1785d.f20579d);
    }

    public final int hashCode() {
        return this.f20579d.hashCode() + AbstractC13186t92.m34587e(this.f20576a.hashCode() * 31, 31, this.f20577b);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = this.f20580e;
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f20579d, "align");
        c7826oi.m33063c(Boolean.valueOf(this.f20577b), "unbounded");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        Cv2 cv2 = (Cv2) abstractC11039g11;
        cv2.f2305a = this.f20576a;
        cv2.f2306b = this.f20577b;
        cv2.f2307c = this.f20578c;
    }
}
