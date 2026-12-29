package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p000.AbstractC12315ns0;
import p000.AbstractC12931rf0;
import p000.AbstractC1676ZI;
import p000.AbstractC8814Da0;
import p000.AbstractRunnableC0805M;
import p000.C0738L;
import p000.C10522cs0;
import p000.C6602g2;
import p000.C8928Fc0;
import p000.H02;
import p000.HP0;
import p000.InterfaceC0245Di;
import p000.InterfaceC11861l32;
import p000.InterfaceC8824De0;
import p000.T11;
import p000.V11;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzrf {
    private static final Object zza = new Object();
    private static final Object zzb = new Object();
    private final Context zzc;
    private final InterfaceC11861l32 zzd;
    private final InterfaceC11861l32 zze;
    private final InterfaceC11861l32 zzf;
    private final InterfaceC11861l32 zzg;
    private final InterfaceC11861l32 zzh;
    private final Uri zzi;
    private volatile zzni zzj;
    private final Uri zzk;
    private volatile zznk zzl;

    public zzrf(Context context, final InterfaceC11861l32 interfaceC11861l32, InterfaceC11861l32 interfaceC11861l322, InterfaceC11861l32 interfaceC11861l323) {
        this.zzc = context;
        this.zze = interfaceC11861l32;
        this.zzd = interfaceC11861l323;
        this.zzf = interfaceC11861l322;
        zzrz zza2 = zzsa.zza(context);
        zza2.zzb("phenotype_storage_info");
        zza2.zzc("storage-info.pb");
        this.zzi = zza2.zzd();
        zzrz zza3 = zzsa.zza(context);
        zza3.zzb("phenotype_storage_info");
        zza3.zzc("device-encrypted-storage-info.pb");
        if (zzky.zza()) {
            zza3.zza();
        }
        this.zzk = zza3.zzd();
        this.zzg = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzre
            @Override // p000.InterfaceC11861l32
            public final /* synthetic */ Object get() {
                return zzrf.this.zzd();
            }
        });
        this.zzh = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzqy
            @Override // p000.InterfaceC11861l32
            public final Object get() {
                HP0 hp0 = (HP0) InterfaceC11861l32.this.get();
                hp0.getClass();
                zzrd zzrdVar = zzrd.zza;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Ye2 ye2 = new Ye2(zzrdVar);
                return new T11(ye2, ((V11) hp0).f15955b.schedule(ye2, 10000L, timeUnit));
            }
        });
    }

    private final zzni zzg() {
        zzni zzniVar;
        zzni zzniVar2 = this.zzj;
        if (zzniVar2 != null) {
            return zzniVar2;
        }
        synchronized (zza) {
            try {
                zzniVar = this.zzj;
                if (zzniVar == null) {
                    zzniVar = zzni.zzp();
                    if (zzky.zzc(this.zzc)) {
                        zzss zzb2 = zzss.zzb(zzniVar);
                        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                        try {
                            try {
                                zzni zzniVar3 = (zzni) ((zzru) this.zzf.get()).zza(this.zzi, zzb2);
                                StrictMode.setThreadPolicy(threadPolicy);
                                zzniVar = zzniVar3;
                            } finally {
                                StrictMode.setThreadPolicy(threadPolicy);
                            }
                        } catch (IOException unused) {
                        }
                        this.zzj = zzniVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzniVar;
    }

    public final ListenableFuture zza() {
        if (!zzky.zzb(this.zzc)) {
            if (TimeUnit.HOURS.toMillis(24L) + zzg().zze() < System.currentTimeMillis()) {
                HP0 hp0 = (HP0) this.zze.get();
                hp0.getClass();
                ListenableFuture m33870e = AbstractC12931rf0.m33870e((ListenableFuture) this.zzh.get());
                int i = AbstractC8814Da0.f2763a;
                return AbstractC12931rf0.m33872g(m33870e instanceof AbstractC8814Da0 ? (AbstractC8814Da0) m33870e : new C8928Fc0(m33870e), new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzrc
                    @Override // p000.InterfaceC0245Di
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zzrf.this.zzf((Void) obj);
                    }
                }, hp0);
            }
        }
        return C10522cs0.f42856b;
    }

    public final boolean zzb(boolean z, zzabz zzabzVar) {
        zzni zzg = zzg();
        return zzg.zzc() && zzg.zzi().contains(zzabzVar);
    }

    public final zzqn zzc(boolean z) {
        zzni zzg = zzg();
        return new zzqn(zzg.zzc(), AbstractC12315ns0.m32843q(zzg.zzi()), zzg.zzb(), zzg.zzd(), (zzg.zzj() && zzg.zzk().zzb() == ((long) Build.VERSION.SDK_INT)) ? zzg.zzk().zza() : "", AbstractC12315ns0.m32843q(zzg.zzf()), AbstractC12315ns0.m32843q(zzg.zzh()), zzg.zza(), zzg.zzm(), zzg.zzl(), zzg.zzn());
    }

    public final ListenableFuture zzd() {
        HP0 hp0 = (HP0) this.zze.get();
        hp0.getClass();
        zzmj zzmjVar = (zzmj) this.zzd.get();
        zzmjVar.getClass();
        ListenableFuture zzd = zzmjVar.zzd();
        int i = AbstractC8814Da0.f2763a;
        AbstractC8814Da0 c8928Fc0 = zzd instanceof AbstractC8814Da0 ? (AbstractC8814Da0) zzd : new C8928Fc0(zzd);
        zzqz zzqzVar = zzqz.zza;
        c8928Fc0.getClass();
        int i2 = AbstractRunnableC0805M.f9092e;
        C0738L c0738l = new C0738L(c8928Fc0, zzmk.class, zzqzVar);
        c8928Fc0.addListener(c0738l, H02.m2918S(hp0, c0738l));
        final C6602g2 m33871f = AbstractC12931rf0.m33871f(c0738l, new InterfaceC8824De0() { // from class: com.google.android.gms.internal.measurement.zzra
            @Override // p000.InterfaceC8824De0
            public final /* synthetic */ Object apply(Object obj) {
                zzrf.this.zze((zzno) obj);
                return null;
            }
        }, hp0);
        m33871f.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzrb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    AbstractC12931rf0.m33867b(ListenableFuture.this);
                } catch (Exception e) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e);
                    }
                }
            }
        }, hp0);
        return m33871f;
    }

    public final /* synthetic */ Void zze(zzno zznoVar) {
        zzse zzseVar = new zzse();
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
        try {
            try {
                synchronized (zza) {
                    zzru zzruVar = (zzru) this.zzf.get();
                    Uri uri = this.zzi;
                    zzsv zzb2 = zzsv.zzb(zznoVar.zza());
                    zzb2.zzc(zzseVar);
                    zzruVar.zza(uri, zzb2);
                    this.zzj = zznoVar.zza();
                }
                synchronized (zzb) {
                    zzru zzruVar2 = (zzru) this.zzf.get();
                    Uri uri2 = this.zzk;
                    zzsv zzb3 = zzsv.zzb(zznoVar.zzb());
                    zzb3.zzc(zzseVar);
                    zzruVar2.zza(uri2, zzb3);
                    this.zzl = zznoVar.zzb();
                }
                StrictMode.setThreadPolicy(threadPolicy);
                return null;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th;
        }
    }

    public final /* synthetic */ ListenableFuture zzf(Void r1) {
        return AbstractC12931rf0.m33870e((ListenableFuture) this.zzg.get());
    }
}
