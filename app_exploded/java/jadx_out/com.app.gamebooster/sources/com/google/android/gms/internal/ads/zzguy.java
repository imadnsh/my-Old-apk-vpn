package com.google.android.gms.internal.ads;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.IllegalFormatException;
import java.util.Locale;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzguy {
    private final String zza;

    public zzguy(String str) {
        int myUid = Process.myUid();
        int myPid = Process.myPid();
        StringBuilder sb = new StringBuilder(String.valueOf(myUid).length() + 15 + String.valueOf(myPid).length() + 2);
        AbstractC13186t92.m34598p(myUid, myPid, "UID: [", "]  PID: [", sb);
        sb.append("] ");
        this.zza = sb.toString().concat(str);
    }

    private static String zze(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                AbstractC6925S.m30752i("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e);
                String join = TextUtils.join(", ", objArr);
                int length = String.valueOf(str2).length();
                str2 = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(join).length() + length + 2 + 1), str2, " [", join, C5126m4.j.f36039e);
            }
        }
        return GD0.m2530l(str, " : ", new StringBuilder(str.length() + 3 + String.valueOf(str2).length()), str2);
    }

    public final int zza(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", zze(this.zza, str, objArr));
        }
        return 0;
    }

    public final int zzb(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return AbstractC6925S.m30769z("PlayCore", zze(this.zza, str, objArr));
        }
        return 0;
    }

    public final int zzc(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return AbstractC6925S.m30751h("PlayCore", zze(this.zza, str, objArr));
        }
        return 0;
    }

    public final int zzd(Throwable th, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return AbstractC6925S.m30752i("PlayCore", zze(this.zza, str, objArr), th);
        }
        return 0;
    }
}
