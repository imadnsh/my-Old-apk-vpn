package com.unity3d.ads.adplayer;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", HandleInvocationsFromAdViewer.KEY_FLAGS, "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "rootIntent", "LTi2;", "onTaskRemoved", "(Landroid/content/Intent;)V", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdTaskRemovalDetectionService extends Service {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicBoolean taskRemovedDuringShow = new AtomicBoolean(false);

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/AdTaskRemovalDetectionService$Companion;", "", "<init>", "()V", "LTi2;", "arm", "markTaskRemoved", "", "consumeTaskRemoved", "()Z", "Landroid/content/Context;", "context", "start", "(Landroid/content/Context;)V", "stop", "Ljava/util/concurrent/atomic/AtomicBoolean;", "taskRemovedDuringShow", "Ljava/util/concurrent/atomic/AtomicBoolean;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void arm() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(false);
        }

        public final boolean consumeTaskRemoved() {
            return AdTaskRemovalDetectionService.taskRemovedDuringShow.getAndSet(false);
        }

        public final void markTaskRemoved() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(true);
        }

        public final void start(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            try {
                context.startService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class));
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
        }

        public final void stop(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            try {
                context.stopService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class));
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
        }

        private Companion() {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        INSTANCE.arm();
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        INSTANCE.markTaskRemoved();
        stopSelf();
    }
}
