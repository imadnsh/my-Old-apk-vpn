package com.adapty.internal.utils;

import com.adapty.utils.AdaptyLogHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/internal/utils/Logger;", "", "<init>", "()V", "", "messageLogLevelValue", "", "canLog", "(I)Z", "Lcom/adapty/utils/AdaptyLogLevel;", "messageLogLevel", "Lkotlin/Function0;", "", "msg", "LTi2;", CreativeInfo.f40177f, "(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V", "logLevel", "Lcom/adapty/utils/AdaptyLogLevel;", "Lcom/adapty/utils/AdaptyLogHandler;", "logHandler", "Lcom/adapty/utils/AdaptyLogHandler;", "Ljava/util/concurrent/ExecutorService;", "logExecutor$delegate", "Lkotlin/Lazy;", "getLogExecutor", "()Ljava/util/concurrent/ExecutorService;", "logExecutor", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Logger {
    public static final Logger INSTANCE = new Logger();
    public static AdaptyLogLevel logLevel = AdaptyLogLevel.NONE;
    public static volatile AdaptyLogHandler logHandler = new DefaultLogHandler();

    /* renamed from: logExecutor$delegate, reason: from kotlin metadata */
    private static final Lazy logExecutor = AbstractC13019s81.m34078U(Logger$logExecutor$2.INSTANCE);

    private Logger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canLog(int messageLogLevelValue) {
        return (logLevel.value & messageLogLevelValue) == messageLogLevelValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getLogExecutor() {
        Object value = logExecutor.getValue();
        AbstractC10379bz0.m10864p(value, "<get-logExecutor>(...)");
        return (ExecutorService) value;
    }

    public final void log(AdaptyLogLevel messageLogLevel, InterfaceC13254te0 msg) {
        AbstractC10379bz0.m10865q(messageLogLevel, "messageLogLevel");
        AbstractC10379bz0.m10865q(msg, "msg");
        if (canLog(messageLogLevel.value)) {
            AbstractC0804Lz.m4603t(messageLogLevel, (String) msg.invoke(), getLogExecutor());
        }
    }
}
