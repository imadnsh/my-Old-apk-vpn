package p000;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.CoreModule;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.session.SessionModule;
import com.onesignal.user.UserModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Je1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9149Je1 implements InterfaceC9868Wn0, InterfaceC9978Yo0 {

    /* renamed from: a */
    public volatile C1079QA f7286a = C90.m1075a();

    /* renamed from: b */
    public volatile EnumC13142sv0 f7287b = EnumC13142sv0.NOT_STARTED;

    /* renamed from: c */
    public IllegalStateException f7288c;

    /* renamed from: d */
    public GS0 f7289d;

    /* renamed from: e */
    public final C2010cM f7290e;

    /* renamed from: f */
    public final C13497v42 f7291f;

    /* renamed from: g */
    public final C13497v42 f7292g;

    /* renamed from: h */
    public final C13497v42 f7293h;

    /* renamed from: i */
    public final C13497v42 f7294i;

    /* renamed from: j */
    public final C13497v42 f7295j;

    /* renamed from: k */
    public final C13497v42 f7296k;

    /* renamed from: l */
    public final C13497v42 f7297l;

    /* renamed from: m */
    public final List f7298m;

    /* renamed from: n */
    public final C10777eR1 f7299n;

    /* renamed from: o */
    public final C13497v42 f7300o;

    /* renamed from: p */
    public Boolean f7301p;

    /* renamed from: q */
    public Boolean f7302q;

    /* renamed from: r */
    public final Object f7303r;

    /* renamed from: s */
    public final Object f7304s;

    /* renamed from: t */
    public final Object f7305t;

    /* renamed from: u */
    public volatile boolean f7306u;

    /* renamed from: v */
    public final C13497v42 f7307v;

    /* renamed from: w */
    public final C13497v42 f7308w;

    /* renamed from: x */
    public final C13497v42 f7309x;

    /* renamed from: Je1$a */
    public static final class C0635a extends EI0 implements InterfaceC13254te0 {
        public C0635a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (C7791oD) ((C7875pD) C9149Je1.this.f7299n.mo3855a(C7875pD.class)).m32482a();
        }
    }

    /* renamed from: Je1$b */
    public static final class C0636b extends EI0 implements InterfaceC13254te0 {
        public C0636b() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (C9280Lq0) C9149Je1.this.f7299n.mo3855a(C9280Lq0.class);
        }
    }

    /* renamed from: Je1$c */
    public static final class C0637c extends EI0 implements InterfaceC13254te0 {
        public C0637c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (C9550Qq0) C9149Je1.this.f7299n.mo3855a(C9550Qq0.class);
        }
    }

    /* renamed from: Je1$d */
    public static final class C0638d extends EI0 implements InterfaceC13254te0 {
        public C0638d() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (QD0) C9149Je1.this.f7299n.mo3855a(QD0.class);
        }
    }

    /* renamed from: Je1$e */
    public static final class C0639e extends EI0 implements InterfaceC13254te0 {
        public C0639e() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            C9149Je1 c9149Je1 = C9149Je1.this;
            return new C10780eT0((C9280Lq0) c9149Je1.f7292g.getValue(), (Rk2) c9149Je1.f7307v.getValue(), (InterfaceC9976Yn0) c9149Je1.f7291f.getValue(), c9149Je1.m3859f(), (QD0) c9149Je1.f7296k.getValue(), c9149Je1.f7304s);
        }
    }

    /* renamed from: Je1$f */
    public static final class C0640f extends EI0 implements InterfaceC13254te0 {
        public C0640f() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            C9149Je1 c9149Je1 = C9149Je1.this;
            return new C13228tT0((C9280Lq0) c9149Je1.f7292g.getValue(), (Rk2) c9149Je1.f7307v.getValue(), (InterfaceC9976Yn0) c9149Je1.f7291f.getValue(), c9149Je1.m3859f(), (C13980y22) c9149Je1.f7294i.getValue(), (C9550Qq0) c9149Je1.f7297l.getValue(), c9149Je1.f7304s);
        }
    }

    /* renamed from: Je1$g */
    public static final class C0641g extends EI0 implements InterfaceC13254te0 {
        public C0641g() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (InterfaceC9976Yn0) C9149Je1.this.f7299n.mo3855a(InterfaceC9976Yn0.class);
        }
    }

    /* renamed from: Je1$h */
    public static final class C0642h extends EI0 implements InterfaceC13254te0 {
        public C0642h() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (InterfaceC8790Co0) C9149Je1.this.f7299n.mo3855a(InterfaceC8790Co0.class);
        }
    }

    /* renamed from: Je1$i */
    public static final class C0643i extends EI0 implements InterfaceC13254te0 {
        public C0643i() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (C12811qt1) C9149Je1.this.f7299n.mo3855a(C12811qt1.class);
        }
    }

    /* renamed from: Je1$j */
    public static final class C0644j extends EI0 implements InterfaceC13254te0 {
        public C0644j() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return (C13980y22) C9149Je1.this.f7299n.mo3855a(C13980y22.class);
        }
    }

    /* renamed from: Je1$k */
    public static final class C0645k extends EI0 implements InterfaceC13254te0 {
        public C0645k() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            C9149Je1 c9149Je1 = C9149Je1.this;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) ((InterfaceC9864Wl0) c9149Je1.f7299n.mo3855a(InterfaceC9864Wl0.class))).f38468e;
            AbstractC10379bz0.m10862n(context);
            C9280Lq0 c9280Lq0 = (C9280Lq0) c9149Je1.f7292g.getValue();
            C12811qt1 c12811qt1 = (C12811qt1) c9149Je1.f7293h.getValue();
            C13980y22 c13980y22 = (C13980y22) c9149Je1.f7294i.getValue();
            C7791oD m3859f = c9149Je1.m3859f();
            C6696hT.f46304a.getClass();
            return new Rk2((InterfaceC8790Co0) c9149Je1.f7295j.getValue(), (InterfaceC9976Yn0) c9149Je1.f7291f.getValue(), c9149Je1.f7299n, null, c9280Lq0, c12811qt1, c13980y22, m3859f, null, C6696hT.m30065a(context), Build.VERSION.RELEASE, null, new C9743Ue1(context), 2312, null);
        }
    }

    public C9149Je1() {
        C10157af1.f20200a.getClass();
        C10157af1.m9308a();
        this.f7290e = new C2010cM();
        this.f7291f = AbstractC13019s81.m34078U(new C0641g());
        this.f7292g = AbstractC13019s81.m34078U(new C0636b());
        this.f7293h = AbstractC13019s81.m34078U(new C0643i());
        this.f7294i = AbstractC13019s81.m34078U(new C0644j());
        this.f7295j = AbstractC13019s81.m34078U(new C0642h());
        this.f7296k = AbstractC13019s81.m34078U(new C0638d());
        this.f7297l = AbstractC13019s81.m34078U(new C0637c());
        List m7484S = Uv2.m7484S("com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule");
        this.f7298m = m7484S;
        SQ1 sq1 = new SQ1();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator it = m7484S.iterator();
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).newInstance();
                AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type com.onesignal.common.modules.IModule");
                arrayList.add((InterfaceC12466on0) newInstance);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC12466on0) it2.next()).mo24988a(sq1);
        }
        this.f7299n = new C10777eR1(sq1.f13875a);
        this.f7300o = AbstractC13019s81.m34078U(new C0635a());
        this.f7303r = new Object();
        this.f7304s = new Object();
        this.f7305t = new Object();
        this.f7307v = AbstractC13019s81.m34078U(new C0645k());
        this.f7308w = AbstractC13019s81.m34078U(new C0639e());
        this.f7309x = AbstractC13019s81.m34078U(new C0640f());
    }

    /* renamed from: b */
    public static final boolean m3854b(C9149Je1 c9149Je1, Context context, String str) {
        C10777eR1 c10777eR1 = c9149Je1.f7299n;
        try {
            AndroidUtils.f38450a.getClass();
            AbstractC10379bz0.m10865q(context, "appContext");
            Object systemService = context.getSystemService("user");
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            if (!(userManager != null ? userManager.isUserUnlocked() : true)) {
                PS0.m5640g("initWithContext called when device storage is locked, no user data is accessible!", null);
                c9149Je1.m3857d(EnumC13142sv0.FAILED);
                return false;
            }
            c9149Je1.m3860g(context);
            ZZ1 zz1 = new ZZ1(c10777eR1);
            Iterator it = zz1.f19403a.m29111b(InterfaceC10177am0.class).iterator();
            while (it.hasNext()) {
                ((InterfaceC10177am0) it.next()).mo3148e();
            }
            GS0 gs0 = c9149Je1.f7289d;
            if (gs0 != null) {
                ((C7875pD) c10777eR1.mo3855a(C7875pD.class)).m32484e(gs0);
            }
            InterfaceC9814Vn0 interfaceC9814Vn0 = (InterfaceC9814Vn0) c10777eR1.m29112c(InterfaceC9814Vn0.class);
            if (interfaceC9814Vn0 != null) {
                GS0 gs02 = c9149Je1.f7289d;
                if (gs02 != null) {
                    gs02.m2619b(interfaceC9814Vn0);
                }
            } else {
                PS0.m5640g("OneSignal: event recorder unavailable, observability events will not ship", null);
            }
            C7824og m34698S = AbstractC13263th0.m34698S(str, c9149Je1.m3859f(), (InterfaceC8790Co0) c9149Je1.f7295j.getValue());
            if (m34698S.f54190c) {
                IllegalStateException illegalStateException = new IllegalStateException("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().");
                IllegalStateException illegalStateException2 = c9149Je1.f7288c;
                if (illegalStateException2 != null) {
                    C90.m1089h(illegalStateException2, illegalStateException);
                }
                PS0.m5640g("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().", null);
                c9149Je1.m3857d(EnumC13142sv0.FAILED);
                return false;
            }
            C7791oD m3859f = c9149Je1.m3859f();
            String str2 = m34698S.f54188a;
            AbstractC10379bz0.m10862n(str2);
            m3859f.getClass();
            Q01.m5820J(m3859f, RemoteConfigConstants.RequestFieldKey.APP_ID, str2, 12);
            boolean z = m34698S.f54189b;
            if (c9149Je1.f7301p != null) {
                C7791oD m3859f2 = c9149Je1.m3859f();
                Boolean bool = c9149Je1.f7301p;
                AbstractC10379bz0.m10862n(bool);
                m3859f2.getClass();
                Q01.m5817G(m3859f2, "consentRequired", bool);
            }
            if (c9149Je1.f7302q != null) {
                C7791oD m3859f3 = c9149Je1.m3859f();
                Boolean bool2 = c9149Je1.f7302q;
                AbstractC10379bz0.m10862n(bool2);
                m3859f3.getClass();
                Q01.m5817G(m3859f3, "consentGiven", bool2);
            }
            ((Rk2) c9149Je1.f7307v.getValue()).m6473b(z);
            C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
            YZ1 yz1 = new YZ1(zz1, null);
            c8663Ae1.getClass();
            C8663Ae1.m257a(yz1);
            c9149Je1.m3857d(EnumC13142sv0.SUCCESS);
            return true;
        } catch (Exception e) {
            PS0.m5635b("OneSignal: internalInit threw unexpectedly; marking init FAILED", e);
            IllegalStateException illegalStateException3 = c9149Je1.f7288c;
            if (illegalStateException3 != null) {
                C90.m1089h(illegalStateException3, e);
            }
            c9149Je1.m3857d(EnumC13142sv0.FAILED);
            return false;
        }
    }

    @Override // p000.InterfaceC9978Yo0
    /* renamed from: a */
    public final Object mo3855a(Class cls) {
        AbstractC10379bz0.m10865q(cls, "c");
        return this.f7299n.mo3855a(cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3856c(p000.InterfaceC1012PA r8, java.lang.String r9, p000.AbstractC0017AF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.C9095Ie1
            if (r0 == 0) goto L13
            r0 = r10
            Ie1 r0 = (p000.C9095Ie1) r0
            int r1 = r0.f6512k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6512k = r1
            goto L18
        L13:
            Ie1 r0 = new Ie1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f6510i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f6512k
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            long r8 = r0.f6509h
            java.lang.String r1 = r0.f6508g
            Je1 r0 = r0.f6507f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L56
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            p000.AbstractC13426uh0.m34954S(r10)
            java.lang.String r10 = "Waiting for init to complete..."
            p000.PS0.m5634a(r10, r3)
            long r5 = java.lang.System.currentTimeMillis()
            r0.f6507f = r7
            r0.f6508g = r9
            r0.f6509h = r5
            r0.f6512k = r4
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            r0 = r7
            r1 = r9
            r8 = r5
        L56:
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r8
            java.lang.String r8 = "ms)"
            if (r1 == 0) goto L79
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "OneSignalImp initialization completed before '"
            r9.<init>(r10)
            r9.append(r1)
            java.lang.String r10 = "' (took "
            r9.append(r10)
            r9.append(r4)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            goto L7f
        L79:
            java.lang.String r9 = "OneSignalImp initialization completed (took "
            java.lang.String r8 = p000.AbstractC9327Mm1.m4806m(r4, r9, r8)
        L7f:
            p000.PS0.m5634a(r8, r3)
            sv0 r8 = r0.f7287b
            sv0 r9 = p000.EnumC13142sv0.FAILED
            if (r8 != r9) goto L95
            java.lang.IllegalStateException r8 = r0.f7288c
            if (r8 == 0) goto L8d
            goto L94
        L8d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Initialization failed. Cannot proceed."
            r8.<init>(r9)
        L94:
            throw r8
        L95:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9149Je1.m3856c(PA, java.lang.String, AF):java.lang.Object");
    }

    /* renamed from: d */
    public final void m3857d(EnumC13142sv0 enumC13142sv0) {
        if (enumC13142sv0 != EnumC13142sv0.SUCCESS && enumC13142sv0 != EnumC13142sv0.FAILED) {
            throw new IllegalArgumentException(("completeInit requires a terminal state, got " + enumC13142sv0).toString());
        }
        synchronized (this.f7303r) {
            this.f7287b = enumC13142sv0;
            this.f7286a.m32623T(Ti2.f14964a);
        }
    }

    /* renamed from: e */
    public final void m3858e(Context context) {
        if (this.f7306u) {
            return;
        }
        synchronized (this.f7305t) {
            if (this.f7306u) {
                return;
            }
            InterfaceC9864Wl0 interfaceC9864Wl0 = (InterfaceC9864Wl0) this.f7299n.mo3855a(InterfaceC9864Wl0.class);
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).m24999i(context);
            PS0.f11578a.getClass();
            PS0.f11579b = interfaceC9864Wl0;
            this.f7306u = true;
        }
    }

    /* renamed from: f */
    public final C7791oD m3859f() {
        return (C7791oD) this.f7300o.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0152, code lost:
    
        r5.renameTo(r0);
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3860g(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9149Je1.m3860g(android.content.Context):void");
    }

    /* renamed from: h */
    public final void m3861h(String str) {
        if (this.f7287b == EnumC13142sv0.SUCCESS) {
            return;
        }
        AbstractC13263th0.m34699T(C12505p00.f54523a, new C9797Ve1(this, str, null));
    }
}
