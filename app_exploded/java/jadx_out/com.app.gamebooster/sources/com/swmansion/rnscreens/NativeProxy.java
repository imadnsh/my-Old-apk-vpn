package com.swmansion.rnscreens;

import com.facebook.jni.HybridData;
import com.facebook.react.fabric.FabricUIManager;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import p000.DM1;
import p000.InterfaceC7539kV;
import p000.RunnableC12687q61;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007H\u0086 ¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m32050d2 = {"Lcom/swmansion/rnscreens/NativeProxy;", "", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "LTi2;", "nativeAddMutationsListener", "(Lcom/facebook/react/fabric/FabricUIManager;)V", "cleanupExpiredMountingCoordinators", "()V", "invalidateNative", "", "screenTag", "notifyScreenRemoved", "(I)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NativeProxy {

    /* renamed from: a */
    public static final ConcurrentHashMap f41324a = new ConcurrentHashMap();

    @InterfaceC7539kV
    private final HybridData mHybridData = initHybrid();

    private final native HybridData initHybrid();

    public final native void cleanupExpiredMountingCoordinators();

    public final native void invalidateNative();

    public final native void nativeAddMutationsListener(FabricUIManager fabricUIManager);

    @InterfaceC7539kV
    public final void notifyScreenRemoved(int screenTag) {
        WeakReference weakReference = (WeakReference) f41324a.get(Integer.valueOf(screenTag));
        if (weakReference == null) {
            return;
        }
        DM1 dm1 = (DM1) weakReference.get();
        if (dm1 == null) {
            AbstractC6925S.m30769z("[RNScreens]", "Reference stored in NativeProxy for tag " + screenTag + " no longer points to valid object.");
            return;
        }
        if (dm1.post(new RunnableC12687q61(dm1, 0))) {
            return;
        }
        AbstractC6925S.m30769z("[RNScreens]", "Failed to schedule removal transition start for screen with tag " + screenTag);
    }
}
