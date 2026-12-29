package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.ironsource.xa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5423xa {

    /* renamed from: a */
    private static final String f38207a = "_preferences";

    private C5423xa() {
    }

    /* renamed from: a */
    public static String m24687a(Context context, String str) {
        if (context == null) {
            return str;
        }
        return context.getPackageName() + f38207a;
    }

    /* renamed from: b */
    public static void m24691b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
        edit.putString(str2, str3);
        edit.apply();
    }

    /* renamed from: a */
    public static String m24689a(Context context, String str, String str2, String str3) {
        return context == null ? str3 : context.getSharedPreferences(str, 0).getString(str2, str3);
    }

    /* renamed from: a */
    public static String m24688a(Context context, String str, String str2) {
        return m24689a(context, m24687a(context, ""), str, str2);
    }

    /* renamed from: a */
    public static boolean m24690a(Context context, String str, String str2, boolean z) {
        return context == null ? z : context.getSharedPreferences(str, 0).getBoolean(str2, z);
    }

    /* renamed from: a */
    public static int m24686a(Context context, String str, String str2, int i) {
        return context == null ? i : context.getSharedPreferences(str, 0).getInt(str2, i);
    }

    /* renamed from: a */
    public static int m24685a(Context context, String str, int i) {
        return m24686a(context, m24687a(context, ""), str, i);
    }
}
