package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lw71;", "Ll11;", "Lz71;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: w71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C13668w71 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13016s71 f59540a;

    /* renamed from: b */
    public final C13505v71 f59541b;

    public C13668w71(InterfaceC13016s71 interfaceC13016s71, C13505v71 c13505v71) {
        this.f59540a = interfaceC13016s71;
        this.f59541b = c13505v71;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C14156z71(this.f59540a, this.f59541b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C13668w71)) {
            return false;
        }
        C13668w71 c13668w71 = (C13668w71) obj;
        return AbstractC10379bz0.m10859k(c13668w71.f59540a, this.f59540a) && AbstractC10379bz0.m10859k(c13668w71.f59541b, this.f59541b);
    }

    public final int hashCode() {
        int hashCode = this.f59540a.hashCode() * 31;
        C13505v71 c13505v71 = this.f59541b;
        return hashCode + (c13505v71 != null ? c13505v71.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "nestedScroll";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f59540a, "connection");
        c7826oi.m33063c(this.f59541b, "dispatcher");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C14156z71 c14156z71 = (C14156z71) abstractC11039g11;
        c14156z71.f61636a = this.f59540a;
        C13505v71 c13505v71 = c14156z71.f61637b;
        if (c13505v71.f58851a == c14156z71) {
            c13505v71.f58851a = null;
        }
        C13505v71 c13505v712 = this.f59541b;
        if (c13505v712 == null) {
            c14156z71.f61637b = new C13505v71();
        } else if (!c13505v712.equals(c13505v71)) {
            c14156z71.f61637b = c13505v712;
        }
        if (c14156z71.isAttached()) {
            C13505v71 c13505v713 = c14156z71.f61637b;
            c13505v713.f58851a = c14156z71;
            c13505v713.f58852b = null;
            c14156z71.f61638c = null;
            c13505v713.f58853c = new C7684ma(c14156z71, 20);
            c13505v713.f58854d = c14156z71.getCoroutineScope();
        }
    }
}
