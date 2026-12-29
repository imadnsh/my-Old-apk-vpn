package com.adapty.internal.p006di;

import android.content.Context;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.PreferenceManager;
import com.adapty.internal.utils.AdaptyUiAccessor;
import com.adapty.internal.utils.CrossplatformMetaRetriever;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.UserAgentRetriever;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$26 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$26(Context context) {
        super(0);
        this.$appContext = context;
    }

    @Override // p000.InterfaceC13254te0
    public final MetaInfoRetriever invoke() {
        Context context = this.$appContext;
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        return new MetaInfoRetriever(context, (CrossplatformMetaRetriever) dependencies.resolve(null, jf1.mo3768b(CrossplatformMetaRetriever.class), null), (AdaptyUiAccessor) dependencies.resolve(null, jf1.mo3768b(AdaptyUiAccessor.class), null), (UserAgentRetriever) dependencies.resolve(null, jf1.mo3768b(UserAgentRetriever.class), null), (CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null), (PreferenceManager) dependencies.resolve(null, jf1.mo3768b(PreferenceManager.class), null));
    }
}
