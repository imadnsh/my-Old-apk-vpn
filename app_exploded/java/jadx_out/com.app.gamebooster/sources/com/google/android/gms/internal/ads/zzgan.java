package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgan {
    private final Context zza;
    private final Executor zzb;
    private final zzfzx zzc;
    private final zzgam zzd;
    private Task zze;

    public zzgan(Context context, Executor executor, zzfzx zzfzxVar, zzfzz zzfzzVar, zzgaj zzgajVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzfzxVar;
        this.zzd = zzgajVar;
    }

    public static zzgan zza(Context context, Executor executor, zzfzx zzfzxVar, zzfzz zzfzzVar) {
        final zzgan zzganVar = new zzgan(context, executor, zzfzxVar, zzfzzVar, new zzgaj());
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzgal
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgan.this.zzc();
            }
        };
        Executor executor2 = zzganVar.zzb;
        zzganVar.zze = Tasks.call(executor2, callable).addOnFailureListener(executor2, new OnFailureListener() { // from class: com.google.android.gms.internal.ads.zzgak
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final /* synthetic */ void onFailure(Exception exc) {
                zzgan.this.zzd(exc);
            }
        });
        return zzganVar;
    }

    public final zzazk zzb() {
        zzgam zzgamVar = this.zzd;
        Task task = this.zze;
        return !task.isSuccessful() ? zzgamVar.zza() : (zzazk) task.getResult();
    }

    public final /* synthetic */ zzazk zzc() {
        Context context = this.zza;
        return zzgae.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public final /* synthetic */ void zzd(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.zzc.zzc(2025, -1L, exc);
    }
}
