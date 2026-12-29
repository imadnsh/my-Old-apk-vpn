package com.ironsource;

import android.graphics.Rect;
import android.view.View;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Wg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3698Wg {
    /* renamed from: a */
    public static final boolean m20149a(View view, Rect rect) {
        AbstractC10379bz0.m10865q(view, "<this>");
        AbstractC10379bz0.m10865q(rect, "rect");
        return view.isShown() && view.hasWindowFocus() && view.getGlobalVisibleRect(rect);
    }
}
