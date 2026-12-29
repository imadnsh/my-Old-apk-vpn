package com.adapty.p007ui.internal.p008ui;

import com.adapty.internal.p006di.DIObject;
import com.adapty.internal.utils.PriceFormatter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/di/DIObject;", "Lcom/adapty/internal/utils/PriceFormatter;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowViewModelArgs$Companion$create$1$priceFormatter$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Locale $locale;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/utils/PriceFormatter;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.FlowViewModelArgs$Companion$create$1$priceFormatter$1$1 */
    public static final class C22561 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ Locale $locale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22561(Locale locale) {
            super(0);
            this.$locale = locale;
        }

        @Override // p000.InterfaceC13254te0
        public final PriceFormatter invoke() {
            return new PriceFormatter(this.$locale);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowViewModelArgs$Companion$create$1$priceFormatter$1(Locale locale) {
        super(0);
        this.$locale = locale;
    }

    @Override // p000.InterfaceC13254te0
    public final DIObject<PriceFormatter> invoke() {
        return new DIObject<>(new C22561(this.$locale), null, 2, null);
    }
}
