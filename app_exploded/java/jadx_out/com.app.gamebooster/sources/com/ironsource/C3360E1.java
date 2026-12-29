package com.ironsource;

import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.EN0;
import p000.PN0;
import p000.RunnableC0710KY;
import p000.XN0;

/* renamed from: com.ironsource.E1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3360E1 implements InterfaceC4988f2 {

    /* renamed from: com.ironsource.E1$a */
    public static final class a implements PN0 {

        /* renamed from: a */
        private final InterfaceC3333Ca f28324a;

        /* renamed from: com.ironsource.E1$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C8626a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f28325a;

            static {
                int[] iArr = new int[EN0.values().length];
                try {
                    iArr[EN0.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EN0.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EN0.ON_PAUSE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EN0.ON_STOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f28325a = iArr;
            }
        }

        public a(InterfaceC3333Ca interfaceC3333Ca) {
            AbstractC10379bz0.m10865q(interfaceC3333Ca, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f28324a = interfaceC3333Ca;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m18184a(EN0 en0, a aVar) {
            int i = C8626a.f28325a[en0.ordinal()];
            if (i == 1) {
                aVar.f28324a.mo17918b();
                return;
            }
            if (i == 2) {
                aVar.f28324a.mo17919c();
            } else if (i == 3) {
                aVar.f28324a.mo17920d();
            } else {
                if (i != 4) {
                    return;
                }
                aVar.f28324a.mo17917a();
            }
        }

        public boolean equals(Object obj) {
            InterfaceC3333Ca interfaceC3333Ca = this.f28324a;
            a aVar = obj instanceof a ? (a) obj : null;
            return AbstractC10379bz0.m10859k(interfaceC3333Ca, aVar != null ? aVar.f28324a : null);
        }

        public int hashCode() {
            return this.f28324a.hashCode();
        }

        @Override // p000.PN0
        public void onStateChanged(XN0 xn0, EN0 en0) {
            AbstractC10379bz0.m10865q(xn0, "source");
            AbstractC10379bz0.m10865q(en0, "event");
            IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, new RunnableC5411wh(1, en0, this), 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m18178c(InterfaceC3333Ca interfaceC3333Ca) {
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21152i;
        ProcessLifecycleOwner.f21152i.f21158f.mo3078a(new a(interfaceC3333Ca));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m18179d(InterfaceC3333Ca interfaceC3333Ca) {
        ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21152i;
        ProcessLifecycleOwner.f21152i.f21158f.mo3079b(new a(interfaceC3333Ca));
    }

    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: a */
    public void mo18182a(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC0710KY(interfaceC3333Ca, 1), 0L, 2, null);
    }

    @Override // com.ironsource.InterfaceC4988f2
    /* renamed from: b */
    public void mo18183b(InterfaceC3333Ca interfaceC3333Ca) {
        AbstractC10379bz0.m10865q(interfaceC3333Ca, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC0710KY(interfaceC3333Ca, 0), 0L, 2, null);
    }
}
