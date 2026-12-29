package com.ironsource;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.AbstractC5431y0;
import com.ironsource.C3503M0;
import com.ironsource.mediationsdk.logger.IronLog;
import io.sentry.util.C7391g;
import java.util.Arrays;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.zc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5461zc extends AbstractC5431y0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5461zc(C5413x0 c5413x0, C3299Ac c3299Ac, InterfaceC3317Bc interfaceC3317Bc) {
        super(c5413x0, c3299Ac, interfaceC3317Bc);
        String format;
        int m18558b;
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c3299Ac, "adUnitData");
        AbstractC10379bz0.m10865q(interfaceC3317Bc, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C3336Cd m24716g = m24716g();
        IronLog.INTERNAL.verbose("placement = " + m24716g);
        if (m24716g == null || TextUtils.isEmpty(m24716g.m18020c())) {
            format = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{m24716g == null ? "placement is null" : "placement name is empty"}, 1));
            m18558b = C3431I0.m18558b(c3299Ac.mo17624b().m21756a());
        } else {
            format = null;
            m18558b = 510;
        }
        if (format != null) {
            IronLog.API.error(m24706a(format));
            m24707a(m18558b, format);
        }
    }

    @Override // com.ironsource.AbstractC5431y0
    /* renamed from: a */
    public InterfaceC3340D mo21288a() {
        return new C7391g(this, 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final AbstractC3286A m24960a(C5461zc c5461zc, C3304B c3304b, C3412H c3412h) {
        AbstractC10379bz0.m10865q(c3304b, "adInstanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        return new C5276rc(new C4908b1(c5461zc.m24715f(), C3503M0.b.PROVIDER), c3304b, c3412h, new AbstractC5431y0.a());
    }
}
