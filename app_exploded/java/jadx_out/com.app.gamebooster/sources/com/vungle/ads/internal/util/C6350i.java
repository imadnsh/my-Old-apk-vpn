package com.vungle.ads.internal.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.EI0;
import p000.OM0;
import p000.RunnableC6677hB;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.util.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6350i extends EI0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ View f42766a;

    /* renamed from: b */
    public final /* synthetic */ C6351j f42767b;

    /* renamed from: c */
    public final /* synthetic */ int f42768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6350i(WebView webView, C6351j c6351j, int i) {
        super(1);
        this.f42766a = webView;
        this.f42767b = c6351j;
        this.f42768c = i;
    }

    /* renamed from: a */
    public final void m28522a(Bitmap bitmap) {
        Context context = this.f42766a.getContext();
        AbstractC10379bz0.m10864p(context, "view.context");
        ((C5934d) ((InterfaceC5931a) AbstractC13019s81.m34079V(OM0.f10861a, new C6349h(context)).getValue())).m27774d().execute(new RunnableC6677hB(this.f42767b, bitmap, this.f42768c, 11));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m28522a((Bitmap) obj);
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r5 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x005c, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28521a(com.vungle.ads.internal.util.C6351j r4, android.graphics.Bitmap r5, int r6) {
        /*
            java.lang.String r0 = "Internal calculation error: "
            java.lang.String r1 = "this$0"
            p000.AbstractC10379bz0.m10865q(r4, r1)
            kotlin.Pair r6 = com.vungle.ads.internal.util.C6351j.m28525a(r5, r6)     // Catch: java.lang.Throwable -> L25
            java.lang.Object r1 = r6.f51157a     // Catch: java.lang.Throwable -> L25
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L25
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L25
            java.lang.Object r6 = r6.f51158b     // Catch: java.lang.Throwable -> L25
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L25
            kotlin.jvm.functions.Function2 r2 = com.vungle.ads.internal.util.C6351j.m28526a(r4)     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L27
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L25
            r2.invoke(r1, r6)     // Catch: java.lang.Throwable -> L25
            goto L27
        L25:
            r6 = move-exception
            goto L2a
        L27:
            if (r5 == 0) goto L59
            goto L56
        L2a:
            boolean r1 = com.vungle.ads.internal.util.AbstractC6364w.f42790a     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = "BlackScreenDetector"
            java.lang.String r2 = "Black screen detection failed"
            com.vungle.ads.internal.util.AbstractC6363v.m28585a(r1, r2, r6)     // Catch: java.lang.Throwable -> L52
            kotlin.jvm.functions.Function2 r1 = com.vungle.ads.internal.util.C6351j.m28526a(r4)     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L54
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L52
            r3.append(r6)     // Catch: java.lang.Throwable -> L52
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L52
            r1.invoke(r2, r6)     // Catch: java.lang.Throwable -> L52
            goto L54
        L52:
            r6 = move-exception
            goto L5d
        L54:
            if (r5 == 0) goto L59
        L56:
            r5.recycle()
        L59:
            com.vungle.ads.internal.util.C6351j.m28530b(r4)
            return
        L5d:
            if (r5 == 0) goto L62
            r5.recycle()
        L62:
            com.vungle.ads.internal.util.C6351j.m28530b(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.util.C6350i.m28521a(com.vungle.ads.internal.util.j, android.graphics.Bitmap, int):void");
    }
}
