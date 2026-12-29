package androidx.compose.foundation.layout;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.C10537cx0;
import p000.EnumC1955bU;
import p000.I70;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Ll11;", "LI70;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FillElement extends AbstractC11854l11 {

    /* renamed from: a */
    public final EnumC1955bU f20556a;

    /* renamed from: b */
    public final float f20557b;

    /* renamed from: c */
    public final String f20558c;

    public FillElement(EnumC1955bU enumC1955bU, float f, String str) {
        this.f20556a = enumC1955bU;
        this.f20557b = f;
        this.f20558c = str;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        I70 i70 = new I70();
        i70.f6199a = this.f20556a;
        i70.f6200b = this.f20557b;
        return i70;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f20556a == fillElement.f20556a && this.f20557b == fillElement.f20557b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20557b) + (this.f20556a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = this.f20558c;
        c10537cx0.f42951c.m33063c(Float.valueOf(this.f20557b), "fraction");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        I70 i70 = (I70) abstractC11039g11;
        i70.f6199a = this.f20556a;
        i70.f6200b = this.f20557b;
    }
}
