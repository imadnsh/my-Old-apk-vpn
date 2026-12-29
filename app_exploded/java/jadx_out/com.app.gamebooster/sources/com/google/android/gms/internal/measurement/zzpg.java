package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import com.google.common.util.concurrent.ListenableFuture;
import io.sentry.android.core.AbstractC6925S;
import p000.AbstractC12931rf0;
import p000.AbstractC13426uh0;
import p000.AbstractC13622vs0;
import p000.C10522cs0;
import p000.C12059mG1;
import p000.GD0;
import p000.InterfaceC0245Di;
import p000.V11;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzpg {
    static final zzon zza;
    public static final /* synthetic */ int zzb = 0;
    private static final zzpe zzc = new zzpe(null);
    private volatile zzqs zzd;
    private final zzlk zze;
    private final String zzf;
    private final String zzg;
    private final boolean zzh;
    private final AbstractC13622vs0 zzi;
    private final zzps zzj;
    private final zzqt zzk;

    static {
        zzox zzoxVar = zzox.zza;
        int i = AbstractC13622vs0.f59376c;
        zza = new zzon(zzoxVar, false, false, false, false, C12059mG1.f52299j);
    }

    public /* synthetic */ zzpg(zzlk zzlkVar, zzon zzonVar, String str, byte[] bArr) {
        this.zze = zzlkVar;
        String zza2 = zzonVar.zza(zzlkVar.zzc());
        this.zzf = zza2;
        this.zzg = "";
        this.zzh = zzonVar.zzb();
        this.zzi = zzonVar.zzc();
        this.zzd = null;
        this.zzj = new zzps();
        this.zzk = new zzqt(zzlkVar, zza2, "", false);
    }

    public static zzpe zzd() {
        return zzc;
    }

    private final zzqs zzq() {
        zzqs zzqsVar;
        zzqs zzqsVar2 = this.zzd;
        if (zzqsVar2 != null) {
            return zzqsVar2;
        }
        synchronized (this) {
            try {
                zzqsVar = this.zzd;
                if (zzqsVar == null) {
                    StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        zzqs zza2 = this.zzk.zza();
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        if (!zza2.zzk()) {
                            zzlk zzlkVar = this.zze;
                            zzlkVar.zzd().zza();
                            if (this.zzh || this.zzk.zzb() || !zza2.zzd().isEmpty()) {
                                ((V11) zzlkVar.zzg()).execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzoy
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        zzpg.this.zzf();
                                    }
                                });
                                zzlkVar.zzk().zza(zza2.zze(), this.zzi, this.zzf);
                                if (!this.zzg.equals("")) {
                                    ((V11) zzlkVar.zzg()).execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzoq
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            zzpg.this.zzh();
                                        }
                                    });
                                }
                                if (this.zzk.zzb()) {
                                    ((V11) zzlkVar.zzg()).execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzor
                                        @Override // java.lang.Runnable
                                        public final /* synthetic */ void run() {
                                            zzpg.this.zzi();
                                        }
                                    });
                                }
                            } else {
                                ((V11) zzlkVar.zzg()).execute(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzop
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        zzpg.this.zzg();
                                    }
                                });
                                zzqsVar = zzqs.zzb(zzqv.zzi(), zza2);
                                if (this.zzh || !zzqsVar.zzj()) {
                                    this.zzd = zzqsVar;
                                }
                            }
                        }
                        zzqsVar = zza2;
                        if (this.zzh) {
                        }
                        this.zzd = zzqsVar;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zzqsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzr, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void zzg() {
        final zzqt zzqtVar = this.zzk;
        final ListenableFuture zzd = zzqtVar.zzd(this.zzg);
        InterfaceC0245Di interfaceC0245Di = new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzpf
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzqt.this.zzc((zzqv) obj);
            }
        };
        zzlk zzlkVar = this.zze;
        AbstractC12931rf0.m33872g(zzd, interfaceC0245Di, zzlkVar.zzg()).addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzov
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzpg.this.zzm(zzd);
            }
        }, zzlkVar.zzg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[Catch: CancellationException -> 0x001d, ExecutionException -> 0x001f, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x001d, ExecutionException -> 0x001f, blocks: (B:2:0x0000, B:4:0x0018, B:7:0x002a, B:9:0x003b, B:11:0x0043, B:15:0x0051, B:17:0x0055, B:20:0x0021, B:31:0x007e, B:25:0x0024, B:28:0x0029, B:22:0x0049, B:23:0x0050), top: B:1:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[Catch: CancellationException -> 0x001d, ExecutionException -> 0x001f, TryCatch #3 {CancellationException -> 0x001d, ExecutionException -> 0x001f, blocks: (B:2:0x0000, B:4:0x0018, B:7:0x002a, B:9:0x003b, B:11:0x0043, B:15:0x0051, B:17:0x0055, B:20:0x0021, B:31:0x007e, B:25:0x0024, B:28:0x0029, B:22:0x0049, B:23:0x0050), top: B:1:0x0000, inners: #1 }] */
    /* renamed from: zzs, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzm(com.google.common.util.concurrent.ListenableFuture r5) {
        /*
            r4 = this;
            java.lang.Object r5 = p000.AbstractC12931rf0.m33867b(r5)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.android.gms.internal.measurement.zzqv r5 = (com.google.android.gms.internal.measurement.zzqv) r5     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.android.gms.internal.measurement.zzqr r0 = new com.google.android.gms.internal.measurement.zzqr     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r1 = 6
            r2 = 2
            r0.<init>(r1, r2)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.android.gms.internal.measurement.zzqs r0 = com.google.android.gms.internal.measurement.zzqs.zza(r5, r0)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            boolean r1 = r4.zzh     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r0.getClass()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r1 != 0) goto L21
            com.google.android.gms.internal.measurement.zzqs r2 = r4.zzd     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r2 != 0) goto L2a
            goto L21
        L1d:
            r5 = move-exception
            goto L7f
        L1f:
            r5 = move-exception
            goto L7f
        L21:
            monitor-enter(r4)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r1 != 0) goto L49
            com.google.android.gms.internal.measurement.zzqs r2 = r4.zzd     // Catch: java.lang.Throwable -> L47
            if (r2 != 0) goto L29
            goto L49
        L29:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
        L2a:
            rs0 r1 = r2.zzf()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            rs0 r0 = r0.zzf()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r1.getClass()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            boolean r0 = p000.AbstractC14007yB2.m36041r(r0, r1)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r0 != 0) goto L51
            com.google.android.gms.internal.measurement.zzlk r5 = r4.zze     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.android.gms.internal.measurement.zzqm r5 = r5.zzj()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r5 == 0) goto La5
            r5.zza()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            return
        L47:
            r5 = move-exception
            goto L7d
        L49:
            r4.zzd = r0     // Catch: java.lang.Throwable -> L47
            com.google.android.gms.internal.measurement.zzps r0 = r4.zzj     // Catch: java.lang.Throwable -> L47
            r0.zzb()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
        L51:
            boolean r0 = r4.zzh     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            if (r0 == 0) goto La5
            com.google.android.gms.internal.measurement.zzlk r0 = r4.zze     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.android.gms.internal.measurement.zzmj r1 = r0.zzh()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            java.lang.String r5 = r5.zza()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            com.google.common.util.concurrent.ListenableFuture r5 = r1.zzb(r5)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
            com.google.android.gms.internal.measurement.zzow r2 = new com.google.android.gms.internal.measurement.zzow     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r2.<init>()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            HP0 r0 = r0.zzg()     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            int r3 = p000.AbstractRunnableC0805M.f9092e     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            L r3 = new L     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r3.<init>(r5, r1, r2)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            java.util.concurrent.Executor r0 = p000.H02.m2918S(r0, r3)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            r5.addListener(r3, r0)     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
            return
        L7d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5     // Catch: java.util.concurrent.CancellationException -> L1d java.util.concurrent.ExecutionException -> L1f
        L7f:
            java.lang.Throwable r0 = r5.getCause()
            boolean r0 = r0 instanceof java.lang.SecurityException
            if (r0 != 0) goto La5
            java.lang.String r0 = r4.zzf
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 64
            r2.<init>(r1)
            java.lang.String r1 = "Unable to update local snapshot for "
            java.lang.String r3 = ", may result in stale flags."
            java.lang.String r0 = p000.GD0.m2530l(r1, r0, r2, r3)
            java.lang.String r1 = "FlagStore"
            io.sentry.android.core.AbstractC6925S.m30742A(r1, r0, r5)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzpg.zzm(com.google.common.util.concurrent.ListenableFuture):void");
    }

    public final Object zza(String str, boolean z) {
        return zzq().zzf().get(str);
    }

    public final String zzb() {
        return this.zzf;
    }

    public final zzps zzc() {
        return this.zzj;
    }

    public final ListenableFuture zzf() {
        ListenableFuture zzb2;
        zzqs zzq = zzq();
        String zzd = zzq.zzd();
        zzlk zzlkVar = this.zze;
        zzqn zzc2 = zzlkVar.zzd().zzc(false);
        if (zzc2.zze()) {
            if (AbstractC13426uh0.m34953R(zzd) && !zzc2.zzd()) {
                return C10522cs0.f42856b;
            }
            zzmb zzb3 = zzme.zzb();
            zzb3.zzb(zzq.zzi());
            if (!AbstractC13426uh0.m34953R(zzd)) {
                zzb3.zza(zzd);
            }
            if (zzc2.zzd()) {
                zzb3.zzc(this.zzf);
            }
            zzb2 = zzlkVar.zzh().zzc((zzme) zzb3.zzbd());
        } else {
            if (AbstractC13426uh0.m34953R(zzd)) {
                return C10522cs0.f42856b;
            }
            zzb2 = zzlkVar.zzh().zzb(zzd);
        }
        return AbstractC12931rf0.m33866a(zzb2, zzmk.class, new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzos
            @Override // p000.InterfaceC0245Di
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return zzpg.this.zzj((zzmk) obj);
            }
        }, zzlkVar.zzg());
    }

    public final /* synthetic */ void zzh() {
        zzlk zzlkVar = this.zze;
        final ListenableFuture zza2 = zzpu.zza(zzlkVar, this.zzf, this.zzg);
        zza2.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzot
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzpg.this.zzk(zza2);
            }
        }, zzlkVar.zzg());
    }

    public final /* synthetic */ void zzi() {
        this.zze.zzf().zza(zzabz.FILE, this.zzh, zzou.zza);
    }

    public final ListenableFuture zzj(zzmk zzmkVar) {
        int zza2 = zzmkVar.zza();
        if ((zza2 == 29501 || zza2 == 29537 || zza2 == 29538 || zza2 == 29539 || zza2 == 29540 || zza2 == 29541 || zza2 == 29542 || zza2 == 29543 || zza2 == 29544) && !this.zzk.zzb()) {
            zzg();
        }
        return C10522cs0.f42856b;
    }

    public final /* synthetic */ void zzk(ListenableFuture listenableFuture) {
        try {
            AbstractC12931rf0.m33867b(listenableFuture);
        } catch (Exception e) {
            String str = this.zzf;
            AbstractC6925S.m30742A("FlagStore", GD0.m2530l("Failed to store account on flag read for: ", str, new StringBuilder(String.valueOf(str).length() + 73), " which may lead to stale flags."), e);
        }
    }

    public final /* synthetic */ Void zzn(Throwable th) {
        AbstractC6925S.m30742A("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(this.zzf)), th);
        return null;
    }

    public final /* synthetic */ boolean zzo() {
        if (!this.zzh) {
            return true;
        }
        zzqs zzqsVar = this.zzd;
        if (zzqsVar == null) {
            return false;
        }
        if (!zzqsVar.zzh() && !zzqsVar.zzg() && !this.zzk.zzb()) {
            return false;
        }
        synchronized (this) {
            try {
                zzqs zzqsVar2 = this.zzd;
                if (zzqsVar2 != null) {
                    if (!zzqsVar2.zzh()) {
                        if (!zzqsVar2.zzg()) {
                            if (this.zzk.zzb()) {
                            }
                        }
                    }
                    this.zzd = null;
                    this.zzj.zzb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public final /* synthetic */ String zzp() {
        return this.zzf;
    }
}
