package com.google.android.gms.internal.ads;

import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.Locale;
import p000.AbstractC0804Lz;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaum {
    public static final String zza = "Volley";
    public static final boolean zzb = Log.isLoggable(zza, 2);
    private static final String zzc = zzaum.class.getName();

    public static void zza(String str, Object... objArr) {
        if (zzb) {
            Log.v(zza, zze(str, objArr));
        }
    }

    public static void zzb(String str, Object... objArr) {
        Log.d(zza, zze(str, objArr));
    }

    public static void zzc(String str, Object... objArr) {
        AbstractC6925S.m30751h(zza, zze(str, objArr));
    }

    public static void zzd(Throwable th, String str, Object... objArr) {
        AbstractC6925S.m30752i(zza, zze(str, objArr), th);
    }

    private static String zze(String str, Object... objArr) {
        String str2;
        String format = String.format(Locale.US, str, objArr);
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            if (!stackTrace[i].getClassName().equals(zzc)) {
                String className = stackTrace[i].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                String substring2 = substring.substring(substring.lastIndexOf(36) + 1);
                String methodName = stackTrace[i].getMethodName();
                str2 = GD0.m2530l(substring2, ".", new StringBuilder(MA2.m4657f(1, substring2) + String.valueOf(methodName).length()), methodName);
                break;
            }
            i++;
        }
        Locale locale = Locale.US;
        long id = Thread.currentThread().getId();
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        sb.append(id);
        sb.append("] ");
        sb.append(str2);
        return AbstractC0804Lz.m4595l(": ", format, sb);
    }
}
