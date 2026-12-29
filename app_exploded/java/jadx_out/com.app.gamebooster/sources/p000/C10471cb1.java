package p000;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: cb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10471cb1 implements InterfaceC9708To0, InterfaceC9274Ln0 {

    /* renamed from: l */
    public static final /* synthetic */ int f22619l = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f22620a;

    /* renamed from: b */
    public final InterfaceC9762Uo0 f22621b;

    /* renamed from: c */
    public final InterfaceC9864Wl0 f22622c;

    /* renamed from: d */
    public final InterfaceC8790Co0 f22623d;

    /* renamed from: e */
    public final C7875pD f22624e;

    /* renamed from: f */
    public final Uq2 f22625f;

    /* renamed from: g */
    public final Sq2 f22626g;

    /* renamed from: h */
    public long f22627h;

    /* renamed from: i */
    public final F20 f22628i;

    /* renamed from: j */
    public boolean f22629j;

    /* renamed from: k */
    public final boolean f22630k;

    /* renamed from: cb1$a */
    public static final class C2027a extends P32 implements Function1 {

        /* renamed from: f */
        public int f22631f;

        public C2027a(InterfaceC8489yF interfaceC8489yF) {
            super(1, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
            return C10471cb1.this.new C2027a(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C2027a) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.f22631f;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return Ti2.f14964a;
            }
            AbstractC13426uh0.m34954S(obj);
            this.f22631f = 1;
            C10471cb1.m11065c(C10471cb1.this, this);
            return enumC1281TG;
        }
    }

    /* renamed from: cb1$b */
    public static final class C2028b {
        public /* synthetic */ C2028b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C2028b() {
        }
    }

    static {
        new C2028b(null);
    }

    public C10471cb1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9762Uo0 interfaceC9762Uo0, InterfaceC9864Wl0 interfaceC9864Wl02, InterfaceC8790Co0 interfaceC8790Co0, C7875pD c7875pD) {
        int i;
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_application");
        AbstractC10379bz0.m10865q(interfaceC9762Uo0, "_requestPermission");
        AbstractC10379bz0.m10865q(interfaceC9864Wl02, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_preferenceService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f22620a = interfaceC9864Wl0;
        this.f22621b = interfaceC9762Uo0;
        this.f22622c = interfaceC9864Wl02;
        this.f22623d = interfaceC8790Co0;
        this.f22624e = c7875pD;
        this.f22625f = new Uq2();
        this.f22626g = new Sq2();
        this.f22628i = new F20();
        this.f22629j = m11067e();
        ((C14181zH1) interfaceC9762Uo0).f61761d.put("NOTIFICATION", this);
        this.f22627h = ((C7791oD) c7875pD.m32482a()).getBackgroundFetchNotificationPermissionInterval();
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl02).m24992b(new C11776kb1(this));
        LV1.m4356L(new C2027a(null));
        boolean z = false;
        if (Build.VERSION.SDK_INT > 32) {
            AndroidUtils androidUtils = AndroidUtils.f38450a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context);
            androidUtils.getClass();
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
                AbstractC10379bz0.m10864p(applicationInfo, "getApplicationInfo(...)");
                i = applicationInfo.targetSdkVersion;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                i = 21;
            }
            if (i > 32) {
                z = true;
            }
        }
        this.f22630k = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11065c(p000.C10471cb1 r6, p000.AbstractC0017AF r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof p000.C10798eb1
            if (r0 == 0) goto L16
            r0 = r7
            eb1 r0 = (p000.C10798eb1) r0
            int r1 = r0.f44257i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f44257i = r1
            goto L1b
        L16:
            eb1 r0 = new eb1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f44255g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f44257i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            cb1 r6 = r0.f44254f
            goto L31
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
        L34:
            boolean r7 = r6.m11067e()
            boolean r2 = r6.f22629j
            if (r2 == r7) goto L48
            r6.f22629j = r7
            F20 r2 = r6.f22628i
            fb1 r4 = new fb1
            r4.<init>(r7)
            r2.m2065a(r4)
        L48:
            long r4 = r6.f22627h
            gb1 r7 = new gb1
            r2 = 0
            r7.<init>(r6, r2)
            r0.f44254f = r6
            r0.f44257i = r3
            java.lang.Object r7 = p000.C90.m1100m0(r4, r7, r0)
            if (r7 != r1) goto L34
            TG r6 = p000.EnumC1281TG.f14601a
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10471cb1.m11065c(cb1, AF):void");
    }

    /* renamed from: h */
    public static final void m11066h(C10471cb1 c10471cb1, Activity activity) {
        C6739i7 c6739i7 = C6739i7.f46920a;
        String string = activity.getString(2131952125);
        AbstractC10379bz0.m10864p(string, "getString(...)");
        String string2 = activity.getString(2131952126);
        AbstractC10379bz0.m10864p(string2, "getString(...)");
        C12265nb1 c12265nb1 = new C12265nb1(c10471cb1, activity);
        c6739i7.getClass();
        C6739i7.m30192a(activity, string, string2, c12265nb1);
    }

    @Override // p000.InterfaceC9708To0
    /* renamed from: a */
    public final void mo7101a() {
        m11068f(true);
    }

    @Override // p000.InterfaceC9708To0
    /* renamed from: b */
    public final void mo7102b(boolean z) {
        if (!z) {
            m11068f(false);
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f22620a;
        Activity activity = viewTreeObserverOnGlobalLayoutListenerC5477a.f38469f;
        if (activity == null || (activity instanceof PermissionsActivity)) {
            viewTreeObserverOnGlobalLayoutListenerC5477a.m24991a(new C11939lb1(this));
        } else {
            m11066h(this, activity);
        }
    }

    /* renamed from: e */
    public final boolean m11067e() {
        C13243ta1 c13243ta1 = C13243ta1.f57823a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f22620a).f38468e;
        AbstractC10379bz0.m10862n(context);
        c13243ta1.getClass();
        return C13243ta1.m34654a(context, null);
    }

    /* renamed from: f */
    public final void m11068f(boolean z) {
        this.f22629j = z;
        this.f22625f.m7429a(Boolean.valueOf(z));
        this.f22628i.m2065a(new C10635db1(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11069g(boolean r9, p000.AbstractC0017AF r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p000.C11287hb1
            if (r0 == 0) goto L13
            r0 = r10
            hb1 r0 = (p000.C11287hb1) r0
            int r1 = r0.f46394j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46394j = r1
            goto L18
        L13:
            hb1 r0 = new hb1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f46392h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f46394j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r10)
            return r10
        L2a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L32:
            boolean r9 = r0.f46391g
            cb1 r2 = r0.f46390f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L4b
        L3a:
            p000.AbstractC13426uh0.m34954S(r10)
            r0.f46390f = r8
            r0.f46391g = r9
            r0.f46394j = r4
            java.lang.Object r10 = p000.AbstractC10188ap2.m10474c(r0)
            if (r10 != r1) goto L4a
            goto L9a
        L4a:
            r2 = r8
        L4b:
            boolean r10 = r2.m11067e()
            if (r10 == 0) goto L54
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L54:
            boolean r10 = r2.f22630k
            if (r10 == 0) goto L71
            Uo0 r10 = r2.f22621b
            zH1 r10 = (p000.C14181zH1) r10
            r10.f61759b = r9
            Wl0 r9 = r10.f61758a
            yH1 r4 = new yH1
            java.lang.String r5 = "NOTIFICATION"
            java.lang.String r6 = "android.permission.POST_NOTIFICATIONS"
            java.lang.Class<cb1> r7 = p000.C10471cb1.class
            r4.<init>(r10, r5, r6, r7)
            com.onesignal.core.internal.application.impl.a r9 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r9
            r9.m24991a(r4)
            goto L8b
        L71:
            if (r9 == 0) goto L9c
            Wl0 r9 = r2.f22620a
            com.onesignal.core.internal.application.impl.a r9 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r9
            android.app.Activity r10 = r9.f38469f
            if (r10 == 0) goto L83
            boolean r4 = r10 instanceof com.onesignal.core.activities.PermissionsActivity
            if (r4 != 0) goto L83
            m11066h(r2, r10)
            goto L8b
        L83:
            lb1 r10 = new lb1
            r10.<init>(r2)
            r9.m24991a(r10)
        L8b:
            Uq2 r9 = r2.f22625f
            r10 = 0
            r0.f46390f = r10
            r0.f46394j = r3
            jr r9 = r9.f15767a
            java.lang.Object r9 = r9.mo129d(r0)
            if (r9 != r1) goto L9b
        L9a:
            return r1
        L9b:
            return r9
        L9c:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10471cb1.m11069g(boolean, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        this.f22628i.mo2069i((InterfaceC9220Kn0) obj);
    }
}
