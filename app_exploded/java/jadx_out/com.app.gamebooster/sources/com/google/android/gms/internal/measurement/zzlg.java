package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import p000.C1969bi;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzlg {
    public static final /* synthetic */ int zza = 0;
    private static final C1969bi zzb = new C1969bi(0);

    public static synchronized Uri zza(String str) {
        synchronized (zzlg.class) {
            C1969bi c1969bi = zzb;
            Uri uri = (Uri) c1969bi.get("com.google.android.gms.measurement");
            if (uri != null) {
                return uri;
            }
            Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
            c1969bi.put("com.google.android.gms.measurement", parse);
            return parse;
        }
    }

    public static String zzb(Context context, String str, boolean z) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(str));
        }
        String packageName = context.getPackageName();
        return GD0.m2530l(str, "#", new StringBuilder(str.length() + 1 + String.valueOf(packageName).length()), packageName);
    }
}
