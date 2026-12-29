package p000;

import android.app.Activity;
import android.util.Log;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.crossplatform.p005ui.FlowUiData;
import com.adapty.internal.crossplatform.p005ui.FlowUiManager;
import com.adapty.internal.crossplatform.p005ui.FlowUiManager$observerModeHandlerOrNull$1;
import com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.applovin.impl.AbstractActivityC2709p;
import com.applovin.impl.AbstractActivityC2726q;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2689n;
import com.applovin.impl.C2692n2;
import com.applovin.impl.C2735q8;
import com.applovin.impl.C2832v2;
import com.applovin.impl.C2852x4;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.privacy.cmp.C2725a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinPostbackListener;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.PromiseImpl;
import expo.modules.storereview.RMTaskException;
import expo.modules.storereview.RMUnsuccessfulTaskException;
import io.sentry.C6826L;
import io.sentry.C7161d3;
import io.sentry.C7171f3;
import io.sentry.C7180g3;
import io.sentry.C7230k2;
import io.sentry.EnumC7166e3;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6800E1;
import io.sentry.InterfaceC6804F1;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7202i3;
import io.sentry.InterfaceC7256o;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C6944c;
import io.sentry.android.core.C6948d;
import io.sentry.android.core.RunnableC6942b;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.gestures.GestureDetectorOnGestureListenerC6966g;
import io.sentry.hints.InterfaceC7186a;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7385a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1531X5 implements OnCompleteListener, JNIAsyncFunctionBody, Continuation, InterfaceC13171t42, AdaptyUiObserverModeHandler.RestoreHandler, C2852x4.a, InterfaceC13514vA1, OnSuccessListener, InterfaceC14025yK1, JNIFunctionBody, Pj2, ConsentInformation.OnConsentInfoUpdateSuccessListener, UserMessagingPlatform.OnConsentFormLoadFailureListener, InterfaceC6800E1, InterfaceC7202i3, InterfaceC6804F1, AbstractViewOnClickListenerC2841w2.a, C2852x4.b {

    /* renamed from: a */
    public final /* synthetic */ int f17392a;

    /* renamed from: b */
    public final /* synthetic */ Object f17393b;

    /* renamed from: c */
    public final /* synthetic */ Object f17394c;

    /* renamed from: d */
    public final /* synthetic */ Object f17395d;

    public /* synthetic */ C1531X5(C2725a c2725a, Activity activity, C2725a.a aVar) {
        this.f17392a = 18;
        this.f17393b = c2725a;
        this.f17395d = activity;
        this.f17394c = aVar;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
    /* renamed from: a */
    public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
        switch (this.f17392a) {
            case 23:
                ((AbstractActivityC2709p) this.f17393b).m13636a((C2782l) this.f17394c, (C2689n) this.f17395d, c2692n2, c2832v2);
                break;
            default:
                ((AbstractActivityC2726q) this.f17393b).m13761a((List) this.f17394c, (C2782l) this.f17395d, c2692n2, c2832v2);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b A[SYNTHETIC] */
    @Override // p000.InterfaceC14025yK1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1531X5.apply(java.lang.Object):java.lang.Object");
    }

    @Override // io.sentry.InterfaceC6800E1
    /* renamed from: b */
    public void mo8129b(C7171f3 c7171f3) {
        ConcurrentHashMap concurrentHashMap;
        C11569jG0 c11569jG0 = (C11569jG0) this.f17393b;
        C7230k2 c7230k2 = (C7230k2) this.f17394c;
        C6826L c6826l = (C6826L) this.f17395d;
        if (c7171f3 == null) {
            ((SentryAndroidOptions) c11569jG0.f49897b).getLogger().mo30505i(EnumC7361t2.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        String str = null;
        EnumC7166e3 enumC7166e3 = c7230k2.m31153f() != null ? EnumC7166e3.Crashed : null;
        boolean z = EnumC7166e3.Crashed == enumC7166e3 || c7230k2.m31154g();
        C7302r c7302r = c7230k2.f47586d;
        String str2 = (c7302r == null || (concurrentHashMap = c7302r.f49129f) == null || !concurrentHashMap.containsKey("user-agent")) ? null : (String) c7230k2.f47586d.f49129f.get("user-agent");
        Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
        if (m30524b instanceof InterfaceC7186a) {
            str = ((InterfaceC7186a) m30524b).mo30700e();
            enumC7166e3 = EnumC7166e3.Abnormal;
        }
        if (!c7171f3.m31117c(enumC7166e3, str2, z, str) || c7171f3.f48705g == EnumC7166e3.Ok) {
            return;
        }
        c7171f3.m31116b(new Date());
    }

    @Override // io.sentry.InterfaceC7202i3
    /* renamed from: c */
    public void mo8130c(C7180g3 c7180g3) {
        C6944c m5352c;
        C7161d3 c7161d3 = (C7161d3) this.f17393b;
        InterfaceC7202i3 interfaceC7202i3 = (InterfaceC7202i3) this.f17394c;
        AtomicReference atomicReference = (AtomicReference) this.f17395d;
        if (interfaceC7202i3 != null) {
            interfaceC7202i3.mo8130c(c7180g3);
        }
        C6948d c6948d = c7161d3.f48683r.f49194i;
        if (c6948d != null) {
            ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) c6948d.f47922a;
            WeakReference weakReference = (WeakReference) c6948d.f47923b;
            String str = (String) c6948d.f47924c;
            int i = ActivityLifecycleIntegration.f47641v;
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                C0983Ok c0983Ok = activityLifecycleIntegration.f47659r;
                C7307w eventId = c7161d3.getEventId();
                C7385a c7385a = (C7385a) c0983Ok.f11085f;
                c7385a.m31259c();
                try {
                    if (c0983Ok.m5354e()) {
                        C6944c c6944c = null;
                        c0983Ok.m5355f(new RunnableC6942b(c0983Ok, activity, 1), null);
                        C6944c c6944c2 = (C6944c) ((WeakHashMap) c0983Ok.f11083d).remove(activity);
                        if (c6944c2 != null && (m5352c = c0983Ok.m5352c()) != null) {
                            c6944c = new C6944c(m5352c.f47911a - c6944c2.f47911a, m5352c.f47912b - c6944c2.f47912b, m5352c.f47913c - c6944c2.f47913c);
                        }
                        if (c6944c != null) {
                            int i2 = c6944c.f47913c;
                            int i3 = c6944c.f47912b;
                            int i4 = c6944c.f47911a;
                            if (i4 != 0 || i3 != 0 || i2 != 0) {
                                C7295n c7295n = new C7295n(Integer.valueOf(i4), "none");
                                C7295n c7295n2 = new C7295n(Integer.valueOf(i3), "none");
                                C7295n c7295n3 = new C7295n(Integer.valueOf(i2), "none");
                                HashMap hashMap = new HashMap();
                                hashMap.put("frames_total", c7295n);
                                hashMap.put("frames_slow", c7295n2);
                                hashMap.put("frames_frozen", c7295n3);
                                ((ConcurrentHashMap) c0983Ok.f11082c).put(eventId, hashMap);
                            }
                        }
                    }
                    c7385a.close();
                } catch (Throwable th) {
                    try {
                        c7385a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f47645d;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
                }
            }
        }
        InterfaceC7256o interfaceC7256o = c7161d3.f48682q;
        if (interfaceC7256o != null) {
            atomicReference.set(interfaceC7256o.mo30614e(c7161d3));
        }
    }

    @Override // p000.InterfaceC13171t42
    public Object execute() {
        C0093BP c0093bp = (C0093BP) this.f17393b;
        C1572Xk c1572Xk = (C1572Xk) this.f17394c;
        C0853Mk c0853Mk = (C0853Mk) this.f17395d;
        AK1 ak1 = (AK1) c0093bp.f1048d;
        ak1.getClass();
        EnumC10196as1 enumC10196as1 = c1572Xk.f17939c;
        String str = c0853Mk.f9594a;
        String str2 = c1572Xk.f17937a;
        String concat = "TRuntime.".concat("SQLiteEventStore");
        if (Log.isLoggable(concat, 3)) {
            Log.d(concat, "Storing event with priority=" + enumC10196as1 + ", name=" + str + " for destination " + str2);
        }
        ((Long) ak1.m151g(new C1531X5(ak1, c0853Mk, c1572Xk, 11))).getClass();
        c0093bp.f1045a.m10616a(c1572Xk, 1, false);
        return null;
    }

    @Override // io.sentry.InterfaceC6804F1
    /* renamed from: f */
    public void mo8131f(InterfaceC7317r0 interfaceC7317r0) {
        GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g = (GestureDetectorOnGestureListenerC6966g) this.f17393b;
        InterfaceC7168f0 interfaceC7168f0 = (InterfaceC7168f0) this.f17394c;
        InterfaceC7317r0 interfaceC7317r02 = (InterfaceC7317r0) this.f17395d;
        if (interfaceC7317r0 == null) {
            interfaceC7168f0.mo30454A(interfaceC7317r02);
        } else {
            gestureDetectorOnGestureListenerC6966g.f47997c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", interfaceC7317r02.getName());
        }
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        CodedException codedException;
        C12845r42 c12845r42 = (C12845r42) this.f17393b;
        String str = (String) this.f17394c;
        C6709hg c6709hg = (C6709hg) this.f17395d;
        AbstractC10379bz0.m10865q(objArr, "args");
        try {
            return c12845r42.f55932g.f58347a.mo6961q(c12845r42.f55933h.invoke(AbstractC6707he.m30079b(c12845r42, objArr, c6709hg)));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else if (th instanceof expo.modules.core.errors.CodedException) {
                expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                codedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
            } else {
                codedException = new UnexpectedException(th);
            }
            throw new FunctionCallException(c12845r42.f46419a, str, codedException);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f17392a) {
            case 0:
                AdaptyFlowDefaultEventListener.onShowAppRate$lambda$3$lambda$2((AdaptyFlowDefaultEventListener) this.f17393b, (HU1) this.f17394c, (Activity) this.f17395d, task);
                break;
            default:
                InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) this.f17393b;
                HU1 hu1 = (HU1) this.f17394c;
                Z02 z02 = (Z02) this.f17395d;
                AbstractC10379bz0.m10865q(task, "task");
                if (!task.isSuccessful()) {
                    interfaceC11830kt1.mo8870f(new RMUnsuccessfulTaskException());
                    break;
                } else {
                    II1 ii1 = (II1) task.getResult();
                    if (ii1 != null) {
                        Task m3210m = hu1.m3210m(z02.m32571b().m30096c(), ii1);
                        AbstractC10379bz0.m10864p(m3210m, "launchReviewFlow(...)");
                        if (m3210m.addOnCompleteListener(new WX0(interfaceC11830kt1, 20)) != null) {
                        }
                    }
                    interfaceC11830kt1.mo8870f(new RMTaskException());
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
    public void onConsentFormLoadFailure(FormError formError) {
        ((C2725a) this.f17393b).m13734a((C2725a.a) this.f17394c, (FormError) this.f17395d, formError);
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
    public void onConsentInfoUpdateSuccess() {
        ((C2725a) this.f17393b).m13729a((Activity) this.f17395d, (C2725a.a) this.f17394c);
    }

    @Override // com.adapty.ui.listeners.AdaptyUiObserverModeHandler.RestoreHandler
    public void onRestoreInitiated(AdaptyUiObserverModeHandler.RestoreStartCallback restoreStartCallback, AdaptyUiObserverModeHandler.RestoreFinishCallback restoreFinishCallback) {
        FlowUiManager$observerModeHandlerOrNull$1.getRestoreHandler$lambda$0((FlowUiManager) this.f17393b, (AdaptyUiEventListener) this.f17394c, (FlowUiData) this.f17395d, restoreStartCallback, restoreFinishCallback);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((RolloutsStateSubscriptionsHandler) this.f17393b).lambda$registerRolloutsStateSubscriber$1((Task) this.f17394c, (RolloutsStateSubscriber) this.f17395d, (ConfigContainer) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task lambda$createRealtimeConnection$0;
        Task lambda$activate$2;
        switch (this.f17392a) {
            case 2:
                lambda$createRealtimeConnection$0 = ((ConfigRealtimeHttpClient) this.f17393b).lambda$createRealtimeConnection$0((Task) this.f17394c, (Task) this.f17395d, task);
                return lambda$createRealtimeConnection$0;
            default:
                lambda$activate$2 = ((FirebaseRemoteConfig) this.f17393b).lambda$activate$2((Task) this.f17394c, (Task) this.f17395d, task);
                return lambda$activate$2;
        }
    }

    public /* synthetic */ C1531X5(Object obj, Object obj2, Object obj3, int i) {
        this.f17392a = i;
        this.f17393b = obj;
        this.f17394c = obj2;
        this.f17395d = obj3;
    }

    @Override // com.applovin.impl.C2852x4.a
    /* renamed from: a */
    public void mo8128a(Object obj) {
        switch (this.f17392a) {
            case 7:
                ((MediationServiceImpl) this.f17393b).m13068a((AbstractC2546c3) this.f17394c, (AbstractC2671a.a) this.f17395d, (String) obj);
                break;
            default:
                ((MediationServiceImpl) this.f17393b).m13082a((C2683h) this.f17394c, (C2852x4) this.f17395d, (String) obj);
                break;
        }
    }

    public /* synthetic */ C1531X5(WeakReference weakReference, String str, AbstractC6518em abstractC6518em, C6709hg c6709hg, int i) {
        this.f17392a = i;
        this.f17393b = str;
        this.f17394c = abstractC6518em;
        this.f17395d = c6709hg;
    }

    @Override // com.applovin.impl.C2852x4.b
    /* renamed from: a */
    public void mo5650a(boolean z, Object obj, Object obj2) {
        ((C2735q8) this.f17393b).m13884a((AppLovinPostbackListener) this.f17394c, (String) this.f17395d, z, (String) obj, (String) obj2);
    }

    @Override // p000.Pj2
    /* renamed from: a */
    public Object mo1162a() {
        return ((Method) this.f17393b).invoke(this.f17394c, (Class) this.f17395d);
    }

    @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
    public void invoke(Object[] objArr, PromiseImpl promiseImpl) {
        C8224uF c8224uF;
        switch (this.f17392a) {
            case 1:
                String str = (String) this.f17393b;
                C0574Ii c0574Ii = (C0574Ii) this.f17394c;
                C6709hg c6709hg = (C6709hg) this.f17395d;
                AbstractC10379bz0.m10865q(objArr, "args");
                AbstractC10379bz0.m10865q(promiseImpl, "promiseImpl");
                C0374Fi c0374Fi = new C0374Fi(promiseImpl, c0574Ii, str, objArr, c6709hg);
                EnumC9399Nv1 enumC9399Nv1 = c0574Ii.f44386g;
                if (enumC9399Nv1 == EnumC9399Nv1.f10539b) {
                    AbstractC13263th0.m34687G(c6709hg.f46455f, null, null, new C0445Gi(c0374Fi, null), 3);
                    return;
                } else {
                    if (enumC9399Nv1 == EnumC9399Nv1.f10538a) {
                        AbstractC13263th0.m34687G(c6709hg.f46456g, null, null, new C0511Hi(c0374Fi, null), 3);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            default:
                String str2 = (String) this.f17393b;
                M32 m32 = (M32) this.f17394c;
                C6709hg c6709hg2 = (C6709hg) this.f17395d;
                AbstractC10379bz0.m10865q(objArr, "args");
                AbstractC10379bz0.m10865q(promiseImpl, "promiseImpl");
                EnumC9399Nv1 enumC9399Nv12 = m32.f44386g;
                if (enumC9399Nv12 == EnumC9399Nv1.f10538a) {
                    c8224uF = c6709hg2.f46456g;
                } else if (enumC9399Nv12 == EnumC9399Nv1.f10539b) {
                    c8224uF = c6709hg2.f46455f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC13263th0.m34687G(c8224uF, null, null, new L32(promiseImpl, m32, str2, objArr, c6709hg2, null), 3);
                return;
        }
    }
}
