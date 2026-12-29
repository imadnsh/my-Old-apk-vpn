package com.ironsource;

import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.o8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5215o8<T> {

    /* renamed from: com.ironsource.o8$a */
    public static class a<ListenerType> implements InterfaceC5215o8<ListenerType> {

        /* renamed from: a */
        private ListenerType f36902a;

        /* renamed from: com.ironsource.o8$a$a, reason: collision with other inner class name */
        public static final class C8637a extends AbstractRunnableC4983a {

            /* renamed from: b */
            final /* synthetic */ Runnable f36903b;

            public C8637a(Runnable runnable) {
                this.f36903b = runnable;
            }

            @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
            /* renamed from: a */
            public void mo20287a() {
                this.f36903b.run();
            }
        }

        /* renamed from: a */
        public final ListenerType m23225a() {
            return this.f36902a;
        }

        /* renamed from: b */
        public final void m23228b(ListenerType listenertype) {
            this.f36902a = listenertype;
        }

        /* renamed from: a */
        public static /* synthetic */ void m23224a(a aVar, Runnable runnable, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeOnUIThreadIfConditionMet");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            aVar.m23226a(runnable, z);
        }

        /* renamed from: a */
        public final void m23226a(Runnable runnable, boolean z) {
            AbstractC10379bz0.m10865q(runnable, "runnable");
            if (z) {
                IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C8637a(runnable), 0L, 2, null);
            }
        }

        /* renamed from: a */
        public final void m23227a(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            AbstractC10379bz0.m10865q(str2, "message");
            IronLog.CALLBACK.info(str2 + " instanceId=" + str);
        }

        @Override // com.ironsource.InterfaceC5215o8
        /* renamed from: a */
        public void mo23223a(ListenerType listenertype) {
            this.f36902a = listenertype;
        }
    }

    /* renamed from: a */
    void mo23223a(T t);
}
