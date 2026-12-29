package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.mediationsdk.C5142d;
import com.vungle.ads.internal.task.C6282f;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgpi implements zzgoh {
    private final zzgin zza;
    private final zzgri zzb;
    private final zzgqp zzc;
    private final ExecutorService zzd;
    private final Executor zze;
    private final zzgrp zzf;
    private final zzgsw zzg;
    private final Object zzh = new Object();
    private final String zzi;
    private final long zzj;
    private final long zzk;
    private final boolean zzl;
    private final boolean zzm;
    private final boolean zzn;
    private zzgph zzo;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.concurrent.Executor] */
    public zzgpi(zzgin zzginVar, zzipu zzipuVar, zzgri zzgriVar, zzgqp zzgqpVar, zzgrp zzgrpVar, zzgsw zzgswVar, zzgfx zzgfxVar, ExecutorService executorService) {
        this.zza = zzginVar;
        this.zzb = zzgriVar;
        this.zzc = zzgqpVar;
        this.zzd = executorService;
        this.zzf = zzgrpVar;
        this.zzg = zzgswVar;
        this.zzi = zzgfxVar.zzd();
        this.zzj = zzgfxVar.zzm();
        this.zzk = zzgfxVar.zzl();
        this.zzl = zzgfxVar.zzb();
        this.zzm = zzgfxVar.zzc();
        boolean zzx = zzgfxVar.zzx();
        this.zzn = zzx;
        this.zze = zzx ? zzhey.zzb(executorService) : executorService;
    }

    private final void zzt(InputEvent inputEvent) {
        try {
            synchronized (this.zzh) {
                try {
                    zzgph zzgphVar = this.zzo;
                    if (zzgphVar != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("evt", inputEvent);
                        zzgphVar.zzc(hashMap);
                    } else {
                        this.zzg.zzb(20105);
                    }
                } finally {
                }
            }
        } catch (zzavs | zzavw e) {
            this.zzg.zzd(20104, e);
        }
    }

    private final ListenableFuture zzu() {
        return zzheh.zzk(this.zzc.zzf(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpd
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgpi.this.zzp((byte[]) obj);
                return null;
            }
        }, zzhey.zza());
    }

    private final void zzv(zzavu zzavuVar, byte[] bArr, boolean z) {
        zzgsu zza = this.zzg.zza(20102);
        try {
            try {
                zza.zza();
                synchronized (this.zzh) {
                    this.zzo = zzgph.zza(zzavuVar, bArr, z);
                }
                zza.zzc();
            } catch (zzavs e) {
                e = e;
                zza.zzb(e);
                throw new zzgoi(2, e);
            } catch (zzavw e2) {
                e = e2;
                zza.zzb(e);
                throw new zzgoi(2, e);
            } catch (Throwable th) {
                zza.zzb(th);
                throw th;
            }
        } catch (Throwable th2) {
            zza.zzc();
            throw th2;
        }
    }

    private final String zzw(Map map) throws zzavw, zzavs {
        String zzb;
        zzgsw zzgswVar = this.zzg;
        try {
            zzgswVar.zza(20110).zza();
            synchronized (this.zzh) {
                try {
                    zzgph zzgphVar = this.zzo;
                    if (zzgphVar == null) {
                        zzgswVar.zzb(20109);
                        zzb = "";
                    } else {
                        zzb = zzgphVar.zzb(map);
                    }
                } finally {
                }
            }
            return zzb;
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final String zza() {
        synchronized (this.zzh) {
            try {
                zzgph zzgphVar = this.zzo;
                if (zzgphVar == null) {
                    return "3.960507516.-1";
                }
                return zzgphVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzb() {
        if (this.zzm) {
            return zzu();
        }
        zzhdy zzw = zzhdy.zzw(this.zzc.zzb());
        ExecutorService executorService = this.zzd;
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzw, Throwable.class, zzgpg.zza, executorService), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgov
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgpi.this.zzi((zzgil) obj);
            }
        }, executorService), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgox
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgpi.this.zzj((Throwable) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzc(final Context context) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgoy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgpi.this.zzk(context);
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zzd(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzheh.zzd(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgoz
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgpi.this.zzl(this.zzb, null, this.zzc, this.zzd);
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final ListenableFuture zze(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzheh.zzd(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgpa
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgpi.this.zzm(this.zzb, this.zzc, this.zzd, null);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final void zzf(final InputEvent inputEvent) {
        if (!this.zzn) {
            zzt(inputEvent);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
        }
        this.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgpb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgpi.this.zzn(inputEvent);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final int zzg() {
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgpi.zzh(java.util.Map):void");
    }

    public final /* synthetic */ ListenableFuture zzi(zzgil zzgilVar) {
        if (zzgilVar != null) {
            this.zza.zzd(zzgilVar.zzd());
        }
        if (this.zzb.zzb(zzgilVar)) {
            return zzheh.zzk(this.zzc.zze(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpc
                @Override // com.google.android.gms.internal.ads.zzgvq
                public final /* synthetic */ Object apply(Object obj) {
                    zzgpi.this.zzo((byte[]) obj);
                    return null;
                }
            }, zzhey.zza());
        }
        this.zzg.zzb(20103);
        throw new zzgoi(1);
    }

    public final /* synthetic */ ListenableFuture zzj(Throwable th) {
        return this.zzl ? zzu() : zzheh.zzc(th);
    }

    public final /* synthetic */ String zzk(final Context context) {
        final HashMap hashMap = new HashMap();
        this.zzg.zzf(20106, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgpe
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgpi.this.zzq(hashMap, context);
            }
        });
        String zzw = zzw(hashMap);
        hashMap.clear();
        return zzw;
    }

    public final /* synthetic */ String zzl(final Context context, String str, final View view, final Activity activity) {
        final HashMap hashMap = new HashMap();
        final String str2 = null;
        this.zzg.zzf(20106, new Runnable(hashMap, context, view, activity, str2) { // from class: com.google.android.gms.internal.ads.zzgpf
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ Activity zze;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgpi.this.zzr(this.zzb, this.zzc, this.zzd, this.zze, null);
            }
        });
        String zzw = zzw(hashMap);
        hashMap.clear();
        return zzw;
    }

    public final /* synthetic */ String zzm(final Context context, final String str, final View view, Activity activity) {
        final HashMap hashMap = new HashMap();
        final Activity activity2 = null;
        this.zzg.zzf(20106, new Runnable(hashMap, context, view, activity2, str) { // from class: com.google.android.gms.internal.ads.zzgow
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ String zze;

            {
                this.zze = str;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgpi.this.zzs(this.zzb, this.zzc, this.zzd, null, this.zze);
            }
        });
        String zzw = zzw(hashMap);
        hashMap.clear();
        return zzw;
    }

    public final /* synthetic */ void zzn(InputEvent inputEvent) {
        try {
            zzt(inputEvent);
            if (inputEvent instanceof MotionEvent) {
                ((MotionEvent) inputEvent).recycle();
            }
        } catch (Throwable th) {
            if (inputEvent instanceof MotionEvent) {
                ((MotionEvent) inputEvent).recycle();
            }
            throw th;
        }
    }

    public final /* synthetic */ Void zzo(byte[] bArr) {
        zzv(zzgpl.zzc(), bArr, false);
        return null;
    }

    public final /* synthetic */ Void zzp(byte[] bArr) {
        zzv(zzgpl.zzc(), bArr, true);
        return null;
    }

    public final /* synthetic */ void zzq(Map map, Context context) {
        map.putAll(this.zzf.zzb());
        zzh(map);
        map.put(C6282f.f42590e, "q");
        map.put(C5142d.f36183E, context);
    }

    public final /* synthetic */ void zzr(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzf.zzc(context, view));
        zzh(map);
        map.put(C6282f.f42590e, "v");
        map.put(C5142d.f36183E, context);
        map.put(AdaptyUiEventListener.VIEW, view);
        map.put("act", activity);
        map.put("bds", null);
    }

    public final /* synthetic */ void zzs(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzf.zzd());
        zzh(map);
        map.put(C6282f.f42590e, "c");
        map.put(C5142d.f36183E, context);
        map.put(AdaptyUiEventListener.VIEW, view);
        map.put("act", null);
        map.put("bds", str);
    }
}
