package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgot implements zzgoh {
    private final zzgbr zza;
    private final zzgqh zzb;
    private final zzgri zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;
    private final Executor zzf;
    private final boolean zzg;
    private final AtomicReference zzh = new AtomicReference("2.960507516.-1");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.concurrent.Executor] */
    public zzgot(zzgbr zzgbrVar, zzgqh zzgqhVar, zzgri zzgriVar, zzgsw zzgswVar, ExecutorService executorService, zzgfx zzgfxVar) {
        this.zza = zzgbrVar;
        this.zzb = zzgqhVar;
        this.zzc = zzgriVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
        boolean zzx = zzgfxVar.zzx();
        this.zzg = zzx;
        this.zzf = zzx ? zzhey.zzb(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final String zza() {
        return (String) this.zzh.get();
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzb() {
        return (zzhdy) zzheh.zzk((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk((zzhdy) zzheh.zzg(zzhdy.zzw(this.zzb.zzb()), Throwable.class, zzgos.zza, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgoj
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgot.this.zzh((zzgil) obj);
                return new Boolean(true);
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgok
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgot.this.zzi((Boolean) obj);
            }
        }, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgol
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgot.this.zzj((zzgbh) obj);
                return new Boolean(true);
            }
        }, zzhey.zza()), zzgom.zza, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzc(final Context context) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgon
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgot.this.zzk(context);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzd(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzheh.zzd(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgoo
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgot.this.zzl(this.zzb, null, this.zzc, this.zzd);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zze(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzheh.zzd(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgop
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgot.this.zzm(this.zzb, this.zzc, this.zzd, null);
            }
        }, this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final void zzf(InputEvent inputEvent) {
        final zzgaa zzb = this.zza.zzb();
        if (zzb == null) {
            this.zzd.zzb(15004);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.zzg) {
                final MotionEvent obtain = MotionEvent.obtain((MotionEvent) inputEvent);
                this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgoq
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzgot.this.zzn(zzb, obtain);
                    }
                });
            } else {
                try {
                    zzb.zzd(null, (MotionEvent) inputEvent);
                } catch (zzgbq e) {
                    this.zzd.zzd(15005, e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final int zzg() {
        return 3;
    }

    public final /* synthetic */ boolean zzh(zzgil zzgilVar) {
        if (this.zzc.zzb(zzgilVar) && zzgilVar != null) {
            return true;
        }
        this.zzd.zzb(15003);
        throw new zzgoi(1);
    }

    public final /* synthetic */ ListenableFuture zzi(Boolean bool) {
        return this.zzb.zze();
    }

    public final /* synthetic */ boolean zzj(final zzgbh zzgbhVar) {
        if (zzgbhVar == null) {
            throw new zzgoi(3);
        }
        File zzb = zzgbhVar.zzb();
        if (Build.VERSION.SDK_INT >= 34) {
            zzb.setReadOnly();
        }
        this.zzd.zzf(15002, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgor
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgot.this.zzo(zzgbhVar);
            }
        });
        return true;
    }

    public final /* synthetic */ String zzk(Context context) {
        zzgaa zzb = this.zza.zzb();
        if (zzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String zza = zzb.zza(context, null);
        if (zza != null) {
            return zza;
        }
        this.zzd.zzb(15006);
        return "";
    }

    public final /* synthetic */ String zzl(Context context, String str, View view, Activity activity) {
        zzgaa zzb = this.zza.zzb();
        if (zzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String zzb2 = zzb.zzb(context, null, view, activity);
        if (zzb2 != null) {
            return zzb2;
        }
        this.zzd.zzb(15007);
        return "";
    }

    public final /* synthetic */ String zzm(Context context, String str, View view, Activity activity) {
        zzgaa zzb = this.zza.zzb();
        if (zzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String zzc = zzb.zzc(context, null, str, view, null);
        if (zzc != null) {
            return zzc;
        }
        this.zzd.zzb(15008);
        return "";
    }

    public final /* synthetic */ void zzn(zzgaa zzgaaVar, MotionEvent motionEvent) {
        try {
            try {
                zzgaaVar.zzd(null, motionEvent);
            } catch (zzgbq e) {
                this.zzd.zzd(15005, e);
            }
        } finally {
            motionEvent.recycle();
        }
    }

    public final /* synthetic */ void zzo(zzgbh zzgbhVar) {
        if (!this.zza.zza(zzgbhVar)) {
            throw new zzgoi(2);
        }
        this.zzh.set("2.960507516.".concat(String.valueOf(zzgbhVar.zza().zza())));
    }
}
