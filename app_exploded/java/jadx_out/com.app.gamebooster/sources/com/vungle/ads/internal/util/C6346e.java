package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.webkit.WebView;
import kotlin.jvm.functions.Function1;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.util.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6346e extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ View f42757a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f42758b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6346e(WebView webView, C6350i c6350i) {
        super(0);
        this.f42757a = webView;
        this.f42758b = c6350i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        try {
            Bitmap createBitmap = Bitmap.createBitmap(this.f42757a.getWidth(), this.f42757a.getHeight(), Bitmap.Config.ARGB_8888);
            this.f42757a.draw(new Canvas(createBitmap));
            this.f42758b.invoke(createBitmap);
        } catch (Throwable th) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("BlackScreenDetector", "Bitmap capture failed", th);
            this.f42758b.invoke(null);
        }
        return Ti2.f14964a;
    }
}
