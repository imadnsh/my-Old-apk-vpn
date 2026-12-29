package com.facebook.react.runtime;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9947Xz1;
import p000.ExecutorC8284v9;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0014\u0010\r¨\u0006\u0018"}, m32050d2 = {"Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "Ljava/io/Closeable;", "Lcom/facebook/react/runtime/ReactHostImpl;", "reactHostImpl", "<init>", "(Lcom/facebook/react/runtime/ReactHostImpl;)V", "Ljava/util/concurrent/Executor;", "executor", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/util/concurrent/Executor;)Lcom/facebook/jni/HybridData;", "LTi2;", "sendDebuggerResumeCommand", "()V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "", "isValid", "()Z", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "Companion", "Xz1", "v9", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactHostInspectorTarget implements Closeable {
    private static final C9947Xz1 Companion = new C9947Xz1();
    private final HybridData mHybridData;

    static {
        SoLoader.m16276m("rninstance");
    }

    public ReactHostInspectorTarget(ReactHostImpl reactHostImpl) {
        AbstractC10379bz0.m10865q(reactHostImpl, "reactHostImpl");
        this.mHybridData = initHybrid(reactHostImpl, new ExecutorC8284v9(6));
    }

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid(ReactHostImpl reactHostImpl, Executor executor);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    public final boolean isValid() {
        return this.mHybridData.isValid();
    }

    public final native void sendDebuggerResumeCommand();
}
