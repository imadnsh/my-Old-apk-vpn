package com.margelo.nitro.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Keep
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m32050d2 = {"Lcom/margelo/nitro/utils/ThreadUtils;", "", "<init>", "()V", "Companion", "react-native-nitro-modules_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ThreadUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final Handler handler = new Handler(Looper.getMainLooper());

    @Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/margelo/nitro/utils/ThreadUtils$Companion;", "", "", "getCurrentThreadName", "()Ljava/lang/String;", "name", "LTi2;", "setCurrentThreadName", "(Ljava/lang/String;)V", "", "isOnUIThread", "()Z", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "react-native-nitro-modules_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        @InterfaceC7539kV
        @Keep
        public final String getCurrentThreadName() {
            String name = Thread.currentThread().getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            return name;
        }

        @InterfaceC7539kV
        @Keep
        public final boolean isOnUIThread() {
            return AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper());
        }

        @InterfaceC7539kV
        @Keep
        public final void runOnUIThread(Runnable runnable) {
            AbstractC10379bz0.m10865q(runnable, "runnable");
            ThreadUtils.handler.post(runnable);
        }

        @InterfaceC7539kV
        @Keep
        public final void setCurrentThreadName(String name) {
            AbstractC10379bz0.m10865q(name, "name");
            Thread.currentThread().setName(name);
        }
    }

    @InterfaceC7539kV
    @Keep
    public static final String getCurrentThreadName() {
        return INSTANCE.getCurrentThreadName();
    }

    @InterfaceC7539kV
    @Keep
    public static final boolean isOnUIThread() {
        return INSTANCE.isOnUIThread();
    }

    @InterfaceC7539kV
    @Keep
    public static final void runOnUIThread(Runnable runnable) {
        INSTANCE.runOnUIThread(runnable);
    }

    @InterfaceC7539kV
    @Keep
    public static final void setCurrentThreadName(String str) {
        INSTANCE.setCurrentThreadName(str);
    }
}
