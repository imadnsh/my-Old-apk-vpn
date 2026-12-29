package com.adapty.internal.p006di;

import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.PriceFormatter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/utils/PriceFormatter;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$38 extends EI0 implements InterfaceC13254te0 {
    public static final Dependencies$init$38 INSTANCE = new Dependencies$init$38();

    public Dependencies$init$38() {
        super(0);
    }

    @Override // p000.InterfaceC13254te0
    public final PriceFormatter invoke() {
        Locale currentLocale = ((MetaInfoRetriever) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(MetaInfoRetriever.class), null)).getCurrentLocale();
        if (currentLocale == null) {
            currentLocale = Locale.getDefault();
        }
        AbstractC10379bz0.m10864p(currentLocale, "injectInternal<MetaInfoR…le ?: Locale.getDefault()");
        return new PriceFormatter(currentLocale);
    }
}
