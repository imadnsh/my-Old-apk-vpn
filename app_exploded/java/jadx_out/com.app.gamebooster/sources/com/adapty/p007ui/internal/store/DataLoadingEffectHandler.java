package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.cache.MediaFetchService;
import com.adapty.p007ui.internal.store.Effect;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.C7770nu;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "", "flowKey", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "mediaFetchService", "<init>", "(LSG;Ljava/lang/String;Lcom/adapty/ui/internal/cache/MediaFetchService;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "remoteImage", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "loadImage", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;LyF;)Ljava/lang/Object;", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Ljava/lang/String;", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DataLoadingEffectHandler implements EffectHandler {
    private final String flowKey;
    private final MediaFetchService mediaFetchService;
    private final InterfaceC1218SG scope;

    public DataLoadingEffectHandler(InterfaceC1218SG interfaceC1218SG, String str, MediaFetchService mediaFetchService) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(str, "flowKey");
        AbstractC10379bz0.m10865q(mediaFetchService, "mediaFetchService");
        this.scope = interfaceC1218SG;
        this.flowKey = str;
        this.mediaFetchService = mediaFetchService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadImage(AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        this.mediaFetchService.loadImage(remoteImage, null, new DataLoadingEffectHandler$loadImage$2$1(c7770nu));
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.LoadProducts) {
            AbstractC13263th0.m34687G(this.scope, null, null, new DataLoadingEffectHandler$handle$1(effect, dispatch, this, null), 3);
        } else if (effect instanceof Effect.LoadRemoteImage) {
            AbstractC13263th0.m34687G(this.scope, null, null, new DataLoadingEffectHandler$handle$2(this, effect, dispatch, null), 3);
        }
    }
}
