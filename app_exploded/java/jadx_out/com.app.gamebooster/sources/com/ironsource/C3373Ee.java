package com.ironsource;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C8475y2;
import p000.ViewOnApplyWindowInsetsListenerC6767iZ;

/* renamed from: com.ironsource.Ee */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3373Ee {

    /* renamed from: a */
    private final Lazy f28349a = AbstractC13019s81.m34078U(new C8475y2(22));

    /* renamed from: b */
    private static /* synthetic */ void m18235b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final View.OnApplyWindowInsetsListener m18236c() {
        return new ViewOnApplyWindowInsetsListenerC6767iZ(0);
    }

    /* renamed from: a */
    public final void m18240a(View view) {
        m18234a(this, view, null, 2, null);
    }

    /* renamed from: a */
    private final View.OnApplyWindowInsetsListener m18232a() {
        return (View.OnApplyWindowInsetsListener) this.f28349a.getValue();
    }

    /* renamed from: c */
    private final boolean m18237c(View view) {
        return Build.VERSION.SDK_INT >= 35 && view.getContext().getApplicationInfo().targetSdkVersion >= 35;
    }

    /* renamed from: b */
    public final void m18242b(View view) {
        if (view == null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        view.setOnApplyWindowInsetsListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final WindowInsets m18233a(View view, WindowInsets windowInsets) {
        int systemBars;
        int displayCutout;
        Insets insets;
        int i;
        int i2;
        int i3;
        int i4;
        WindowInsets inset;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(windowInsets, "insets");
        systemBars = WindowInsets.Type.systemBars();
        displayCutout = WindowInsets.Type.displayCutout();
        insets = windowInsets.getInsets(systemBars | displayCutout);
        AbstractC10379bz0.m10864p(insets, "getInsets(...)");
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        view.setPadding(i, i2, i3, i4);
        view.invalidate();
        inset = windowInsets.inset(insets);
        return inset;
    }

    /* renamed from: a */
    public static /* synthetic */ void m18234a(C3373Ee c3373Ee, View view, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        c3373Ee.m18241a(view, num);
    }

    /* renamed from: a */
    public final void m18241a(View view, Integer num) {
        if (view == null || !m18237c(view)) {
            return;
        }
        try {
            if (C4957dc.f34873x.m21537d().mo20259h().mo18060B()) {
                if (num != null) {
                    view.setBackground(new C5426xd(view, num.intValue()));
                }
                view.setOnApplyWindowInsetsListener(m18232a());
                view.requestApplyInsets();
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }
}
