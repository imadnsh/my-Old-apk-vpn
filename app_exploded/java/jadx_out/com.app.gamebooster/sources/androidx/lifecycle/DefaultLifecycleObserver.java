package androidx.lifecycle;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.WN0;
import p000.XN0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m32050d2 = {"Landroidx/lifecycle/DefaultLifecycleObserver;", "LWN0;", "LXN0;", "owner", "LTi2;", "onCreate", "(LXN0;)V", "onStart", C5126m4.i.f36000x0, C5126m4.i.f35998w0, "onStop", "onDestroy", "lifecycle-common"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface DefaultLifecycleObserver extends WN0 {
    default void onCreate(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }

    default void onDestroy(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }

    default void onPause(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }

    default void onResume(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }

    default void onStart(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }

    default void onStop(XN0 owner) {
        AbstractC10379bz0.m10865q(owner, "owner");
    }
}
