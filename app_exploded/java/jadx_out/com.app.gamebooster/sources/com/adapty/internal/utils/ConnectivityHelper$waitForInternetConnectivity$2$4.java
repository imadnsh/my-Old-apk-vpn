package com.adapty.internal.utils;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "it", "LTi2;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ConnectivityHelper$waitForInternetConnectivity$2$4 extends EI0 implements Function1 {
    final /* synthetic */ ConnectivityHelper$waitForInternetConnectivity$2$callback$1 $callback;
    final /* synthetic */ AtomicBoolean $isResumed;
    final /* synthetic */ ConnectivityHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityHelper$waitForInternetConnectivity$2$4(AtomicBoolean atomicBoolean, ConnectivityHelper connectivityHelper, ConnectivityHelper$waitForInternetConnectivity$2$callback$1 connectivityHelper$waitForInternetConnectivity$2$callback$1) {
        super(1);
        this.$isResumed = atomicBoolean;
        this.this$0 = connectivityHelper;
        this.$callback = connectivityHelper$waitForInternetConnectivity$2$callback$1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Ti2.f14964a;
    }

    public final void invoke(Throwable th) {
        if (this.$isResumed.compareAndSet(false, true)) {
            ConnectivityHelper connectivityHelper = this.this$0;
            connectivityHelper.unregisterNetworkCallbackQuietly(connectivityHelper.connectivityManager, this.$callback);
        }
    }
}
