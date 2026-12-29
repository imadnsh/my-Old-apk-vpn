package com.adapty.p007ui.internal.store;

import com.adapty.Adapty;
import com.adapty.errors.AdaptyError;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.ErrorCallback;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC7626li;
import p000.AbstractC8272uz;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "", "flowKey", "<init>", "(Ljava/lang/String;)V", "Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;", "", "", "toEventProperties", "(Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;)Ljava/util/Map;", "value", "normalizeJsonValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AnalyticsEffectHandler implements EffectHandler {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final Set<String> jsInternalKeys = AbstractC7626li.m32280R0(new String[]{"name", "instanceId", "isBackendEvent", "isCustomerEvent"});
    private final String flowKey;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/store/AnalyticsEffectHandler$Companion;", "", "()V", "jsInternalKeys", "", "", "getJsInternalKeys", "()Ljava/util/Set;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<String> getJsInternalKeys() {
            return AnalyticsEffectHandler.jsInternalKeys;
        }

        private Companion() {
        }
    }

    public AnalyticsEffectHandler(String str) {
        AbstractC10379bz0.m10865q(str, "flowKey");
        this.flowKey = str;
    }

    private final Object normalizeJsonValue(Object value) {
        if (value instanceof Double) {
            Number number = (Number) value;
            Long valueOf = Long.valueOf((long) number.doubleValue());
            Long l = ((double) valueOf.longValue()) == number.doubleValue() ? valueOf : null;
            if (l != null) {
                return l;
            }
        } else {
            if (value instanceof Map) {
                Map map = (Map) value;
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    linkedHashMap.put(key, value2 != null ? normalizeJsonValue(value2) : null);
                }
                return linkedHashMap;
            }
            if (value instanceof List) {
                Iterable iterable = (Iterable) value;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    arrayList.add(next != null ? normalizeJsonValue(next) : null);
                }
                return arrayList;
            }
        }
        return value;
    }

    private final Map<String, Object> toEventProperties(Effect.LogFlowEvent logFlowEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : logFlowEvent.getParams().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!jsInternalKeys.contains(key) && value != null) {
                linkedHashMap.put(key, normalizeJsonValue(value));
            }
        }
        linkedHashMap.put(StatsEvent.f40761z, logFlowEvent.getName());
        Object obj = logFlowEvent.getParams().get("instanceId");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            linkedHashMap.put("screen_id", str);
        }
        return linkedHashMap;
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(final Effect effect, Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.LogShowFlow) {
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new AnalyticsEffectHandler$handle$1(this));
            Adapty.logShowFlow(((Effect.LogShowFlow) effect).getFlow(), new ErrorCallback() { // from class: com.adapty.ui.internal.store.AnalyticsEffectHandler$handle$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.adapty.utils.Callback
                public final void onResult(AdaptyError adaptyError) {
                    if (adaptyError != null) {
                        UtilsKt.log(AdaptyLogLevel.ERROR, new AnalyticsEffectHandler$handle$2$onResult$1(AnalyticsEffectHandler.this, adaptyError));
                    } else {
                        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AnalyticsEffectHandler$handle$2$onResult$2(AnalyticsEffectHandler.this));
                    }
                }
            });
        } else if (effect instanceof Effect.LogFlowEvent) {
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new AnalyticsEffectHandler$handle$3(this, effect));
            Effect.LogFlowEvent logFlowEvent = (Effect.LogFlowEvent) effect;
            Adapty.logFlowEvent(logFlowEvent.getFlow(), logFlowEvent.getViewConfigurationId(), toEventProperties(logFlowEvent), new ErrorCallback() { // from class: com.adapty.ui.internal.store.AnalyticsEffectHandler$handle$4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.adapty.utils.Callback
                public final void onResult(AdaptyError adaptyError) {
                    if (adaptyError != null) {
                        UtilsKt.log(AdaptyLogLevel.ERROR, new AnalyticsEffectHandler$handle$4$onResult$1(AnalyticsEffectHandler.this, effect, adaptyError));
                    } else {
                        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AnalyticsEffectHandler$handle$4$onResult$2(AnalyticsEffectHandler.this, effect));
                    }
                }
            });
        }
    }
}
