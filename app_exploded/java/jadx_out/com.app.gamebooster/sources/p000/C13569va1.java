package p000;

import android.content.Context;
import android.os.Bundle;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: va1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13569va1 implements InterfaceC8950Fn0, InterfaceC13444un0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f59156a;

    /* renamed from: b */
    public final InterfaceC11817kp0 f59157b;

    /* renamed from: c */
    public final C7875pD f59158c;

    /* renamed from: d */
    public final InterfaceC9326Mm0 f59159d;

    /* renamed from: e */
    public final InterfaceC11491ip0 f59160e;

    /* renamed from: f */
    public final InterfaceC12297nm0 f59161f;

    /* renamed from: g */
    public final InterfaceC13607vn0 f59162g;

    /* renamed from: h */
    public final InterfaceC9654So0 f59163h;

    /* renamed from: i */
    public final InterfaceC9756Ul0 f59164i;

    /* renamed from: j */
    public final C8201tt f59165j;

    /* renamed from: k */
    public final C8201tt f59166k;

    /* renamed from: l */
    public final F20 f59167l;

    /* renamed from: m */
    public final F20 f59168m;

    /* renamed from: n */
    public final C1181Rh f59169n;

    /* renamed from: o */
    public final LinkedHashSet f59170o;

    /* renamed from: va1$a */
    public static final class C8312a {
        public /* synthetic */ C8312a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8312a() {
        }
    }

    static {
        new C8312a(null);
    }

    public C13569va1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC11817kp0 interfaceC11817kp0, C7875pD c7875pD, InterfaceC9326Mm0 interfaceC9326Mm0, InterfaceC11491ip0 interfaceC11491ip0, InterfaceC12297nm0 interfaceC12297nm0, InterfaceC13607vn0 interfaceC13607vn0, InterfaceC9654So0 interfaceC9654So0, InterfaceC9756Ul0 interfaceC9756Ul0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9326Mm0, "_influenceManager");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC13607vn0, "_backend");
        AbstractC10379bz0.m10865q(interfaceC9654So0, "_receiveReceiptWorkManager");
        AbstractC10379bz0.m10865q(interfaceC9756Ul0, "_analyticsTracker");
        this.f59156a = interfaceC9864Wl0;
        this.f59157b = interfaceC11817kp0;
        this.f59158c = c7875pD;
        this.f59159d = interfaceC9326Mm0;
        this.f59160e = interfaceC11491ip0;
        this.f59161f = interfaceC12297nm0;
        this.f59162g = interfaceC13607vn0;
        this.f59163h = interfaceC9654So0;
        this.f59164i = interfaceC9756Ul0;
        this.f59165j = new C8201tt();
        this.f59166k = new C8201tt();
        this.f59167l = new F20();
        this.f59168m = new F20();
        this.f59169n = new C1181Rh();
        this.f59170o = new LinkedHashSet();
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
        AbstractC10379bz0.m10862n(context);
        AndroidUtils.f38450a.getClass();
        Bundle m24981c = AndroidUtils.m24981c(context);
        String string = m24981c != null ? m24981c.getString("com.onesignal.NotificationServiceExtension") : null;
        if (string == null) {
            PS0.m5639f("No class found, not setting up OSRemoteNotificationReceivedHandler");
            return;
        }
        PS0.m5639f("Found class: " + string + ", attempting to call constructor");
        try {
            Class.forName(string).newInstance();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InstantiationException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0124 -> B:11:0x0043). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m35147a(p000.C13569va1 r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, p000.EnumC11971lm0 r23, p000.AbstractC0017AF r24) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13569va1.m35147a(va1, java.lang.String, java.lang.String, java.lang.String, lm0, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m35148b(android.app.Activity r6, org.json.JSONObject r7, p000.AbstractC0017AF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof p000.C13895xa1
            if (r0 == 0) goto L13
            r0 = r8
            xa1 r0 = (p000.C13895xa1) r0
            int r1 = r0.f60449i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60449i = r1
            goto L18
        L13:
            xa1 r0 = new xa1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f60447g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f60449i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r6 = r0.f60446f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            TE1 r8 = new TE1
            r8.<init>()
            r8.f14597a = r3
            ya1 r2 = new ya1
            r4 = 0
            r2.<init>(r8, r6, r7, r4)
            r0.f60446f = r8
            r0.f60449i = r3
            tt r6 = r5.f59165j
            kt0 r6 = r6.f58057a
            if (r6 == 0) goto L52
            java.lang.Object r6 = r2.invoke(r6, r0)
            if (r6 != r1) goto L52
            goto L54
        L52:
            Ti2 r6 = p000.Ti2.f14964a
        L54:
            if (r6 != r1) goto L57
            return r1
        L57:
            r6 = r8
        L58:
            boolean r6 = r6.f14597a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13569va1.m35148b(android.app.Activity, org.json.JSONObject, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m35149c(org.json.JSONObject r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.C14219za1
            if (r0 == 0) goto L13
            r0 = r7
            za1 r0 = (p000.C14219za1) r0
            int r1 = r0.f61883i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61883i = r1
            goto L18
        L13:
            za1 r0 = new za1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f61881g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f61883i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r6 = r0.f61880f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            TE1 r7 = new TE1
            r7.<init>()
            r7.f14597a = r3
            Aa1 r2 = new Aa1
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.f61880f = r7
            r0.f61883i = r3
            tt r6 = r5.f59165j
            kt0 r6 = r6.f58057a
            if (r6 == 0) goto L52
            java.lang.Object r6 = r2.invoke(r6, r0)
            if (r6 != r1) goto L52
            goto L54
        L52:
            Ti2 r6 = p000.Ti2.f14964a
        L54:
            if (r6 != r1) goto L57
            return r1
        L57:
            r6 = r7
        L58:
            boolean r6 = r6.f14597a
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13569va1.m35149c(org.json.JSONObject, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m35150d(android.app.Activity r17, org.json.JSONArray r18, p000.AbstractC0017AF r19) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13569va1.m35150d(android.app.Activity, org.json.JSONArray, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(2:21|(1:23))(1:24))|11|12|13))|31|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002b, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        p000.PS0.m5640g("No activity found to handle notification open intent.", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002d, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        p000.PS0.m5635b("Could not parse JSON to open notification activity.", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0029, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        p000.PS0.m5635b("Could not open notification activity.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m35151e(android.app.Activity r6, org.json.JSONArray r7, p000.AbstractC0017AF r8) {
        /*
            r5 = this;
            java.lang.String r0 = "SDK running startActivity with Intent: "
            boolean r1 = r8 instanceof p000.C9085Ia1
            if (r1 == 0) goto L15
            r1 = r8
            Ia1 r1 = (p000.C9085Ia1) r1
            int r2 = r1.f6473h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f6473h = r2
            goto L1a
        L15:
            Ia1 r1 = new Ia1
            r1.<init>(r5, r8)
        L1a:
            java.lang.Object r8 = r1.f6471f
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f6473h
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            goto L88
        L29:
            r6 = move-exception
            goto L77
        L2b:
            r6 = move-exception
            goto L7d
        L2d:
            r6 = move-exception
            goto L83
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = 0
            org.json.JSONObject r7 = r7.getJSONObject(r8)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            zf0 r8 = p000.C14233zf0.f61923a     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            p000.AbstractC10379bz0.m10862n(r7)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r8.getClass()     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            yf0 r7 = p000.C14233zf0.m36340a(r6, r7)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            android.content.Intent r7 = r7.m36168a()     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r8 = 0
            if (r7 == 0) goto L71
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r3.<init>(r0)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r3.append(r7)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            p000.PS0.m5634a(r0, r8)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            qj0 r0 = p000.AbstractC11925lV0.f51611a     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            Ja1 r3 = new Ja1     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r3.<init>(r6, r7, r8)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            r1.f6473h = r4     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            java.lang.Object r6 = p000.AbstractC13263th0.m34711c0(r0, r3, r1)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            if (r6 != r2) goto L88
            return r2
        L71:
            java.lang.String r6 = "SDK not showing an Activity automatically due to it's settings."
            p000.PS0.m5634a(r6, r8)     // Catch: java.lang.Exception -> L29 android.content.ActivityNotFoundException -> L2b org.json.JSONException -> L2d
            goto L88
        L77:
            java.lang.String r7 = "Could not open notification activity."
            p000.PS0.m5635b(r7, r6)
            goto L88
        L7d:
            java.lang.String r7 = "No activity found to handle notification open intent."
            p000.PS0.m5640g(r7, r6)
            goto L88
        L83:
            java.lang.String r7 = "Could not parse JSON to open notification activity."
            p000.PS0.m5635b(r7, r6)
        L88:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13569va1.m35151e(android.app.Activity, org.json.JSONArray, AF):java.lang.Object");
    }
}
