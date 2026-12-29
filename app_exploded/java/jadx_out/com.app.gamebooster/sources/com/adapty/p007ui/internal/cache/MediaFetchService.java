package com.adapty.p007ui.internal.cache;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/cache/MediaFetchService;", "", "Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;", "singleMediaHandlerFactory", "<init>", "(Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;)V", "", "url", "LTi2;", "load", "(Ljava/lang/String;)V", "configId", "", "urls", "preloadMedia", "(Ljava/lang/String;Ljava/util/Collection;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "remoteImage", "Lkotlin/Function1;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "handlePreview", "handleResult", "loadImage", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/adapty/ui/internal/cache/SingleMediaHandlerFactory;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MediaFetchService {
    private final SingleMediaHandlerFactory singleMediaHandlerFactory;

    public MediaFetchService(SingleMediaHandlerFactory singleMediaHandlerFactory) {
        AbstractC10379bz0.m10865q(singleMediaHandlerFactory, "singleMediaHandlerFactory");
        this.singleMediaHandlerFactory = singleMediaHandlerFactory;
    }

    private final void load(String url) {
        SingleMediaHandler.loadMedia$default(this.singleMediaHandlerFactory.get(url), null, null, 3, null);
    }

    public final void loadImage(AdaptyUI.FlowConfiguration.Asset.RemoteImage remoteImage, Function1 handlePreview, Function1 handleResult) {
        AbstractC10379bz0.m10865q(remoteImage, "remoteImage");
        AdaptyUI.FlowConfiguration.Asset.Image preview = remoteImage.getPreview();
        if (preview != null && handlePreview != null) {
            handlePreview.invoke(preview);
        }
        SingleMediaHandler.loadMedia$default(this.singleMediaHandlerFactory.get(remoteImage.getUrl()), new MediaFetchService$loadImage$2(handleResult), null, 2, null);
    }

    public final void preloadMedia(String configId, Collection<String> urls) {
        AbstractC10379bz0.m10865q(configId, "configId");
        AbstractC10379bz0.m10865q(urls, "urls");
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new MediaFetchService$preloadMedia$1(configId));
        Iterator<T> it = urls.iterator();
        while (it.hasNext()) {
            load((String) it.next());
        }
    }
}
