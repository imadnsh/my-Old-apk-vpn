package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.util.C6348g;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.util.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6348g extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ View f42760a;

    /* renamed from: b */
    public final /* synthetic */ Lazy f42761b;

    /* renamed from: c */
    public final /* synthetic */ C6351j f42762c;

    /* renamed from: d */
    public final /* synthetic */ Window f42763d;

    /* renamed from: e */
    public final /* synthetic */ Function1 f42764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6348g(WebView webView, Lazy lazy, C6351j c6351j, Window window, C6350i c6350i) {
        super(0);
        this.f42760a = webView;
        this.f42761b = lazy;
        this.f42762c = c6351j;
        this.f42763d = window;
        this.f42764e = c6350i;
    }

    /* renamed from: a */
    public final void m28520a() {
        final int width = this.f42760a.getWidth();
        final int height = this.f42760a.getHeight();
        int[] iArr = new int[2];
        this.f42760a.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        final Rect rect = new Rect(i, i2, i + width, i2 + height);
        C5940j c5940j = ((C5934d) C6351j.m28524a(this.f42761b)).f41793c;
        final C6351j c6351j = this.f42762c;
        final Window window = this.f42763d;
        final Function1 function1 = this.f42764e;
        c5940j.execute(new Runnable() { // from class: lz2
            @Override // java.lang.Runnable
            public final void run() {
                C6348g.m28519a(width, height, c6351j, window, rect, function1);
            }
        });
    }

    @Override // p000.InterfaceC13254te0
    public final /* bridge */ /* synthetic */ Object invoke() {
        m28520a();
        return Ti2.f14964a;
    }

    /* renamed from: a */
    public static final void m28519a(int i, int i2, C6351j c6351j, Window window, Rect rect, Function1 function1) {
        Bitmap bitmap;
        AbstractC10379bz0.m10865q(c6351j, "this$0");
        AbstractC10379bz0.m10865q(rect, "$rect");
        AbstractC10379bz0.m10865q(function1, "$onComplete");
        try {
            bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            try {
                C6351j.m28528a(c6351j, window, rect, bitmap, function1);
            } catch (Throwable th) {
                th = th;
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("BlackScreenDetector", "Bitmap creation failed", th);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                function1.invoke(null);
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
    }
}
