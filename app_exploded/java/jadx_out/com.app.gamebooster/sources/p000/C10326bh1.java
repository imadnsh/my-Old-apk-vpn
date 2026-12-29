package p000;

import com.onesignal.common.exceptions.BackendException;
import java.util.LinkedHashSet;
import java.util.Set;
import p000.C22;
import p000.C9477Pg1;

/* renamed from: bh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10326bh1 implements InterfaceC10183ao0, InterfaceC10839ep0, InterfaceC10032Zo0 {

    /* renamed from: a */
    public final InterfaceC9326Mm0 f21934a;

    /* renamed from: b */
    public final InterfaceC10509co0 f21935b;

    /* renamed from: c */
    public final InterfaceC10346bo0 f21936c;

    /* renamed from: d */
    public final InterfaceC10030Zn0 f21937d;

    /* renamed from: e */
    public final C7875pD f21938e;

    /* renamed from: f */
    public final C9280Lq0 f21939f;

    /* renamed from: g */
    public final InterfaceC11491ip0 f21940g;

    /* renamed from: h */
    public final InterfaceC12297nm0 f21941h;

    /* renamed from: i */
    public Set f21942i;

    public C10326bh1(InterfaceC10349bp0 interfaceC10349bp0, InterfaceC9326Mm0 interfaceC9326Mm0, InterfaceC10509co0 interfaceC10509co0, InterfaceC10346bo0 interfaceC10346bo0, InterfaceC10030Zn0 interfaceC10030Zn0, C7875pD c7875pD, C9280Lq0 c9280Lq0, InterfaceC11491ip0 interfaceC11491ip0, InterfaceC12297nm0 interfaceC12297nm0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC10349bp0, "_session");
        AbstractC10379bz0.m10865q(interfaceC9326Mm0, "_influenceManager");
        AbstractC10379bz0.m10865q(interfaceC10509co0, "_outcomeEventsCache");
        AbstractC10379bz0.m10865q(interfaceC10346bo0, "_outcomeEventsPreferences");
        AbstractC10379bz0.m10865q(interfaceC10030Zn0, "_outcomeEventsBackend");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f21934a = interfaceC9326Mm0;
        this.f21935b = interfaceC10509co0;
        this.f21936c = interfaceC10346bo0;
        this.f21937d = interfaceC10030Zn0;
        this.f21938e = c7875pD;
        this.f21939f = c9280Lq0;
        this.f21940g = interfaceC11491ip0;
        this.f21941h = interfaceC12297nm0;
        this.f21942i = new LinkedHashSet();
        Set m32328d = ((C11987lr1) ((C10489ch1) interfaceC10346bo0).f22710a).m32328d("PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT");
        this.f21942i = m32328d != null ? AbstractC8207tz.m34828x1(m32328d) : new LinkedHashSet();
        ((HR1) interfaceC10349bp0).mo2069i(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10691a(p000.C10326bh1 r5, p000.AbstractC0017AF r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof p000.C9963Yg1
            if (r0 == 0) goto L16
            r0 = r6
            Yg1 r0 = (p000.C9963Yg1) r0
            int r1 = r0.f18766j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f18766j = r1
            goto L1b
        L16:
            Yg1 r0 = new Yg1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f18764h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f18766j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.util.Iterator r5 = r0.f18763g
            bh1 r2 = r0.f18762f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L59
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            bh1 r5 = r0.f18762f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L51
        L3f:
            p000.AbstractC13426uh0.m34954S(r6)
            co0 r6 = r5.f21935b
            r0.f18762f = r5
            r0.f18766j = r4
            oh1 r6 = (p000.C12448oh1) r6
            java.lang.Object r6 = r6.m33061d(r0)
            if (r6 != r1) goto L51
            goto L71
        L51:
            java.util.List r6 = (java.util.List) r6
            java.util.Iterator r6 = r6.iterator()
            r2 = r5
            r5 = r6
        L59:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L72
            java.lang.Object r6 = r5.next()
            Qg1 r6 = (p000.C9531Qg1) r6
            r0.f18762f = r2
            r0.f18763g = r5
            r0.f18766j = r3
            java.lang.Object r6 = r2.m10695g(r6, r0)
            if (r6 != r1) goto L59
        L71:
            return r1
        L72:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10326bh1.m10691a(bh1, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10692b(java.lang.String r5, java.util.ArrayList r6, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.C9747Ug1
            if (r0 == 0) goto L13
            r0 = r7
            Ug1 r0 = (p000.C9747Ug1) r0
            int r1 = r0.f15640h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15640h = r1
            goto L18
        L13:
            Ug1 r0 = new Ug1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f15638f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f15640h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r7)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f15640h = r3
            co0 r7 = r4.f21935b
            oh1 r7 = (p000.C12448oh1) r7
            java.lang.Object r7 = r7.m33062e(r5, r6, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            java.util.List r7 = (java.util.List) r7
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r5 = r7.isEmpty()
            if (r5 == 0) goto L4b
            r5 = 0
            return r5
        L4b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10326bh1.m10692b(java.lang.String, java.util.ArrayList, AF):java.lang.Object");
    }

    /* renamed from: c */
    public final Object m10693c(C9531Qg1 c9531Qg1, AbstractC0017AF abstractC0017AF) {
        String appId = ((C7791oD) this.f21938e.m32482a()).getAppId();
        String m30166a = ((AbstractC11369i22) ((C13654w22) this.f21940g).f59488e.m33467a()).m30166a();
        C22.C0135a c0135a = C22.Companion;
        EnumC11971lm0 m29774a = ((C6630gT) this.f21941h).m29774a();
        c0135a.getClass();
        String m998a = C22.C0135a.m999a(m29774a).m998a();
        if (m30166a.length() == 0 || m998a.length() == 0) {
            throw new BackendException(0, null, null, 6, null);
        }
        C9477Pg1.f11746g.getClass();
        C9477Pg1 m5670a = C9477Pg1.C1046a.m5670a(c9531Qg1);
        int i = AbstractC9693Tg1.f14905a[m5670a.f11747a.ordinal()];
        Object m6771a = ((C9639Sg1) this.f21937d).m6771a(appId, ((C9226Kq0) this.f21939f.m32482a()).getOnesignalId(), m30166a, m998a, i != 1 ? i != 2 ? null : Boolean.FALSE : Boolean.TRUE, m5670a, abstractC0017AF);
        return m6771a == EnumC1281TG.f14601a ? m6771a : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10694d(java.lang.String r20, float r21, long r22, java.util.List r24, p000.AbstractC0017AF r25) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10326bh1.m10694d(java.lang.String, float, long, java.util.List, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: e */
    public final void mo5687e(long j) {
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: f */
    public final void mo5688f() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|7|(1:(3:(1:(1:12)(2:16|17))(2:18|19)|13|14)(2:20|21))(5:25|26|27|(1:29)|24)|22))|39|6|7|(0)(0)|22|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (((p000.C12448oh1) r12).m33060c(r11, r0) != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ce, code lost:
    
        if (((p000.C12448oh1) r12).m33060c(r11, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x003f, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10695g(p000.C9531Qg1 r11, p000.AbstractC0017AF r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.C9909Xg1
            if (r0 == 0) goto L13
            r0 = r12
            Xg1 r0 = (p000.C9909Xg1) r0
            int r1 = r0.f17883j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17883j = r1
            goto L18
        L13:
            Xg1 r0 = new Xg1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f17881h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f17883j
            r3 = 3
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L49
            if (r2 == r4) goto L41
            if (r2 == r5) goto L36
            if (r2 != r3) goto L2e
            p000.AbstractC13426uh0.m34954S(r12)
            goto Ld1
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            Qg1 r11 = r0.f17880g
            bh1 r2 = r0.f17879f
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            goto Ld1
        L3f:
            r12 = move-exception
            goto L6e
        L41:
            Qg1 r11 = r0.f17880g
            bh1 r2 = r0.f17879f
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            goto L5b
        L49:
            p000.AbstractC13426uh0.m34954S(r12)
            r0.f17879f = r10     // Catch: com.onesignal.common.exceptions.BackendException -> L6c
            r0.f17880g = r11     // Catch: com.onesignal.common.exceptions.BackendException -> L6c
            r0.f17883j = r4     // Catch: com.onesignal.common.exceptions.BackendException -> L6c
            java.lang.Object r12 = r10.m10693c(r11, r0)     // Catch: com.onesignal.common.exceptions.BackendException -> L6c
            if (r12 != r1) goto L5a
            goto Ld0
        L5a:
            r2 = r10
        L5b:
            co0 r12 = r2.f21935b     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            r0.f17879f = r2     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            r0.f17880g = r11     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            r0.f17883j = r5     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            oh1 r12 = (p000.C12448oh1) r12     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            java.lang.Object r11 = r12.m33060c(r11, r0)     // Catch: com.onesignal.common.exceptions.BackendException -> L3f
            if (r11 != r1) goto Ld1
            goto Ld0
        L6c:
            r12 = move-exception
            r2 = r10
        L6e:
            t81 r4 = p000.C13182t81.f57574a
            r4.getClass()
            int r4 = r12.f38453a
            t81$a r5 = p000.C13182t81.m34582a(r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "OutcomeEventsController.sendSavedOutcomeEvent: Sending outcome with name: "
            r6.<init>(r7)
            java.lang.String r7 = r11.f12588a
            java.lang.String r8 = " failed with status code: "
            java.lang.String r9 = " and response: "
            p000.AbstractC8323vk.m35208s(r4, r7, r8, r9, r6)
            java.lang.String r12 = r12.f38454b
            r6.append(r12)
            java.lang.String r12 = r6.toString()
            t81$a r4 = p000.C13182t81.EnumC8152a.RETRYABLE
            r6 = 0
            if (r5 != r4) goto Lac
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r12)
            java.lang.String r12 = " Outcome event was cached and will be reattempted on app cold start"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            p000.PS0.m5636c(r11, r6)
            goto Ld1
        Lac:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r12)
            java.lang.String r12 = " Outcome event will be omitted!"
            r4.append(r12)
            java.lang.String r12 = r4.toString()
            p000.PS0.m5640g(r12, r6)
            co0 r12 = r2.f21935b
            r0.f17879f = r6
            r0.f17880g = r6
            r0.f17883j = r3
            oh1 r12 = (p000.C12448oh1) r12
            java.lang.Object r11 = r12.m33060c(r11, r0)
            if (r11 != r1) goto Ld1
        Ld0:
            return r1
        Ld1:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10326bh1.m10695g(Qg1, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0136 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10696h(java.lang.String r13, java.util.ArrayList r14, p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10326bh1.m10696h(java.lang.String, java.util.ArrayList, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10032Zo0
    /* renamed from: q */
    public final void mo5689q() {
        PS0.m5634a("OutcomeEventsController.sessionStarted: Cleaning outcomes for new session", null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f21942i = linkedHashSet;
        ((C11987lr1) ((C10489ch1) this.f21936c).f22710a).m32331g("PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", linkedHashSet);
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        LV1.m4384h0(new C10163ah1(this, null), true);
    }
}
