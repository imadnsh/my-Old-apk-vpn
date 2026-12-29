package com.google.android.gms.common.logging;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import io.sentry.EnumC7361t2;
import io.sentry.EnumC7421x2;
import io.sentry.android.core.AbstractC6925S;
import java.util.Locale;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class Logger {
    private final String zza;
    private final String zzb;
    private final GmsLogger zzc;
    private final int zzd;

    @KeepForSdk
    public Logger(String str, String... strArr) {
        String sb;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.zzb = sb;
        this.zza = str;
        this.zzc = new GmsLogger(str);
        int i = 2;
        while (i <= 7 && !Log.isLoggable(this.zza, i)) {
            i++;
        }
        this.zzd = i;
    }

    @KeepForSdk
    /* renamed from: d */
    public void m16330d(String str, Object... objArr) {
        if (isLoggable(3)) {
            Log.d(this.zza, format(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public void m16331e(String str, Throwable th, Object... objArr) {
        AbstractC6925S.m30752i(this.zza, format(str, objArr), th);
    }

    @KeepForSdk
    public String format(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.zzb.concat(str);
    }

    @KeepForSdk
    public String getTag() {
        return this.zza;
    }

    @KeepForSdk
    /* renamed from: i */
    public void m16333i(String str, Object... objArr) {
        Log.i(this.zza, format(str, objArr));
    }

    @KeepForSdk
    public boolean isLoggable(int i) {
        return this.zzd <= i;
    }

    @KeepForSdk
    /* renamed from: v */
    public void m16334v(String str, Throwable th, Object... objArr) {
        if (isLoggable(2)) {
            Log.v(this.zza, format(str, objArr), th);
        }
    }

    @KeepForSdk
    /* renamed from: w */
    public void m16336w(String str, Object... objArr) {
        AbstractC6925S.m30769z(this.zza, format(str, objArr));
    }

    @KeepForSdk
    public void wtf(String str, Throwable th, Object... objArr) {
        AbstractC6925S.m30743B(this.zza, format(str, objArr), th);
    }

    @KeepForSdk
    /* renamed from: e */
    public void m16332e(String str, Object... objArr) {
        AbstractC6925S.m30751h(this.zza, format(str, objArr));
    }

    @KeepForSdk
    public void wtf(Throwable th) {
        String str = this.zza;
        AbstractC6925S.m30744a(str, EnumC7361t2.ERROR, null, th);
        AbstractC6925S.m30745b(EnumC7421x2.FATAL, null, th);
        Log.wtf(str, th);
    }

    @KeepForSdk
    /* renamed from: v */
    public void m16335v(String str, Object... objArr) {
        if (isLoggable(2)) {
            Log.v(this.zza, format(str, objArr));
        }
    }
}
