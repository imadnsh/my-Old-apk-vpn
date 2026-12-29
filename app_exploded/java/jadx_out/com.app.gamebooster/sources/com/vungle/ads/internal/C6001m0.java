package com.vungle.ads.internal;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6344c0;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.vungle.ads.internal.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6001m0 extends AbstractC6295u {

    /* renamed from: q */
    public final VungleAdSize f41933q;

    /* renamed from: r */
    public volatile VungleAdSize f41934r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6001m0(Context context, VungleAdSize vungleAdSize) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(vungleAdSize, C5126m4.i.f35945R);
        this.f41933q = vungleAdSize;
    }

    /* renamed from: a */
    public final C5980l0 m27868a(InterfaceC6206b interfaceC6206b) {
        AbstractC10379bz0.m10865q(interfaceC6206b, "adPlayCallback");
        return new C5980l0(interfaceC6206b, this);
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: b */
    public final VungleAdSize mo27624b() {
        return this.f41933q;
    }

    /* renamed from: k */
    public final VungleAdSize m27870k() {
        VungleAdSize vungleAdSize = this.f41934r;
        return vungleAdSize == null ? this.f41933q : vungleAdSize;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27796a(C6124w3 c6124w3) {
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        return c6124w3.m28050e() || c6124w3.m28053h() || c6124w3.m28051f();
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final boolean mo27623a(VungleAdSize vungleAdSize) {
        if (vungleAdSize != null) {
            return vungleAdSize.isValidSize$vungle_ads_release();
        }
        return false;
    }

    @Override // com.vungle.ads.internal.AbstractC6295u
    /* renamed from: a */
    public final void mo27869a(C6071m0 c6071m0) {
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        super.mo27869a(c6071m0);
        StringBuilder m17298a = AbstractC3251l.m17298a("req=");
        m17298a.append(this.f41933q.getWidth());
        m17298a.append('x');
        m17298a.append(this.f41933q.getHeight());
        m17298a.append(" resp=");
        m17298a.append(c6071m0.m27951d());
        m17298a.append('x');
        m17298a.append(c6071m0.m27940a());
        m17298a.append(" adaptW=");
        m17298a.append(this.f41933q.getIsAdaptiveWidth());
        m17298a.append(" adaptH=");
        m17298a.append(this.f41933q.getIsAdaptiveHeight());
        String sb = m17298a.toString();
        if (this.f41933q.getIsAdaptiveWidth() || this.f41933q.getIsAdaptiveHeight()) {
            Pair m28512a = AbstractC6344c0.m28512a(m28399d());
            int intValue = ((Number) m28512a.f51157a).intValue();
            int intValue2 = ((Number) m28512a.f51158b).intValue();
            sb = sb + " device=" + intValue + 'x' + intValue2;
            int m27951d = this.f41933q.getIsAdaptiveWidth() ? c6071m0.m27951d() : this.f41933q.getWidth();
            int m27940a = this.f41933q.getIsAdaptiveHeight() ? c6071m0.m27940a() : this.f41933q.getHeight();
            int min = Math.min(intValue, m27951d);
            int min2 = Math.min(intValue2, m27940a);
            if (this.f41933q.getIsAdaptiveHeight() && this.f41933q.getHeight() > 0) {
                min2 = Math.min(this.f41933q.getHeight(), min2);
            }
            this.f41934r = new VungleAdSize(min, min2);
        }
        VungleAdSize m27870k = m27870k();
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(sb, " final=");
        m4816w.append(m27870k.getWidth());
        m4816w.append('x');
        m4816w.append(m27870k.getHeight());
        AnalyticsClient.INSTANCE.m27570a(new C6003m2(Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED), m28400e(), m4816w.toString());
    }
}
