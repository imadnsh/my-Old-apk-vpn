package com.adapty.internal.domain;

import com.adapty.internal.domain.CheckPoint;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;", "", "()V", "checkpoints", "Ljava/util/HashMap;", "", "Lcom/adapty/internal/domain/CheckPoint;", "Lkotlin/collections/HashMap;", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "get", "requestId", "getAndUpdate", "checkPoint", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class FetchPaywallCheckpointHolder {
    private final HashMap<String, CheckPoint> checkpoints = new HashMap<>();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public final CheckPoint get(String requestId) {
        AbstractC10379bz0.m10865q(requestId, "requestId");
        try {
            this.lock.readLock().lock();
            CheckPoint checkPoint = this.checkpoints.get(requestId);
            if (checkPoint == null) {
                checkPoint = CheckPoint.Unspecified.INSTANCE;
            }
            AbstractC10379bz0.m10864p(checkPoint, "{\n            lock.readL…int.Unspecified\n        }");
            this.lock.readLock().unlock();
            return checkPoint;
        } catch (Throwable th) {
            this.lock.readLock().unlock();
            throw th;
        }
    }

    public final CheckPoint getAndUpdate(String requestId, CheckPoint checkPoint) {
        AbstractC10379bz0.m10865q(requestId, "requestId");
        AbstractC10379bz0.m10865q(checkPoint, "checkPoint");
        try {
            this.lock.writeLock().lock();
            CheckPoint checkPoint2 = this.checkpoints.get(requestId);
            if (checkPoint2 == null) {
                checkPoint2 = CheckPoint.Unspecified.INSTANCE;
            }
            AbstractC10379bz0.m10864p(checkPoint2, "checkpoints[requestId] ?: CheckPoint.Unspecified");
            if (checkPoint instanceof CheckPoint.Unspecified) {
                this.checkpoints.remove(requestId);
            } else if (checkPoint instanceof CheckPoint.TimeOut) {
                this.checkpoints.put(requestId, checkPoint);
            } else if (checkPoint instanceof CheckPoint.VariationAssigned) {
                this.checkpoints.put(requestId, checkPoint);
            }
            this.lock.writeLock().unlock();
            return checkPoint2;
        } catch (Throwable th) {
            this.lock.writeLock().unlock();
            throw th;
        }
    }
}
