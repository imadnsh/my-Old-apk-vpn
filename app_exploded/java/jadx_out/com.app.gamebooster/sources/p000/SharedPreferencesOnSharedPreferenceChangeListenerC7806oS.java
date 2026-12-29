package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* renamed from: oS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC7806oS implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    public final InterfaceC7739nS f53996a;

    /* renamed from: b */
    public final SharedPreferences f53997b;

    /* renamed from: c */
    public final C1320Ts f53998c;

    public SharedPreferencesOnSharedPreferenceChangeListenerC7806oS(Context context, InterfaceC7739nS interfaceC7739nS) {
        AbstractC10379bz0.m10865q(context, "applicationContext");
        this.f53996a = interfaceC7739nS;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        AbstractC10379bz0.m10864p(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f53997b = defaultSharedPreferences;
        this.f53998c = new C1320Ts(context);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        AbstractC10379bz0.m10865q(sharedPreferences, "sharedPreferences");
        if ("fps_debug".equals(str) || "js_dev_mode_debug".equals(str) || "js_minify_debug".equals(str)) {
            this.f53996a.mo5455b();
        }
    }
}
