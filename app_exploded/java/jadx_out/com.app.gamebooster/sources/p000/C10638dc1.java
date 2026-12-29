package p000;

/* renamed from: dc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10638dc1 implements InterfaceC9652Sn0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f43473a;

    /* renamed from: b */
    public final InterfaceC9490Pn0 f43474b;

    /* renamed from: c */
    public final InterfaceC11654jp0 f43475c;

    /* renamed from: d */
    public final C7875pD f43476d;

    /* renamed from: e */
    public final InterfaceC9544Qn0 f43477e;

    /* renamed from: f */
    public final InterfaceC11817kp0 f43478f;

    public C10638dc1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9490Pn0 interfaceC9490Pn0, InterfaceC11654jp0 interfaceC11654jp0, C7875pD c7875pD, InterfaceC9544Qn0 interfaceC9544Qn0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC9490Pn0, "_dataController");
        AbstractC10379bz0.m10865q(interfaceC11654jp0, "_summaryNotificationDisplayer");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9544Qn0, "_notificationRestoreProcessor");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f43473a = interfaceC9864Wl0;
        this.f43474b = interfaceC9490Pn0;
        this.f43475c = interfaceC11654jp0;
        this.f43476d = c7875pD;
        this.f43477e = interfaceC9544Qn0;
        this.f43478f = interfaceC11817kp0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m28836a(java.lang.String r12, p000.AbstractC0017AF r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10638dc1.m28836a(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:(1:(1:(1:(2:14|15)(2:17|18))(2:19|20))(2:21|22))(4:23|24|(3:26|(3:28|(1:30)|(0))(1:(2:34|(0))(3:36|(1:38)|(0)))|32)|40))(1:41))(3:45|(1:47)|32)|42|(4:44|24|(0)|40)|32))|50|6|7|(0)(0)|42|(0)|32) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0148, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m28837b(java.lang.String r21, boolean r22, p000.AbstractC0017AF r23) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10638dc1.m28837b(java.lang.String, boolean, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m28838c(java.lang.String r11, p000.AbstractC0017AF r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.C10311bc1
            if (r0 == 0) goto L13
            r0 = r12
            bc1 r0 = (p000.C10311bc1) r0
            int r1 = r0.f21886j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21886j = r1
            goto L18
        L13:
            bc1 r0 = new bc1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f21884h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f21886j
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3c
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            java.util.Iterator r11 = r0.f21883g
            dc1 r2 = r0.f21882f
            p000.AbstractC13426uh0.m34954S(r12)
            goto L57
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            dc1 r11 = r0.f21882f
            p000.AbstractC13426uh0.m34954S(r12)
            goto L4f
        L3c:
            p000.AbstractC13426uh0.m34954S(r12)
            r0.f21882f = r10
            r0.f21886j = r3
            Pn0 r12 = r10.f43474b
            rb1 r12 = (p000.C12920rb1) r12
            java.lang.Object r12 = r12.m33845f(r11, r0)
            if (r12 != r1) goto L4e
            goto L96
        L4e:
            r11 = r10
        L4f:
            java.util.List r12 = (java.util.List) r12
            java.util.Iterator r12 = r12.iterator()
            r2 = r11
            r11 = r12
        L57:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Lb4
            java.lang.Object r12 = r11.next()
            On0 r12 = (p000.C9436On0) r12
            ta1 r3 = p000.C13243ta1.f57823a
            Wl0 r5 = r2.f43473a
            com.onesignal.core.internal.application.impl.a r5 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r5
            android.content.Context r5 = r5.f38468e
            p000.AbstractC10379bz0.m10862n(r5)
            int r6 = r12.f11129a
            r3.getClass()
            android.service.notification.StatusBarNotification[] r3 = p000.C13243ta1.m34656c(r5)
            int r5 = r3.length
            r7 = 0
            r8 = r7
        L7a:
            if (r8 >= r5) goto L9a
            r9 = r3[r8]
            int r9 = r9.getId()
            if (r9 != r6) goto L97
            Qn0 r3 = r2.f43477e
            Yb1 r5 = p000.EnumC9952Yb1.GROUP_REGROUP
            r0.f21882f = r2
            r0.f21883g = r11
            r0.f21886j = r4
            Wb1 r3 = (p000.C9844Wb1) r3
            java.lang.Object r12 = r3.m7972b(r12, r5, r7, r0)
            if (r12 != r1) goto L57
        L96:
            return r1
        L97:
            int r8 = r8 + 1
            goto L7a
        L9a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "restoreSummary skipped notification "
            r3.<init>(r5)
            int r12 = r12.f11129a
            r3.append(r12)
            java.lang.String r12 = ", not posted so its own restore handles it"
            r3.append(r12)
            java.lang.String r12 = r3.toString()
            r3 = 0
            p000.PS0.m5634a(r12, r3)
            goto L57
        Lb4:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10638dc1.m28838c(java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m28839d(int r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C10474cc1
            if (r0 == 0) goto L13
            r0 = r8
            cc1 r0 = (p000.C10474cc1) r0
            int r1 = r0.f22648i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22648i = r1
            goto L18
        L13:
            cc1 r0 = new cc1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f22646g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f22648i
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            dc1 r7 = r0.f22645f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4d
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.f22645f = r6
            r0.f22648i = r5
            Pn0 r8 = r6.f43474b
            rb1 r8 = (p000.C12920rb1) r8
            java.lang.Object r8 = r8.m33844e(r7, r0)
            if (r8 != r1) goto L4c
            goto L5c
        L4c:
            r7 = r6
        L4d:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L5d
            r2 = 0
            r0.f22645f = r2
            r0.f22648i = r4
            java.lang.Object r7 = r7.m28837b(r8, r5, r0)
            if (r7 != r1) goto L5d
        L5c:
            return r1
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10638dc1.m28839d(int, AF):java.lang.Object");
    }
}
