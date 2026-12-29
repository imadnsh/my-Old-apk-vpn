package androidx.compose.foundation.layout;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.C0432GV;
import p000.C10537cx0;
import p000.C11641jk2;
import p000.C7826oi;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Landroidx/compose/foundation/layout/c;", "Ll11;", "Ljk2;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: androidx.compose.foundation.layout.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C1784c extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f20574a;

    /* renamed from: b */
    public final float f20575b;

    public C1784c(float f, float f2) {
        this.f20574a = f;
        this.f20575b = f2;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C11641jk2 c11641jk2 = new C11641jk2();
        c11641jk2.f50311a = this.f20574a;
        c11641jk2.f50312b = this.f20575b;
        return c11641jk2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1784c)) {
            return false;
        }
        C1784c c1784c = (C1784c) obj;
        return C0432GV.m2636b(this.f20574a, c1784c.f20574a) && C0432GV.m2636b(this.f20575b, c1784c.f20575b);
    }

    public final int hashCode() {
        return Float.hashCode(this.f20575b) + (Float.hashCode(this.f20574a) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "defaultMinSize";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(new C0432GV(this.f20574a), "minWidth");
        c7826oi.m33063c(new C0432GV(this.f20575b), "minHeight");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C11641jk2 c11641jk2 = (C11641jk2) abstractC11039g11;
        c11641jk2.f50311a = this.f20574a;
        c11641jk2.f50312b = this.f20575b;
    }
}
