package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* renamed from: Za1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10003Za1 implements InterfaceC9112In0 {

    /* renamed from: a */
    public final InterfaceC9652Sn0 f19412a;

    /* renamed from: b */
    public final InterfaceC9490Pn0 f19413b;

    /* renamed from: c */
    public final C7875pD f19414c;

    /* renamed from: d */
    public final InterfaceC8950Fn0 f19415d;

    public C10003Za1(InterfaceC9652Sn0 interfaceC9652Sn0, InterfaceC9490Pn0 interfaceC9490Pn0, C7875pD c7875pD, InterfaceC8950Fn0 interfaceC8950Fn0) {
        AbstractC10379bz0.m10865q(interfaceC9652Sn0, "_summaryManager");
        AbstractC10379bz0.m10865q(interfaceC9490Pn0, "_dataController");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC8950Fn0, "_lifecycleService");
        this.f19412a = interfaceC9652Sn0;
        this.f19413b = interfaceC9490Pn0;
        this.f19414c = c7875pD;
        this.f19415d = interfaceC8950Fn0;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[LOOP:0: B:11:0x0049->B:13:0x004f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9009a(org.json.JSONArray r5, java.lang.String r6, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.C9787Va1
            if (r0 == 0) goto L13
            r0 = r7
            Va1 r0 = (p000.C9787Va1) r0
            int r1 = r0.f16350i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16350i = r1
            goto L18
        L13:
            Va1 r0 = new Va1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f16348g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16350i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            org.json.JSONArray r5 = r0.f16347f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f16347f = r5
            r0.f16350i = r3
            Pn0 r7 = r4.f19413b
            rb1 r7 = (p000.C12920rb1) r7
            java.lang.Object r7 = r7.m33845f(r6, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r6 = r7.iterator()
        L49:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L60
            java.lang.Object r7 = r6.next()
            On0 r7 = (p000.C9436On0) r7
            org.json.JSONObject r0 = new org.json.JSONObject
            java.lang.String r7 = r7.f11131c
            r0.<init>(r7)
            r5.put(r0)
            goto L49
        L60:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10003Za1.m9009a(org.json.JSONArray, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r9 == r4) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9010b(android.content.Context r17, android.content.Intent r18, boolean r19, p000.AbstractC0017AF r20) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10003Za1.m9010b(android.content.Context, android.content.Intent, boolean, AF):java.lang.Object");
    }

    /* renamed from: c */
    public final Object m9011c(Context context, Intent intent, P32 p32) {
        if (intent.hasExtra("onesignalData") || intent.hasExtra("summary") || intent.hasExtra("androidNotificationId")) {
            if (intent.getBooleanExtra("action_button", false)) {
                AbstractC10379bz0.m10862n(context);
                C9571Ra1 c9571Ra1 = new C9571Ra1(context);
                c9571Ra1.f13220b.cancel(null, intent.getIntExtra("androidNotificationId", 0));
                if (Build.VERSION.SDK_INT < 31) {
                    context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                }
            }
            Object m9012d = m9012d(context, intent, p32);
            if (m9012d == EnumC1281TG.f14601a) {
                return m9012d;
            }
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        if (r5 != null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9012d(android.content.Context r12, android.content.Intent r13, p000.AbstractC0017AF r14) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10003Za1.m9012d(android.content.Context, android.content.Intent, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e8, code lost:
    
        if (r1.m9009a(r11, r12, r2) == r3) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9013e(android.content.Context r10, android.content.Intent r11, java.lang.String r12, p000.AbstractC0017AF r13) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10003Za1.m9013e(android.content.Context, android.content.Intent, java.lang.String, AF):java.lang.Object");
    }
}
