package p000;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.exception.CodedException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: hg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6709hg {

    /* renamed from: a */
    public final E11 f46450a;

    /* renamed from: b */
    public final C12722qK1 f46451b;

    /* renamed from: c */
    public final C12699qA1 f46452c;

    /* renamed from: d */
    public boolean f46453d;

    /* renamed from: e */
    public final C8224uF f46454e;

    /* renamed from: f */
    public final C8224uF f46455f;

    /* renamed from: g */
    public final C8224uF f46456g;

    /* renamed from: h */
    public WeakReference f46457h;

    /* renamed from: i */
    public final C9568Qz0 f46458i;

    /* renamed from: j */
    public final C13497v42 f46459j;

    public C6709hg(H11 h11, E11 e11, WeakReference weakReference) {
        AbstractC10379bz0.m10865q(e11, "legacyModuleRegistry");
        this.f46450a = e11;
        C12722qK1 c12722qK1 = new C12722qK1(this, weakReference);
        this.f46451b = c12722qK1;
        C12699qA1 c12699qA1 = new C12699qA1(this);
        this.f46452c = c12699qA1;
        HandlerThread handlerThread = new HandlerThread("expo.modules.AsyncFunctionQueue");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        int i = AbstractC12943rj0.f56394a;
        final int i2 = 0;
        C12780qj0 c12780qj0 = new C12780qj0(handler, null, false);
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        this.f46454e = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()).plus(new C0952OG("expo.modules.BackgroundCoroutineScope")));
        this.f46455f = AbstractC1676ZI.m8923b(c12780qj0.plus(AbstractC1609YI.m8520b()).plus(new C0952OG("expo.modules.AsyncFunctionQueue")));
        this.f46456g = AbstractC1676ZI.m8923b(AbstractC11925lV0.f51611a.plus(AbstractC1609YI.m8520b()).plus(new C0952OG("expo.modules.MainQueue")));
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        C6773ig c6773ig = new C6773ig();
        c6773ig.f47235a = new Random();
        c6773ig.f47236b = new HashMap();
        c6773ig.f47237c = new HashMap();
        c6773ig.f47238d = new HashMap();
        c6773ig.f47241g = new ArrayList();
        c6773ig.f47239e = new HashMap();
        c6773ig.f47240f = new HashMap();
        c6773ig.f47242h = new Bundle();
        c9568Qz0.f12837a = c6773ig;
        new AtomicInteger();
        c9568Qz0.f12838b = new C11197gz2(4, (byte) 0);
        AbstractC13263th0.m34687G(C9046Hh0.f5938a, null, null, new C1396V4(c9568Qz0, null), 3);
        this.f46458i = c9568Qz0;
        Object obj = weakReference.get();
        if (obj == null) {
            throw new IllegalArgumentException("The app context should be created with valid react context.");
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        reactApplicationContext.addLifecycleEventListener(c12699qA1);
        reactApplicationContext.addActivityEventListener(c12699qA1);
        C11380i61 c11380i61 = new C11380i61();
        D11 d11 = c12722qK1.f55444c;
        d11.m1437j(c11380i61);
        d11.m1437j(new C9136Iz0());
        e11.m1721b(new C11871l70());
        e11.m1721b(new C7624lg());
        Iterator it = h11.getModulesList().iterator();
        while (it.hasNext()) {
            AbstractC12180n11 abstractC12180n11 = (AbstractC12180n11) ((Class) it.next()).getDeclaredConstructor(null).newInstance(null);
            AbstractC10379bz0.m10862n(abstractC12180n11);
            d11.m1437j(abstractC12180n11);
        }
        T41 t41 = AbstractC1217SF.f13761a;
        t41.getClass();
        t41.m6927t(EnumC13878xS0.f60387c, "✅ AppContext was initialized", null);
        this.f46459j = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: gg

            /* renamed from: b */
            public final /* synthetic */ C6709hg f45743b;

            {
                this.f45743b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Object obj2;
                Object obj3;
                switch (i2) {
                    case 0:
                        Iterator it2 = this.f45743b.f46451b.f55444c.f2361b.values().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj2 = it2.next();
                                if (((C13650w11) obj2).f59469a instanceof C9136Iz0) {
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        C13650w11 c13650w11 = (C13650w11) obj2;
                        AbstractC12180n11 abstractC12180n112 = c13650w11 != null ? c13650w11.f59469a : null;
                        return (C9136Iz0) (abstractC12180n112 instanceof C9136Iz0 ? abstractC12180n112 : null);
                    default:
                        Iterator it3 = this.f45743b.f46451b.f55444c.f2361b.values().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj3 = it3.next();
                                if (((C13650w11) obj3).f59469a instanceof C9136Iz0) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        C13650w11 c13650w112 = (C13650w11) obj3;
                        AbstractC12180n11 abstractC12180n113 = c13650w112 != null ? c13650w112.f59469a : null;
                        if (!(abstractC12180n113 instanceof C9136Iz0)) {
                            abstractC12180n113 = null;
                        }
                        C9136Iz0 c9136Iz0 = (C9136Iz0) abstractC12180n113;
                        if (c9136Iz0 != null) {
                            return c9136Iz0.f6780c;
                        }
                        return null;
                }
            }
        });
        final int i3 = 1;
        AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: gg

            /* renamed from: b */
            public final /* synthetic */ C6709hg f45743b;

            {
                this.f45743b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Object obj2;
                Object obj3;
                switch (i3) {
                    case 0:
                        Iterator it2 = this.f45743b.f46451b.f55444c.f2361b.values().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj2 = it2.next();
                                if (((C13650w11) obj2).f59469a instanceof C9136Iz0) {
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        C13650w11 c13650w11 = (C13650w11) obj2;
                        AbstractC12180n11 abstractC12180n112 = c13650w11 != null ? c13650w11.f59469a : null;
                        return (C9136Iz0) (abstractC12180n112 instanceof C9136Iz0 ? abstractC12180n112 : null);
                    default:
                        Iterator it3 = this.f45743b.f46451b.f55444c.f2361b.values().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj3 = it3.next();
                                if (((C13650w11) obj3).f59469a instanceof C9136Iz0) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        C13650w11 c13650w112 = (C13650w11) obj3;
                        AbstractC12180n11 abstractC12180n113 = c13650w112 != null ? c13650w112.f59469a : null;
                        if (!(abstractC12180n113 instanceof C9136Iz0)) {
                            abstractC12180n113 = null;
                        }
                        C9136Iz0 c9136Iz0 = (C9136Iz0) abstractC12180n113;
                        if (c9136Iz0 != null) {
                            return c9136Iz0.f6780c;
                        }
                        return null;
                }
            }
        });
    }

    /* renamed from: a */
    public final Activity m30094a() {
        Object obj;
        Activity currentActivity;
        try {
            obj = this.f46450a.f3098a.get(Kh2.class);
        } catch (Exception unused) {
            obj = null;
        }
        Kh2 kh2 = (Kh2) obj;
        if (kh2 != null && (currentActivity = kh2.f8119a.getCurrentActivity()) != null) {
            return currentActivity;
        }
        ReactApplicationContext m30095b = m30095b();
        if (m30095b == null) {
            m30095b = null;
        }
        if (m30095b != null) {
            return m30095b.getCurrentActivity();
        }
        return null;
    }

    /* renamed from: b */
    public final ReactApplicationContext m30095b() {
        return (ReactApplicationContext) this.f46451b.f55442a.get();
    }

    /* renamed from: c */
    public final Activity m30096c() {
        Object obj;
        Activity currentActivity;
        Activity activity = null;
        try {
            obj = this.f46450a.f3098a.get(Kh2.class);
        } catch (Exception unused) {
            obj = null;
        }
        Kh2 kh2 = (Kh2) obj;
        if (kh2 == null || (currentActivity = kh2.f8119a.getCurrentActivity()) == null) {
            ReactApplicationContext m30095b = m30095b();
            if (m30095b == null) {
                m30095b = null;
            }
            if (m30095b != null) {
                activity = m30095b.getCurrentActivity();
            }
        } else {
            activity = currentActivity;
        }
        if (activity != null) {
            return activity;
        }
        throw new CodedException() { // from class: expo.modules.kotlin.exception.Exceptions$MissingActivity
        };
    }
}
