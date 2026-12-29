package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.apache.commons.net.ftp.FTPReply;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lpl;", "Ll11;", "Lol;", "<init>", "()V", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: pl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7911pl extends AbstractC11854l11 {

    /* renamed from: a */
    public C7835ol f55049a;

    /* renamed from: b */
    public C1079QA f55050b;

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C7835ol(this);
    }

    /* renamed from: d */
    public final Object m33400d(AbstractC0017AF abstractC0017AF) {
        C1079QA c1079qa = this.f55050b;
        if (c1079qa == null) {
            c1079qa = C90.m1075a();
            this.f55050b = c1079qa;
            C7835ol c7835ol = this.f55049a;
            if (c7835ol != null && c7835ol.isAttached()) {
                c7835ol.m33079r0();
            }
        }
        Object m32633s = c1079qa.m32633s(abstractC0017AF);
        return m32633s == EnumC1281TG.f14601a ? m32633s : Ti2.f14964a;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE;
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "AwaitFirstLayoutModifier";
    }

    @Override // p000.AbstractC11854l11
    public final /* bridge */ /* synthetic */ void update(AbstractC11039g11 abstractC11039g11) {
    }
}
