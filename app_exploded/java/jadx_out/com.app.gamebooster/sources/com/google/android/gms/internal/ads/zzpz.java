package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import com.ironsource.C5211o4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzpz implements zznu {
    private final zzdp zza;
    private final zzbd zzb;
    private final zzbe zzc;
    private final zzpy zzd;
    private final SparseArray zze;
    private zzeg zzf;
    private zzbb zzg;
    private zzea zzh;
    private boolean zzi;

    public zzpz(zzdp zzdpVar) {
        zzdpVar.getClass();
        this.zza = zzdpVar;
        this.zzf = new zzeg(zzfq.zzf().getThread());
        zzbd zzbdVar = new zzbd();
        this.zzb = zzbdVar;
        this.zzc = new zzbe();
        this.zzd = new zzpy(zzbdVar);
        this.zze = new SparseArray();
    }

    private final zznv zzad(zzxt zzxtVar) {
        this.zzg.getClass();
        zzbf zze = zzxtVar == null ? null : this.zzd.zze(zzxtVar);
        if (zzxtVar != null && zze != null) {
            return zzaa(zze, zze.zzo(zzxtVar.zza, this.zzb).zzc, zzxtVar);
        }
        int zzs = this.zzg.zzs();
        zzbf zzq = this.zzg.zzq();
        if (zzs >= zzq.zza()) {
            zzq = zzbf.zza;
        }
        return zzaa(zzq, zzs, null);
    }

    private final zznv zzae() {
        return zzad(this.zzd.zzb());
    }

    private final zznv zzaf() {
        return zzad(this.zzd.zzc());
    }

    private final zznv zzag(int i, zzxt zzxtVar) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        if (zzxtVar != null) {
            return this.zzd.zze(zzxtVar) != null ? zzad(zzxtVar) : zzaa(zzbf.zza, i, zzxtVar);
        }
        zzbf zzq = zzbbVar.zzq();
        if (i >= zzq.zza()) {
            zzq = zzbf.zza;
        }
        return zzaa(zzq, i, null);
    }

    private final zznv zzah(zzau zzauVar) {
        zzxt zzxtVar;
        return (!(zzauVar instanceof zzjr) || (zzxtVar = ((zzjr) zzauVar).zzh) == null) ? zzZ() : zzad(zzxtVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzA() {
        if (this.zzi) {
            return;
        }
        final zznv zzZ = zzZ();
        this.zzi = true;
        zzY(zzZ, -1, new zzeb(zzZ) { // from class: com.google.android.gms.internal.ads.zzoj
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzB(final int i, final int i2, final boolean z) {
        final zznv zzaf = zzaf();
        zzY(zzaf, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new zzeb(zzaf, i, i2, z) { // from class: com.google.android.gms.internal.ads.zzou
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzC(final zzji zzjiVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1007, new zzeb(zzaf, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzpf
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzD(final String str, final long j, final long j2) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1008, new zzeb(zzaf, str, j2, j) { // from class: com.google.android.gms.internal.ads.zzpp
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzE(final zzv zzvVar, final zzjj zzjjVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1009, new zzeb() { // from class: com.google.android.gms.internal.ads.zzps
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzk(zznv.this, zzvVar, zzjjVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzF(final long j) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1010, new zzeb(zzaf, j) { // from class: com.google.android.gms.internal.ads.zzpt
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzG(final int i, final long j, final long j2) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1011, new zzeb(zzaf, i, j, j2) { // from class: com.google.android.gms.internal.ads.zzpu
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzH(final String str) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1012, new zzeb(zzaf, str) { // from class: com.google.android.gms.internal.ads.zzpv
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzI(final zzji zzjiVar) {
        final zznv zzae = zzae();
        zzY(zzae, C5211o4.f36846i, new zzeb(zzae, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzpw
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzJ(final Exception exc) {
        final zznv zzaf = zzaf();
        zzY(zzaf, C5211o4.f36847j, new zzeb(zzaf, exc) { // from class: com.google.android.gms.internal.ads.zznz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzK(final Exception exc) {
        final zznv zzaf = zzaf();
        zzY(zzaf, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new zzeb(zzaf, exc) { // from class: com.google.android.gms.internal.ads.zzoa
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzL(final zzsg zzsgVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new zzeb(zzaf, zzsgVar) { // from class: com.google.android.gms.internal.ads.zzob
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzM(final zzsg zzsgVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new zzeb(zzaf, zzsgVar) { // from class: com.google.android.gms.internal.ads.zzoc
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzN(final zzji zzjiVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1015, new zzeb(zzaf, zzjiVar) { // from class: com.google.android.gms.internal.ads.zzoe
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzO(final String str, final long j, final long j2) {
        final zznv zzaf = zzaf();
        zzY(zzaf, C5211o4.f36849l, new zzeb(zzaf, str, j2, j) { // from class: com.google.android.gms.internal.ads.zzof
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzP(final zzv zzvVar, final zzjj zzjjVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1017, new zzeb() { // from class: com.google.android.gms.internal.ads.zzog
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzl(zznv.this, zzvVar, zzjjVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzQ(final int i, final long j) {
        final zznv zzae = zzae();
        zzY(zzae, 1018, new zzeb() { // from class: com.google.android.gms.internal.ads.zzoh
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzm(zznv.this, i, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzR(final String str) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 1019, new zzeb(zzaf, str) { // from class: com.google.android.gms.internal.ads.zzoi
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzS(final zzji zzjiVar) {
        final zznv zzae = zzae();
        zzY(zzae, 1020, new zzeb() { // from class: com.google.android.gms.internal.ads.zzok
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdi(zznv.this, zzjiVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzT(final Object obj, final long j) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 26, new zzeb() { // from class: com.google.android.gms.internal.ads.zzol
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj2) {
                ((zznx) obj2).zzo(zznv.this, obj, j);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzU(final long j, final int i) {
        final zznv zzae = zzae();
        zzY(zzae, IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT, new zzeb(zzae, j, i) { // from class: com.google.android.gms.internal.ads.zzom
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzV(final Exception exc) {
        final zznv zzaf = zzaf();
        zzY(zzaf, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new zzeb(zzaf, exc) { // from class: com.google.android.gms.internal.ads.zzon
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzW(final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, new zzeb(zzZ, i) { // from class: com.google.android.gms.internal.ads.zzoo
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    public final void zzX(final int i, final long j, final long j2) {
        final zznv zzad = zzad(this.zzd.zzd());
        zzY(zzad, 1006, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpq
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdh(zznv.this, i, j, j2);
            }
        });
    }

    public final void zzY(zznv zznvVar, int i, zzeb zzebVar) {
        this.zze.put(i, zznvVar);
        zzeg zzegVar = this.zzf;
        zzegVar.zze(i, zzebVar);
        zzegVar.zzf();
    }

    public final zznv zzZ() {
        return zzad(this.zzd.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zza(zzbb zzbbVar, zzay zzayVar) {
    }

    public final zznv zzaa(zzbf zzbfVar, int i, zzxt zzxtVar) {
        zzxt zzxtVar2 = true == zzbfVar.zzg() ? null : zzxtVar;
        long zzb = this.zza.zzb();
        boolean z = zzbfVar.equals(this.zzg.zzq()) && i == this.zzg.zzs();
        long j = 0;
        if (zzxtVar2 == null || !zzxtVar2.zzb()) {
            if (z) {
                j = this.zzg.zzA();
            } else if (!zzbfVar.zzg()) {
                long j2 = zzbfVar.zzb(i, this.zzc, 0L).zzl;
                j = zzfq.zzs(0L);
            }
        } else if (z && this.zzg.zzy() == zzxtVar2.zzb && this.zzg.zzz() == zzxtVar2.zzc) {
            j = this.zzg.zzu();
        }
        return new zznv(zzb, zzbfVar, i, zzxtVar2, j, this.zzg.zzq(), this.zzg.zzs(), this.zzd.zza(), this.zzg.zzu(), this.zzg.zzw());
    }

    public final /* synthetic */ void zzab(zzbb zzbbVar, zznx zznxVar, zzs zzsVar) {
        zznxVar.zzdj(zzbbVar, new zznw(zzsVar, this.zze));
    }

    public final /* synthetic */ void zzac() {
        final zznv zzZ = zzZ();
        zzY(zzZ, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new zzeb(zzZ) { // from class: com.google.android.gms.internal.ads.zzpr
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
        this.zzf.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzai(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final int i2) {
        final zznv zzag = zzag(i, zzxtVar);
        zzY(zzag, 1000, new zzeb(zzag, zzxkVar, zzxpVar, i2) { // from class: com.google.android.gms.internal.ads.zzoq
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzaj(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final zznv zzag = zzag(i, zzxtVar);
        zzY(zzag, 1001, new zzeb(zzag, zzxkVar, zzxpVar) { // from class: com.google.android.gms.internal.ads.zzor
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzak(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final zznv zzag = zzag(i, zzxtVar);
        zzY(zzag, 1002, new zzeb(zzag, zzxkVar, zzxpVar) { // from class: com.google.android.gms.internal.ads.zzos
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzal(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final IOException iOException, final boolean z) {
        final zznv zzag = zzag(i, zzxtVar);
        zzY(zzag, 1003, new zzeb() { // from class: com.google.android.gms.internal.ads.zzot
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzh(zznv.this, zzxkVar, zzxpVar, iOException, z);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzam(int i, zzxt zzxtVar, final zzxp zzxpVar) {
        final zznv zzag = zzag(i, zzxtVar);
        zzY(zzag, 1004, new zzeb() { // from class: com.google.android.gms.internal.ads.zzov
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdg(zznv.this, zzxpVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzb(zzbf zzbfVar, final int i) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        this.zzd.zzg(zzbbVar);
        final zznv zzZ = zzZ();
        zzY(zzZ, 0, new zzeb(zzZ, i) { // from class: com.google.android.gms.internal.ads.zzow
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzc(final zzak zzakVar, final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 1, new zzeb(zzZ, zzakVar, i) { // from class: com.google.android.gms.internal.ads.zzox
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzd(final zzbn zzbnVar) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 2, new zzeb(zzZ, zzbnVar) { // from class: com.google.android.gms.internal.ads.zzoy
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zze(final zzan zzanVar) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 14, new zzeb(zzZ, zzanVar) { // from class: com.google.android.gms.internal.ads.zzpl
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzf(final boolean z) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 3, new zzeb(zzZ, z) { // from class: com.google.android.gms.internal.ads.zzoz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzg(final zzax zzaxVar) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 13, new zzeb(zzZ, zzaxVar) { // from class: com.google.android.gms.internal.ads.zzpa
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzh(final boolean z, final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, -1, new zzeb(zzZ, z, i) { // from class: com.google.android.gms.internal.ads.zzpb
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzi(final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 4, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpc
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zze(zznv.this, i);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzj(final boolean z, final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 5, new zzeb(zzZ, z, i) { // from class: com.google.android.gms.internal.ads.zzpd
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzk(final int i) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 6, new zzeb(zzZ, i) { // from class: com.google.android.gms.internal.ads.zzpe
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzl(final boolean z) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 7, new zzeb(zzZ, z) { // from class: com.google.android.gms.internal.ads.zzpg
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzm(final zzau zzauVar) {
        final zznv zzah = zzah(zzauVar);
        zzY(zzah, 10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzph
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzg(zznv.this, zzauVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzn(final zzau zzauVar) {
        final zznv zzah = zzah(zzauVar);
        zzY(zzah, 10, new zzeb(zzah, zzauVar) { // from class: com.google.android.gms.internal.ads.zzpi
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzo(final zzba zzbaVar, final zzba zzbaVar2, final int i) {
        if (i == 1) {
            this.zzi = false;
            i = 1;
        }
        zzpy zzpyVar = this.zzd;
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        zzpyVar.zzf(zzbbVar);
        final zznv zzZ = zzZ();
        zzY(zzZ, 11, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpj
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                ((zznx) obj).zzdf(zznv.this, zzbaVar, zzbaVar2, i);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzp(final zzav zzavVar) {
        final zznv zzZ = zzZ();
        zzY(zzZ, 12, new zzeb(zzZ, zzavVar) { // from class: com.google.android.gms.internal.ads.zzpk
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzq(final int i) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 21, new zzeb(zzaf, i) { // from class: com.google.android.gms.internal.ads.zzpn
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzr(final float f) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 22, new zzeb(zzaf, f) { // from class: com.google.android.gms.internal.ads.zzod
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzs(final boolean z) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 23, new zzeb(zzaf, z) { // from class: com.google.android.gms.internal.ads.zzpm
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzt(final zzbv zzbvVar) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 25, new zzeb() { // from class: com.google.android.gms.internal.ads.zzpo
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                zznv zznvVar = zznv.this;
                zzbv zzbvVar2 = zzbvVar;
                ((zznx) obj).zzp(zznvVar, zzbvVar2);
                int i = zzbvVar2.zzb;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zzu(final int i, final int i2) {
        final zznv zzaf = zzaf();
        zzY(zzaf, 24, new zzeb(zzaf, i, i2) { // from class: com.google.android.gms.internal.ads.zzop
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzv(zznx zznxVar) {
        this.zzf.zzc(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzw(zznx zznxVar) {
        this.zzf.zzd(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzx(final zzbb zzbbVar, Looper looper) {
        boolean z = true;
        if (this.zzg != null && !this.zzd.zzi().isEmpty()) {
            z = false;
        }
        zzgvz.zzh(z);
        zzbbVar.getClass();
        this.zzg = zzbbVar;
        zzdp zzdpVar = this.zza;
        this.zzh = zzdpVar.zzd(looper, null);
        this.zzf = this.zzf.zza(looper, zzdpVar, new zzec() { // from class: com.google.android.gms.internal.ads.zzpx
            @Override // com.google.android.gms.internal.ads.zzec
            public final /* synthetic */ void zza(Object obj, zzs zzsVar) {
                zzpz.this.zzab(zzbbVar, (zznx) obj, zzsVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzy() {
        zzea zzeaVar = this.zzh;
        zzeaVar.getClass();
        zzeaVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzny
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzpz.this.zzac();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final void zzz(List list, zzxt zzxtVar) {
        zzbb zzbbVar = this.zzg;
        zzbbVar.getClass();
        this.zzd.zzh(list, zzxtVar, zzbbVar);
    }
}
