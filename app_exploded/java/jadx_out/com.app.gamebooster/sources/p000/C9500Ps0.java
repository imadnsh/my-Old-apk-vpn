package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ps0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9500Ps0 implements InterfaceC8786Cm0 {

    /* renamed from: j */
    public static final /* synthetic */ int f11938j = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f11939a;

    /* renamed from: b */
    public final InterfaceC8894Em0 f11940b;

    /* renamed from: c */
    public final InterfaceC9110Im0 f11941c;

    /* renamed from: d */
    public final InterfaceC8732Bm0 f11942d;

    /* renamed from: e */
    public final InterfaceC9326Mm0 f11943e;

    /* renamed from: f */
    public final C7875pD f11944f;

    /* renamed from: g */
    public final InterfaceC9974Ym0 f11945g;

    /* renamed from: h */
    public final InterfaceC11817kp0 f11946h;

    /* renamed from: i */
    public final AtomicReference f11947i;

    /* renamed from: Ps0$a */
    public static final class C1059a {
        public /* synthetic */ C1059a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1059a() {
        }
    }

    static {
        new C1059a(null);
    }

    public C9500Ps0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC8894Em0 interfaceC8894Em0, InterfaceC9110Im0 interfaceC9110Im0, InterfaceC8732Bm0 interfaceC8732Bm0, InterfaceC9326Mm0 interfaceC9326Mm0, C7875pD c7875pD, InterfaceC9974Ym0 interfaceC9974Ym0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC8894Em0, "_lifecycle");
        AbstractC10379bz0.m10865q(interfaceC9110Im0, "_promptFactory");
        AbstractC10379bz0.m10865q(interfaceC8732Bm0, "_backend");
        AbstractC10379bz0.m10865q(interfaceC9326Mm0, "_influenceManager");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9974Ym0, "_languageContext");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f11939a = interfaceC9864Wl0;
        this.f11940b = interfaceC8894Em0;
        this.f11941c = interfaceC9110Im0;
        this.f11942d = interfaceC8732Bm0;
        this.f11943e = interfaceC9326Mm0;
        this.f11944f = c7875pD;
        this.f11945g = interfaceC9974Ym0;
        this.f11946h = interfaceC11817kp0;
        this.f11947i = new AtomicReference(null);
    }

    /* renamed from: a */
    public final void m5720a() {
        Vr2 vr2 = (Vr2) this.f11947i.get();
        PS0.m5634a("WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + vr2, null);
        if (vr2 != null) {
            LV1.m4384h0(new Xr2(vr2, null), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b5, code lost:
    
        if (r2.m5724e(r10, r11, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5721b(p000.C9986Ys0 r10, p000.AbstractC0017AF r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof p000.C9554Qs0
            if (r0 == 0) goto L13
            r0 = r11
            Qs0 r0 = (p000.C9554Qs0) r0
            int r1 = r0.f12745j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12745j = r1
            goto L18
        L13:
            Qs0 r0 = new Qs0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f12743h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f12745j
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3b
            if (r2 == r3) goto L33
            if (r2 != r4) goto L2b
            p000.AbstractC13426uh0.m34954S(r11)
            goto Lb8
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            Ys0 r10 = r0.f12742g
            Ps0 r2 = r0.f12741f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L69
        L3b:
            p000.AbstractC13426uh0.m34954S(r11)
            pD r11 = r9.f11944f
            Q01 r11 = r11.m32482a()
            oD r11 = (p000.C7791oD) r11
            java.lang.String r11 = r11.getAppId()
            java.lang.String r2 = r10.f18865a
            Ws0 r5 = p000.C9878Ws0.f17219a
            r5.getClass()
            Ym0 r5 = r9.f11945g
            java.lang.String r5 = p000.C9878Ws0.m8019a(r10, r5)
            r0.f12741f = r9
            r0.f12742g = r10
            r0.f12745j = r3
            Bm0 r3 = r9.f11942d
            Os0 r3 = (p000.C9446Os0) r3
            java.lang.Object r11 = r3.m5415c(r11, r2, r5, r0)
            if (r11 != r1) goto L68
            goto Lb7
        L68:
            r2 = r9
        L69:
            ng0 r11 = (p000.C12279ng0) r11
            ct0 r3 = r11.f53377a
            r5 = 0
            if (r3 == 0) goto Lbb
            java.lang.Double r3 = r3.f42873f
            p000.AbstractC10379bz0.m10862n(r3)
            double r6 = r3.doubleValue()
            r10.f18870f = r6
            Mm0 r3 = r2.f11943e
            java.lang.String r6 = r10.f18865a
            nv0 r3 = (p000.C12324nv0) r3
            java.lang.String r7 = "messageId"
            p000.AbstractC10379bz0.m10865q(r6, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "InfluenceManager.onInAppMessageReceived(messageId: "
            r7.<init>(r8)
            r7.append(r6)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            p000.PS0.m5634a(r7, r5)
            Pv r3 = r3.m32873c()
            r3.m5768m(r6)
            r3.m5766k()
            ct0 r11 = r11.f53377a
            p000.AbstractC10379bz0.m10862n(r11)
            r0.f12741f = r5
            r0.f12742g = r5
            r0.f12745j = r4
            java.lang.Object r10 = r2.m5724e(r10, r11, r0)
            if (r10 != r1) goto Lb8
        Lb7:
            return r1
        Lb8:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        Lbb:
            boolean r10 = r11.f53378b
            if (r10 == 0) goto Lc0
            return r5
        Lc0:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9500Ps0.m5721b(Ys0, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
    
        if (r2.m5724e(r8, r9, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5722c(java.lang.String r8, p000.AbstractC0017AF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.C9608Rs0
            if (r0 == 0) goto L13
            r0 = r9
            Rs0 r0 = (p000.C9608Rs0) r0
            int r1 = r0.f13418j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13418j = r1
            goto L18
        L13:
            Rs0 r0 = new Rs0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f13416h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f13418j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r9)
            goto L84
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            Ys0 r8 = r0.f13415g
            Ps0 r2 = r0.f13414f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L65
        L3a:
            p000.AbstractC13426uh0.m34954S(r9)
            Ys0 r9 = new Ys0
            kp0 r2 = r7.f11946h
            r9.<init>(r4, r2)
            pD r2 = r7.f11944f
            Q01 r2 = r2.m32482a()
            oD r2 = (p000.C7791oD) r2
            java.lang.String r2 = r2.getAppId()
            r0.f13414f = r7
            r0.f13415g = r9
            r0.f13418j = r4
            Bm0 r5 = r7.f11942d
            Os0 r5 = (p000.C9446Os0) r5
            java.lang.Object r8 = r5.m5416d(r2, r8, r0)
            if (r8 != r1) goto L61
            goto L83
        L61:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r7
        L65:
            ct0 r9 = (p000.C10525ct0) r9
            if (r9 != 0) goto L6b
            r4 = 0
            goto L84
        L6b:
            java.lang.Double r5 = r9.f42873f
            p000.AbstractC10379bz0.m10862n(r5)
            double r5 = r5.doubleValue()
            r8.f18870f = r5
            r5 = 0
            r0.f13414f = r5
            r0.f13415g = r5
            r0.f13418j = r3
            java.lang.Object r8 = r2.m5724e(r8, r9, r0)
            if (r8 != r1) goto L84
        L83:
            return r1
        L84:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9500Ps0.m5722c(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|8|(1:(1:11)(2:15|16))(5:17|18|(1:20)|21|(1:23))|12|13))|26|6|7|8|(0)(0)|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        p000.PS0.m5635b("Catch on initInAppMessage: ", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5723d(android.app.Activity r12, p000.C9986Ys0 r13, p000.C10525ct0 r14, p000.AbstractC0017AF r15) {
        /*
            r11 = this;
            r0 = r15
            boolean r1 = r0 instanceof p000.C9662Ss0
            if (r1 == 0) goto L15
            r1 = r0
            Ss0 r1 = (p000.C9662Ss0) r1
            int r2 = r1.f14179h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L15
            int r2 = r2 - r3
            r1.f14179h = r2
        L13:
            r0 = r1
            goto L1b
        L15:
            Ss0 r1 = new Ss0
            r1.<init>(r11, r15)
            goto L13
        L1b:
            java.lang.Object r1 = r0.f14177f
            TG r8 = p000.EnumC1281TG.f14601a
            int r2 = r0.f14179h
            r9 = 1
            if (r2 == 0) goto L34
            if (r2 != r9) goto L2c
            p000.AbstractC13426uh0.m34954S(r1)     // Catch: java.io.UnsupportedEncodingException -> L2a
            goto L92
        L2a:
            r0 = move-exception
            goto L8d
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L34:
            p000.AbstractC13426uh0.m34954S(r1)
            java.lang.String r1 = r14.f42868a     // Catch: java.io.UnsupportedEncodingException -> L2a
            p000.AbstractC10379bz0.m10862n(r1)     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r2 = "UTF-8"
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r3 = "forName(...)"
            p000.AbstractC10379bz0.m10864p(r2, r3)     // Catch: java.io.UnsupportedEncodingException -> L2a
            byte[] r1 = r1.getBytes(r2)     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.String r2 = "getBytes(...)"
            p000.AbstractC10379bz0.m10864p(r1, r2)     // Catch: java.io.UnsupportedEncodingException -> L2a
            r2 = 2
            java.lang.String r10 = android.util.Base64.encodeToString(r1, r2)     // Catch: java.io.UnsupportedEncodingException -> L2a
            Vr2 r1 = new Vr2     // Catch: java.io.UnsupportedEncodingException -> L2a
            Em0 r5 = r11.f11940b     // Catch: java.io.UnsupportedEncodingException -> L2a
            Wl0 r6 = r11.f11939a     // Catch: java.io.UnsupportedEncodingException -> L2a
            Im0 r7 = r11.f11941c     // Catch: java.io.UnsupportedEncodingException -> L2a
            r3 = r12
            r2 = r13
            r4 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.io.UnsupportedEncodingException -> L2a
            Ts0 r2 = new Ts0     // Catch: java.io.UnsupportedEncodingException -> L2a
            r2.<init>(r11, r1)     // Catch: java.io.UnsupportedEncodingException -> L2a
            r1.f16535q = r2     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.util.concurrent.atomic.AtomicReference r2 = r11.f11947i     // Catch: java.io.UnsupportedEncodingException -> L2a
            r2.set(r1)     // Catch: java.io.UnsupportedEncodingException -> L2a
            boolean r2 = r14.f42871d     // Catch: java.io.UnsupportedEncodingException -> L2a
            if (r2 == 0) goto L76
            p000.Vr2.m7757g(r14, r12)     // Catch: java.io.UnsupportedEncodingException -> L2a
        L76:
            AP r2 = p000.AbstractC0624JU.f7176a     // Catch: java.io.UnsupportedEncodingException -> L2a
            qj0 r7 = p000.AbstractC11925lV0.f51611a     // Catch: java.io.UnsupportedEncodingException -> L2a
            r2 = r1
            Us0 r1 = new Us0     // Catch: java.io.UnsupportedEncodingException -> L2a
            r6 = 0
            r3 = r12
            r5 = r14
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.io.UnsupportedEncodingException -> L2a
            r0.f14179h = r9     // Catch: java.io.UnsupportedEncodingException -> L2a
            java.lang.Object r0 = p000.AbstractC13263th0.m34711c0(r7, r1, r0)     // Catch: java.io.UnsupportedEncodingException -> L2a
            if (r0 != r8) goto L92
            return r8
        L8d:
            java.lang.String r1 = "Catch on initInAppMessage: "
            p000.PS0.m5635b(r1, r0)
        L92:
            Ti2 r0 = p000.Ti2.f14964a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9500Ps0.m5723d(android.app.Activity, Ys0, ct0, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        if (r2.m7758d(r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5724e(p000.C9986Ys0 r11, p000.C10525ct0 r12, p000.AbstractC0017AF r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof p000.C9824Vs0
            if (r0 == 0) goto L13
            r0 = r13
            Vs0 r0 = (p000.C9824Vs0) r0
            int r1 = r0.f16544l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16544l = r1
            goto L18
        L13:
            Vs0 r0 = new Vs0
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f16542j
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16544l
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 4
            r5 = 3
            r6 = 1
            r7 = 2
            r8 = 0
            if (r2 == 0) goto L58
            if (r2 == r6) goto L4a
            if (r2 == r7) goto L46
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            p000.AbstractC13426uh0.m34954S(r13)
            return r3
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            ct0 r12 = r0.f16540h
            Ys0 r11 = r0.f16539g
            Ps0 r2 = r0.f16538f
            p000.AbstractC13426uh0.m34954S(r13)
            goto Lb7
        L46:
            p000.AbstractC13426uh0.m34954S(r13)
            return r3
        L4a:
            android.app.Activity r11 = r0.f16541i
            ct0 r12 = r0.f16540h
            Ys0 r2 = r0.f16539g
            Ps0 r4 = r0.f16538f
            p000.AbstractC13426uh0.m34954S(r13)
            r13 = r11
            r11 = r2
            goto L94
        L58:
            p000.AbstractC13426uh0.m34954S(r13)
            Wl0 r13 = r10.f11939a
            com.onesignal.core.internal.application.impl.a r13 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r13
            android.app.Activity r13 = r13.f38469f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "InAppDisplayer.showMessageContent: in app message on currentActivity: "
            r2.<init>(r9)
            r2.append(r13)
            java.lang.String r2 = r2.toString()
            p000.PS0.m5634a(r2, r8)
            if (r13 == 0) goto La5
            boolean r2 = r11.f18875k
            if (r2 == 0) goto L93
            java.util.concurrent.atomic.AtomicReference r2 = r10.f11947i
            java.lang.Object r2 = r2.getAndSet(r8)
            Vr2 r2 = (p000.Vr2) r2
            if (r2 == 0) goto L93
            r0.f16538f = r10
            r0.f16539g = r11
            r0.f16540h = r12
            r0.f16541i = r13
            r0.f16544l = r6
            java.lang.Object r2 = r2.m7758d(r0)
            if (r2 != r1) goto L93
            goto Lc5
        L93:
            r4 = r10
        L94:
            r0.f16538f = r8
            r0.f16539g = r8
            r0.f16540h = r8
            r0.f16541i = r8
            r0.f16544l = r7
            java.lang.Object r11 = r4.m5723d(r13, r11, r12, r0)
            if (r11 != r1) goto Lc6
            goto Lc5
        La5:
            r0.f16538f = r10
            r0.f16539g = r11
            r0.f16540h = r12
            r0.f16544l = r5
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Object r13 = p000.FB1.m2152Y(r5, r0)
            if (r13 != r1) goto Lb6
            goto Lc5
        Lb6:
            r2 = r10
        Lb7:
            r0.f16538f = r8
            r0.f16539g = r8
            r0.f16540h = r8
            r0.f16544l = r4
            java.lang.Object r11 = r2.m5724e(r11, r12, r0)
            if (r11 != r1) goto Lc6
        Lc5:
            return r1
        Lc6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9500Ps0.m5724e(Ys0, ct0, AF):java.lang.Object");
    }
}
