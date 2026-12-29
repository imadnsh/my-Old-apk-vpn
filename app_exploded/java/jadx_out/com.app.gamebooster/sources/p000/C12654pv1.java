package p000;

/* renamed from: pv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12654pv1 implements InterfaceC8898Eo0, InterfaceC8952Fo0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f55183a;

    /* renamed from: b */
    public Uq2 f55184b;

    public C12654pv1(InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        this.f55183a = interfaceC9864Wl0;
    }

    @Override // p000.InterfaceC8952Fo0
    /* renamed from: a */
    public final Object mo2387a(String str) {
        Uq2 uq2 = this.f55184b;
        if (uq2 != null) {
            uq2.m7429a(str);
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // p000.InterfaceC8898Eo0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2006b(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C12325nv1
            if (r0 == 0) goto L13
            r0 = r8
            nv1 r0 = (p000.C12325nv1) r0
            int r1 = r0.f53631i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53631i = r1
            goto L18
        L13:
            nv1 r0 = new nv1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f53629g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f53631i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            YE1 r0 = r0.f53628f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L8e
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L32:
            p000.AbstractC13426uh0.m34954S(r8)
            Uq2 r8 = new Uq2
            r8.<init>()
            r7.f55184b = r8
            com.amazon.device.messaging.ADM r8 = new com.amazon.device.messaging.ADM
            Wl0 r2 = r7.f55183a
            com.onesignal.core.internal.application.impl.a r2 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r2
            android.content.Context r2 = r2.f38468e
            p000.AbstractC10379bz0.m10862n(r2)
            r8.<init>(r2)
            YE1 r2 = new YE1
            r2.<init>()
            java.lang.String r5 = r8.getRegistrationId()
            r2.f18428a = r5
            if (r5 == 0) goto L78
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "ADM Already registered with ID:"
            r8.<init>(r0)
            java.lang.Object r0 = r2.f18428a
            java.lang.String r0 = (java.lang.String) r0
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5634a(r8, r4)
            Do0 r8 = new Do0
            java.lang.Object r0 = r2.f18428a
            java.lang.String r0 = (java.lang.String) r0
            K22 r1 = p000.K22.SUBSCRIBED
            r8.<init>(r0, r1)
            return r8
        L78:
            r8.startRegister()
            ov1 r8 = new ov1
            r8.<init>(r2, r7, r4)
            r0.f53628f = r2
            r0.f53631i = r3
            r5 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r8 = p000.C90.m1098l0(r5, r8, r0)
            if (r8 != r1) goto L8d
            return r1
        L8d:
            r0 = r2
        L8e:
            java.lang.Object r8 = r0.f18428a
            if (r8 == 0) goto Lb3
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "ADM registered with ID:"
            r8.<init>(r1)
            java.lang.Object r1 = r0.f18428a
            java.lang.String r1 = (java.lang.String) r1
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5634a(r8, r4)
            Do0 r8 = new Do0
            java.lang.Object r0 = r0.f18428a
            java.lang.String r0 = (java.lang.String) r0
            K22 r1 = p000.K22.SUBSCRIBED
            r8.<init>(r0, r1)
            return r8
        Lb3:
            java.lang.String r8 = "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions."
            p000.PS0.m5636c(r8, r4)
            Do0 r8 = new Do0
            K22 r0 = p000.K22.ERROR
            r8.<init>(r4, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12654pv1.mo2006b(yF):java.lang.Object");
    }
}
