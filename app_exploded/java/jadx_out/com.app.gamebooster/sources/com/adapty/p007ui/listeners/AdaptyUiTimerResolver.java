package com.adapty.p007ui.listeners;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Date;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "", "timerEndAtDate", "Ljava/util/Date;", "timerId", "", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface AdaptyUiTimerResolver {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final AdaptyUiTimerResolver Default = new AdaptyUiTimerResolver() { // from class: com.adapty.ui.listeners.AdaptyUiTimerResolver$Companion$Default$1
        @Override // com.adapty.p007ui.listeners.AdaptyUiTimerResolver
        public final Date timerEndAtDate(String str) {
            AbstractC10379bz0.m10865q(str, "<anonymous parameter 0>");
            return new Date(System.currentTimeMillis() + 3600000);
        }
    };

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/listeners/AdaptyUiTimerResolver$Companion;", "", "()V", "Default", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    Date timerEndAtDate(String timerId);
}
