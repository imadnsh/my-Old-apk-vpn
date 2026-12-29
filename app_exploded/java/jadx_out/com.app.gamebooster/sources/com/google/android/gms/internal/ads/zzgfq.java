package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgfq {
    private final zzgia zza;
    private final zzgix zzb;
    private final zzgrp zzc;
    private final zzgsw zzd;
    private final zzghg zze;
    private final long zzf;
    private final zzioz zzg;
    private final long zzh;
    private final long zzi = System.currentTimeMillis();
    private final boolean zzj;
    private final long zzk;
    private final boolean zzl;

    public zzgfq(zzgia zzgiaVar, zzgix zzgixVar, zzgrp zzgrpVar, zzgsw zzgswVar, zzghg zzghgVar, zzioz zziozVar, zzgfx zzgfxVar) {
        this.zza = zzgiaVar;
        this.zzb = zzgixVar;
        this.zzc = zzgrpVar;
        this.zzd = zzgswVar;
        this.zze = zzghgVar;
        this.zzf = zzgfxVar.zzj();
        this.zzg = zziozVar;
        this.zzh = zzgfxVar.zzi();
        this.zzj = zzgfxVar.zzs();
        this.zzk = zzgfxVar.zzr();
        this.zzl = zzgfxVar.zzy();
    }

    public final ListenableFuture zza() {
        return this.zza.zza();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:3|(10:5|6|(1:8)(1:43)|9|10|11|(1:13)(1:19)|14|15|16))|10|11|(0)(0)|14|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        r0 = r9.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r0 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        r3.zzb(r9);
        r4 = java.lang.Integer.toString(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        if (r8.zzl != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        r9.cancel(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        if (r0 != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        r4 = ((com.google.android.gms.internal.ads.zzgmd) r8.zzg.zzb()).zza(true, r8.zzi);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0092, code lost:
    
        r8.zzd.zzb(56);
        r4 = java.lang.Integer.toString(17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0049, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        java.lang.Thread.currentThread().interrupt();
        r3.zzb(r9);
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0047, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0058, code lost:
    
        r3.zzb(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005b, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044 A[Catch: all -> 0x0047, InterruptedException -> 0x0049, ExecutionException -> 0x004b, TimeoutException -> 0x007a, TryCatch #5 {ExecutionException -> 0x004b, TimeoutException -> 0x007a, blocks: (B:11:0x003f, B:13:0x0044, B:14:0x004f, B:19:0x004d), top: B:10:0x003f, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[Catch: all -> 0x0047, InterruptedException -> 0x0049, ExecutionException -> 0x004b, TimeoutException -> 0x007a, TryCatch #5 {ExecutionException -> 0x004b, TimeoutException -> 0x007a, blocks: (B:11:0x003f, B:13:0x0044, B:14:0x004f, B:19:0x004d), top: B:10:0x003f, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zzb(final android.content.Context r9) {
        /*
            r8 = this;
            boolean r0 = r8.zzj
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L15
            long r3 = r8.zzi
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            long r3 = r8.zzk
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L15
            r0 = r1
            goto L16
        L15:
            r0 = r2
        L16:
            com.google.android.gms.internal.ads.zzgsw r3 = r8.zzd
            boolean r4 = r8.zzl
            r5 = 3
            com.google.android.gms.internal.ads.zzgsu r3 = r3.zza(r5)
            if (r4 == 0) goto L2c
            com.google.android.gms.internal.ads.zzgia r4 = r8.zza
            com.google.common.util.concurrent.ListenableFuture r4 = r4.zzb()
            com.google.common.util.concurrent.ListenableFuture r4 = com.google.android.gms.internal.ads.zzheh.zzq(r4)
            goto L32
        L2c:
            com.google.android.gms.internal.ads.zzgia r4 = r8.zza
            com.google.common.util.concurrent.ListenableFuture r4 = r4.zzb()
        L32:
            com.google.android.gms.internal.ads.zzgfp r6 = new com.google.android.gms.internal.ads.zzgfp
            r6.<init>()
            java.util.concurrent.Executor r9 = com.google.android.gms.internal.ads.zzhey.zza()
            com.google.common.util.concurrent.ListenableFuture r9 = com.google.android.gms.internal.ads.zzheh.zzj(r4, r6, r9)
            r3.zza()     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
            if (r0 == 0) goto L4d
            long r6 = r8.zzh     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
            goto L4f
        L47:
            r9 = move-exception
            goto L58
        L49:
            r9 = move-exception
            goto L5e
        L4b:
            r9 = move-exception
            goto L6b
        L4d:
            long r6 = r8.zzf     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
        L4f:
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
            java.lang.Object r4 = r9.get(r6, r4)     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L47 java.lang.InterruptedException -> L49 java.util.concurrent.ExecutionException -> L4b java.util.concurrent.TimeoutException -> L7a
            goto L9f
        L58:
            r3.zzb(r9)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L5c:
            r9 = move-exception
            goto La8
        L5e:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L5c
            r0.interrupt()     // Catch: java.lang.Throwable -> L5c
            r3.zzb(r9)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = ""
            goto L9f
        L6b:
            java.lang.Throwable r0 = r9.getCause()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L72
            r9 = r0
        L72:
            r3.zzb(r9)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = java.lang.Integer.toString(r5)     // Catch: java.lang.Throwable -> L5c
            goto L9f
        L7a:
            boolean r4 = r8.zzl     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L81
            r9.cancel(r2)     // Catch: java.lang.Throwable -> L5c
        L81:
            if (r0 == 0) goto L92
            com.google.android.gms.internal.ads.zzioz r9 = r8.zzg     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r9 = r9.zzb()     // Catch: java.lang.Throwable -> L5c
            com.google.android.gms.internal.ads.zzgmd r9 = (com.google.android.gms.internal.ads.zzgmd) r9     // Catch: java.lang.Throwable -> L5c
            long r4 = r8.zzi     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = r9.zza(r1, r4)     // Catch: java.lang.Throwable -> L5c
            goto L9f
        L92:
            com.google.android.gms.internal.ads.zzgsw r9 = r8.zzd     // Catch: java.lang.Throwable -> L5c
            r0 = 56
            r9.zzb(r0)     // Catch: java.lang.Throwable -> L5c
            r9 = 17
            java.lang.String r4 = java.lang.Integer.toString(r9)     // Catch: java.lang.Throwable -> L5c
        L9f:
            r3.zzc()
            com.google.android.gms.internal.ads.zzghg r9 = r8.zze
            r9.zzb()
            return r4
        La8:
            r3.zzc()
            com.google.android.gms.internal.ads.zzghg r0 = r8.zze
            r0.zzb()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgfq.zzb(android.content.Context):java.lang.String");
    }

    public final String zzc(final Context context, String str, final View view, final Activity activity) {
        String num;
        zzgsu zza = this.zzd.zza(4);
        final String str2 = null;
        ListenableFuture zzj = zzheh.zzj(this.zzl ? zzheh.zzq(this.zza.zzb()) : this.zza.zzb(), new zzhdo(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgfn
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgfq.this.zzh(this.zzb, null, this.zzc, this.zzd, (Void) obj);
            }
        }, zzhey.zza());
        try {
            try {
                try {
                    try {
                        zza.zza();
                        num = (String) zzj.get(this.zzf, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        zza.zzb(th);
                        throw th;
                    }
                } catch (ExecutionException e) {
                    Throwable th2 = e;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    zza.zzb(th2);
                    num = Integer.toString(3);
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                zza.zzb(e2);
                num = "";
            } catch (TimeoutException unused) {
                if (this.zzl) {
                    zzj.cancel(false);
                }
                this.zzd.zzb(57);
                num = Integer.toString(17);
            }
            zza.zzc();
            this.zze.zzb();
            return num;
        } catch (Throwable th3) {
            zza.zzc();
            this.zze.zzb();
            throw th3;
        }
    }

    public final String zzd(final Context context, final String str, final View view, Activity activity) {
        String num;
        zzgsu zza = this.zzd.zza(5);
        final Activity activity2 = null;
        ListenableFuture zzj = zzheh.zzj(this.zzl ? zzheh.zzq(this.zza.zzb()) : this.zza.zzb(), new zzhdo(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgfo
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgfq.this.zzi(this.zzb, this.zzc, this.zzd, null, (Void) obj);
            }
        }, zzhey.zza());
        try {
            try {
                try {
                    try {
                        zza.zza();
                        num = (String) zzj.get(this.zzf, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        zza.zzb(th);
                        throw th;
                    }
                } catch (ExecutionException e) {
                    Throwable th2 = e;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    zza.zzb(th2);
                    num = Integer.toString(3);
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                zza.zzb(e2);
                num = "";
            } catch (TimeoutException unused) {
                if (this.zzl) {
                    zzj.cancel(false);
                }
                this.zzd.zzb(58);
                num = Integer.toString(17);
            }
            zza.zzc();
            this.zze.zzb();
            return num;
        } catch (Throwable th3) {
            zza.zzc();
            this.zze.zzb();
            throw th3;
        }
    }

    public final void zze(List list) {
        this.zzc.zza(list);
    }

    public final void zzf(InputEvent inputEvent) {
        this.zzb.zze(inputEvent);
    }

    public final /* synthetic */ ListenableFuture zzg(Context context, Void r2) {
        return this.zzb.zzb(context);
    }

    public final /* synthetic */ ListenableFuture zzh(Context context, String str, View view, Activity activity, Void r5) {
        return this.zzb.zzc(context, null, view, activity);
    }

    public final /* synthetic */ ListenableFuture zzi(Context context, String str, View view, Activity activity, Void r5) {
        return this.zzb.zzd(context, str, view, null);
    }

    public final int zzj() {
        return this.zzb.zzh();
    }
}
