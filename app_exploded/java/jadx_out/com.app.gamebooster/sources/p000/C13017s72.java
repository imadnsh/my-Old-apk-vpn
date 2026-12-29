package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Ls72;", "Ll11;", "Lu72;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: s72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class C13017s72 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C11254hL1 f56712a;

    /* renamed from: b */
    public final C11061g82 f56713b;

    /* renamed from: c */
    public final C11224h82 f56714c;

    /* renamed from: d */
    public final C1941bG f56715d;

    public C13017s72(C11254hL1 c11254hL1, C11061g82 c11061g82, C11224h82 c11224h82, C1941bG c1941bG) {
        this.f56712a = c11254hL1;
        this.f56713b = c11061g82;
        this.f56714c = c11224h82;
        this.f56715d = c1941bG;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C13343u72(this.f56712a, this.f56713b, this.f56714c, this.f56715d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13017s72)) {
            return false;
        }
        C13017s72 c13017s72 = (C13017s72) obj;
        return this.f56712a == c13017s72.f56712a && this.f56713b == c13017s72.f56713b && this.f56714c == c13017s72.f56714c && this.f56715d == c13017s72.f56715d;
    }

    public final int hashCode() {
        return this.f56715d.hashCode() + ((this.f56714c.hashCode() + ((this.f56713b.hashCode() + (this.f56712a.hashCode() * 31)) * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C13343u72 c13343u72 = (C13343u72) abstractC11039g11;
        c13343u72.f58206c.f46234a = null;
        C11254hL1 c11254hL1 = this.f56712a;
        c13343u72.f58206c = c11254hL1;
        c11254hL1.f46234a = c13343u72;
        c11254hL1.f46235b = c13343u72.isAttached() ? EnumC13250tc2.f57857c : EnumC13250tc2.f57856b;
        c13343u72.f58207d = this.f56713b;
        c13343u72.f58208e = this.f56714c;
        c13343u72.f58209f = this.f56715d;
    }
}
