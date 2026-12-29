package p000;

/* renamed from: Fv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8967Fv1 implements InterfaceC9114Io0 {

    /* renamed from: a */
    public final InterfaceC8898Eo0 f4643a;

    /* renamed from: b */
    public K22 f4644b;

    /* renamed from: c */
    public String f4645c;

    public C8967Fv1(InterfaceC8898Eo0 interfaceC8898Eo0, InterfaceC12297nm0 interfaceC12297nm0) {
        AbstractC10379bz0.m10865q(interfaceC8898Eo0, "_pushRegistrator");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        this.f4643a = interfaceC8898Eo0;
        this.f4644b = K22.NO_PERMISSION;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2459a(p000.AbstractC0017AF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.C8913Ev1
            if (r0 == 0) goto L13
            r0 = r6
            Ev1 r0 = (p000.C8913Ev1) r0
            int r1 = r0.f3828i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3828i = r1
            goto L18
        L13:
            Ev1 r0 = new Ev1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f3826g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f3828i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Fv1 r0 = r0.f3825f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L57
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r6)
            com.onesignal.common.AndroidUtils r6 = com.onesignal.common.AndroidUtils.f38450a
            r6.getClass()
            mm0 r6 = p000.EnumC12134mm0.f52728OK
            int[] r2 = p000.AbstractC8859Dv1.f3013a
            int r6 = r6.ordinal()
            r6 = r2[r6]
            r2 = 0
            if (r6 == r3) goto La1
            r4 = 2
            if (r6 == r4) goto L97
            r0.f3825f = r5
            r0.f3828i = r3
            Eo0 r6 = r5.f4643a
            java.lang.Object r6 = r6.mo2006b(r0)
            if (r6 != r1) goto L56
            return r1
        L56:
            r0 = r5
        L57:
            Do0 r6 = (p000.C8844Do0) r6
            K22 r1 = r6.f2936b
            int r2 = r1.m3952b()
            K22 r3 = p000.K22.SUBSCRIBED
            int r4 = r3.m3952b()
            if (r2 != r4) goto L6a
            r0.f4644b = r1
            goto L92
        L6a:
            int r2 = r1.m3952b()
            int r3 = r3.m3952b()
            r4 = -6
            if (r2 >= r3) goto L88
            java.lang.String r2 = r0.f4645c
            if (r2 != 0) goto L92
            K22 r2 = r0.f4644b
            K22 r3 = p000.K22.NO_PERMISSION
            if (r2 == r3) goto L85
            int r2 = r2.m3952b()
            if (r2 >= r4) goto L92
        L85:
            r0.f4644b = r1
            goto L92
        L88:
            K22 r2 = r0.f4644b
            int r2 = r2.m3952b()
            if (r2 >= r4) goto L92
            r0.f4644b = r1
        L92:
            java.lang.String r6 = r6.f2935a
            r0.f4645c = r6
            goto Lab
        L97:
            java.lang.String r6 = "The included Jetpack/AndroidX Library is too old or incomplete."
            p000.PS0.m5636c(r6, r2)
            K22 r6 = p000.K22.OUTDATED_JETPACK_LIBRARY
            r5.f4644b = r6
            goto Laa
        La1:
            java.lang.String r6 = "Could not find the Jetpack/AndroidX. Please make sure it has been correctly added to your project."
            p000.PS0.m5636c(r6, r2)
            K22 r6 = p000.K22.MISSING_JETPACK_LIBRARY
            r5.f4644b = r6
        Laa:
            r0 = r5
        Lab:
            Gv1 r6 = new Gv1
            java.lang.String r1 = r0.f4645c
            K22 r0 = r0.f4644b
            r6.<init>(r1, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8967Fv1.m2459a(AF):java.lang.Object");
    }
}
