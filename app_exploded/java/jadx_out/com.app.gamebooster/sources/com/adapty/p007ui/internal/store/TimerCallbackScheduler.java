package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.store.Effect;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;
import p000.ZA0;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/store/TimerCallbackScheduler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "LSG;", "scope", "<init>", "(LSG;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "LSG;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "LZA0;", "activeJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TimerCallbackScheduler implements EffectHandler {
    private final ConcurrentHashMap<String, ZA0> activeJobs;
    private final InterfaceC1218SG scope;

    public TimerCallbackScheduler(InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        this.scope = interfaceC1218SG;
        this.activeJobs = new ConcurrentHashMap<>();
    }

    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, Function1 dispatch) {
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.ScheduleTimerCallback) {
            Effect.ScheduleTimerCallback scheduleTimerCallback = (Effect.ScheduleTimerCallback) effect;
            ZA0 remove = this.activeJobs.remove(scheduleTimerCallback.getTimerId());
            if (remove != null) {
                remove.mo8854c(null);
            }
            this.activeJobs.put(scheduleTimerCallback.getTimerId(), AbstractC13263th0.m34687G(this.scope, null, null, new TimerCallbackScheduler$handle$1(effect, this, dispatch, null), 3));
        }
    }
}
