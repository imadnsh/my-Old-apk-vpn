package p000;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;

/* renamed from: yI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8492yI {

    /* renamed from: a */
    public final Integer f61000a;

    /* renamed from: b */
    public final Integer f61001b;

    /* renamed from: c */
    public final Integer f61002c;

    /* renamed from: d */
    public final Integer f61003d;

    public C8492yI(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f61000a = num;
        this.f61001b = num2;
        this.f61002c = num3;
        this.f61003d = num4;
    }

    /* renamed from: a */
    public static C8492yI m36052a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        return new C8492yI((Integer) bundle.get(CustomTabsIntent.EXTRA_TOOLBAR_COLOR), (Integer) bundle.get(CustomTabsIntent.EXTRA_SECONDARY_TOOLBAR_COLOR), (Integer) bundle.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_COLOR), (Integer) bundle.get(CustomTabsIntent.EXTRA_NAVIGATION_BAR_DIVIDER_COLOR));
    }
}
