package com.google.android.gms.internal.measurement;

import java.util.Map;
import p000.AbstractC12970rs0;
import p000.AbstractC13622vs0;
import p000.C12059mG1;
import p000.C12807qs0;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzqs {
    private final boolean zza = true;
    private final String zzb;
    private final zzacr zzc;
    private final AbstractC12970rs0 zzd;
    private final zzqr zze;

    private zzqs(zznd zzndVar, zzqr zzqrVar) {
        zzndVar.zzi();
        this.zzb = zzndVar.zzd();
        this.zzc = zzndVar.zzg();
        zzndVar.zze();
        zzndVar.zzf();
        Map zzh = zzndVar.zzh();
        if (zzh != null) {
            AbstractC13622vs0.m35233o(zzh.keySet());
        } else {
            int i = AbstractC13622vs0.f59376c;
            Object[] objArr = C12059mG1.f52298i;
        }
        zzmw zzc = zzndVar.zzc();
        int zzf = zzc.zzf() + 3;
        Cg2.m1353y(zzf, "expectedSize");
        C12807qs0 c12807qs0 = new C12807qs0(zzf);
        zzc.zzc(c12807qs0);
        c12807qs0.m33705b("__phenotype_server_token", zzndVar.zze());
        c12807qs0.m33705b("__phenotype_snapshot_token", zzndVar.zzd());
        c12807qs0.m33705b("__phenotype_configuration_version", Long.valueOf(zzndVar.zzf()));
        this.zzd = c12807qs0.m33704a(false);
        this.zze = zzqrVar;
    }

    public static zzqs zza(zzqv zzqvVar, zzqr zzqrVar) {
        return new zzqs(zzqvVar, zzqrVar);
    }

    public static zzqs zzb(zzqv zzqvVar, zzqs zzqsVar) {
        return new zzqs(zzqvVar, zzqsVar.zze);
    }

    public static zzqs zzc(zznd zzndVar, zzqr zzqrVar) {
        return new zzqs(zzndVar, zzqrVar);
    }

    public final String zzd() {
        return this.zzb;
    }

    public final zzacr zze() {
        return this.zzc;
    }

    public final AbstractC12970rs0 zzf() {
        return this.zzd;
    }

    public final boolean zzg() {
        return this.zze.zzc() == 3;
    }

    public final boolean zzh() {
        return this.zza;
    }

    public final zzmd zzi() {
        return this.zze.zza();
    }

    public final boolean zzj() {
        return this.zze.zzb() == 17;
    }

    public final boolean zzk() {
        int zzb = this.zze.zzb() - 2;
        return zzb == 15 || zzb == 16;
    }

    private zzqs(zzqv zzqvVar, zzqr zzqrVar) {
        zzqv.zzi().equals(zzqvVar);
        this.zzb = zzqvVar.zza();
        this.zzc = zzqvVar.zzb();
        zzqvVar.zzc();
        zzqvVar.zzd();
        int i = AbstractC13622vs0.f59376c;
        Object[] objArr = C12059mG1.f52298i;
        int zzf = zzqvVar.zzf() + 3;
        Cg2.m1353y(zzf, "expectedSize");
        C12807qs0 c12807qs0 = new C12807qs0(zzf);
        for (zzqx zzqxVar : zzqvVar.zze()) {
            int zzp = zzqxVar.zzp();
            int i2 = zzp - 1;
            if (zzp == 0) {
                throw null;
            }
            if (i2 == 0) {
                c12807qs0.m33705b(zzqxVar.zza(), Long.valueOf(zzqxVar.zzb()));
            } else if (i2 == 1) {
                c12807qs0.m33705b(zzqxVar.zza(), Boolean.valueOf(zzqxVar.zzc()));
            } else if (i2 == 2) {
                c12807qs0.m33705b(zzqxVar.zza(), Double.valueOf(zzqxVar.zzd()));
            } else if (i2 == 3) {
                c12807qs0.m33705b(zzqxVar.zza(), zzqxVar.zze());
            } else if (i2 == 4) {
                c12807qs0.m33705b(zzqxVar.zza(), zzqxVar.zzf().zzm());
            }
        }
        c12807qs0.m33705b("__phenotype_server_token", zzqvVar.zzc());
        c12807qs0.m33705b("__phenotype_snapshot_token", zzqvVar.zza());
        c12807qs0.m33705b("__phenotype_configuration_version", Long.valueOf(zzqvVar.zzd()));
        this.zzd = c12807qs0.m33704a(false);
        this.zze = zzqrVar;
    }
}
