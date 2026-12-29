package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Os0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9446Os0 implements InterfaceC8732Bm0 {

    /* renamed from: a */
    public final InterfaceC14092ym0 f11177a;

    /* renamed from: b */
    public final InterfaceC12297nm0 f11178b;

    /* renamed from: c */
    public final C9932Xs0 f11179c;

    /* renamed from: d */
    public int f11180d;

    public C9446Os0(InterfaceC14092ym0 interfaceC14092ym0, InterfaceC12297nm0 interfaceC12297nm0, C9932Xs0 c9932Xs0) {
        AbstractC10379bz0.m10865q(interfaceC14092ym0, "_httpClient");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(c9932Xs0, "_hydrator");
        this.f11177a = interfaceC14092ym0;
        this.f11178b = interfaceC12297nm0;
        this.f11179c = c9932Xs0;
    }

    /* renamed from: h */
    public static void m5411h(int i, String str, String str2) {
        PS0.m5636c("Encountered a " + i + " error while attempting in-app message " + str + " request: " + str2, null);
    }

    /* renamed from: i */
    public static void m5412i(String str, String str2) {
        PS0.m5634a("Successful post for in-app message " + str + " request: " + str2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0138, code lost:
    
        if (p000.FB1.m2152Y(r5, r1) == r3) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r5v9, types: [Os0, java.lang.String, te0, uK1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0138 -> B:17:0x013b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x014a -> B:17:0x013b). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5413a(java.lang.String r21, p000.C13374uK1 r22, p000.InterfaceC13254te0 r23, java.lang.String r24, p000.AbstractC0017AF r25) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5413a(java.lang.String, uK1, te0, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m5414b(java.lang.String r14, p000.InterfaceC13254te0 r15, java.lang.String r16, p000.AbstractC0017AF r17) {
        /*
            r13 = this;
            r0 = r17
            boolean r1 = r0 instanceof p000.C8852Ds0
            if (r1 == 0) goto L15
            r1 = r0
            Ds0 r1 = (p000.C8852Ds0) r1
            int r2 = r1.f2974i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f2974i = r2
            goto L1a
        L15:
            Ds0 r1 = new Ds0
            r1.<init>(r13, r0)
        L1a:
            java.lang.Object r0 = r1.f2972g
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f2974i
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            Os0 r14 = r1.f2971f
            p000.AbstractC13426uh0.m34954S(r0)
            goto L59
        L2b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L33:
            p000.AbstractC13426uh0.m34954S(r0)
            Ag1 r5 = new Ag1
            java.lang.Object r15 = r15.invoke()
            r9 = r15
            java.lang.Long r9 = (java.lang.Long) r9
            r11 = 7
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r1.f2971f = r13
            r1.f2974i = r4
            ym0 r15 = r13.f11177a
            tl0 r15 = (p000.C13275tl0) r15
            java.lang.Object r0 = r15.m34742d(r14, r5, r1)
            if (r0 != r2) goto L58
            return r2
        L58:
            r14 = r13
        L59:
            Bl0 r0 = (p000.C8730Bl0) r0
            boolean r15 = r0.m835a()
            int r1 = r0.f1271a
            java.lang.String r2 = r0.f1272b
            r3 = 0
            if (r15 == 0) goto L76
            if (r2 == 0) goto L6e
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>(r2)
            goto L6f
        L6e:
            r15 = r3
        L6f:
            if (r15 == 0) goto L83
            java.util.ArrayList r14 = r14.m5417e(r15)
            return r14
        L76:
            t81 r14 = p000.C13182t81.f57574a
            r14.getClass()
            t81$a r14 = p000.C13182t81.m34582a(r1)
            t81$a r15 = p000.C13182t81.EnumC8152a.UNAUTHORIZED
            if (r14 == r15) goto L84
        L83:
            return r3
        L84:
            com.onesignal.common.exceptions.BackendException r14 = new com.onesignal.common.exceptions.BackendException
            java.lang.Integer r15 = r0.f1273c
            r14.<init>(r1, r2, r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5414b(java.lang.String, te0, java.lang.String, AF):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5415c(java.lang.String r8, java.lang.String r9, java.lang.String r10, p000.AbstractC0017AF r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p000.C8906Es0
            if (r0 == 0) goto L13
            r0 = r11
            Es0 r0 = (p000.C8906Es0) r0
            int r1 = r0.f3777i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3777i = r1
            goto L18
        L13:
            Es0 r0 = new Es0
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f3775g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f3777i
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            Os0 r8 = r0.f3774f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L72
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p000.AbstractC13426uh0.m34954S(r11)
            if (r10 != 0) goto L4b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r10 = "Unable to find a variant for in-app message "
            r8.<init>(r10)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5635b(r8, r3)
            r8 = r3
            goto L5c
        L4b:
            java.lang.String r11 = "/variants/"
            java.lang.String r2 = "/html?app_id="
            java.lang.String r6 = "in_app_messages/"
            java.lang.StringBuilder r9 = p000.AbstractC13186t92.m34593k(r6, r9, r11, r10, r2)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
        L5c:
            if (r8 != 0) goto L64
            ng0 r8 = new ng0
            r8.<init>(r3, r5)
            return r8
        L64:
            r0.f3774f = r7
            r0.f3777i = r4
            ym0 r9 = r7.f11177a
            java.lang.Object r11 = p000.FB1.m2157d0(r9, r8, r0)
            if (r11 != r1) goto L71
            return r1
        L71:
            r8 = r7
        L72:
            Bl0 r11 = (p000.C8730Bl0) r11
            boolean r9 = r11.m835a()
            int r10 = r11.f1271a
            java.lang.String r11 = r11.f1272b
            if (r9 == 0) goto L94
            r8.f11180d = r5
            org.json.JSONObject r9 = new org.json.JSONObject
            p000.AbstractC10379bz0.m10862n(r11)
            r9.<init>(r11)
            ng0 r10 = new ng0
            Xs0 r8 = r8.f11179c
            ct0 r8 = r8.m8280a(r9)
            r10.<init>(r8, r5)
            return r10
        L94:
            r8.getClass()
            java.lang.String r9 = "html"
            m5411h(r10, r9, r11)
            t81 r9 = p000.C13182t81.f57574a
            r9.getClass()
            t81$a r9 = p000.C13182t81.m34582a(r10)
            t81$a r10 = p000.C13182t81.EnumC8152a.RETRYABLE
            if (r9 != r10) goto Lb9
            int r9 = r8.f11180d
            int r10 = p000.C13182t81.f57575b
            if (r9 < r10) goto Lb0
            goto Lb9
        Lb0:
            int r9 = r9 + r4
            r8.f11180d = r9
            ng0 r8 = new ng0
            r8.<init>(r3, r4)
            return r8
        Lb9:
            r8.f11180d = r5
            ng0 r8 = new ng0
            r8.<init>(r3, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5415c(java.lang.String, java.lang.String, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5416d(java.lang.String r5, java.lang.String r6, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.C8960Fs0
            if (r0 == 0) goto L13
            r0 = r7
            Fs0 r0 = (p000.C8960Fs0) r0
            int r1 = r0.f4590i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4590i = r1
            goto L18
        L13:
            Fs0 r0 = new Fs0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f4588g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f4590i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Os0 r5 = r0.f4587f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L58
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "in_app_messages/device_preview?preview_id="
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r6 = "&app_id="
            r7.append(r6)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r0.f4587f = r4
            r0.f4590i = r3
            ym0 r6 = r4.f11177a
            java.lang.Object r7 = p000.FB1.m2157d0(r6, r5, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            r5 = r4
        L58:
            Bl0 r7 = (p000.C8730Bl0) r7
            boolean r6 = r7.m835a()
            java.lang.String r0 = r7.f1272b
            if (r6 == 0) goto L71
            org.json.JSONObject r6 = new org.json.JSONObject
            p000.AbstractC10379bz0.m10862n(r0)
            r6.<init>(r0)
            Xs0 r5 = r5.f11179c
            ct0 r5 = r5.m8280a(r6)
            return r5
        L71:
            int r6 = r7.f1271a
            r5.getClass()
            java.lang.String r5 = "html"
            m5411h(r6, r5, r0)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5416d(java.lang.String, java.lang.String, AF):java.lang.Object");
    }

    /* renamed from: e */
    public final ArrayList m5417e(JSONObject jSONObject) {
        if (!jSONObject.has("in_app_messages")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("in_app_messages");
        AbstractC10379bz0.m10862n(jSONArray);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
            C9986Ys0 c9986Ys0 = new C9986Ys0(jSONObject2, this.f11179c.f18042a);
            if (c9986Ys0.f18865a != null) {
                arrayList.add(c9986Ys0);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5418f(java.lang.String r8, java.lang.String r9, p000.C13374uK1 r10, p000.C9124It0 r11, p000.AbstractC0017AF r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof p000.C9014Gs0
            if (r0 == 0) goto L14
            r0 = r12
            Gs0 r0 = (p000.C9014Gs0) r0
            int r1 = r0.f5327m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f5327m = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Gs0 r0 = new Gs0
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f5325k
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f5327m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L44
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p000.AbstractC13426uh0.m34954S(r12)
            return r12
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            It0 r11 = r6.f5324j
            uK1 r10 = r6.f5323i
            java.lang.String r9 = r6.f5322h
            java.lang.String r8 = r6.f5321g
            Os0 r1 = r6.f5320f
            p000.AbstractC13426uh0.m34954S(r12)
        L41:
            r3 = r10
            r4 = r11
            goto L67
        L44:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Long r12 = r10.f58369b
            if (r12 == 0) goto L50
            long r4 = r12.longValue()
            goto L52
        L50:
            r4 = 500(0x1f4, double:2.47E-321)
        L52:
            r6.f5320f = r7
            r6.f5321g = r8
            r6.f5322h = r9
            r6.f5323i = r10
            r6.f5324j = r11
            r6.f5327m = r3
            java.lang.Object r12 = p000.FB1.m2152Y(r4, r6)
            if (r12 != r0) goto L65
            goto L86
        L65:
            r1 = r7
            goto L41
        L67:
            java.lang.String r10 = "/subscriptions/"
            java.lang.String r11 = "/iams"
            java.lang.String r12 = "apps/"
            java.lang.String r8 = p000.AbstractC0804Lz.m4594k(r12, r8, r10, r9, r11)
            r9 = 0
            r6.f5320f = r9
            r6.f5321g = r9
            r6.f5322h = r9
            r6.f5323i = r9
            r6.f5324j = r9
            r6.f5327m = r2
            r5 = 0
            r2 = r8
            java.lang.Object r8 = r1.m5413a(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L87
        L86:
            return r0
        L87:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5418f(java.lang.String, java.lang.String, uK1, It0, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5419g(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, p000.C13374uK1 r11, p000.InterfaceC13254te0 r12, java.lang.String r13, p000.AbstractC0017AF r14) {
        /*
            r6 = this;
            boolean r0 = r14 instanceof p000.C9068Hs0
            if (r0 == 0) goto L13
            r0 = r14
            Hs0 r0 = (p000.C9068Hs0) r0
            int r1 = r0.f6045m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6045m = r1
            goto L18
        L13:
            Hs0 r0 = new Hs0
            r0.<init>(r6, r14)
        L18:
            java.lang.Object r14 = r0.f6043k
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f6045m
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L49
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p000.AbstractC13426uh0.m34954S(r14)
            return r14
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.String r7 = r0.f6042j
            java.lang.String r13 = r0.f6041i
            te0 r12 = r0.f6040h
            uK1 r11 = r0.f6039g
            Os0 r8 = r0.f6038f
            p000.AbstractC13426uh0.m34954S(r14)
            r9 = r8
            r8 = r7
            r7 = r9
        L45:
            r9 = r11
            r10 = r12
            r11 = r13
            goto La8
        L49:
            p000.AbstractC13426uh0.m34954S(r14)
            return r14
        L4d:
            p000.AbstractC13426uh0.m34954S(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "apps/"
            r14.<init>(r2)
            r14.append(r7)
            java.lang.String r7 = "/users/by/"
            r14.append(r7)
            r14.append(r8)
            r7 = 47
            r14.append(r7)
            r14.append(r9)
            java.lang.String r7 = "/subscriptions/"
            r14.append(r7)
            r14.append(r10)
            java.lang.String r7 = "/iams"
            r14.append(r7)
            java.lang.String r7 = r14.toString()
            if (r11 != 0) goto L87
            r0.f6045m = r5
            java.io.Serializable r7 = r6.m5414b(r7, r12, r13, r0)
            if (r7 != r1) goto L86
            goto Lbc
        L86:
            return r7
        L87:
            java.lang.Long r8 = r11.f58369b
            if (r8 == 0) goto L90
            long r8 = r8.longValue()
            goto L92
        L90:
            r8 = 500(0x1f4, double:2.47E-321)
        L92:
            r0.f6038f = r6
            r0.f6039g = r11
            r0.f6040h = r12
            r0.f6041i = r13
            r0.f6042j = r7
            r0.f6045m = r4
            java.lang.Object r8 = p000.FB1.m2152Y(r8, r0)
            if (r8 != r1) goto La5
            goto Lbc
        La5:
            r8 = r7
            r7 = r6
            goto L45
        La8:
            r12 = 0
            r0.f6038f = r12
            r0.f6039g = r12
            r0.f6040h = r12
            r0.f6041i = r12
            r0.f6042j = r12
            r0.f6045m = r3
            r12 = r0
            java.lang.Object r7 = r7.m5413a(r8, r9, r10, r11, r12)
            if (r7 != r1) goto Lbd
        Lbc:
            return r1
        Lbd:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5419g(java.lang.String, java.lang.String, java.lang.String, java.lang.String, uK1, te0, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5420j(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, boolean r16, p000.AbstractC0017AF r17) {
        /*
            r10 = this;
            r0 = r17
            boolean r1 = r0 instanceof p000.C9122Is0
            if (r1 == 0) goto L16
            r1 = r0
            Is0 r1 = (p000.C9122Is0) r1
            int r3 = r1.f6664i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.f6664i = r3
        L14:
            r7 = r1
            goto L1c
        L16:
            Is0 r1 = new Is0
            r1.<init>(r10, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.f6662g
            TG r8 = p000.EnumC1281TG.f14601a
            int r1 = r7.f6664i
            r9 = 1
            if (r1 == 0) goto L35
            if (r1 != r9) goto L2d
            Os0 r1 = r7.f6661f
            p000.AbstractC13426uh0.m34954S(r0)
            goto L5a
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            p000.AbstractC13426uh0.m34954S(r0)
            Js0 r0 = new Js0
            r2 = r10
            r1 = r11
            r3 = r12
            r5 = r13
            r4 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "in_app_messages/"
            java.lang.String r3 = "/click"
            java.lang.String r1 = p000.AbstractC8323vk.m35203n(r1, r14, r3)
            r7.f6661f = r10
            r7.f6664i = r9
            ym0 r3 = r10.f11177a
            java.lang.Object r0 = p000.FB1.m2171u0(r3, r1, r0, r7)
            if (r0 != r8) goto L59
            return r8
        L59:
            r1 = r10
        L5a:
            Bl0 r0 = (p000.C8730Bl0) r0
            boolean r3 = r0.m835a()
            int r4 = r0.f1271a
            java.lang.String r5 = r0.f1272b
            java.lang.String r6 = "engagement"
            if (r3 == 0) goto L74
            p000.AbstractC10379bz0.m10862n(r5)
            r1.getClass()
            m5412i(r6, r5)
            Ti2 r0 = p000.Ti2.f14964a
            return r0
        L74:
            r1.getClass()
            m5411h(r4, r6, r5)
            com.onesignal.common.exceptions.BackendException r1 = new com.onesignal.common.exceptions.BackendException
            java.lang.Integer r0 = r0.f1273c
            r1.<init>(r4, r5, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5420j(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5421k(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, p000.AbstractC0017AF r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof p000.C9230Ks0
            if (r0 == 0) goto L13
            r0 = r9
            Ks0 r0 = (p000.C9230Ks0) r0
            int r1 = r0.f8244i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8244i = r1
            goto L18
        L13:
            Ks0 r0 = new Ks0
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f8242g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f8244i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Os0 r5 = r0.f8241f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L4f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r9)
            Ls0 r9 = new Ls0
            r9.<init>(r5, r6, r7, r4)
            java.lang.String r5 = "in_app_messages/"
            java.lang.String r6 = "/impression"
            java.lang.String r5 = p000.AbstractC8323vk.m35203n(r5, r8, r6)
            r0.f8241f = r4
            r0.f8244i = r3
            ym0 r6 = r4.f11177a
            java.lang.Object r9 = p000.FB1.m2171u0(r6, r5, r9, r0)
            if (r9 != r1) goto L4e
            return r1
        L4e:
            r5 = r4
        L4f:
            Bl0 r9 = (p000.C8730Bl0) r9
            boolean r6 = r9.m835a()
            int r7 = r9.f1271a
            java.lang.String r8 = r9.f1272b
            java.lang.String r0 = "impression"
            if (r6 == 0) goto L69
            p000.AbstractC10379bz0.m10862n(r8)
            r5.getClass()
            m5412i(r0, r8)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L69:
            r5.getClass()
            m5411h(r7, r0, r8)
            com.onesignal.common.exceptions.BackendException r5 = new com.onesignal.common.exceptions.BackendException
            java.lang.Integer r6 = r9.f1273c
            r5.<init>(r7, r8, r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5421k(java.lang.String, java.lang.String, java.lang.String, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5422l(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, p000.AbstractC0017AF r15) {
        /*
            r9 = this;
            boolean r1 = r15 instanceof p000.C9338Ms0
            if (r1 == 0) goto L14
            r1 = r15
            Ms0 r1 = (p000.C9338Ms0) r1
            int r2 = r1.f9706i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L14
            int r2 = r2 - r3
            r1.f9706i = r2
        L12:
            r6 = r1
            goto L1a
        L14:
            Ms0 r1 = new Ms0
            r1.<init>(r9, r15)
            goto L12
        L1a:
            java.lang.Object r0 = r6.f9704g
            TG r7 = p000.EnumC1281TG.f14601a
            int r1 = r6.f9706i
            r8 = 1
            if (r1 == 0) goto L33
            if (r1 != r8) goto L2b
            Os0 r1 = r6.f9703f
            p000.AbstractC13426uh0.m34954S(r0)
            goto L56
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L33:
            p000.AbstractC13426uh0.m34954S(r0)
            Ns0 r0 = new Ns0
            r4 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.String r1 = "in_app_messages/"
            java.lang.String r2 = "/pageImpression"
            java.lang.String r1 = p000.AbstractC8323vk.m35203n(r1, r13, r2)
            r6.f9703f = r9
            r6.f9706i = r8
            ym0 r2 = r9.f11177a
            java.lang.Object r0 = p000.FB1.m2171u0(r2, r1, r0, r6)
            if (r0 != r7) goto L55
            return r7
        L55:
            r1 = r9
        L56:
            Bl0 r0 = (p000.C8730Bl0) r0
            boolean r2 = r0.m835a()
            int r3 = r0.f1271a
            java.lang.String r5 = r0.f1272b
            java.lang.String r6 = "page impression"
            if (r2 == 0) goto L70
            p000.AbstractC10379bz0.m10862n(r5)
            r1.getClass()
            m5412i(r6, r5)
            Ti2 r0 = p000.Ti2.f14964a
            return r0
        L70:
            r1.getClass()
            m5411h(r3, r6, r5)
            com.onesignal.common.exceptions.BackendException r1 = new com.onesignal.common.exceptions.BackendException
            java.lang.Integer r0 = r0.f1273c
            r1.<init>(r3, r5, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9446Os0.m5422l(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, AF):java.lang.Object");
    }
}
