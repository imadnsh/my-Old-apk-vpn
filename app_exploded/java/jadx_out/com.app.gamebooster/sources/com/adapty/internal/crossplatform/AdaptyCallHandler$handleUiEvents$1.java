package com.adapty.internal.crossplatform;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "event", "LTi2;", "invoke", "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyCallHandler$handleUiEvents$1 extends EI0 implements Function1 {
    final /* synthetic */ AdaptyCallHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyCallHandler$handleUiEvents$1(AdaptyCallHandler adaptyCallHandler) {
        super(1);
        this.this$0 = adaptyCallHandler;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AdaptyUiEvent) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AdaptyUiEvent adaptyUiEvent) {
        AbstractC10379bz0.m10865q(adaptyUiEvent, "event");
        Map<String, EventCallback<String>> onNewEvent = this.this$0.getOnNewEvent();
        AdaptyCallHandler adaptyCallHandler = this.this$0;
        Iterator<Map.Entry<String, EventCallback<String>>> it = onNewEvent.entrySet().iterator();
        while (it.hasNext()) {
            EventCallback<String> value = it.next().getValue();
            String id = adaptyUiEvent.getId();
            String json = adaptyCallHandler.serializationHelper.toJson(adaptyUiEvent.getData());
            AbstractC10379bz0.m10864p(json, "serializationHelper.toJson(event.data)");
            value.invoke(id, json);
        }
    }
}
