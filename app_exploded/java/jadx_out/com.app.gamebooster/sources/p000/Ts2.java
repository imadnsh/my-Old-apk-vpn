package p000;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Ts2 {
    /* renamed from: a */
    public static void m7151a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static void m7152b(Context context, String str, int[] iArr) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("app_widget_install_ids", 0);
        Set<String> stringSet = sharedPreferences.getStringSet(str, C13972y00.f60869a);
        AbstractC10379bz0.m10862n(stringSet);
        Set<String> m34828x1 = AbstractC8207tz.m34828x1(stringSet);
        boolean z = false;
        for (int i : iArr) {
            if (m34828x1.remove(String.valueOf(i))) {
                AbstractC9028Gz0.m2852J(context, "widgets.uninstall_used", str);
                z = true;
            }
        }
        if (z) {
            sharedPreferences.edit().putStringSet(str, m34828x1).apply();
        }
    }

    /* renamed from: c */
    public static void m7153c(Context context, String str, int[] iArr) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("app_widget_install_ids", 0);
        Set<String> stringSet = sharedPreferences.getStringSet(str, C13972y00.f60869a);
        AbstractC10379bz0.m10862n(stringSet);
        Set<String> m34828x1 = AbstractC8207tz.m34828x1(stringSet);
        boolean z = false;
        for (int i : iArr) {
            if (m34828x1.add(String.valueOf(i))) {
                AbstractC9028Gz0.m2852J(context, "widgets.install_used", str);
                z = true;
            }
        }
        if (z) {
            sharedPreferences.edit().putStringSet(str, m34828x1).apply();
        }
    }
}
