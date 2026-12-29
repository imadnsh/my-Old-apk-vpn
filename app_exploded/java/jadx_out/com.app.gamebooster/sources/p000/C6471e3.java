package p000;

import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p003ui.node.LayoutNode;
import com.ironsource.C3629T1;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.InterfaceC7182h0;
import io.sentry.android.replay.capture.AbstractC7059j;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.android.replay.capture.C7057h;
import io.sentry.android.replay.capture.C7062m;
import io.sentry.rrweb.AbstractC7341b;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: e3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6471e3 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f43776i;

    /* renamed from: j */
    public final /* synthetic */ Object f43777j;

    /* renamed from: k */
    public final /* synthetic */ Object f43778k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6471e3(int i, Object obj, Object obj2) {
        super(1);
        this.f43776i = i;
        this.f43777j = obj;
        this.f43778k = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DP0 dp0;
        InputConnectionC10098aE1 inputConnectionC10098aE1;
        Ti2 ti2;
        switch (this.f43776i) {
            case 0:
                if (((EN0) obj) == EN0.ON_RESUME) {
                    FP0 fp0 = (FP0) this.f43777j;
                    AccessibilityManager accessibilityManager = (AccessibilityManager) this.f43778k;
                    fp0.getClass();
                    fp0.f4207a.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
                    accessibilityManager.addAccessibilityStateChangeListener(fp0);
                    EP0 ep0 = fp0.f4208b;
                    if (ep0 != null) {
                        ep0.f3338a.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        accessibilityManager.addTouchExplorationStateChangeListener(ep0);
                    }
                    if (Build.VERSION.SDK_INT >= 33 && (dp0 = fp0.f4209c) != null) {
                        dp0.f2657a.setValue(Boolean.valueOf(FP0.m2274b(accessibilityManager)));
                        CP0.m1177a(accessibilityManager, AbstractC1675ZH.m8879e(dp0));
                    }
                }
                return Ti2.f14964a;
            case 1:
                Context context = (Context) this.f43777j;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C0878N8 componentCallbacks2C0878N8 = (ComponentCallbacks2C0878N8) this.f43778k;
                applicationContext.registerComponentCallbacks(componentCallbacks2C0878N8);
                return new C0814M8(0, context, componentCallbacks2C0878N8);
            case 2:
                Context context2 = (Context) this.f43777j;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C0944O8 componentCallbacks2C0944O8 = (ComponentCallbacks2C0944O8) this.f43778k;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C0944O8);
                return new C0814M8(1, context2, componentCallbacks2C0944O8);
            case 3:
                return new C9130Iw0((C10931fN0) this.f43777j, new C7684ma((C7818oa) this.f43778k, 0));
            case 4:
                C9130Iw0 c9130Iw0 = (C9130Iw0) this.f43777j;
                synchronized (c9130Iw0.f6719c) {
                    try {
                        c9130Iw0.f6721e = true;
                        X31 x31 = c9130Iw0.f6720d;
                        Object[] objArr = x31.f17378a;
                        int i = x31.f17380c;
                        for (int i2 = 0; i2 < i; i2++) {
                            InputConnectionC14225zc1 inputConnectionC14225zc1 = (InputConnectionC14225zc1) ((C11662jr2) objArr[i2]).get();
                            if (inputConnectionC14225zc1 != null && (inputConnectionC10098aE1 = inputConnectionC14225zc1.f61907b) != null) {
                                inputConnectionC14225zc1.m36333a(inputConnectionC10098aE1);
                                inputConnectionC14225zc1.f61907b = null;
                            }
                        }
                        c9130Iw0.f6720d.m8112h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                O82 o82 = ((C7818oa) this.f43778k).f54061b;
                o82.f10686b.set(null);
                o82.f10685a.mo5917c();
                return Ti2.f14964a;
            case 5:
                C13943xq1 c13943xq1 = (C13943xq1) this.f43777j;
                c13943xq1.setPositionProvider((InterfaceC14267zq1) this.f43778k);
                c13943xq1.m35881i();
                return new C8110sa(0);
            case 6:
                C7545kb c7545kb = (C7545kb) this.f43777j;
                ChoreographerFrameCallbackC7619lb choreographerFrameCallbackC7619lb = (ChoreographerFrameCallbackC7619lb) this.f43778k;
                synchronized (c7545kb.f51005d) {
                    c7545kb.f51007f.remove(choreographerFrameCallbackC7619lb);
                }
                return Ti2.f14964a;
            case 7:
                ((Choreographer) ((C7685mb) this.f43777j).f52587b).removeFrameCallback((ChoreographerFrameCallbackC7619lb) this.f43778k);
                return Ti2.f14964a;
            case 8:
                ((LayoutNode) this.f43777j).m9492g0(((InterfaceC11202h11) obj).then((InterfaceC11202h11) this.f43778k));
                return Ti2.f14964a;
            case 9:
                ((AbstractC10674do1) obj).m28918k((AbstractC10837eo1) this.f43777j, 0, 0, ((C6551fF) this.f43778k).f44840c.m4181h());
                return Ti2.f14964a;
            case 10:
                AbstractC10674do1.m28916w((AbstractC10674do1) obj, (AbstractC10837eo1) this.f43777j, 0, 0, ((C1576Xo) this.f43778k).f18001a, 4);
                return Ti2.f14964a;
            case 11:
                Throwable th2 = (Throwable) obj;
                C8265ut c8265ut = (C8265ut) this.f43777j;
                if (th2 == null) {
                    c8265ut.m35005a(((C8301vQ) this.f43778k).m32614E());
                } else if (th2 instanceof CancellationException) {
                    c8265ut.f58693d = true;
                    C8533yt c8533yt = c8265ut.f58691b;
                    if (c8533yt != null && c8533yt.f61474b.cancel(true)) {
                        c8265ut.f58690a = null;
                        c8265ut.f58691b = null;
                        c8265ut.f58692c = null;
                    }
                } else {
                    c8265ut.m35006b(th2);
                }
                return Ti2.f14964a;
            case 12:
                WP1.m7939b((YP1) obj, ((String) this.f43777j) + ", " + ((String) this.f43778k));
                return Ti2.f14964a;
            case 13:
                List list = (List) obj;
                Long l = (Long) list.get(0);
                Long l2 = (Long) list.get(1);
                Object obj2 = list.get(2);
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(3);
                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Int");
                C8754Bx0 c8754Bx0 = new C8754Bx0(intValue, ((Integer) obj3).intValue(), 1);
                Object obj4 = list.get(4);
                AbstractC10379bz0.m10863o(obj4, "null cannot be cast to non-null type kotlin.Int");
                return new C1090QL(l, l2, c8754Bx0, ((Integer) obj4).intValue(), (InterfaceC11588jP1) this.f43777j, (Locale) this.f43778k);
            case 14:
                Ti2 ti22 = Ti2.f14964a;
                if (((AtomicBoolean) this.f43777j).compareAndSet(false, true)) {
                    ((C7496jr) this.f43778k).mo30060l(ti22);
                }
                return ti22;
            case 15:
                InterfaceC0683KE interfaceC0683KE = (InterfaceC0683KE) obj;
                long j = ((C12417oV1) ((M72) this.f43777j).invoke()).f54032a;
                float m33005d = C12417oV1.m33005d(j);
                float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (m33005d > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
                    float mo1656f0 = c13697wJ0.mo1656f0(AbstractC9101Ih1.f6536a);
                    C8333vu c8333vu = c13697wJ0.f59631a;
                    float mo1656f02 = c13697wJ0.mo1656f0(((C13273tk1) ((InterfaceC12947rk1) this.f43778k)).m34737a(c13697wJ0.getLayoutDirection())) - mo1656f0;
                    float f2 = 2;
                    float f3 = (mo1656f0 * f2) + m33005d + mo1656f02;
                    EnumC10270bJ0 layoutDirection = c13697wJ0.getLayoutDirection();
                    int[] iArr = AbstractC9047Hh1.f5939a;
                    float m33005d2 = iArr[layoutDirection.ordinal()] == 1 ? C12417oV1.m33005d(c8333vu.mo3592b()) - f3 : mo1656f02 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : mo1656f02;
                    if (iArr[c13697wJ0.getLayoutDirection().ordinal()] == 1) {
                        float m33005d3 = C12417oV1.m33005d(c8333vu.mo3592b());
                        if (mo1656f02 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            f = mo1656f02;
                        }
                        f3 = m33005d3 - f;
                    }
                    float f4 = f3;
                    float m33003b = C12417oV1.m33003b(j);
                    float f5 = (-m33003b) / f2;
                    float f6 = m33003b / f2;
                    C0495HS c0495hs = c8333vu.f59386b;
                    long m3158G = c0495hs.m3158G();
                    c0495hs.m3155B().mo28761n();
                    try {
                        ((C0495HS) ((Q71) c0495hs.f5793a).f12243a).m3155B().mo28752e(m33005d2, f5, f4, f6, 0);
                        c13697wJ0.m35344a();
                    } finally {
                        c0495hs.m3155B().mo28755h();
                        c0495hs.m3172V(m3158G);
                    }
                } else {
                    ((C13697wJ0) interfaceC0683KE).m35344a();
                }
                return Ti2.f14964a;
            case 16:
                MotionEvent motionEvent = (MotionEvent) obj;
                C10353bq1 c10353bq1 = (C10353bq1) this.f43778k;
                if (motionEvent.getActionMasked() == 0) {
                    C1320Ts c1320Ts = (C1320Ts) this.f43777j;
                    C8182tb c8182tb = c10353bq1.f22049a;
                    if (c8182tb == null) {
                        AbstractC10379bz0.m10851d0("onTouchEvent");
                        throw null;
                    }
                    c1320Ts.f15039c = ((Boolean) c8182tb.invoke(motionEvent)).booleanValue() ? EnumC10035Zp1.f19605b : EnumC10035Zp1.f19606c;
                } else {
                    C8182tb c8182tb2 = c10353bq1.f22049a;
                    if (c8182tb2 == null) {
                        AbstractC10379bz0.m10851d0("onTouchEvent");
                        throw null;
                    }
                    c8182tb2.invoke(motionEvent);
                }
                return Ti2.f14964a;
            case 17:
                Ti2 ti23 = Ti2.f14964a;
                Throwable th3 = (Throwable) obj;
                ((C8150t7) this.f43777j).invoke(th3);
                C7496jr c7496jr = (C7496jr) ((RQ1) this.f43778k).f13111c;
                c7496jr.m31799i(false, th3);
                do {
                    Object m5061b = C0930Nv.m5061b(c7496jr.mo131n());
                    if (m5061b != null) {
                        ((UZ0) m5061b).f15568b.m5931g0(th3 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th3);
                        ti2 = ti23;
                    } else {
                        ti2 = null;
                    }
                } while (ti2 != null);
                return ti23;
            case 18:
                AbstractC10674do1.m28916w((AbstractC10674do1) obj, (AbstractC10837eo1) this.f43777j, 0, 0, ((BU1) this.f43778k).f1104m, 4);
                return Ti2.f14964a;
            case 19:
                Y51.m8432q((InterfaceC0562IW) obj, (AbstractC13590vh1) this.f43777j, ((I72) this.f43778k).mo3392a());
                return Ti2.f14964a;
            case 20:
                C0659Js c0659Js = (C0659Js) obj;
                return c0659Js.m3918a(new C8150t7(new C6471e3(19, ((AS1) this.f43777j).mo36416createOutlinePq9zytI(c0659Js.f7475a.mo3686b(), c0659Js.f7475a.getLayoutDirection(), c0659Js), (I72) this.f43778k), 10));
            case 21:
                YI0 yi0 = (YI0) obj;
                V31 v31 = (V31) this.f43777j;
                YI0 mo8552f = yi0.mo8552f();
                v31.setValue(new C14125yx0(mo8552f != null ? H02.m2949x(mo8552f.mo8555o()) : 0L));
                ((V31) this.f43778k).setValue(new C13089sd1(AbstractC13263th0.m34718i(yi0).m30267b()));
                return Ti2.f14964a;
            case 22:
                C0335F7 c0335f7 = (C0335F7) this.f43777j;
                C13697wJ0 c13697wJ02 = (C13697wJ0) ((InterfaceC0683KE) obj);
                long m33910d = AbstractC12937rh0.m33910d(c13697wJ02.mo1656f0(Float.intBitsToFloat((int) (AbstractC13573vb2.m35168q(c0335f7) >> 32))), c13697wJ02.mo1656f0(Float.intBitsToFloat((int) (AbstractC13573vb2.m35168q(c0335f7) & 4294967295L))));
                float f7 = 2;
                float mo1656f03 = c13697wJ02.mo1656f0(AbstractC8657Ab2.f344c) / f7;
                C9896Xa2 c9896Xa2 = (C9896Xa2) this.f43778k;
                long j2 = c9896Xa2.f17762b;
                InterfaceC0562IW.m3584g(c13697wJ02, C8604zz.f62149b, mo1656f03, m33910d, 0, 56);
                c13697wJ02.m35344a();
                InterfaceC0562IW.m3584g(c13697wJ02, j2, mo1656f03, m33910d, 11, 56);
                float mo1656f04 = c13697wJ02.mo1656f0(AbstractC8657Ab2.f345d);
                long m34281f = C13089sd1.m34281f(m33910d, AbstractC12937rh0.m33910d(((float) Math.cos(((Number) c0335f7.f3996d.m4754d()).floatValue())) * mo1656f03, ((float) Math.sin(((Number) c0335f7.f3996d.m4754d()).floatValue())) * mo1656f03));
                C8333vu c8333vu2 = c13697wJ02.f59631a;
                c13697wJ02.mo3596p(j2, AbstractC14007yB2.m36044u(c8333vu2.mo3592b()), m34281f, mo1656f04, 3);
                InterfaceC0562IW.m3584g(c13697wJ02, j2, c13697wJ02.mo1656f0(AbstractC8657Ab2.f343b) / f7, AbstractC14007yB2.m36044u(c8333vu2.mo3592b()), 0, 120);
                InterfaceC0562IW.m3584g(c13697wJ02, c9896Xa2.f17765e, mo1656f03, m33910d, 4, 56);
                return Ti2.f14964a;
            case 23:
                C7656m8 c7656m8 = (C7656m8) obj;
                Function2 function2 = (Function2) this.f43778k;
                Gv2 gv2 = (Gv2) this.f43777j;
                if (!gv2.f5361c) {
                    HN0 lifecycle = c7656m8.f52140a.getLifecycle();
                    gv2.f5363e = function2;
                    if (gv2.f5362d == null) {
                        gv2.f5362d = lifecycle;
                        lifecycle.mo3078a(gv2);
                    } else if (((ZN0) lifecycle).f19234d.compareTo(FN0.f4190c) >= 0) {
                        gv2.f5360b.m4287A(new C8352wB(new Fv2(gv2, function2, 1), true, 1330788943));
                    }
                }
                return Ti2.f14964a;
            case 24:
                ((AbstractC10674do1) obj).m28918k((AbstractC10837eo1) this.f43777j, 0, 0, ((C11025fw2) this.f43778k).f45315a);
                return Ti2.f14964a;
            case 25:
                AbstractC7059j abstractC7059j = (AbstractC7059j) obj;
                AbstractC10379bz0.m10865q(abstractC7059j, C3629T1.f29871i);
                C7054e c7054e = (C7054e) this.f43777j;
                ArrayList arrayList = c7054e.f48393y;
                InterfaceC7182h0 interfaceC7182h0 = c7054e.f48391w;
                C7057h c7057h = (C7057h) AbstractC8539yz.m36249B0(arrayList);
                while (c7057h != null) {
                    C7057h.m30929a(c7057h, interfaceC7182h0);
                    c7057h = (C7057h) AbstractC8539yz.m36249B0(arrayList);
                    Thread.sleep(100L);
                }
                if (abstractC7059j instanceof C7057h) {
                    C7057h c7057h2 = (C7057h) abstractC7059j;
                    C7057h.m30929a(c7057h2, interfaceC7182h0);
                    Function1 function1 = (Function1) this.f43778k;
                    Date date = c7057h2.f48394a.f47573u;
                    AbstractC10379bz0.m10864p(date, "getTimestamp(...)");
                    function1.invoke(date);
                }
                return Ti2.f14964a;
            case 26:
                AbstractC7341b abstractC7341b = (AbstractC7341b) obj;
                AbstractC10379bz0.m10865q(abstractC7341b, "event");
                if (abstractC7341b.f49275b >= ((Date) this.f43777j).getTime()) {
                    ((ArrayList) this.f43778k).add(abstractC7341b);
                }
                return Ti2.f14964a;
            default:
                AbstractC7059j abstractC7059j2 = (AbstractC7059j) obj;
                C7062m c7062m = (C7062m) this.f43777j;
                AbstractC10379bz0.m10865q(abstractC7059j2, C3629T1.f29871i);
                if (abstractC7059j2 instanceof C7057h) {
                    C7057h.m30929a((C7057h) abstractC7059j2, c7062m.f48400w);
                }
                c7062m.m30920k(-1);
                AbstractC7386b.m31266g((File) this.f43778k);
                return Ti2.f14964a;
        }
    }
}
