package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.K22;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class YF1 implements InterfaceC9922Xn0 {

    /* renamed from: j */
    public static final /* synthetic */ int f18432j = 0;

    /* renamed from: a */
    public final InterfaceC12306np0 f18433a;

    /* renamed from: b */
    public final C9280Lq0 f18434b;

    /* renamed from: c */
    public final C12811qt1 f18435c;

    /* renamed from: d */
    public final C13980y22 f18436d;

    /* renamed from: e */
    public final C7875pD f18437e;

    /* renamed from: f */
    public final InterfaceC9546Qo0 f18438f;

    /* renamed from: g */
    public final M81 f18439g;

    /* renamed from: h */
    public final QD0 f18440h;

    /* renamed from: i */
    public final C9550Qq0 f18441i;

    /* renamed from: YF1$a */
    public static final class C1606a {
        public /* synthetic */ C1606a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1606a() {
        }
    }

    static {
        new C1606a(null);
    }

    public YF1(InterfaceC12306np0 interfaceC12306np0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C13980y22 c13980y22, C7875pD c7875pD, InterfaceC9546Qo0 interfaceC9546Qo0, M81 m81, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(interfaceC12306np0, "_userBackend");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionsModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9546Qo0, "_buildUserService");
        AbstractC10379bz0.m10865q(m81, "_newRecordState");
        AbstractC10379bz0.m10865q(qd0, "_jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        this.f18433a = interfaceC12306np0;
        this.f18434b = c9280Lq0;
        this.f18435c = c12811qt1;
        this.f18436d = c13980y22;
        this.f18437e = c7875pD;
        this.f18438f = interfaceC9546Qo0;
        this.f18439g = m81;
        this.f18440h = qd0;
        this.f18441i = c9550Qq0;
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: a */
    public final Object mo1452a(List list, InterfaceC8489yF interfaceC8489yF) {
        PS0.m5637d(EnumC10941fS0.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((AbstractC9637Sf1) it.next()) instanceof XF1)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        AbstractC9637Sf1 abstractC9637Sf1 = (AbstractC9637Sf1) AbstractC8207tz.m34795Q0(list);
        if (abstractC9637Sf1 instanceof XF1) {
            return m8486d((XF1) abstractC9637Sf1, (AbstractC0017AF) interfaceC8489yF);
        }
        throw new Exception("Unrecognized operation: " + abstractC9637Sf1);
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: b */
    public final List mo1453b() {
        return Uv2.m7483R("refresh-user");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C12458ok2 m8485c(p000.XF1 r12, p000.A22 r13, java.lang.String r14) {
        /*
            r11 = this;
            java.lang.Boolean r1 = r13.f27d
            y22 r2 = r11.f18436d
            Q01 r2 = r2.m10930e(r14)
            x22 r2 = (p000.C13817x22) r2
            r3 = 0
            if (r2 == 0) goto Laa
            L22 r5 = r2.getType()
            L22 r6 = p000.L22.PUSH
            if (r5 == r6) goto L17
            goto Laa
        L17:
            z22$a r5 = p000.C14142z22.f61607e
            r5.getClass()
            kotlin.Pair r5 = p000.C14142z22.C8544a.m36270a(r2)
            java.lang.Object r6 = r5.f51157a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            java.lang.Object r5 = r5.f51158b
            r8 = r5
            K22 r8 = (p000.K22) r8
            java.lang.Integer r0 = r13.f28e
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r5 = p000.AbstractC10379bz0.m10859k(r1, r5)
            r7 = 1
            r9 = 0
            if (r5 == 0) goto L45
            if (r0 == 0) goto L40
            int r5 = r0.intValue()
            goto L41
        L40:
            r5 = r9
        L41:
            if (r5 <= 0) goto L45
            r5 = r7
            goto L46
        L45:
            r5 = r9
        L46:
            K22$a r10 = p000.K22.Companion
            r10.getClass()
            K22 r10 = p000.K22.C0671a.m3954a(r0)
            if (r10 == 0) goto L53
            r10 = r7
            goto L54
        L53:
            r10 = r9
        L54:
            if (r6 == 0) goto L5b
            if (r5 != 0) goto L5b
            if (r10 != 0) goto L5b
            goto L5c
        L5b:
            r7 = r9
        L5c:
            if (r7 == 0) goto Laa
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "RefreshUserOperationExecutor: push subscription "
            r5.<init>(r7)
            r5.append(r14)
            java.lang.String r7 = " diverged from server (server enabled="
            r5.append(r7)
            r5.append(r1)
            java.lang.String r1 = " notificationTypes="
            r5.append(r1)
            r5.append(r0)
            java.lang.String r0 = "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}."
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            p000.PS0.m5636c(r0, r3)
            ok2 r0 = new ok2
            java.lang.String r1 = r12.getAppId()
            java.lang.String r3 = r12.getOnesignalId()
            Lq0 r5 = r11.f18434b
            Q01 r5 = r5.m32482a()
            Kq0 r5 = (p000.C9226Kq0) r5
            java.lang.String r5 = r5.getExternalId()
            r7 = r2
            r2 = r3
            r3 = r5
            L22 r5 = r7.getType()
            java.lang.String r7 = r7.getAddress()
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        Laa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YF1.m8485c(XF1, A22, java.lang.String):ok2");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085 A[Catch: BackendException -> 0x0035, TryCatch #0 {BackendException -> 0x0035, blocks: (B:12:0x0031, B:13:0x006b, B:15:0x0085, B:18:0x0096, B:19:0x00a7, B:21:0x00ad, B:23:0x00bf, B:25:0x00d8, B:26:0x00dd, B:28:0x00e2, B:29:0x00e7, B:31:0x00eb, B:32:0x00f3, B:34:0x00f9, B:37:0x0105, B:42:0x0118, B:43:0x0145, B:45:0x014b, B:49:0x0166, B:51:0x0171, B:52:0x017c, B:54:0x018c, B:60:0x019e, B:61:0x01a0, B:65:0x01b8, B:66:0x01c0, B:68:0x01cb, B:73:0x01e8, B:76:0x01f1, B:79:0x01fa, B:82:0x0203, B:85:0x020c, B:87:0x0217, B:90:0x021b, B:93:0x0225, B:99:0x01bb, B:100:0x01be, B:56:0x0197, B:103:0x0176, B:106:0x0236, B:108:0x023e, B:109:0x0241, B:111:0x0252, B:112:0x025b), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[Catch: BackendException -> 0x0035, TryCatch #0 {BackendException -> 0x0035, blocks: (B:12:0x0031, B:13:0x006b, B:15:0x0085, B:18:0x0096, B:19:0x00a7, B:21:0x00ad, B:23:0x00bf, B:25:0x00d8, B:26:0x00dd, B:28:0x00e2, B:29:0x00e7, B:31:0x00eb, B:32:0x00f3, B:34:0x00f9, B:37:0x0105, B:42:0x0118, B:43:0x0145, B:45:0x014b, B:49:0x0166, B:51:0x0171, B:52:0x017c, B:54:0x018c, B:60:0x019e, B:61:0x01a0, B:65:0x01b8, B:66:0x01c0, B:68:0x01cb, B:73:0x01e8, B:76:0x01f1, B:79:0x01fa, B:82:0x0203, B:85:0x020c, B:87:0x0217, B:90:0x021b, B:93:0x0225, B:99:0x01bb, B:100:0x01be, B:56:0x0197, B:103:0x0176, B:106:0x0236, B:108:0x023e, B:109:0x0241, B:111:0x0252, B:112:0x025b), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0217 A[Catch: BackendException -> 0x0035, TryCatch #0 {BackendException -> 0x0035, blocks: (B:12:0x0031, B:13:0x006b, B:15:0x0085, B:18:0x0096, B:19:0x00a7, B:21:0x00ad, B:23:0x00bf, B:25:0x00d8, B:26:0x00dd, B:28:0x00e2, B:29:0x00e7, B:31:0x00eb, B:32:0x00f3, B:34:0x00f9, B:37:0x0105, B:42:0x0118, B:43:0x0145, B:45:0x014b, B:49:0x0166, B:51:0x0171, B:52:0x017c, B:54:0x018c, B:60:0x019e, B:61:0x01a0, B:65:0x01b8, B:66:0x01c0, B:68:0x01cb, B:73:0x01e8, B:76:0x01f1, B:79:0x01fa, B:82:0x0203, B:85:0x020c, B:87:0x0217, B:90:0x021b, B:93:0x0225, B:99:0x01bb, B:100:0x01be, B:56:0x0197, B:103:0x0176, B:106:0x0236, B:108:0x023e, B:109:0x0241, B:111:0x0252, B:112:0x025b), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021b A[Catch: BackendException -> 0x0035, TryCatch #0 {BackendException -> 0x0035, blocks: (B:12:0x0031, B:13:0x006b, B:15:0x0085, B:18:0x0096, B:19:0x00a7, B:21:0x00ad, B:23:0x00bf, B:25:0x00d8, B:26:0x00dd, B:28:0x00e2, B:29:0x00e7, B:31:0x00eb, B:32:0x00f3, B:34:0x00f9, B:37:0x0105, B:42:0x0118, B:43:0x0145, B:45:0x014b, B:49:0x0166, B:51:0x0171, B:52:0x017c, B:54:0x018c, B:60:0x019e, B:61:0x01a0, B:65:0x01b8, B:66:0x01c0, B:68:0x01cb, B:73:0x01e8, B:76:0x01f1, B:79:0x01fa, B:82:0x0203, B:85:0x020c, B:87:0x0217, B:90:0x021b, B:93:0x0225, B:99:0x01bb, B:100:0x01be, B:56:0x0197, B:103:0x0176, B:106:0x0236, B:108:0x023e, B:109:0x0241, B:111:0x0252, B:112:0x025b), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8486d(p000.XF1 r26, p000.AbstractC0017AF r27) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YF1.m8486d(XF1, AF):java.lang.Object");
    }

    /* renamed from: e */
    public final void m8487e(A22 a22, String str) {
        String str2;
        C13817x22 c13817x22 = (C13817x22) this.f18436d.m10930e(str);
        Integer num = a22.f28e;
        if (c13817x22 == null || num == null) {
            return;
        }
        K22.Companion.getClass();
        int intValue = K22.C0671a.m3954a(num) != null ? num.intValue() : 0;
        if (intValue == 0) {
            c13817x22.f60102e = false;
        } else if (c13817x22.getRemoteDisableClearedByUser()) {
            PS0.m5634a("RefreshUserOperationExecutor: keeping an opt-in over a stale remote disable report", null);
            return;
        }
        if (c13817x22.getRemoteDisabledReason() != intValue) {
            if (intValue != 0) {
                str2 = AbstractC8432xM.m35717c(intValue, "RefreshUserOperationExecutor: recording remote disable ", " for push subscription ", str);
            } else {
                str2 = "RefreshUserOperationExecutor: clearing remote disable " + c13817x22.getRemoteDisabledReason() + " for push subscription " + str;
            }
            PS0.m5634a(str2, null);
            Q01.m5813B(c13817x22, "remoteDisabledReason", intValue, "NORMAL", 8);
        }
    }
}
