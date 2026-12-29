package com.ironsource.adqualitysdk.sdk.p016i;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.p0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3872p0 extends AbstractC4639 {
    static {
        StringFog.decrypt("rpYzjSkCy42fmiK7CyfBgoiQM6U7PNqW\n", "yfNHzE1Vru8=\n");
        StringFog.decrypt("/qjR+2o20RHksuX+ag==\n", "l9uHkg9Bh3g=\n");
        StringFog.decrypt("sR47ScvsJA==\n", "1ntPH6KJU84=\n");
        StringFog.decrypt("7TKFCpBWbTHkI6cgmk8=\n", "ilfxSf84GVQ=\n");
    }

    /* renamed from: ﻛ */
    public static boolean m20560(ArrayList arrayList) {
        View view = (View) AbstractC4639.m20936(arrayList, 0, View.class);
        Rect rect = AbstractC3869o0.f30870;
        view.getHitRect(rect);
        return view.getGlobalVisibleRect(rect);
    }

    /* renamed from: ｋ */
    public static View m20561(ArrayList arrayList) {
        View view = (View) AbstractC4639.m20936(arrayList, 0, View.class);
        Class cls = (Class) AbstractC4639.m20936(arrayList, 1, Class.class);
        boolean booleanValue = ((Boolean) AbstractC4639.m20936(arrayList, 2, Boolean.class)).booleanValue();
        Rect rect = AbstractC3869o0.f30870;
        ArrayList arrayList2 = new ArrayList();
        AbstractC3869o0.m20550(view, cls, null, true, booleanValue, null, null, arrayList2);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return (View) arrayList2.get(0);
    }

    /* renamed from: ﾇ */
    public static View m20562(ArrayList arrayList) {
        Activity activity = (Activity) AbstractC4639.m20936(arrayList, 0, Activity.class);
        Rect rect = AbstractC3869o0.f30870;
        return activity.findViewById(R.id.content);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebView m20563(java.util.ArrayList r12) {
        /*
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            r1 = 0
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4639.m20936(r12, r1, r0)
            r2 = r0
            android.app.Activity r2 = (android.app.Activity) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r3 = r12.size()
            r11 = 0
            r4 = 1
            if (r3 <= r4) goto L4a
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            java.lang.Object r3 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4639.m20936(r12, r4, r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r4 = r12.size()
            r5 = 2
            if (r4 <= r5) goto L46
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Object r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4639.m20936(r12, r5, r4)
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r12.size()
            r6 = 3
            if (r5 <= r6) goto L42
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r12 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4639.m20936(r12, r6, r0)
            r0 = r12
            java.util.List r0 = (java.util.List) r0
        L42:
            r9 = r0
            r5 = r4
            r4 = r3
            goto L4c
        L46:
            r9 = r0
            r4 = r3
            r5 = r11
            goto L4c
        L4a:
            r3 = -1
            goto L46
        L4c:
            android.graphics.Rect r12 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC3869o0.f30870
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r7 = 0
            r8 = 0
            java.lang.Class<android.webkit.WebView> r3 = android.webkit.WebView.class
            r6 = 1
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC3869o0.m20553(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            int r12 = r10.size()
            if (r12 <= 0) goto L68
            java.lang.Object r12 = r10.get(r1)
            r11 = r12
            android.view.View r11 = (android.view.View) r11
        L68:
            android.webkit.WebView r11 = (android.webkit.WebView) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C3872p0.m20563(java.util.ArrayList):android.webkit.WebView");
    }
}
