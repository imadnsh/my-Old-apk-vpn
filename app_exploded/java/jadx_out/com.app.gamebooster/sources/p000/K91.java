package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K91 implements InterfaceC13607vn0 {

    /* renamed from: a */
    public final InterfaceC14092ym0 f7709a;

    public K91(InterfaceC14092ym0 interfaceC14092ym0) {
        AbstractC10379bz0.m10865q(interfaceC14092ym0, "_httpClient");
        this.f7709a = interfaceC14092ym0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4076a(java.lang.String r5, java.lang.String r6, java.lang.String r7, p000.EnumC11971lm0 r8, p000.AbstractC0017AF r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof p000.I91
            if (r0 == 0) goto L13
            r0 = r9
            I91 r0 = (p000.I91) r0
            int r1 = r0.f6217h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6217h = r1
            goto L18
        L13:
            I91 r0 = new I91
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f6215f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f6217h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r9)
            goto L60
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r9)
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r2 = "app_id"
            r9.put(r2, r5)
            java.lang.String r5 = "player_id"
            r9.put(r5, r7)
            java.lang.String r5 = "opened"
            r9.put(r5, r3)
            java.lang.String r5 = "device_type"
            int r7 = r8.m32318a()
            r9.put(r5, r7)
            java.lang.String r5 = "notifications/"
            java.lang.String r5 = p000.AbstractC8323vk.m35202m(r5, r6)
            r0.f6217h = r3
            ym0 r6 = r4.f7709a
            java.lang.Object r9 = p000.FB1.m2172v0(r6, r5, r9, r0)
            if (r9 != r1) goto L60
            return r1
        L60:
            Bl0 r9 = (p000.C8730Bl0) r9
            boolean r5 = r9.m835a()
            if (r5 == 0) goto L6b
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L6b:
            com.onesignal.common.exceptions.BackendException r5 = new com.onesignal.common.exceptions.BackendException
            int r6 = r9.f1271a
            java.lang.String r7 = r9.f1272b
            java.lang.Integer r8 = r9.f1273c
            r5.<init>(r6, r7, r8)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.K91.m4076a(java.lang.String, java.lang.String, java.lang.String, lm0, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4077b(java.lang.String r5, java.lang.String r6, java.lang.String r7, p000.EnumC11971lm0 r8, p000.AbstractC0017AF r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof p000.J91
            if (r0 == 0) goto L13
            r0 = r9
            J91 r0 = (p000.J91) r0
            int r1 = r0.f6861h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6861h = r1
            goto L18
        L13:
            J91 r0 = new J91
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f6859f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f6861h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r9)
            goto L65
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r9)
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r2 = "app_id"
            org.json.JSONObject r5 = r9.put(r2, r5)
            java.lang.String r9 = "player_id"
            org.json.JSONObject r5 = r5.put(r9, r7)
            java.lang.String r7 = "device_type"
            int r8 = r8.m32318a()
            org.json.JSONObject r5 = r5.put(r7, r8)
            java.lang.String r7 = "put(...)"
            p000.AbstractC10379bz0.m10864p(r5, r7)
            java.lang.String r7 = "notifications/"
            java.lang.String r8 = "/report_received"
            java.lang.String r6 = p000.AbstractC8323vk.m35203n(r7, r6, r8)
            r0.f6861h = r3
            ym0 r7 = r4.f7709a
            java.lang.Object r9 = p000.FB1.m2172v0(r7, r6, r5, r0)
            if (r9 != r1) goto L65
            return r1
        L65:
            Bl0 r9 = (p000.C8730Bl0) r9
            boolean r5 = r9.m835a()
            if (r5 == 0) goto L70
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L70:
            com.onesignal.common.exceptions.BackendException r5 = new com.onesignal.common.exceptions.BackendException
            int r6 = r9.f1271a
            java.lang.String r7 = r9.f1272b
            java.lang.Integer r8 = r9.f1273c
            r5.<init>(r6, r7, r8)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.K91.m4077b(java.lang.String, java.lang.String, java.lang.String, lm0, AF):java.lang.Object");
    }
}
