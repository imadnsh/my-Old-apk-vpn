package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbiw;
import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdzm implements zzdhi, zzdfq, zzdef, zzdew, com.google.android.gms.ads.internal.client.zza, zzdjt {
    private final zzbiq zza;
    private boolean zzb = false;

    public zzdzm(zzbiq zzbiqVar, zzfjl zzfjlVar) {
        this.zza = zzbiqVar;
        zzbiqVar.zzc(2);
        if (zzfjlVar != null) {
            zzbiqVar.zzc(1101);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        if (this.zzb) {
            this.zza.zzc(8);
        } else {
            this.zza.zzc(7);
            this.zzb = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.zza.zzc(101);
                break;
            case 2:
                this.zza.zzc(102);
                break;
            case 3:
                this.zza.zzc(5);
                break;
            case 4:
                this.zza.zzc(103);
                break;
            case 5:
                this.zza.zzc(104);
                break;
            case 6:
                this.zza.zzc(105);
                break;
            case 7:
                this.zza.zzc(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE);
                break;
            default:
                this.zza.zzc(4);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(final zzfmb zzfmbVar) {
        this.zza.zzb(new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzl
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzbiw.zza.zzb zzcd = zzaVar.zzY().zzcd();
                zzbiw.zzi.zza zzcd2 = zzaVar.zzY().zzp().zzcd();
                zzcd2.zzd(zzfmb.this.zzb.zzb.zzb);
                zzcd.zzr(zzcd2);
                zzaVar.zzaa(zzcd);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdew
    public final synchronized void zzds() {
        this.zza.zzc(6);
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        this.zza.zzc(3);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzj(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzi
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbiw.zzb.this);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1103);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzk(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzj
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbiw.zzb.this);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1102);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzl(final zzbiw.zzb zzbVar) {
        zzbip zzbipVar = new zzbip() { // from class: com.google.android.gms.internal.ads.zzdzk
            @Override // com.google.android.gms.internal.ads.zzbip
            public final /* synthetic */ void zza(zzbiw.zzt.zza zzaVar) {
                zzaVar.zzar(zzbiw.zzb.this);
            }
        };
        zzbiq zzbiqVar = this.zza;
        zzbiqVar.zzb(zzbipVar);
        zzbiqVar.zzc(1104);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzm(boolean z) {
        this.zza.zzc(true != z ? 1106 : 1105);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzn(boolean z) {
        this.zza.zzc(true != z ? 1108 : 1107);
    }

    @Override // com.google.android.gms.internal.ads.zzdjt
    public final void zzo() {
        this.zza.zzc(1109);
    }
}
