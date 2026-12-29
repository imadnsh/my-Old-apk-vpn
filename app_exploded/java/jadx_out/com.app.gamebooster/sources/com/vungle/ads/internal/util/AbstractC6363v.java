package com.vungle.ads.internal.util;

import android.util.Log;
import p000.AbstractC10379bz0;
import p000.C10428cG1;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.util.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6363v {
    /* renamed from: b */
    public static void m28588b(String str, String str2) {
        boolean z;
        C10428cG1 c10428cG1;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(str2, "message");
        z = AbstractC6364w.f42790a;
        if (z) {
            c10428cG1 = AbstractC6364w.f42791b;
            Log.e(str, c10428cG1.m11018d(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    /* renamed from: c */
    public static void m28589c(String str, String str2) {
        boolean z;
        C10428cG1 c10428cG1;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(str2, "message");
        z = AbstractC6364w.f42790a;
        if (z) {
            c10428cG1 = AbstractC6364w.f42791b;
            Log.w(str, c10428cG1.m11018d(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    /* renamed from: a */
    public static int m28583a(String str, String str2) {
        boolean z;
        C10428cG1 c10428cG1;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(str2, "message");
        z = AbstractC6364w.f42790a;
        if (!z) {
            return -1;
        }
        c10428cG1 = AbstractC6364w.f42791b;
        return Log.d(str, c10428cG1.m11018d(str2, "xxx.xxx.xxx.xxx"));
    }

    /* renamed from: a */
    public static void m28585a(String str, String str2, Throwable th) {
        boolean z;
        C10428cG1 c10428cG1;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(str2, "message");
        AbstractC10379bz0.m10865q(th, "throwable");
        z = AbstractC6364w.f42790a;
        if (z) {
            StringBuilder sb = new StringBuilder();
            c10428cG1 = AbstractC6364w.f42791b;
            sb.append(c10428cG1.m11018d(str2, "xxx.xxx.xxx.xxx"));
            sb.append("; error: ");
            sb.append(th.getLocalizedMessage());
            Log.e(str, sb.toString());
        }
    }

    /* renamed from: a */
    public static void m28586a(String str, InterfaceC13254te0 interfaceC13254te0) {
        boolean z;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "message");
        z = AbstractC6364w.f42790a;
        if (z) {
            Log.w(str, m28584a((String) interfaceC13254te0.invoke()));
        }
    }

    /* renamed from: a */
    public static /* synthetic */ String m28584a(String str) {
        C10428cG1 c10428cG1;
        AbstractC10379bz0.m10865q(str, "<this>");
        c10428cG1 = AbstractC6364w.f42791b;
        return c10428cG1.m11018d(str, "xxx.xxx.xxx.xxx");
    }
}
