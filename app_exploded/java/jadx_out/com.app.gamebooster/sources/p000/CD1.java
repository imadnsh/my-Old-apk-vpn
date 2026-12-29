package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CD1 implements InterfaceC9600Ro0 {

    /* renamed from: a */
    public final InterfaceC12297nm0 f1748a;

    /* renamed from: b */
    public final InterfaceC13607vn0 f1749b;

    public CD1(InterfaceC12297nm0 interfaceC12297nm0, InterfaceC13607vn0 interfaceC13607vn0) {
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC13607vn0, "_backend");
        this.f1748a = interfaceC12297nm0;
        this.f1749b = interfaceC13607vn0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|8|(1:(1:11)(2:17|18))(3:19|20|(1:22))|12|13|14))|26|6|7|8|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0029, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        p000.PS0.m5636c("Receive receipt failed with statusCode: " + r0.f38453a + " response: " + r0.f38454b, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1135a(java.lang.String r8, java.lang.String r9, java.lang.String r10, p000.AbstractC0017AF r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p000.BD1
            if (r0 == 0) goto L14
            r0 = r11
            BD1 r0 = (p000.BD1) r0
            int r1 = r0.f926h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f926h = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            BD1 r0 = new BD1
            r0.<init>(r7, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f924f
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f926h
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            goto L6e
        L29:
            r0 = move-exception
            r8 = r0
            goto L50
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p000.AbstractC13426uh0.m34954S(r11)
            nm0 r11 = r7.f1748a
            gT r11 = (p000.C6630gT) r11
            lm0 r5 = r11.m29774a()
            vn0 r11 = r7.f1749b     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            r6.f926h = r2     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            r1 = r11
            K91 r1 = (p000.K91) r1     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            r2 = r8
            r4 = r9
            r3 = r10
            java.lang.Object r8 = r1.m4077b(r2, r3, r4, r5, r6)     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            if (r8 != r0) goto L6e
            return r0
        L50:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Receive receipt failed with statusCode: "
            r9.<init>(r10)
            int r10 = r8.f38453a
            r9.append(r10)
            java.lang.String r10 = " response: "
            r9.append(r10)
            java.lang.String r8 = r8.f38454b
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = 0
            p000.PS0.m5636c(r8, r9)
        L6e:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CD1.m1135a(java.lang.String, java.lang.String, java.lang.String, AF):java.lang.Object");
    }
}
