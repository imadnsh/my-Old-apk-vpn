package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C13786ws1;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.LV1;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$1", m28806f = "AndroidGetLifecycleFlow.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_IMAGE_DOWNSAMPLED_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lzs1;", "Lcom/unity3d/ads/core/domain/LifecycleEvent;", "LTi2;", "<anonymous>", "(Lzs1;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidGetLifecycleFlow$invoke$1 extends P32 implements Function2 {
    final /* synthetic */ Application $applicationContext;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidGetLifecycleFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGetLifecycleFlow$invoke$1(Application application, AndroidGetLifecycleFlow androidGetLifecycleFlow, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$applicationContext = application;
        this.this$0 = androidGetLifecycleFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$emit(InterfaceC14273zs1 interfaceC14273zs1, AndroidGetLifecycleFlow androidGetLifecycleFlow, LifecycleEvent lifecycleEvent) {
        Logger logger;
        try {
            ((C13786ws1) interfaceC14273zs1).mo30060l(lifecycleEvent);
        } catch (Throwable th) {
            logger = androidGetLifecycleFlow.logger;
            Logger.DefaultImpls.error$default(logger, "Unity Ads failed to observe the activity lifecycle: ".concat(th.getClass().getName()), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$0(Application application, AndroidGetLifecycleFlow$invoke$1$listener$1 androidGetLifecycleFlow$invoke$1$listener$1) {
        application.unregisterActivityLifecycleCallbacks(androidGetLifecycleFlow$invoke$1$listener$1);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidGetLifecycleFlow$invoke$1 androidGetLifecycleFlow$invoke$1 = new AndroidGetLifecycleFlow$invoke$1(this.$applicationContext, this.this$0, interfaceC8489yF);
        androidGetLifecycleFlow$invoke$1.L$0 = obj;
        return androidGetLifecycleFlow$invoke$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidGetLifecycleFlow$invoke$1) create(interfaceC14273zs1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application$ActivityLifecycleCallbacks, com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$1$listener$1] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            final InterfaceC14273zs1 interfaceC14273zs1 = (InterfaceC14273zs1) this.L$0;
            final AndroidGetLifecycleFlow androidGetLifecycleFlow = this.this$0;
            final ?? r1 = new Application.ActivityLifecycleCallbacks() { // from class: com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$1$listener$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Created(new WeakReference(activity), bundle));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Destroyed(new WeakReference(activity)));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Paused(new WeakReference(activity)));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Resumed(new WeakReference(activity)));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AbstractC10379bz0.m10865q(bundle, "bundle");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.SaveInstanceState(new WeakReference(activity), bundle));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Started(new WeakReference(activity)));
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    AbstractC10379bz0.m10865q(activity, "activity");
                    AndroidGetLifecycleFlow$invoke$1.invokeSuspend$emit(InterfaceC14273zs1.this, androidGetLifecycleFlow, new LifecycleEvent.Stopped(new WeakReference(activity)));
                }
            };
            this.$applicationContext.registerActivityLifecycleCallbacks(r1);
            final Application application = this.$applicationContext;
            InterfaceC13254te0 interfaceC13254te0 = new InterfaceC13254te0() { // from class: com.unity3d.ads.core.domain.c
                @Override // p000.InterfaceC13254te0
                public final Object invoke() {
                    Ti2 invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = AndroidGetLifecycleFlow$invoke$1.invokeSuspend$lambda$0(application, r1);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (LV1.m4387j(interfaceC14273zs1, interfaceC13254te0, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
