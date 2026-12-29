package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Window;
import android.webkit.WebView;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.p022ui.C6315q;
import io.sentry.android.core.internal.util.PixelCopyOnPixelCopyFinishedListenerC6986j;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC1609YI;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.util.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6351j {

    /* renamed from: a */
    public volatile Function2 f42769a;

    /* renamed from: a */
    public static final /* synthetic */ void m28528a(C6351j c6351j, Window window, Rect rect, Bitmap bitmap, Function1 function1) {
        c6351j.getClass();
        m28527a(window, rect, bitmap, function1);
    }

    /* renamed from: a */
    public final void m28531a(WebView webView, int i, C6315q c6315q) {
        Activity activity;
        AbstractC10379bz0.m10865q(c6315q, "callback");
        this.f42769a = c6315q;
        if (webView == null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("BlackScreenDetector", "Black screen detection failed: View not available");
            Function2 function2 = this.f42769a;
            if (function2 != null) {
                function2.invoke(-1, "View not available");
            }
            this.f42769a = null;
            return;
        }
        C6350i c6350i = new C6350i(webView, this, i);
        if (this.f42769a == null) {
            return;
        }
        Context context = webView.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        Window window = activity != null ? activity.getWindow() : null;
        if (window == null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("BlackScreenDetector", "Activity/Window not found for PixelCopy");
            c6350i.invoke(null);
        } else {
            Context context2 = webView.getContext();
            AbstractC10379bz0.m10864p(context2, "view.context");
            Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6347f(context2));
            Handler handler = AbstractC6340a0.f42746a;
            AbstractC6340a0.m28500a(new C6348g(webView, m34079V, this, window, c6350i));
        }
    }

    /* renamed from: a */
    public static final InterfaceC5931a m28524a(Lazy lazy) {
        return (InterfaceC5931a) lazy.getValue();
    }

    /* renamed from: a */
    public static void m28527a(Window window, Rect rect, Bitmap bitmap, Function1 function1) {
        try {
            PixelCopy.request(window, rect, bitmap, new PixelCopyOnPixelCopyFinishedListenerC6986j(2, function1, bitmap), new Handler(Looper.getMainLooper()));
        } catch (Throwable th) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("BlackScreenDetector", "PixelCopy request failed", th);
            bitmap.recycle();
            function1.invoke(null);
        }
    }

    /* renamed from: a */
    public static final void m28529a(Function1 function1, Bitmap bitmap, int i) {
        AbstractC10379bz0.m10865q(function1, "$onComplete");
        AbstractC10379bz0.m10865q(bitmap, "$bitmap");
        if (i == 0) {
            function1.invoke(bitmap);
            return;
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28589c("BlackScreenDetector", "PixelCopy failed: " + i);
        bitmap.recycle();
        function1.invoke(null);
    }

    /* renamed from: a */
    public static Pair m28525a(Bitmap bitmap, int i) {
        if (bitmap != null) {
            int m28523a = m28523a(bitmap, 0.1d, i, 0.5d);
            return new Pair(Integer.valueOf(m28523a), m28523a == -1 ? "Internal calculation error" : "");
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28589c("BlackScreenDetector", "Black screen detection failed: Snapshot capture failure");
        return new Pair(-1, "Snapshot capture failure");
    }

    /* renamed from: a */
    public static int m28523a(Bitmap bitmap, double d, int i, double d2) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = (int) (width * d);
        int i5 = (int) (height * d);
        int i6 = width - (i4 * 2);
        int i7 = height - (i5 * 2);
        if (i6 <= 0 || i7 <= 0) {
            return -1;
        }
        long j = i6 * i7;
        if (j > 2147483647L) {
            if (d >= d2) {
                return -1;
            }
            return m28523a(bitmap, d * 2, i, d2);
        }
        int i8 = (int) j;
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, i6, i4, i5, i6, i7);
        int i9 = i8 - 1;
        if (i > 0) {
            int m8533o = AbstractC1609YI.m8533o(0, i9, i);
            if (m8533o >= 0) {
                int i10 = 0;
                i2 = 0;
                i3 = 0;
                while (true) {
                    i2++;
                    int i11 = iArr[i10];
                    int i12 = (i11 >> 24) & 255;
                    int i13 = (i11 >> 16) & 255;
                    int i14 = (i11 >> 8) & 255;
                    int i15 = i11 & 255;
                    if (i12 > 0 && i13 < 10 && i14 < 10 && i15 < 10) {
                        i3++;
                    }
                    if (i10 == m8533o) {
                        break;
                    }
                    i10 += i;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            if (i2 > 0) {
                return (int) ((i3 * 100) / i2);
            }
            return 0;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + i + FilenameUtils.EXTENSION_SEPARATOR);
    }
}
