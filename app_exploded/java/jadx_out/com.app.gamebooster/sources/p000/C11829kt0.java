package p000;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: kt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11829kt0 implements InterfaceC10177am0 {

    /* renamed from: a */
    public final InterfaceC8786Cm0 f51196a;

    /* renamed from: b */
    public final InterfaceC9864Wl0 f51197b;

    /* renamed from: c */
    public final InterfaceC8734Bn0 f51198c;

    /* renamed from: d */
    public final InterfaceC13444un0 f51199d;

    /* renamed from: e */
    public final InterfaceC8950Fn0 f51200e;

    /* renamed from: f */
    public final C13139su0 f51201f;

    /* renamed from: g */
    public final InterfaceC11817kp0 f51202g;

    public C11829kt0(InterfaceC8786Cm0 interfaceC8786Cm0, InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC8734Bn0 interfaceC8734Bn0, InterfaceC13444un0 interfaceC13444un0, InterfaceC8950Fn0 interfaceC8950Fn0, C13139su0 c13139su0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC8786Cm0, "_iamDisplayer");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC8734Bn0, "_notificationDisplayer");
        AbstractC10379bz0.m10865q(interfaceC13444un0, "_notificationActivityOpener");
        AbstractC10379bz0.m10865q(interfaceC8950Fn0, "_notificationLifeCycle");
        AbstractC10379bz0.m10865q(c13139su0, "_state");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f51196a = interfaceC8786Cm0;
        this.f51197b = interfaceC9864Wl0;
        this.f51198c = interfaceC8734Bn0;
        this.f51199d = interfaceC13444un0;
        this.f51200e = interfaceC8950Fn0;
        this.f51201f = c13139su0;
        this.f51202g = interfaceC11817kp0;
    }

    /* renamed from: c */
    public static String m32087c(JSONObject jSONObject) {
        JSONObject optJSONObject;
        try {
            C13243ta1.f57823a.getClass();
            AbstractC10379bz0.m10865q(jSONObject, "jsonObject");
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
            if (jSONObject2.has("a") && (optJSONObject = jSONObject2.optJSONObject("a")) != null && optJSONObject.has("os_in_app_message_preview_id")) {
                return optJSONObject.optString("os_in_app_message_preview_id");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        if (r9 != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32088a(android.app.Activity r7, org.json.JSONObject r8, p000.AbstractC0017AF r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.C11503it0
            if (r0 == 0) goto L13
            r0 = r9
            it0 r0 = (p000.C11503it0) r0
            int r1 = r0.f49605j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49605j = r1
            goto L18
        L13:
            it0 r0 = new it0
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f49603h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f49605j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kt0 r7 = r0.f49601f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L80
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.String r7 = r0.f49602g
            kt0 r8 = r0.f49601f
            p000.AbstractC13426uh0.m34954S(r9)
            r9 = r7
            r7 = r8
            goto L6b
        L3f:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.String r9 = m32087c(r8)
            if (r9 != 0) goto L4b
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        L4b:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            org.json.JSONArray r8 = r2.put(r8)
            java.lang.String r2 = "put(...)"
            p000.AbstractC10379bz0.m10864p(r8, r2)
            r0.f49601f = r6
            r0.f49602g = r9
            r0.f49605j = r5
            un0 r2 = r6.f51199d
            va1 r2 = (p000.C13569va1) r2
            java.lang.Object r7 = r2.m35151e(r7, r8, r0)
            if (r7 != r1) goto L6a
            goto L7f
        L6a:
            r7 = r6
        L6b:
            su0 r8 = r7.f51201f
            r8.f57328b = r9
            Cm0 r8 = r7.f51196a
            r0.f49601f = r7
            r0.f49602g = r3
            r0.f49605j = r4
            Ps0 r8 = (p000.C9500Ps0) r8
            java.lang.Object r9 = r8.m5722c(r9, r0)
            if (r9 != r1) goto L80
        L7f:
            return r1
        L80:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            if (r8 != 0) goto L8c
            su0 r7 = r7.f51201f
            r7.f57328b = r3
        L8c:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11829kt0.m32088a(android.app.Activity, org.json.JSONObject, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if (r6.m10670g(r7, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32089b(org.json.JSONObject r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.C11666jt0
            if (r0 == 0) goto L13
            r0 = r7
            jt0 r0 = (p000.C11666jt0) r0
            int r1 = r0.f50454i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50454i = r1
            goto L18
        L13:
            jt0 r0 = new jt0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f50452g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50454i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            p000.AbstractC13426uh0.m34954S(r7)
            goto L9c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kt0 r6 = r0.f50451f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L63
        L39:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.String r7 = m32087c(r6)
            if (r7 != 0) goto L45
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L45:
            Wl0 r2 = r5.f51197b
            com.onesignal.core.internal.application.impl.a r2 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r2
            boolean r2 = r2.m24995e()
            if (r2 == 0) goto L71
            su0 r6 = r5.f51201f
            r6.f57328b = r7
            r0.f50451f = r5
            r0.f50454i = r4
            Cm0 r6 = r5.f51196a
            Ps0 r6 = (p000.C9500Ps0) r6
            java.lang.Object r7 = r6.m5722c(r7, r0)
            if (r7 != r1) goto L62
            goto L9b
        L62:
            r6 = r5
        L63:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L9c
            su0 r6 = r6.f51201f
            r7 = 0
            r6.f57328b = r7
            goto L9c
        L71:
            da1 r7 = new da1
            kp0 r2 = r5.f51202g
            r7.<init>(r6, r2)
            r0.f50454i = r3
            Bn0 r6 = r5.f51198c
            ba1 r6 = (p000.C10305ba1) r6
            com.onesignal.common.AndroidUtils r2 = com.onesignal.common.AndroidUtils.f38450a
            r2.getClass()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            java.lang.Thread r3 = r3.getThread()
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r3)
            if (r2 != 0) goto L9f
            java.lang.Object r6 = r6.m10670g(r7, r0)
            if (r6 != r1) goto L9c
        L9b:
            return r1
        L9c:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L9f:
            com.onesignal.common.exceptions.MainThreadException r6 = new com.onesignal.common.exceptions.MainThreadException
            java.lang.String r7 = "Process for showing a notification should never been done on Main Thread!"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11829kt0.m32089b(org.json.JSONObject, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10177am0
    /* renamed from: e */
    public final void mo3148e() {
        ((C13569va1) this.f51200e).f59165j.f58057a = this;
    }
}
