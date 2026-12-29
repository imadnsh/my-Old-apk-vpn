package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgpt implements zzgpm {
    private final Context zza;
    private final zzioz zzb;
    private final zzgqg zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;
    private final zzgog zzf;
    private final zzfzx zzg;

    public zzgpt(Context context, zzioz zziozVar, zzgqg zzgqgVar, zzgsw zzgswVar, ExecutorService executorService, zzgog zzgogVar, zzfzx zzfzxVar) {
        this.zza = context;
        this.zzb = zziozVar;
        this.zzc = zzgqgVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
        this.zzf = zzgogVar;
        this.zzg = zzfzxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzgij zzf(int i) {
        zzgii zzd = zzgij.zzd();
        zzd.zzd(i);
        return (zzgij) zzd.zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzgpm
    public final ListenableFuture zza() {
        final zzioz zziozVar = this.zzb;
        Objects.requireNonNull(zziozVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzgpo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzioz.this.zzb();
            }
        };
        ExecutorService executorService = this.zze;
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk(zzhdy.zzw(zzheh.zzd(callable, executorService)), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgps
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzgpt.this.zzb((zzbet) obj);
                return new Integer(0);
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgpp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgpt.this.zzc((Integer) obj);
            }
        }, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpq
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzgpt.this.zzd((zzgil) obj);
            }
        }, executorService), zzgpn.class, zzgpr.zza, zzhey.zza());
        this.zzd.zze(15202, zzhdyVar);
        return zzhdyVar;
    }

    public final /* synthetic */ int zzb(zzbet zzbetVar) {
        if (zzgav.zza(zzbetVar)) {
            return 0;
        }
        this.zzd.zzc(15204, zzbetVar.name());
        throw new zzgpn(null);
    }

    public final /* synthetic */ ListenableFuture zzc(Integer num) {
        return this.zzc.zzb();
    }

    public final /* synthetic */ zzgij zzd(zzgil zzgilVar) {
        String zza = zzgilVar.zza().zza();
        String zzb = zzgilVar.zza().zzb();
        zzgsu zza2 = this.zzd.zza(15203);
        try {
            zza2.zza();
            zzgbm zza3 = zzgag.zza(this.zza, 1, (zzbet) this.zzb.zzb(), zza, zzb, "1", this.zzg);
            zza2.zzc();
            int i = 2;
            if (zza3.zzc == 2) {
                this.zzd.zzb(15208);
                return zzf(4);
            }
            byte[] bArr = zza3.zzb;
            if (bArr == null || bArr.length == 0) {
                this.zzd.zzb(IronSourceConstants.errorCode_destroy);
                return zzf(8);
            }
            try {
                zzbev zze = zzbev.zze(bArr, zzigm.zzc());
                if (zze.zza().zza().isEmpty() || zze.zza().zzb().isEmpty() || zze.zzc().zzA().length == 0) {
                    this.zzd.zzb(15207);
                } else {
                    if (zzgilVar.equals(zzgil.zzi()) || !TextUtils.equals(zzgilVar.zza().zza(), zze.zza().zza()) || !TextUtils.equals(zzgilVar.zza().zzb(), zze.zza().zzb())) {
                        int i2 = zza3.zzc;
                        if (i2 == 4) {
                            if (!this.zzf.zza(zze.zzb().zzA())) {
                                this.zzd.zzb(15206);
                                return zzf(12);
                            }
                            i2 = 4;
                        }
                        zzgii zzd = zzgij.zzd();
                        if (i2 == 2) {
                            i = 4;
                        } else if (i2 != 3) {
                            i = i2 != 4 ? i2 != 6 ? 1 : 5 : 3;
                        }
                        zzd.zzd(i);
                        zzgik zzh = zzgil.zzh();
                        zzh.zza(zze.zza());
                        zzh.zzc((zzbet) this.zzb.zzb());
                        zzd.zza((zzgil) zzh.zzbu());
                        zzd.zzc(zze.zzb());
                        zzd.zzb(zze.zzc());
                        return (zzgij) zzd.zzbu();
                    }
                    this.zzd.zzb(15209);
                }
                return zzf(11);
            } catch (zzihu e) {
                this.zzd.zzd(15205, e);
                return zzf(9);
            } catch (NullPointerException unused) {
                this.zzd.zzb(15210);
                return zzf(10);
            }
        } catch (Throwable th) {
            try {
                zza2.zzb(th);
                throw th;
            } catch (Throwable th2) {
                zza2.zzc();
                throw th2;
            }
        }
    }
}
