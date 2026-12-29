package p000;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: g80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11059g80 implements InterfaceC9756Ul0 {

    /* renamed from: f */
    public static final C6609a f45388f = new C6609a(null);

    /* renamed from: g */
    public static Class f45389g;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f45390a;

    /* renamed from: b */
    public final C7875pD f45391b;

    /* renamed from: c */
    public AtomicLong f45392c;

    /* renamed from: d */
    public AtomicLong f45393d;

    /* renamed from: e */
    public Object f45394e;

    /* renamed from: g80$a */
    public static final class C6609a {
        public /* synthetic */ C6609a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static final Method m29737a(C6609a c6609a, Class cls) {
            c6609a.getClass();
            try {
                AbstractC10379bz0.m10862n(cls);
                return cls.getMethod("logEvent", String.class, Bundle.class);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                return null;
            }
        }

        private C6609a() {
        }
    }

    public C11059g80(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f45390a = interfaceC9864Wl0;
        this.f45391b = c7875pD;
    }

    @Override // p000.InterfaceC9756Ul0
    /* renamed from: a */
    public final void mo5913a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "notificationId");
        AbstractC10379bz0.m10865q(str2, "campaign");
        if (((C7791oD) this.f45391b.m32482a()).getFirebaseAnalytics()) {
            try {
                Object m29736c = m29736c();
                Method m29737a = C6609a.m29737a(f45388f, f45389g);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", str);
                bundle.putString("campaign", str2);
                AbstractC10379bz0.m10862n(m29737a);
                m29737a.invoke(m29736c, "os_notification_received", bundle);
                if (this.f45392c == null) {
                    this.f45392c = new AtomicLong();
                }
                AtomicLong atomicLong = this.f45392c;
                AbstractC10379bz0.m10862n(atomicLong);
                atomicLong.set(System.currentTimeMillis());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // p000.InterfaceC9756Ul0
    /* renamed from: b */
    public final void mo5914b(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "notificationId");
        AbstractC10379bz0.m10865q(str2, "campaign");
        if (((C7791oD) this.f45391b.m32482a()).getFirebaseAnalytics()) {
            if (this.f45393d == null) {
                this.f45393d = new AtomicLong();
            }
            AtomicLong atomicLong = this.f45393d;
            AbstractC10379bz0.m10862n(atomicLong);
            atomicLong.set(System.currentTimeMillis());
            try {
                Object m29736c = m29736c();
                Method m29737a = C6609a.m29737a(f45388f, f45389g);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", str);
                bundle.putString("campaign", str2);
                AbstractC10379bz0.m10862n(m29737a);
                m29737a.invoke(m29736c, "os_notification_opened", bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public final Object m29736c() {
        Method method;
        if (this.f45394e == null) {
            Class cls = f45389g;
            f45388f.getClass();
            try {
                AbstractC10379bz0.m10862n(cls);
                method = cls.getMethod(Constants.GET_INSTANCE, Context.class);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                method = null;
            }
            try {
                AbstractC10379bz0.m10862n(method);
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f45390a).f38468e;
                AbstractC10379bz0.m10862n(context);
                this.f45394e = method.invoke(null, context);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return this.f45394e;
    }
}
