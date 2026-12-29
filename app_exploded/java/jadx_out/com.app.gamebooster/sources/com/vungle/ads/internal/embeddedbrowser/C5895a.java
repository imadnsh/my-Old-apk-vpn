package com.vungle.ads.internal.embeddedbrowser;

import android.content.Context;
import android.webkit.WebView;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5895a extends EI0 implements Function1 {

    /* renamed from: a */
    public static final C5895a f41717a = new C5895a();

    public C5895a() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        AbstractC10379bz0.m10865q(context, "it");
        return new WebView(context);
    }
}
