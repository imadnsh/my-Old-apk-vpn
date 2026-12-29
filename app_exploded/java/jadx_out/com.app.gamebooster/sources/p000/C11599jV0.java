package p000;

import android.app.Activity;
import android.app.NotificationManager;
import android.os.Bundle;
import com.app.gamebooster.MainApplication;
import com.app.gamebooster.features.ping.NetworkPingService;
import com.app.gamebooster.turbomodule.network.NativeappNetworkModule;
import com.app.gamebooster.turbomodule.optimization.NativeOptimizationModule;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.services.UnityAdsConstants;
import java.net.Socket;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: jV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C11599jV0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f50034a;

    /* renamed from: b */
    public final /* synthetic */ Object f50035b;

    public /* synthetic */ C11599jV0(int i, Object obj, Object obj2) {
        this.f50034a = i;
        this.f50035b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence bundleToTraceString$lambda$1;
        Ti2 userDrivenScrollEnded$lambda$2$lambda$1;
        Ti2 underlyingNetworkMonitor$lambda$0;
        Ti2 initialDataLoadController$lambda$1;
        C10768eN0 c10768eN0;
        int i = this.f50034a;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i2 = 0;
        switch (i) {
            case 0:
                MainApplication mainApplication = (MainApplication) this.f50035b;
                C10268bI0 c10268bI0 = (C10268bI0) obj;
                boolean z = MainApplication.f26602e;
                AbstractC10379bz0.m10865q(c10268bI0, "$this$startKoin");
                C7473jU c7473jU = c10268bI0.f21736a;
                Z81 z81 = (Z81) c7473jU.f50022d;
                EnumC11909lN0 enumC11909lN0 = EnumC11909lN0.f51525b;
                z81.getClass();
                EnumC11909lN0 enumC11909lN02 = EnumC11909lN0.f51528e;
                if (enumC11909lN02.compareTo(enumC11909lN0) <= 0) {
                    z81.m8829z(enumC11909lN0, "[init] declare Android Context");
                }
                C10595dI0 c10595dI0 = new C10595dI0(mainApplication, i2);
                C12017m11 c12017m11 = new C12017m11();
                c10595dI0.invoke(c12017m11);
                c7473jU.m31534s(Uv2.m7483R(c12017m11), true);
                List list = AbstractC0509Hg.f5930b;
                boolean z2 = c10268bI0.f21737b;
                AbstractC10379bz0.m10865q(list, "modules");
                if (enumC11909lN02.compareTo(enumC11909lN0) <= 0) {
                    long m5486a = P11.m5486a();
                    c7473jU.m31534s(list, z2);
                    long m1258b = C8765Cb2.m1258b(m5486a);
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(((ConcurrentHashMap) ((C7473jU) c7473jU.f50021c).f50021c).size(), "Started ", " definitions in ");
                    C1624YX c1624yx = C1691ZX.f19391b;
                    m4814u.append(C1691ZX.m9005k(m1258b, EnumC6439dY.f43420c) / 1000.0d);
                    m4814u.append(" ms");
                    AbstractC10379bz0.m10865q(m4814u.toString(), "msg");
                } else {
                    c7473jU.m31534s(list, z2);
                }
                return Ti2.f14964a;
            case 1:
                return ((C12908rW0) this.f50035b).m33829a(((Integer) obj).intValue());
            case 2:
                bundleToTraceString$lambda$1 = MaxAdRevenueListener.bundleToTraceString$lambda$1((Bundle) this.f50035b, (String) obj);
                return bundleToTraceString$lambda$1;
            case 3:
                ((C11537j41) this.f50035b).m31421g(null);
                return Ti2.f14964a;
            case 4:
                userDrivenScrollEnded$lambda$2$lambda$1 = NativeAnimatedModule.userDrivenScrollEnded$lambda$2$lambda$1((HashSet) this.f50035b, (ReadableArrayBuilder) obj);
                return userDrivenScrollEnded$lambda$2$lambda$1;
            case 5:
                underlyingNetworkMonitor$lambda$0 = NativeappNetworkModule.underlyingNetworkMonitor$lambda$0((NativeappNetworkModule) this.f50035b, ((Integer) obj).intValue());
                return underlyingNetworkMonitor$lambda$0;
            case 6:
                initialDataLoadController$lambda$1 = NativeOptimizationModule.initialDataLoadController$lambda$1((NativeOptimizationModule) this.f50035b, ((Integer) obj).intValue());
                return initialDataLoadController$lambda$1;
            case 7:
                Boolean bool = (Boolean) ((Function1) obj).invoke((EnumC10922fI1) this.f50035b);
                bool.booleanValue();
                return bool;
            case 8:
                try {
                    ((Socket) this.f50035b).close();
                } catch (Throwable th) {
                    AbstractC13426uh0.m34972o(th);
                }
                return Ti2.f14964a;
            case 9:
                C8224uF c8224uF = (C8224uF) this.f50035b;
                AtomicReference atomicReference = C10734e81.f43845c;
                while (!atomicReference.compareAndSet(c8224uF, null) && atomicReference.get() == c8224uF) {
                }
                return Ti2.f14964a;
            case 10:
                NetworkPingService networkPingService = (NetworkPingService) this.f50035b;
                C9707Tn1 c9707Tn1 = (C9707Tn1) obj;
                int i3 = NetworkPingService.f26637f;
                AbstractC10379bz0.m10865q(c9707Tn1, "metricsData");
                String string = networkPingService.getString(2131951906);
                AbstractC10379bz0.m10864p(string, "getString(...)");
                ((NotificationManager) networkPingService.f26642e.getValue()).notify(1001, networkPingService.m16041a(string, c9707Tn1));
                C10734e81.f43843a.getClass();
                C7753ng.m32789b().f12698a.mo6630b(new C9440Op0(T41.m6914u(c9707Tn1)));
                return Ti2.f14964a;
            case 11:
                C9901Xc1 c9901Xc1 = (C9901Xc1) this.f50035b;
                C8070rx c8070rx = (C8070rx) obj;
                AbstractC10379bz0.m10865q(c8070rx, "$this$buildSerialDescriptor");
                c9901Xc1.getClass();
                c8070rx.f56565b = C12994s00.f56619a;
                return Ti2.f14964a;
            case 12:
                InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) this.f50035b;
                InterfaceC13592vi0 interfaceC13592vi0 = (InterfaceC13592vi0) obj;
                AbstractC10379bz0.m10865q(interfaceC13592vi0, "$this$graphicsLayer");
                BI1 bi1 = (BI1) interfaceC13592vi0;
                bi1.m503o(((Number) interfaceC10548d02.getValue()).floatValue());
                bi1.m504q(((Number) interfaceC10548d02.getValue()).floatValue());
                return Ti2.f14964a;
            case 13:
                C13596vj1 c13596vj1 = (C13596vj1) this.f50035b;
                C13647w01 c13647w01 = (C13647w01) obj;
                AbstractC10379bz0.m10865q(c13647w01, "miniChart");
                c13647w01.setHealthStates(c13596vj1.f59300f);
                return Ti2.f14964a;
            case 14:
                InterfaceC12947rk1 interfaceC12947rk1 = (InterfaceC12947rk1) this.f50035b;
                C10537cx0 c10537cx0 = (C10537cx0) obj;
                c10537cx0.f42949a = "padding";
                c10537cx0.f42951c.m33063c(interfaceC12947rk1, "paddingValues");
                return Ti2.f14964a;
            case 15:
                C10828el1 c10828el1 = (C10828el1) this.f50035b;
                float floatValue = ((Float) obj).floatValue();
                AbstractC9917Xk1 abstractC9917Xk1 = c10828el1.f44382b;
                if (abstractC9917Xk1.m8260o() != 0) {
                    f = floatValue / abstractC9917Xk1.m8260o();
                }
                abstractC9917Xk1.f17967s.m4511i(abstractC9917Xk1.m8256k(((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h() + C10987fk0.m29576l0(f)));
                return Ti2.f14964a;
            case 16:
                C9009Gp1 c9009Gp1 = (C9009Gp1) this.f50035b;
                int intValue = ((Integer) obj).intValue();
                return c9009Gp1.f5288e[intValue] + ": " + c9009Gp1.mo112h(intValue).mo113i();
            case 17:
                C11332hq1 c11332hq1 = (C11332hq1) this.f50035b;
                C8070rx c8070rx2 = (C8070rx) obj;
                AbstractC10379bz0.m10865q(c8070rx2, "$this$buildSerialDescriptor");
                C8070rx.m34027a(c8070rx2, "type", C13488v12.f58780b);
                C8070rx.m34027a(c8070rx2, "value", AbstractC9028Gz0.m2847E("kotlinx.serialization.Polymorphic<" + c11332hq1.f46622a.mo8168i() + '>', FQ1.f4232f, new AQ1[0]));
                c8070rx2.f56565b = C12994s00.f56619a;
                return Ti2.f14964a;
            case 18:
                C9513Py1 c9513Py1 = (C9513Py1) this.f50035b;
                if (obj != null) {
                    throw new ClassCastException();
                }
                c9513Py1.getReactNativeHost();
                throw null;
            case 19:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.f50035b;
                AtomicReference atomicReference2 = reactHostImpl.f26816n;
                C12851r62 c12851r62 = (C12851r62) obj;
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                Object m33764d = c12851r62.m33764d();
                if (m33764d == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C9731Tz1 c9731Tz1 = (C9731Tz1) m33764d;
                ReactInstance reactInstance = c9731Tz1.f15106a;
                C8127sq c8127sq = c9731Tz1.f15107b;
                boolean z3 = c9731Tz1.f15108c;
                C10251bA2 c10251bA2 = reactHostImpl.f26819q;
                LifecycleState lifecycleState = (LifecycleState) c10251bA2.f21692b;
                Ow2 ow2 = (Ow2) c10251bA2.f21691a;
                LifecycleState lifecycleState2 = LifecycleState.f26755c;
                r3 = lifecycleState == lifecycleState2;
                if (!z3 || r3) {
                    Activity activity = (Activity) atomicReference2.get();
                    if (((LifecycleState) c10251bA2.f21692b) == lifecycleState2) {
                        ow2.m5462m("ReactContext.onHostResume()");
                        c8127sq.onHostResume(activity);
                    }
                } else {
                    Activity activity2 = (Activity) atomicReference2.get();
                    if (((LifecycleState) c10251bA2.f21692b) != lifecycleState2) {
                        ow2.m5462m("ReactContext.onHostResume()");
                        c8127sq.onHostResume(activity2);
                        c10251bA2.f21692b = lifecycleState2;
                    }
                }
                reactHostImpl.m16225h("getOrCreateReactInstanceTask()", "Executing ReactInstanceEventListeners");
                Iterator it = reactHostImpl.f26823u.iterator();
                while (it.hasNext()) {
                    ((InterfaceC11555jA1) it.next()).mo2044a(c8127sq);
                }
                return reactInstance;
            case 20:
                ((C0752LC) this.f50035b).m4312y(obj);
                return Ti2.f14964a;
            case 21:
                VD1 vd1 = (VD1) this.f50035b;
                Throwable th2 = (Throwable) obj;
                CancellationException m3120b = AbstractC0492HP.m3120b("Recomposer effect job completed", th2);
                synchronized (vd1.f16136d) {
                    try {
                        ZA0 za0 = vd1.f16137e;
                        if (za0 != null) {
                            C11037g02 c11037g02 = vd1.f16154v;
                            PD1 pd1 = PD1.f11415b;
                            c11037g02.getClass();
                            c11037g02.m29682k(null, pd1);
                            za0.mo8854c(m3120b);
                            vd1.f16151s = null;
                            za0.mo8849A(new C1201S(28, vd1, th2));
                        } else {
                            vd1.f16138f = m3120b;
                            C11037g02 c11037g022 = vd1.f16154v;
                            PD1 pd12 = PD1.f11414a;
                            c11037g022.getClass();
                            c11037g022.m29682k(null, pd12);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return Ti2.f14964a;
            case 22:
                ((InputConnectionC10098aE1) this.f50035b).m9234a((InterfaceC6572fZ) obj);
                return Ti2.f14964a;
            case 23:
                InterfaceC13213tL1 interfaceC13213tL1 = ((C12887rL1) this.f50035b).f56083c;
                return Boolean.valueOf(interfaceC13213tL1 != null ? interfaceC13213tL1.mo1166c(obj) : true);
            case 24:
                HN1 hn1 = (HN1) this.f50035b;
                float floatValue2 = ((Float) obj).floatValue();
                C9271Ll1 c9271Ll1 = hn1.f5679a;
                float m4510h = c9271Ll1.m4510h() + floatValue2 + hn1.f5684f;
                float m29585q = C10987fk0.m29585q(m4510h, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, hn1.f5683e.m4510h());
                r3 = m4510h == m29585q;
                float m4510h2 = m29585q - c9271Ll1.m4510h();
                int round = Math.round(m4510h2);
                c9271Ll1.m4511i(c9271Ll1.m4510h() + round);
                hn1.f5684f = m4510h2 - round;
                if (!r3) {
                    floatValue2 = m4510h2;
                }
                return Float.valueOf(floatValue2);
            case 25:
                C11912lO1 c11912lO1 = (C11912lO1) this.f50035b;
                return new C13089sd1(c11912lO1.m32204c(c11912lO1.f51547k, ((C13089sd1) obj).f57104a, c11912lO1.f51546j));
            case 26:
                C13545vO1.m35125i((C13545vO1) this.f50035b, (C8359wI) obj);
                return Ti2.f14964a;
            case 27:
                C11437iV1 c11437iV1 = (C11437iV1) this.f50035b;
                C9765Up1 c9765Up1 = (C9765Up1) obj;
                long j = c9765Up1.f15746c;
                C12694q82 c12694q82 = (C12694q82) c11437iV1.f47149d;
                if (!c12694q82.m33488k() || c12694q82.m33491n().f882a.f59823b.length() == 0 || (c10768eN0 = c12694q82.f55338d) == null || c10768eN0.m29106d() == null) {
                    r3 = false;
                } else {
                    c11437iV1.m30308q(c12694q82.m33491n(), j, false, Z81.f19042k);
                }
                if (r3) {
                    c9765Up1.m7423a();
                }
                return Ti2.f14964a;
            case 28:
                CQ1 cq1 = (CQ1) this.f50035b;
                int intValue2 = ((Integer) obj).intValue();
                return cq1.f1865f[intValue2] + ": " + cq1.f1866g[intValue2].mo113i();
            default:
                return Float.valueOf(((KT1) this.f50035b).f7965a.getHeight());
        }
    }

    public /* synthetic */ C11599jV0(InterfaceC1218SG interfaceC1218SG, Socket socket) {
        this.f50034a = 8;
        this.f50035b = socket;
    }

    public /* synthetic */ C11599jV0(Object obj, int i) {
        this.f50034a = i;
        this.f50035b = obj;
    }
}
