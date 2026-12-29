package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.vungle.ads.internal.presenter.AbstractC6225k0;
import kotlin.Pair;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.c0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6344c0 {
    /* renamed from: a */
    public static int m28510a(Context context, int i) {
        AbstractC10379bz0.m10865q(context, "context");
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static WebView m28511a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        try {
            return AbstractC6225k0.m28247a(context, str);
        } catch (Resources.NotFoundException e) {
            throw new InstantiationException("Cannot instantiate WebView due to Resources.NotFoundException: " + e + ".message");
        } catch (Exception e2) {
            throw new InstantiationException(e2.getMessage());
        }
    }

    /* renamed from: a */
    public static Pair m28512a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i = resources.getConfiguration().orientation;
        return new Pair(Integer.valueOf(Math.round(displayMetrics.widthPixels / displayMetrics.density)), Integer.valueOf(Math.round(displayMetrics.heightPixels / displayMetrics.density)));
    }
}
