package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.C13418ue1;

/* renamed from: Pt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9502Pt0 implements InterfaceC9164Jm0, InterfaceC10839ep0, InterfaceC11328hp0, InterfaceC10676dp0, InterfaceC8840Dm0, InterfaceC12143mp0, InterfaceC10032Zo0, InterfaceC9810Vl0 {

    /* renamed from: A */
    public final LinkedHashSet f11954A;

    /* renamed from: B */
    public final LinkedHashSet f11955B;

    /* renamed from: C */
    public final ArrayList f11956C;

    /* renamed from: D */
    public final C11537j41 f11957D;

    /* renamed from: E */
    public final ArrayList f11958E;

    /* renamed from: F */
    public final C11537j41 f11959F;

    /* renamed from: G */
    public volatile Long f11960G;

    /* renamed from: H */
    public boolean f11961H;

    /* renamed from: I */
    public final Set f11962I;

    /* renamed from: J */
    public final C1061a f11963J;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f11964a;

    /* renamed from: b */
    public final InterfaceC10349bp0 f11965b;

    /* renamed from: c */
    public final InterfaceC9326Mm0 f11966c;

    /* renamed from: d */
    public final C7875pD f11967d;

    /* renamed from: e */
    public final InterfaceC12472op0 f11968e;

    /* renamed from: f */
    public final C9280Lq0 f11969f;

    /* renamed from: g */
    public final InterfaceC11491ip0 f11970g;

    /* renamed from: h */
    public final InterfaceC10183ao0 f11971h;

    /* renamed from: i */
    public final C13139su0 f11972i;

    /* renamed from: j */
    public final InterfaceC9218Km0 f11973j;

    /* renamed from: k */
    public final InterfaceC9272Lm0 f11974k;

    /* renamed from: l */
    public final InterfaceC8732Bm0 f11975l;

    /* renamed from: m */
    public final InterfaceC11980lp0 f11976m;

    /* renamed from: n */
    public final Re2 f11977n;

    /* renamed from: o */
    public final InterfaceC8786Cm0 f11978o;

    /* renamed from: p */
    public final InterfaceC8894Em0 f11979p;

    /* renamed from: q */
    public final InterfaceC9974Ym0 f11980q;

    /* renamed from: r */
    public final InterfaceC11817kp0 f11981r;

    /* renamed from: s */
    public final InterfaceC10503cm0 f11982s;

    /* renamed from: t */
    public final QD0 f11983t;

    /* renamed from: u */
    public final C9550Qq0 f11984u;

    /* renamed from: v */
    public final F20 f11985v;

    /* renamed from: w */
    public final F20 f11986w;

    /* renamed from: x */
    public List f11987x;

    /* renamed from: y */
    public final LinkedHashSet f11988y;

    /* renamed from: z */
    public final LinkedHashSet f11989z;

    /* renamed from: Pt0$a */
    public static final class C1061a implements InterfaceC10676dp0 {
        public C1061a() {
        }

        @Override // p000.InterfaceC10676dp0
        /* renamed from: c */
        public final void mo2620c(T01 t01, String str) {
            AbstractC10379bz0.m10865q(t01, "args");
            AbstractC10379bz0.m10865q(str, "tag");
            if (t01.f14307c.equals("onesignal_id")) {
                Object obj = t01.f14308d;
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                Object obj2 = t01.f14309e;
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                C11645jm0.f50358a.getClass();
                if (!C11645jm0.m31772b((String) obj) || C11645jm0.m31772b(str2)) {
                    return;
                }
                LV1.m4384h0(new C9448Ot0(C9502Pt0.this, str2, null), true);
            }
        }

        @Override // p000.InterfaceC10676dp0
        /* renamed from: h */
        public final void mo2625h(Q01 q01, String str) {
            AbstractC10379bz0.m10865q((C9226Kq0) q01, C4933c7.f34604B);
            AbstractC10379bz0.m10865q(str, "tag");
            C9502Pt0.this.getClass();
            C9502Pt0.this.getClass();
        }
    }

    public C9502Pt0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC10349bp0 interfaceC10349bp0, InterfaceC9326Mm0 interfaceC9326Mm0, C7875pD c7875pD, InterfaceC12472op0 interfaceC12472op0, C9280Lq0 c9280Lq0, InterfaceC11491ip0 interfaceC11491ip0, InterfaceC10183ao0 interfaceC10183ao0, C13139su0 c13139su0, InterfaceC9218Km0 interfaceC9218Km0, InterfaceC9272Lm0 interfaceC9272Lm0, InterfaceC8732Bm0 interfaceC8732Bm0, InterfaceC11980lp0 interfaceC11980lp0, Re2 re2, InterfaceC8786Cm0 interfaceC8786Cm0, InterfaceC8894Em0 interfaceC8894Em0, InterfaceC9974Ym0 interfaceC9974Ym0, InterfaceC11817kp0 interfaceC11817kp0, InterfaceC10503cm0 interfaceC10503cm0, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_sessionService");
        AbstractC10379bz0.m10865q(interfaceC9326Mm0, "_influenceManager");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC12472op0, "_userManager");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        AbstractC10379bz0.m10865q(interfaceC10183ao0, "_outcomeEventsController");
        AbstractC10379bz0.m10865q(c13139su0, "_state");
        AbstractC10379bz0.m10865q(interfaceC9218Km0, "_prefs");
        AbstractC10379bz0.m10865q(interfaceC9272Lm0, "_repository");
        AbstractC10379bz0.m10865q(interfaceC8732Bm0, "_backend");
        AbstractC10379bz0.m10865q(interfaceC11980lp0, "_triggerController");
        AbstractC10379bz0.m10865q(re2, "_triggerModelStore");
        AbstractC10379bz0.m10865q(interfaceC8786Cm0, "_displayer");
        AbstractC10379bz0.m10865q(interfaceC8894Em0, "_lifecycle");
        AbstractC10379bz0.m10865q(interfaceC9974Ym0, "_languageContext");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(interfaceC10503cm0, "_consistencyManager");
        AbstractC10379bz0.m10865q(qd0, "_jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        this.f11964a = interfaceC9864Wl0;
        this.f11965b = interfaceC10349bp0;
        this.f11966c = interfaceC9326Mm0;
        this.f11967d = c7875pD;
        this.f11968e = interfaceC12472op0;
        this.f11969f = c9280Lq0;
        this.f11970g = interfaceC11491ip0;
        this.f11971h = interfaceC10183ao0;
        this.f11972i = c13139su0;
        this.f11973j = interfaceC9218Km0;
        this.f11974k = interfaceC9272Lm0;
        this.f11975l = interfaceC8732Bm0;
        this.f11976m = interfaceC11980lp0;
        this.f11977n = re2;
        this.f11978o = interfaceC8786Cm0;
        this.f11979p = interfaceC8894Em0;
        this.f11980q = interfaceC9974Ym0;
        this.f11981r = interfaceC11817kp0;
        this.f11982s = interfaceC10503cm0;
        this.f11983t = qd0;
        this.f11984u = c9550Qq0;
        this.f11985v = new F20();
        this.f11986w = new F20();
        this.f11987x = new ArrayList();
        this.f11988y = new LinkedHashSet();
        this.f11989z = new LinkedHashSet();
        this.f11954A = new LinkedHashSet();
        this.f11955B = new LinkedHashSet();
        this.f11956C = new ArrayList();
        this.f11957D = new C11537j41();
        this.f11958E = new ArrayList();
        this.f11959F = new C11537j41();
        Set synchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        AbstractC10379bz0.m10864p(synchronizedSet, "synchronizedSet(...)");
        this.f11962I = synchronizedSet;
        this.f11963J = new C1061a();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5725A(p000.C9502Pt0 r11, p000.C9986Ys0 r12, p000.C10361bt0 r13, p000.AbstractC0017AF r14) {
        /*
            java.util.LinkedHashSet r0 = r11.f11955B
            boolean r1 = r14 instanceof p000.C9340Mt0
            if (r1 == 0) goto L16
            r1 = r14
            Mt0 r1 = (p000.C9340Mt0) r1
            int r2 = r1.f9720k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f9720k = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            Mt0 r1 = new Mt0
            r1.<init>(r11, r14)
            goto L14
        L1c:
            java.lang.Object r14 = r9.f9718i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r9.f9720k
            r3 = 1
            Ti2 r10 = p000.Ti2.f14964a
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.String r11 = r9.f9717h
            Ys0 r12 = r9.f9716g
            Pt0 r13 = r9.f9715f
            p000.AbstractC13426uh0.m34954S(r14)     // Catch: com.onesignal.common.exceptions.BackendException -> L36
            r7 = r11
            r11 = r13
            goto Lab
        L36:
            r7 = r11
            r11 = r13
            goto Lbb
        L3a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L42:
            p000.AbstractC13426uh0.m34954S(r14)
            Ws0 r14 = p000.C9878Ws0.f17219a
            Ym0 r2 = r11.f11980q
            r14.getClass()
            java.lang.String r5 = p000.C9878Ws0.m8019a(r12, r2)
            java.util.Set r14 = r12.f18868d
            if (r5 != 0) goto L56
            goto Lce
        L56:
            java.lang.String r7 = r13.f22078a
            pt0 r2 = r12.f18869e
            boolean r2 = r2.f55165f
            if (r2 == 0) goto L67
            if (r7 == 0) goto L67
            boolean r2 = r14.contains(r7)
            if (r2 != 0) goto L67
            goto L6e
        L67:
            boolean r2 = p000.AbstractC8207tz.m34790L0(r0, r7)
            if (r2 == 0) goto L6e
            goto Lce
        L6e:
            if (r7 == 0) goto L76
            r0.add(r7)
            r14.add(r7)
        L76:
            Bm0 r14 = r11.f11975l     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            pD r0 = r11.f11967d     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            Q01 r0 = r0.m32482a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            oD r0 = (p000.C7791oD) r0     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            java.lang.String r0 = r0.getAppId()     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            ip0 r2 = r11.f11970g     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            w22 r2 = (p000.C13654w22) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            q22 r2 = r2.f59488e     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            Go0 r2 = r2.m33467a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            i22 r2 = (p000.AbstractC11369i22) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            java.lang.String r4 = r2.m30166a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            java.lang.String r6 = r12.f18865a     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            boolean r8 = r13.f22085h     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r9.f9715f = r11     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r9.f9716g = r12     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r9.f9717h = r7     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r9.f9720k = r3     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r2 = r14
            Os0 r2 = (p000.C9446Os0) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r3 = r0
            java.lang.Object r13 = r2.m5420j(r3, r4, r5, r6, r7, r8, r9)     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            if (r13 != r1) goto Lab
            return r1
        Lab:
            Km0 r13 = r11.f11973j     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            java.util.LinkedHashSet r14 = r11.f11955B     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            ku0 r13 = (p000.C11832ku0) r13     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            Co0 r13 = r13.f51204a     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            java.lang.String r0 = "PREFS_OS_CLICKED_CLICK_IDS_IAMS"
            lr1 r13 = (p000.C11987lr1) r13     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            r13.m32331g(r0, r14)     // Catch: com.onesignal.common.exceptions.BackendException -> Lbb
            return r10
        Lbb:
            java.util.LinkedHashSet r11 = r11.f11955B
            java.util.Collection r11 = p000.Cg2.m1330k(r11)
            r11.remove(r7)
            if (r7 == 0) goto Lce
            r12.getClass()
            java.util.Set r11 = r12.f18868d
            r11.remove(r7)
        Lce:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5725A(Pt0, Ys0, bt0, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5726B(p000.C9502Pt0 r10, p000.C9986Ys0 r11, p000.C11340ht0 r12, p000.AbstractC0017AF r13) {
        /*
            java.util.LinkedHashSet r0 = r10.f11954A
            boolean r1 = r13 instanceof p000.C9394Nt0
            if (r1 == 0) goto L16
            r1 = r13
            Nt0 r1 = (p000.C9394Nt0) r1
            int r2 = r1.f10510j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f10510j = r2
        L14:
            r8 = r1
            goto L1c
        L16:
            Nt0 r1 = new Nt0
            r1.<init>(r10, r13)
            goto L14
        L1c:
            java.lang.Object r13 = r8.f10508h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r8.f10510j
            r3 = 1
            Ti2 r9 = p000.Ti2.f14964a
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.String r10 = r8.f10507g
            Pt0 r11 = r8.f10506f
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: com.onesignal.common.exceptions.BackendException -> L34
            r12 = r10
            r10 = r11
            goto Laa
        L34:
            r12 = r10
            r10 = r11
            goto Lba
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            p000.AbstractC13426uh0.m34954S(r13)
            Ws0 r13 = p000.C9878Ws0.f17219a
            Ym0 r2 = r10.f11980q
            r13.getClass()
            java.lang.String r5 = p000.C9878Ws0.m8019a(r11, r2)
            if (r5 != 0) goto L51
            return r9
        L51:
            java.lang.String r7 = r12.f46642a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = r11.f18865a
            java.lang.String r12 = p000.AbstractC0804Lz.m4595l(r13, r7, r12)
            boolean r13 = r0.contains(r12)
            if (r13 == 0) goto L76
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "InAppMessagesManager: Already sent page impression for id: "
            r10.<init>(r11)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            p000.PS0.m5639f(r10)
            return r9
        L76:
            r0.add(r12)
            Bm0 r13 = r10.f11975l     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            pD r0 = r10.f11967d     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            Q01 r0 = r0.m32482a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            oD r0 = (p000.C7791oD) r0     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            java.lang.String r0 = r0.getAppId()     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            ip0 r2 = r10.f11970g     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            w22 r2 = (p000.C13654w22) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            q22 r2 = r2.f59488e     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            Go0 r2 = r2.m33467a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            i22 r2 = (p000.AbstractC11369i22) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            java.lang.String r4 = r2.m30166a()     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            java.lang.String r6 = r11.f18865a     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r8.f10506f = r10     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r8.f10507g = r12     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r8.f10510j = r3     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r2 = r13
            Os0 r2 = (p000.C9446Os0) r2     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r3 = r0
            java.lang.Object r11 = r2.m5422l(r3, r4, r5, r6, r7, r8)     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            if (r11 != r1) goto Laa
            return r1
        Laa:
            Km0 r11 = r10.f11973j     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            java.util.LinkedHashSet r13 = r10.f11954A     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            ku0 r11 = (p000.C11832ku0) r11     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            Co0 r11 = r11.f51204a     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            java.lang.String r0 = "PREFS_OS_PAGE_IMPRESSIONED_IAMS"
            lr1 r11 = (p000.C11987lr1) r11     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            r11.m32331g(r0, r13)     // Catch: com.onesignal.common.exceptions.BackendException -> Lba
            return r9
        Lba:
            java.util.LinkedHashSet r10 = r10.f11954A
            r10.remove(r12)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5726B(Pt0, Ys0, ht0, AF):java.lang.Object");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: v */
    public static final Object m5727v(C9502Pt0 c9502Pt0, C9986Ys0 c9986Ys0, ArrayList arrayList, P32 p32) {
        c9502Pt0.getClass();
        if (!arrayList.isEmpty()) {
            PS0.m5634a("InAppMessagesManager.beginProcessingPrompts: IAM showing prompts from IAM: " + c9986Ys0, null);
            ((C9500Ps0) c9502Pt0.f11978o).m5720a();
            Object m5741L = c9502Pt0.m5741L(c9986Ys0, arrayList, p32);
            if (m5741L == EnumC1281TG.f14601a) {
                return m5741L;
            }
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ca, code lost:
    
        if (r0.m5733D(r9) == r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012b, code lost:
    
        if (r1 == r3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0148, code lost:
    
        if (r1 == r3) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dd A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:57:0x00d3, B:59:0x00dd, B:61:0x00f8, B:64:0x0101), top: B:56:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5728w(p000.C9502Pt0 r20, p000.C13374uK1 r21, p000.AbstractC0017AF r22) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5728w(Pt0, uK1, AF):java.lang.Object");
    }

    /* renamed from: x */
    public static final void m5729x(C9502Pt0 c9502Pt0, C10361bt0 c10361bt0) {
        InterfaceC9864Wl0 interfaceC9864Wl0 = c9502Pt0.f11964a;
        String str = c10361bt0.f22081d;
        if (str == null || str.length() <= 0) {
            return;
        }
        EnumC10040Zs0 enumC10040Zs0 = c10361bt0.f22080c;
        if (enumC10040Zs0 != EnumC10040Zs0.BROWSER) {
            if (enumC10040Zs0 == EnumC10040Zs0.IN_APP_WEBVIEW) {
                C13418ue1 c13418ue1 = C13418ue1.f58571a;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
                AbstractC10379bz0.m10862n(context);
                c13418ue1.getClass();
                AbstractC0411GI.m2544a(context, "com.android.chrome", new C13418ue1.C8250a(str, true, context));
                return;
            }
            return;
        }
        AndroidUtils androidUtils = AndroidUtils.f38450a;
        Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
        AbstractC10379bz0.m10862n(context2);
        androidUtils.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = AbstractC10379bz0.m10869u(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        Uri parse = Uri.parse(str.subSequence(i, length + 1).toString());
        AbstractC10379bz0.m10864p(parse, "parse(...)");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, AndroidUtils.m24986h(parse));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5730y(p000.C9502Pt0 r14, java.lang.String r15, java.util.ArrayList r16, p000.AbstractC0017AF r17) {
        /*
            r0 = r17
            r14.getClass()
            boolean r1 = r0 instanceof p000.C9232Kt0
            if (r1 == 0) goto L18
            r1 = r0
            Kt0 r1 = (p000.C9232Kt0) r1
            int r2 = r1.f8253j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.f8253j = r2
            goto L1d
        L18:
            Kt0 r1 = new Kt0
            r1.<init>(r14, r0)
        L1d:
            java.lang.Object r0 = r1.f8251h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f8253j
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L41
            if (r3 == r6) goto L37
            if (r3 == r5) goto L37
            if (r3 != r4) goto L2f
            goto L37
        L2f:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L37:
            java.util.Iterator r14 = r1.f8250g
            Pt0 r3 = r1.f8249f
            p000.AbstractC13426uh0.m34954S(r0)
            r13 = r1
            r0 = r3
            goto L53
        L41:
            p000.AbstractC13426uh0.m34954S(r0)
            Mm0 r0 = r14.f11966c
            nv0 r0 = (p000.C12324nv0) r0
            r0.m32876h(r15)
            java.util.Iterator r0 = r16.iterator()
            r13 = r0
            r0 = r14
            r14 = r13
            r13 = r1
        L53:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto Lbe
            java.lang.Object r1 = r14.next()
            gt0 r1 = (p000.C11177gt0) r1
            java.lang.String r8 = r1.f45886a
            boolean r3 = r1.f45888c
            if (r3 == 0) goto L7e
            ao0 r1 = r0.f11971h
            r13.f8249f = r0
            r13.f8250g = r14
            r13.f8253j = r6
            bh1 r1 = (p000.C10326bh1) r1
            Mm0 r3 = r1.f21934a
            nv0 r3 = (p000.C12324nv0) r3
            java.util.ArrayList r3 = r3.m32874d()
            java.lang.Object r1 = r1.m10696h(r8, r3, r13)
            if (r1 != r2) goto L53
            goto Lbd
        L7e:
            float r9 = r1.f45887b
            r1 = 0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 <= 0) goto La1
            ao0 r1 = r0.f11971h
            r13.f8249f = r0
            r13.f8250g = r14
            r13.f8253j = r5
            r7 = r1
            bh1 r7 = (p000.C10326bh1) r7
            Mm0 r1 = r7.f21934a
            nv0 r1 = (p000.C12324nv0) r1
            java.util.ArrayList r12 = r1.m32874d()
            r10 = 0
            java.lang.Object r1 = r7.m10694d(r8, r9, r10, r12, r13)
            if (r1 != r2) goto L53
            goto Lbd
        La1:
            ao0 r1 = r0.f11971h
            r13.f8249f = r0
            r13.f8250g = r14
            r13.f8253j = r4
            r7 = r1
            bh1 r7 = (p000.C10326bh1) r7
            Mm0 r1 = r7.f21934a
            nv0 r1 = (p000.C12324nv0) r1
            java.util.ArrayList r12 = r1.m32874d()
            r9 = 0
            r10 = 0
            java.lang.Object r1 = r7.m10694d(r8, r9, r10, r12, r13)
            if (r1 != r2) goto L53
        Lbd:
            return r2
        Lbe:
            Ti2 r14 = p000.Ti2.f14964a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5730y(Pt0, java.lang.String, java.util.ArrayList, AF):java.lang.Object");
    }

    /* renamed from: z */
    public static final Object m5731z(C9502Pt0 c9502Pt0, C9986Ys0 c9986Ys0, C10361bt0 c10361bt0, P32 p32) {
        F20 f20 = c9502Pt0.f11986w;
        boolean m2067c = f20.m2067c();
        Ti2 ti2 = Ti2.f14964a;
        if (m2067c) {
            ((C12324nv0) c9502Pt0.f11966c).m32876h(c9986Ys0.f18865a);
            C9286Lt0 c9286Lt0 = new C9286Lt0(new C10198at0(c9986Ys0, c10361bt0), null);
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            Object m34711c0 = AbstractC13263th0.m34711c0(AbstractC11925lV0.f51611a, new E20(f20, c9286Lt0, null), p32);
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (m34711c0 != enumC1281TG) {
                m34711c0 = ti2;
            }
            if (m34711c0 == enumC1281TG) {
                return m34711c0;
            }
        }
        return ti2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0096, code lost:
    
        if (r11.m31419e(r1) == r2) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5732C(p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5732C(AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5733D(p000.AbstractC0017AF r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p000.C8962Ft0
            if (r0 == 0) goto L13
            r0 = r9
            Ft0 r0 = (p000.C8962Ft0) r0
            int r1 = r0.f4605j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4605j = r1
            goto L18
        L13:
            Ft0 r0 = new Ft0
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f4603h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f4605j
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.Iterator r2 = r0.f4602g
            Pt0 r4 = r0.f4601f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L8b
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L33:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.String r9 = "InAppMessagesManager.evaluateInAppMessages()"
            r2 = 0
            p000.PS0.m5634a(r9, r2)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r2 = r8.f11987x
            monitor-enter(r2)
            java.util.List r4 = r8.f11987x     // Catch: java.lang.Throwable -> L82
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L82
        L4a:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L82
            if (r5 == 0) goto L84
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L82
            Ys0 r5 = (p000.C9986Ys0) r5     // Catch: java.lang.Throwable -> L82
            lp0 r6 = r8.f11976m     // Catch: java.lang.Throwable -> L82
            Pe2 r6 = (p000.Pe2) r6     // Catch: java.lang.Throwable -> L82
            boolean r6 = r6.m5662a(r5)     // Catch: java.lang.Throwable -> L82
            if (r6 == 0) goto L4a
            r8.m5740K(r5)     // Catch: java.lang.Throwable -> L82
            java.util.LinkedHashSet r6 = r8.f11988y     // Catch: java.lang.Throwable -> L82
            java.lang.String r7 = r5.f18865a     // Catch: java.lang.Throwable -> L82
            boolean r6 = r6.contains(r7)     // Catch: java.lang.Throwable -> L82
            if (r6 != 0) goto L4a
            java.util.Date r6 = r5.f18874j     // Catch: java.lang.Throwable -> L82
            if (r6 != 0) goto L73
            r6 = 0
            goto L7c
        L73:
            java.util.Date r7 = new java.util.Date     // Catch: java.lang.Throwable -> L82
            r7.<init>()     // Catch: java.lang.Throwable -> L82
            boolean r6 = r6.before(r7)     // Catch: java.lang.Throwable -> L82
        L7c:
            if (r6 != 0) goto L4a
            r9.add(r5)     // Catch: java.lang.Throwable -> L82
            goto L4a
        L82:
            r9 = move-exception
            goto La7
        L84:
            monitor-exit(r2)
            java.util.Iterator r9 = r9.iterator()
            r4 = r8
            r2 = r9
        L8b:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto La4
            java.lang.Object r9 = r2.next()
            Ys0 r9 = (p000.C9986Ys0) r9
            r0.f4601f = r4
            r0.f4602g = r2
            r0.f4605j = r3
            java.lang.Object r9 = r4.m5739J(r9, r0)
            if (r9 != r1) goto L8b
            return r1
        La4:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        La7:
            monitor-exit(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5733D(AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5734E(java.lang.String r15, java.lang.String r16, p000.C13374uK1 r17, p000.C9124It0 r18, p000.AbstractC0017AF r19) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5734E(java.lang.String, java.lang.String, uK1, It0, AF):java.lang.Object");
    }

    /* renamed from: F */
    public final void m5735F(Collection collection, boolean z) {
        synchronized (this.f11987x) {
            for (C9986Ys0 c9986Ys0 : this.f11987x) {
                boolean contains = this.f11958E.contains(c9986Ys0);
                boolean m5663b = ((Pe2) this.f11976m).m5663b(c9986Ys0, collection);
                boolean m5665e = ((Pe2) this.f11976m).m5665e(c9986Ys0);
                if (!c9986Ys0.f18872h && contains && (m5663b || (z && m5665e))) {
                    PS0.m5634a("InAppMessagesManager.makeRedisplayMessagesAvailableWithTriggers: Trigger changed for message: " + c9986Ys0, null);
                    c9986Ys0.f18872h = true;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0078, code lost:
    
        if (m5738I(r10, r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5736G(p000.C9986Ys0 r10, boolean r11, p000.AbstractC0017AF r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5736G(Ys0, boolean, AF):java.lang.Object");
    }

    /* renamed from: H */
    public final void m5737H(String str) {
        AbstractC10379bz0.m10865q(str, "newTriggerKey");
        PS0.m5634a("InAppMessagesManager.onTriggerChanged(newTriggerKey: " + str + ')', null);
        m5735F(Uv2.m7483R(str), true);
        LV1.m4384h0(new C10201au0(this, null), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5738I(p000.C9986Ys0 r11, p000.AbstractC0017AF r12) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5738I(Ys0, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r4.m5732C(r1) != r2) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5739J(p000.C9986Ys0 r9, p000.AbstractC0017AF r10) {
        /*
            r8 = this;
            java.lang.String r0 = "InAppMessagesManager.queueMessageForDisplay: In app message with id: "
            boolean r1 = r10 instanceof p000.C11180gu0
            if (r1 == 0) goto L15
            r1 = r10
            gu0 r1 = (p000.C11180gu0) r1
            int r2 = r1.f45906k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f45906k = r2
            goto L1a
        L15:
            gu0 r1 = new gu0
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.f45904i
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f45906k
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L41
            if (r3 == r4) goto L35
            if (r3 != r5) goto L2d
            p000.AbstractC13426uh0.m34954S(r10)
            goto L9b
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            j41 r9 = r1.f45903h
            Ys0 r3 = r1.f45902g
            Pt0 r4 = r1.f45901f
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r9
            r9 = r3
            goto L56
        L41:
            p000.AbstractC13426uh0.m34954S(r10)
            r1.f45901f = r8
            r1.f45902g = r9
            j41 r10 = r8.f11957D
            r1.f45903h = r10
            r1.f45906k = r4
            java.lang.Object r3 = r10.m31419e(r1)
            if (r3 != r2) goto L55
            goto L9a
        L55:
            r4 = r8
        L56:
            r3 = 0
            java.util.ArrayList r6 = r4.f11956C     // Catch: java.lang.Throwable -> L87
            boolean r6 = r6.contains(r9)     // Catch: java.lang.Throwable -> L87
            if (r6 != 0) goto L89
            su0 r6 = r4.f11972i     // Catch: java.lang.Throwable -> L87
            java.lang.String r6 = r6.f57328b     // Catch: java.lang.Throwable -> L87
            java.lang.String r7 = r9.f18865a     // Catch: java.lang.Throwable -> L87
            boolean r6 = p000.AbstractC10379bz0.m10859k(r6, r7)     // Catch: java.lang.Throwable -> L87
            if (r6 != 0) goto L89
            java.util.ArrayList r6 = r4.f11956C     // Catch: java.lang.Throwable -> L87
            r6.add(r9)     // Catch: java.lang.Throwable -> L87
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L87
            java.lang.String r9 = r9.f18865a     // Catch: java.lang.Throwable -> L87
            r6.append(r9)     // Catch: java.lang.Throwable -> L87
            java.lang.String r9 = ", added to the queue"
            r6.append(r9)     // Catch: java.lang.Throwable -> L87
            java.lang.String r9 = r6.toString()     // Catch: java.lang.Throwable -> L87
            p000.PS0.m5634a(r9, r3)     // Catch: java.lang.Throwable -> L87
            goto L89
        L87:
            r9 = move-exception
            goto L9e
        L89:
            r10.m31421g(r3)
            r1.f45901f = r3
            r1.f45902g = r3
            r1.f45903h = r3
            r1.f45906k = r5
            java.lang.Object r9 = r4.m5732C(r1)
            if (r9 != r2) goto L9b
        L9a:
            return r2
        L9b:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        L9e:
            r10.m31421g(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5739J(Ys0, AF):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object, java.util.List] */
    /* renamed from: K */
    public final void m5740K(C9986Ys0 c9986Ys0) {
        boolean z;
        String str = c9986Ys0.f18865a;
        C12647pt0 c12647pt0 = c9986Ys0.f18869e;
        LinkedHashSet linkedHashSet = this.f11988y;
        boolean contains = linkedHashSet.contains(str);
        ArrayList arrayList = this.f11958E;
        int indexOf = arrayList.indexOf(c9986Ys0);
        if (!contains || indexOf == -1) {
            return;
        }
        C9986Ys0 c9986Ys02 = (C9986Ys0) arrayList.get(indexOf);
        C12647pt0 c12647pt02 = c9986Ys02.f18869e;
        c12647pt0.getClass();
        AbstractC10379bz0.m10865q(c12647pt02, "displayStats");
        c12647pt0.f55161b = c12647pt02.f55161b;
        c12647pt0.f55162c = c12647pt02.f55162c;
        c9986Ys0.f18871g = c9986Ys02.f18871g;
        if (((Pe2) this.f11976m).m5665e(c9986Ys0)) {
            z = !c9986Ys0.f18871g;
        } else {
            z = c9986Ys0.f18872h || (!c9986Ys0.f18871g && c9986Ys0.f18867c.isEmpty());
        }
        PS0.m5634a("InAppMessagesManager.setDataForRedisplay: " + c9986Ys0 + " triggerHasChanged: " + z, null);
        if (z) {
            long j = c12647pt0.f55164e;
            if (c12647pt0.f55161b >= 0) {
                ((C9032Ha2) c12647pt0.f55160a).getClass();
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                long j2 = currentTimeMillis - c12647pt0.f55161b;
                StringBuilder sb = new StringBuilder("OSInAppMessage lastDisplayTime: ");
                sb.append(c12647pt0.f55161b);
                AbstractC0804Lz.m4607x(sb, " currentTimeInSeconds: ", currentTimeMillis, " diffInSeconds: ");
                sb.append(j2);
                sb.append(" displayDelay: ");
                sb.append(j);
                PS0.m5634a(sb.toString(), null);
                if (j2 < j) {
                    return;
                }
            }
            boolean z2 = c12647pt0.f55162c < c12647pt0.f55163d;
            PS0.m5634a("OSInAppMessage shouldDisplayAgain: " + z2, null);
            if (z2) {
                PS0.m5634a("InAppMessagesManager.setDataForRedisplay message available for redisplay: " + str, null);
                linkedHashSet.remove(str);
                this.f11989z.remove(str);
                LinkedHashSet linkedHashSet2 = this.f11954A;
                linkedHashSet2.clear();
                ((C11987lr1) ((C11832ku0) this.f11973j).f51204a).m32331g("PREFS_OS_PAGE_IMPRESSIONED_IAMS", linkedHashSet2);
                c9986Ys0.f18868d.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009b -> B:16:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5741L(p000.C9986Ys0 r12, java.util.List r13, p000.AbstractC0017AF r14) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9502Pt0.m5741L(Ys0, java.util.List, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: a */
    public final void mo19a(ArrayList arrayList) {
        PS0.m5634a("InAppMessagesManager.removeTriggers(keys: " + arrayList + ')', null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mo26r((String) it.next());
        }
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: b */
    public final void mo20b(InterfaceC9056Hm0 interfaceC9056Hm0) {
        AbstractC10379bz0.m10865q(interfaceC9056Hm0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("InAppMessagesManager.removeLifecycleListener(listener: " + interfaceC9056Hm0 + ')', null);
        this.f11985v.m2068e(interfaceC9056Hm0);
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (t01.f14307c.equals(RemoteConfigConstants.RequestFieldKey.APP_ID)) {
            LV1.m4384h0(new C9178Jt0(this, null), true);
        }
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: d */
    public final void mo21d(InterfaceC9002Gm0 interfaceC9002Gm0) {
        AbstractC10379bz0.m10865q(interfaceC9002Gm0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("InAppMessagesManager.removeClickListener(listener: " + interfaceC9002Gm0 + ')', null);
        this.f11986w.m2068e(interfaceC9002Gm0);
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q((C7791oD) q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        LV1.m4384h0(new C9178Jt0(this, null), true);
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: i */
    public final void mo22i(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        PS0.m5634a("InAppMessagesManager.addTrigger(key: " + str + ", value: " + str2 + ')', null);
        synchronized (this.f11962I) {
            if (!this.f11961H) {
                PS0.m5639f("InAppMessagesManager: Tracking trigger added early on cold start: ".concat(str));
                this.f11962I.add(str);
            }
        }
        Qe2 qe2 = (Qe2) this.f11977n.m10930e(str);
        if (qe2 != null) {
            Q01.m5825w(qe2, "value", str2, 4);
            return;
        }
        Qe2 qe22 = new Qe2();
        qe22.m5843z(str);
        Q01.m5820J(qe22, "key", str, 12);
        Q01.m5825w(qe22, "value", str2, 4);
        this.f11977n.m10927a(qe22, "NORMAL");
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: j */
    public final void mo23j(HashMap hashMap) {
        PS0.m5634a("InAppMessagesManager.addTriggers(triggers: " + hashMap + ')', null);
        for (Map.Entry entry : hashMap.entrySet()) {
            mo22i((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: k */
    public final void mo24k(boolean z) {
        PS0.m5634a("InAppMessagesManager.setPaused(value: " + z + ')', null);
        C13139su0 c13139su0 = this.f11972i;
        boolean z2 = c13139su0.f57327a;
        c13139su0.f57327a = z;
        if (z && c13139su0.f57328b != null) {
            LV1.m4382g0(new C10528cu0(this, null));
        }
        if (!z2 || z) {
            return;
        }
        LV1.m4384h0(new C10854eu0(this, null), false);
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: l */
    public final void mo5742l(InterfaceC11002fp0 interfaceC11002fp0, T01 t01) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
        AbstractC10379bz0.m10865q(t01, "args");
        if ((interfaceC11002fp0 instanceof InterfaceC9006Go0) && t01.f14306b.equals("id")) {
            LV1.m4384h0(new C9178Jt0(this, null), true);
        }
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: m */
    public final void mo25m() {
        PS0.m5634a("InAppMessagesManager.clearTriggers()", null);
        synchronized (this.f11962I) {
            if (!this.f11961H) {
                this.f11962I.clear();
            }
        }
        this.f11977n.m10929c("NORMAL");
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: n */
    public final void mo5743n(InterfaceC11002fp0 interfaceC11002fp0) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: o */
    public final void mo5744o(InterfaceC11002fp0 interfaceC11002fp0) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        Iterator it = this.f11958E.iterator();
        while (it.hasNext()) {
            ((C9986Ys0) it.next()).f18871g = false;
        }
        LV1.m4384h0(new C9178Jt0(this, null), true);
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: r */
    public final void mo26r(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        PS0.m5634a("InAppMessagesManager.removeTrigger(key: " + str + ')', null);
        synchronized (this.f11962I) {
            if (!this.f11961H) {
                this.f11962I.remove(str);
            }
        }
        this.f11977n.m10934k(str, "NORMAL");
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: s */
    public final void mo27s(InterfaceC9056Hm0 interfaceC9056Hm0) {
        AbstractC10379bz0.m10865q(interfaceC9056Hm0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("InAppMessagesManager.addLifecycleListener(listener: " + interfaceC9056Hm0 + ')', null);
        this.f11985v.mo2069i(interfaceC9056Hm0);
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        InterfaceC8790Co0 interfaceC8790Co0 = ((C11832ku0) this.f11973j).f51204a;
        Set m32328d = ((C11987lr1) interfaceC8790Co0).m32328d("PREFS_OS_DISPLAYED_IAMS");
        if (m32328d != null) {
            this.f11988y.addAll(m32328d);
        }
        Long l = (Long) ((C11987lr1) interfaceC8790Co0).m32325a("OneSignal", "PREFS_OS_IAM_LAST_DISMISSED_TIME", Long.TYPE, null);
        if (l != null) {
            this.f11972i.f57329c = l;
        }
        ((C13654w22) this.f11970g).mo2069i(this);
        this.f11967d.m32484e(this);
        ((F20) this.f11979p).mo2069i(this);
        ((Pe2) this.f11976m).mo2069i(this);
        ((HR1) this.f11965b).mo2069i(this);
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f11964a).m24992b(this);
        this.f11969f.m32484e(this.f11963J);
        this.f11983t.f12332d.mo2069i(this);
        LV1.m4384h0(new C11669ju0(this, null), true);
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: t */
    public final void mo28t(InterfaceC9002Gm0 interfaceC9002Gm0) {
        AbstractC10379bz0.m10865q(interfaceC9002Gm0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        PS0.m5634a("InAppMessagesManager.addClickListener(listener: " + interfaceC9002Gm0 + ')', null);
        this.f11986w.mo2069i(interfaceC9002Gm0);
    }

    @Override // p000.InterfaceC9164Jm0
    /* renamed from: u */
    public final boolean mo29u() {
        return this.f11972i.f57327a;
    }
}
