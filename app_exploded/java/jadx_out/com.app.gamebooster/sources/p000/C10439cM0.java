package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LcM0;", "Ll11;", "LgM0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: cM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C10439cM0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13254te0 f22433a;

    /* renamed from: b */
    public final ZL0 f22434b;

    /* renamed from: c */
    public final EnumC8937Fg1 f22435c;

    /* renamed from: d */
    public final boolean f22436d;

    public C10439cM0(InterfaceC13254te0 interfaceC13254te0, ZL0 zl0, EnumC8937Fg1 enumC8937Fg1, boolean z) {
        this.f22433a = interfaceC13254te0;
        this.f22434b = zl0;
        this.f22435c = enumC8937Fg1;
        this.f22436d = z;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C11092gM0(this.f22433a, this.f22434b, this.f22435c, this.f22436d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10439cM0)) {
            return false;
        }
        C10439cM0 c10439cM0 = (C10439cM0) obj;
        return this.f22433a == c10439cM0.f22433a && AbstractC10379bz0.m10859k(this.f22434b, c10439cM0.f22434b) && this.f22435c == c10439cM0.f22435c && this.f22436d == c10439cM0.f22436d;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC13186t92.m34587e((this.f22435c.hashCode() + ((this.f22434b.hashCode() + (this.f22433a.hashCode() * 31)) * 31)) * 31, 31, this.f22436d);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C11092gM0 c11092gM0 = (C11092gM0) abstractC11039g11;
        c11092gM0.f45552a = this.f22433a;
        c11092gM0.f45553b = this.f22434b;
        EnumC8937Fg1 enumC8937Fg1 = c11092gM0.f45554c;
        EnumC8937Fg1 enumC8937Fg12 = this.f22435c;
        if (enumC8937Fg1 != enumC8937Fg12) {
            c11092gM0.f45554c = enumC8937Fg12;
            IK1.m3494s0(c11092gM0).m9467H();
        }
        boolean z = c11092gM0.f45555d;
        boolean z2 = this.f22436d;
        if (z == z2) {
            return;
        }
        c11092gM0.f45555d = z2;
        c11092gM0.m29763r0();
        IK1.m3494s0(c11092gM0).m9467H();
    }
}
