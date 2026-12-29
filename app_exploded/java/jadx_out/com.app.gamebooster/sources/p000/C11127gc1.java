package p000;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.rnonesignalandroid.RNOneSignal;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* renamed from: gc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11127gc1 implements InterfaceC9760Un0, InterfaceC9220Kn0, InterfaceC9810Vl0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f45689a;

    /* renamed from: b */
    public final InterfaceC9274Ln0 f45690b;

    /* renamed from: c */
    public final InterfaceC9598Rn0 f45691c;

    /* renamed from: d */
    public final InterfaceC8950Fn0 f45692d;

    /* renamed from: e */
    public final InterfaceC9490Pn0 f45693e;

    /* renamed from: f */
    public final InterfaceC9652Sn0 f45694f;

    /* renamed from: g */
    public boolean f45695g;

    /* renamed from: h */
    public final F20 f45696h;

    /* renamed from: gc1$a */
    public static final class C6640a extends P32 implements Function1 {

        /* renamed from: f */
        public int f45697f;

        public C6640a(InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return C11127gc1.this.new C6640a(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C6640a) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f45697f;
            Ti2 ti2 = Ti2.f14964a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return ti2;
            }
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9490Pn0 interfaceC9490Pn0 = C11127gc1.this.f45693e;
            this.f45697f = 1;
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            Object m34711c0 = AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new C13735wb1((C12920rb1) interfaceC9490Pn0, null), this);
            if (m34711c0 != enumC1281TG) {
                m34711c0 = ti2;
            }
            return m34711c0 == enumC1281TG ? enumC1281TG : ti2;
        }
    }

    public C11127gc1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9274Ln0 interfaceC9274Ln0, InterfaceC9598Rn0 interfaceC9598Rn0, InterfaceC8950Fn0 interfaceC8950Fn0, InterfaceC9490Pn0 interfaceC9490Pn0, InterfaceC9652Sn0 interfaceC9652Sn0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC9274Ln0, "_notificationPermissionController");
        AbstractC10379bz0.m10865q(interfaceC9598Rn0, "_notificationRestoreWorkManager");
        AbstractC10379bz0.m10865q(interfaceC8950Fn0, "_notificationLifecycleService");
        AbstractC10379bz0.m10865q(interfaceC9490Pn0, "_notificationDataController");
        AbstractC10379bz0.m10865q(interfaceC9652Sn0, "_summaryManager");
        this.f45689a = interfaceC9864Wl0;
        this.f45690b = interfaceC9274Ln0;
        this.f45691c = interfaceC9598Rn0;
        this.f45692d = interfaceC8950Fn0;
        this.f45693e = interfaceC9490Pn0;
        this.f45694f = interfaceC9652Sn0;
        C13243ta1 c13243ta1 = C13243ta1.f57823a;
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        c13243ta1.getClass();
        this.f45695g = C13243ta1.m34654a(context, null);
        this.f45696h = new F20();
        viewTreeObserverOnGlobalLayoutListenerC5477a.m24992b(this);
        ((C10471cb1) interfaceC9274Ln0).mo2069i(this);
        LV1.m4384h0(new C6640a(null), true);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: a */
    public final void mo953a(InterfaceC14257zn0 interfaceC14257zn0) {
        AbstractC10379bz0.m10865q(interfaceC14257zn0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("NotificationsManager.removeClickListener(listener: " + interfaceC14257zn0 + ')', null);
        ((C13569va1) this.f45692d).f59168m.m2068e(interfaceC14257zn0);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: b */
    public final void mo954b(RNOneSignal rNOneSignal) {
        PS0.m5634a("NotificationsManager.removeForegroundLifecycleListener(listener: " + rNOneSignal + ')', null);
        ((C13569va1) this.f45692d).f59167l.m2068e(rNOneSignal);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: c */
    public final void mo955c() {
        PS0.m5634a("NotificationsManager.clearAllNotifications()", null);
        LV1.m4384h0(new C11290hc1(this, null), true);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: d */
    public final void mo956d(RNOneSignal rNOneSignal) {
        PS0.m5634a("NotificationsManager.addForegroundLifecycleListener(listener: " + rNOneSignal + ')', null);
        ((C13569va1) this.f45692d).f59167l.mo2069i(rNOneSignal);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: e */
    public final void mo957e(InterfaceC14257zn0 interfaceC14257zn0) {
        AbstractC10379bz0.m10865q(interfaceC14257zn0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("NotificationsManager.addClickListener(handler: " + interfaceC14257zn0 + ')', null);
        C13569va1 c13569va1 = (C13569va1) this.f45692d;
        C1181Rh c1181Rh = c13569va1.f59169n;
        F20 f20 = c13569va1.f59168m;
        f20.mo2069i(interfaceC14257zn0);
        if (f20.m2067c()) {
            AbstractC10379bz0.m10865q(c1181Rh, "<this>");
            if (c1181Rh.isEmpty()) {
                return;
            }
            Iterator<E> it = c1181Rh.iterator();
            while (it.hasNext()) {
                JSONArray jSONArray = (JSONArray) it.next();
                C13243ta1 c13243ta1 = C13243ta1.f57823a;
                InterfaceC11817kp0 interfaceC11817kp0 = c13569va1.f59157b;
                c13243ta1.getClass();
                f20.m2066b(new C13732wa1(C13243ta1.m34655b(jSONArray, interfaceC11817kp0)));
            }
            c1181Rh.clear();
        }
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: f */
    public final Object mo958f(boolean z, InterfaceC8489yF interfaceC8489yF) {
        PS0.m5634a("NotificationsManager.requestPermission()", null);
        return AbstractC13263th0.m34711c0(AbstractC11925lV0.f51611a, new C11942lc1(this, z, null), interfaceC8489yF);
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: h */
    public final void mo959h(InterfaceC10836eo0 interfaceC10836eo0) {
        PS0.m5634a("NotificationsManager.addPermissionObserver(observer: " + interfaceC10836eo0 + ')', null);
        this.f45696h.mo2069i(interfaceC10836eo0);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: i */
    public final void mo960i(RNOneSignal rNOneSignal) {
        PS0.m5634a("NotificationsManager.removePermissionObserver(observer: " + rNOneSignal + ')', null);
        this.f45696h.m2068e(rNOneSignal);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: j */
    public final boolean mo961j() {
        return this.f45695g;
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: k */
    public final void mo962k(String str) {
        AbstractC10379bz0.m10865q(str, "group");
        PS0.m5634a("NotificationsManager.removeGroupedNotifications(group: " + str + ')', null);
        LV1.m4384h0(new C11616jc1(this, str, null), true);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: l */
    public final void mo963l(int i) {
        PS0.m5634a("NotificationsManager.removeNotification(id: " + i + ')', null);
        LV1.m4384h0(new C11779kc1(this, i, null), true);
    }

    @Override // p000.InterfaceC9760Un0
    /* renamed from: m */
    public final boolean mo964m() {
        AbstractC10379bz0.m10862n(((C11987lr1) ((C10471cb1) this.f45690b).f22623d).m32326b("OneSignal", "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS", Boolean.FALSE));
        return !r0.booleanValue();
    }

    /* renamed from: n */
    public final void m29799n(boolean z) {
        boolean z2 = this.f45695g;
        this.f45695g = z;
        if (z2 != z) {
            this.f45696h.m2066b(new C12105mc1(z));
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        LV1.m4370Z(new C11453ic1(this));
    }
}
