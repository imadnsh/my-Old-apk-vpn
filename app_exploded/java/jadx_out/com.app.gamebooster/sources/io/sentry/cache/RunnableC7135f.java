package io.sentry.cache;

import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.tape.AbstractC7142f;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.sentry.cache.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC7135f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48610a;

    /* renamed from: b */
    public final /* synthetic */ C7136g f48611b;

    public /* synthetic */ RunnableC7135f(C7136g c7136g, int i) {
        this.f48610a = i;
        this.f48611b = c7136g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.f48610a) {
            case 0:
                C7136g c7136g = this.f48611b;
                ConcurrentLinkedQueue concurrentLinkedQueue = c7136g.f48618d;
                ConcurrentHashMap concurrentHashMap = c7136g.f48617c;
                AtomicBoolean atomicBoolean = c7136g.f48619e;
                try {
                    try {
                        new RunnableC7135f(c7136g, 1).run();
                    } catch (Throwable th) {
                        c7136g.f48615a.getLogger().mo30504f(EnumC7361t2.ERROR, "Serialization task failed", th);
                    }
                    if (isEmpty) {
                        if (isEmpty2) {
                            return;
                        }
                    }
                    return;
                } finally {
                    atomicBoolean.set(false);
                    if (!concurrentHashMap.isEmpty() || !concurrentLinkedQueue.isEmpty()) {
                        c7136g.m30982s();
                    }
                }
            default:
                C7136g c7136g2 = this.f48611b;
                SentryAndroidOptions sentryAndroidOptions = c7136g2.f48615a;
                ConcurrentHashMap concurrentHashMap2 = c7136g2.f48617c;
                for (String str : concurrentHashMap2.keySet()) {
                    Object remove = concurrentHashMap2.remove(str);
                    if (remove != null) {
                        if (remove == C7136g.f48613g) {
                            c7136g2.m30979n(str);
                        } else {
                            AbstractC7130a.m30967d(sentryAndroidOptions, remove, ".scope-cache", str);
                        }
                    }
                }
                AbstractC7142f abstractC7142f = (AbstractC7142f) c7136g2.f48616b.m31291a();
                boolean z = false;
                while (true) {
                    Object poll = c7136g2.f48618d.poll();
                    if (poll == null) {
                        if (z) {
                            try {
                                abstractC7142f.mo30985k0();
                                return;
                            } catch (IOException e) {
                                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to sync breadcrumbs file queue", e);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        if (poll == C7136g.f48614h) {
                            abstractC7142f.clear();
                        } else {
                            abstractC7142f.mo30983h0((C7176g) poll);
                        }
                        z = true;
                    } catch (IOException e2) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to apply breadcrumb change to file queue", e2);
                    }
                }
        }
    }
}
