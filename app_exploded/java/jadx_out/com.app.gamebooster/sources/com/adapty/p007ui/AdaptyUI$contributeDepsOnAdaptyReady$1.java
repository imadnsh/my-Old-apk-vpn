package com.adapty.p007ui;

import android.content.Context;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.internal.utils.HashingHelper;
import com.adapty.p007ui.internal.cache.CacheFileManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/ui/internal/cache/CacheFileManager;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI$contributeDepsOnAdaptyReady$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyUI$contributeDepsOnAdaptyReady$1(Context context) {
        super(0);
        this.$appContext = context;
    }

    @Override // p000.InterfaceC13254te0
    public final CacheFileManager invoke() {
        return new CacheFileManager(this.$appContext, (HashingHelper) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(HashingHelper.class), null));
    }
}
