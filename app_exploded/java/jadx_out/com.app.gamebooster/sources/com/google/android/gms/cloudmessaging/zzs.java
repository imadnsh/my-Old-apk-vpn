package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
abstract class zzs {
    final int zza;
    final TaskCompletionSource zzb = new TaskCompletionSource();
    final int zzc;
    final Bundle zzd;

    public zzs(int i, int i2, Bundle bundle) {
        this.zza = i;
        this.zzc = i2;
        this.zzd = bundle;
    }

    public final String toString() {
        int i = this.zzc;
        int length = String.valueOf(i).length();
        int i2 = this.zza;
        int length2 = String.valueOf(i2).length();
        boolean zza = zza();
        StringBuilder sb = new StringBuilder(MA2.m4672u(length, 19, length2, 8, String.valueOf(zza).length()) + 1);
        AbstractC13186t92.m34598p(i, i2, "Request { what=", " id=", sb);
        sb.append(" oneWay=");
        sb.append(zza);
        sb.append("}");
        return sb.toString();
    }

    public abstract boolean zza();

    public abstract void zzb(Bundle bundle);

    public final void zzc(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String zzsVar = toString();
            String valueOf = String.valueOf(obj);
            Log.d("MessengerIpcClient", AbstractC8432xM.m35722h(new StringBuilder(zzsVar.length() + 16 + valueOf.length()), "Finishing ", zzsVar, " with ", valueOf));
        }
        this.zzb.setResult(obj);
    }

    public final void zzd(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String zzsVar = toString();
            String obj = zztVar.toString();
            Log.d("MessengerIpcClient", AbstractC8432xM.m35722h(new StringBuilder(zzsVar.length() + 14 + obj.length()), "Failing ", zzsVar, " with ", obj));
        }
        this.zzb.setException(zztVar);
    }
}
