package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.EventCallback;
import com.adapty.internal.crossplatform.FileLocationTransformer;
import com.adapty.internal.crossplatform.SerializationHelper;
import com.adapty.internal.crossplatform.UrlHandler;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/crossplatform/AdaptyCallHandler;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$5 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ Map<String, EventCallback<String>> $onNewEvent;
    final /* synthetic */ FileLocationTransformer $transformFileLocation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$5(Context context, Map<String, EventCallback<String>> map, FileLocationTransformer fileLocationTransformer) {
        super(0);
        this.$appContext = context;
        this.$onNewEvent = map;
        this.$transformFileLocation = fileLocationTransformer;
    }

    @Override // p000.InterfaceC13254te0
    public final AdaptyCallHandler invoke() {
        Context context = this.$appContext;
        Dependencies dependencies = Dependencies.INSTANCE;
        Object obj = dependencies.getMap$crossplatform_release().get(SerializationHelper.class);
        AbstractC10379bz0.m10862n(obj);
        Object obj2 = ((Map) obj).get(null);
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
        SerializationHelper serializationHelper = (SerializationHelper) ((DIObject) obj2).provide();
        Object obj3 = dependencies.getMap$crossplatform_release().get(CrossplatformUiHelper.class);
        AbstractC10379bz0.m10862n(obj3);
        Object obj4 = ((Map) obj3).get(null);
        AbstractC10379bz0.m10863o(obj4, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
        CrossplatformUiHelper crossplatformUiHelper = (CrossplatformUiHelper) ((DIObject) obj4).provide();
        Object obj5 = dependencies.getMap$crossplatform_release().get(UrlHandler.class);
        AbstractC10379bz0.m10862n(obj5);
        Object obj6 = ((Map) obj5).get(null);
        AbstractC10379bz0.m10863o(obj6, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
        return new AdaptyCallHandler(context, serializationHelper, crossplatformUiHelper, (UrlHandler) ((DIObject) obj6).provide(), this.$onNewEvent, this.$transformFileLocation);
    }
}
