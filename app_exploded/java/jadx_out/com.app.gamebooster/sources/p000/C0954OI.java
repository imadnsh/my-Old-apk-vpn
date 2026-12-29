package p000;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.browser.customtabs.CustomTabsIntent;

/* renamed from: OI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0954OI {

    /* renamed from: a */
    public final Intent f10801a;

    /* renamed from: b */
    public final C10381bz2 f10802b;

    /* renamed from: c */
    public ActivityOptions f10803c;

    /* renamed from: d */
    public SparseArray f10804d;

    /* renamed from: e */
    public Bundle f10805e;

    /* renamed from: f */
    public int f10806f;

    /* renamed from: g */
    public boolean f10807g;

    public C0954OI() {
        this.f10801a = new Intent("android.intent.action.VIEW");
        this.f10802b = new C10381bz2(17);
        this.f10806f = 0;
        this.f10807g = true;
    }

    /* renamed from: a */
    public final CustomTabsIntent m5191a() {
        Intent intent = this.f10801a;
        if (!intent.hasExtra(CustomTabsIntent.EXTRA_SESSION)) {
            Bundle bundle = new Bundle();
            bundle.putBinder(CustomTabsIntent.EXTRA_SESSION, null);
            intent.putExtras(bundle);
        }
        intent.putExtra(CustomTabsIntent.EXTRA_ENABLE_INSTANT_APPS, this.f10807g);
        this.f10802b.getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = this.f10805e;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        if (this.f10804d != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putSparseParcelableArray(CustomTabsIntent.EXTRA_COLOR_SCHEME_PARAMS, this.f10804d);
            intent.putExtras(bundle3);
        }
        intent.putExtra(CustomTabsIntent.EXTRA_SHARE_STATE, this.f10806f);
        int i = Build.VERSION.SDK_INT;
        String m4713a = AbstractC0825MI.m4713a();
        if (!TextUtils.isEmpty(m4713a)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", m4713a);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i >= 34) {
            if (this.f10803c == null) {
                this.f10803c = AbstractC0758LI.m4329a();
            }
            AbstractC0889NI.m4919a(this.f10803c, false);
        }
        ActivityOptions activityOptions = this.f10803c;
        return new CustomTabsIntent(intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    /* renamed from: b */
    public final void m5192b(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }
        this.f10806f = i;
        Intent intent = this.f10801a;
        if (i == 1) {
            intent.putExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM, true);
        } else if (i == 2) {
            intent.putExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM, false);
        } else {
            intent.removeExtra(CustomTabsIntent.EXTRA_DEFAULT_SHARE_MENU_ITEM);
        }
    }

    public C0954OI(C1155RI c1155ri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f10801a = intent;
        this.f10802b = new C10381bz2(17);
        this.f10806f = 0;
        this.f10807g = true;
        if (c1155ri != null) {
            intent.setPackage(c1155ri.f13024d.getPackageName());
            BinderC0347FI binderC0347FI = c1155ri.f13023c;
            Bundle bundle = new Bundle();
            bundle.putBinder(CustomTabsIntent.EXTRA_SESSION, binderC0347FI);
            intent.putExtras(bundle);
        }
    }
}
