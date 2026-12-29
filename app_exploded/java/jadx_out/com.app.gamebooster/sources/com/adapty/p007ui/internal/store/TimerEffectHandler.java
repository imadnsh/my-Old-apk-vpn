package com.adapty.p007ui.internal.store;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.Message;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/TimerEffectHandler;", "Lcom/adapty/ui/internal/store/EffectHandler;", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "<init>", "(Lcom/adapty/internal/data/cache/CacheRepository;)V", "", "key", "", "isPersisted", "", "now", "durationSeconds", "resolveReusable", "(Ljava/lang/String;ZJJ)J", "Lcom/adapty/ui/internal/store/Effect;", "effect", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "handle", "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V", "Lcom/adapty/internal/data/cache/CacheRepository;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TimerEffectHandler implements EffectHandler {
    private final CacheRepository cacheRepository;

    public TimerEffectHandler(CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.cacheRepository = cacheRepository;
    }

    private final long resolveReusable(String key, boolean isPersisted, long now, long durationSeconds) {
        Long longValue = this.cacheRepository.getLongValue(key, isPersisted);
        if (longValue != null && longValue.longValue() > now) {
            return longValue.longValue();
        }
        long j = now + durationSeconds;
        this.cacheRepository.setLongValue(key, j, isPersisted);
        return j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.adapty.p007ui.internal.store.EffectHandler
    public void handle(Effect effect, Function1 dispatch) {
        long durationSeconds;
        long time;
        AbstractC10379bz0.m10865q(effect, "effect");
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        if (effect instanceof Effect.ResolveTimerCommand) {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Effect.ResolveTimerCommand resolveTimerCommand = (Effect.ResolveTimerCommand) effect;
            String m34592j = AbstractC13186t92.m34592j(resolveTimerCommand.getPlacementId(), "_timer_", resolveTimerCommand.getTimerId(), "_end");
            String behavior = resolveTimerCommand.getBehavior();
            switch (behavior.hashCode()) {
                case -1349088399:
                    if (behavior.equals(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM)) {
                        time = resolveTimerCommand.getTimerResolver().timerEndAtDate(resolveTimerCommand.getTimerId()).getTime() / 1000;
                        break;
                    }
                    durationSeconds = resolveTimerCommand.getDurationSeconds();
                    time = durationSeconds + currentTimeMillis;
                    break;
                case -567202649:
                    if (behavior.equals("continue")) {
                        time = resolveReusable(m34592j, false, currentTimeMillis, resolveTimerCommand.getDurationSeconds());
                        break;
                    }
                    durationSeconds = resolveTimerCommand.getDurationSeconds();
                    time = durationSeconds + currentTimeMillis;
                    break;
                case 847815027:
                    if (behavior.equals("persisted")) {
                        time = resolveReusable(m34592j, true, currentTimeMillis, resolveTimerCommand.getDurationSeconds());
                        break;
                    }
                    durationSeconds = resolveTimerCommand.getDurationSeconds();
                    time = durationSeconds + currentTimeMillis;
                    break;
                case 1097506319:
                    if (behavior.equals("restart")) {
                        durationSeconds = resolveTimerCommand.getDurationSeconds();
                        time = durationSeconds + currentTimeMillis;
                        break;
                    }
                    durationSeconds = resolveTimerCommand.getDurationSeconds();
                    time = durationSeconds + currentTimeMillis;
                default:
                    durationSeconds = resolveTimerCommand.getDurationSeconds();
                    time = durationSeconds + currentTimeMillis;
                    break;
            }
            dispatch.invoke(new Message.TimerCommandResolved(resolveTimerCommand.getTimerId(), time));
        }
    }
}
