package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import p000.AbstractC12970rs0;
import p000.AbstractC9327Mm1;
import p000.C11896lG1;
import p000.C12807qs0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zznd {
    private static final zznd zza = new zznd(zzmw.zzb(), zzmq.zzi());
    private final zzmw zzb;
    private final zzmq zzc;

    private zznd(zzmw zzmwVar, zzmq zzmqVar) {
        zzmwVar.getClass();
        this.zzb = zzmwVar;
        this.zzc = zzmqVar;
    }

    public static zznd zza() {
        return zza;
    }

    public static zznd zzb(zzacv zzacvVar, boolean z) throws IOException {
        zzmw zzmwVar;
        int zzr = zzacvVar.zzr();
        if (zzr > 1) {
            throw new zzaeh(AbstractC9327Mm1.m4813t(new StringBuilder(String.valueOf(zzr).length() + 44), "Unsupported version: ", zzr, ". Current version is: 1"));
        }
        zzacvVar.zzr();
        int zzD = zzacvVar.zzD(zzacvVar.zzp());
        zzmq zzh = zzmq.zzh(zzacvVar, zzadf.zza());
        zzacvVar.zzE(zzD);
        zzmu zza2 = zzmu.zza();
        try {
            if (z) {
                int zzD2 = zzacvVar.zzD(zzacvVar.zzp());
                zzmwVar = (zzmw) zza2.zzc(zzacvVar, zznb.zza);
                if (zzacvVar.zzF() != 0) {
                    throw new zzaeh("Unexpected bytes remaining after FlagsBlob parsing.");
                }
                zzacvVar.zzE(zzD2);
            } else {
                zzmwVar = (zzmw) zza2.zzb(zzacvVar.zzo(), zznc.zza);
            }
            zza2.close();
            return new zznd(zzmwVar, zzh);
        } catch (Throwable th) {
            try {
                zza2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final zzmw zzc() {
        C11896lG1 m33704a;
        zzmq zzmqVar = this.zzc;
        if (zzmqVar.zze() <= 0) {
            return this.zzb;
        }
        zzmw zzmwVar = this.zzb;
        Collection<zzmi> values = zzmqVar.zzf().values();
        if (values == null) {
            m33704a = C11896lG1.f51448g;
        } else {
            C12807qs0 m33975a = AbstractC12970rs0.m33975a();
            for (zzmi zzmiVar : values) {
                int zzq = zzmiVar.zzq();
                int i = zzq - 1;
                if (zzq == 0) {
                    throw null;
                }
                if (i == 0) {
                    m33975a.m33705b(zzmiVar.zza(), Long.valueOf(zzmiVar.zzb()));
                } else if (i == 1) {
                    m33975a.m33705b(zzmiVar.zza(), Boolean.valueOf(zzmiVar.zzc()));
                } else if (i == 2) {
                    m33975a.m33705b(zzmiVar.zza(), Double.valueOf(zzmiVar.zzd()));
                } else if (i == 3) {
                    m33975a.m33705b(zzmiVar.zza(), zzmiVar.zze());
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(zzmiVar.zza())));
                    }
                    m33975a.m33705b(zzmiVar.zza(), zzmiVar.zzf().zzm());
                }
            }
            m33704a = m33975a.m33704a(false);
        }
        return zzmw.zza(zzmwVar, m33704a);
    }

    public final String zzd() {
        return this.zzc.zza();
    }

    public final String zze() {
        return this.zzc.zzc();
    }

    public final long zzf() {
        return this.zzc.zzd();
    }

    public final zzacr zzg() {
        return this.zzc.zzb();
    }

    public final Map zzh() {
        zzmq zzmqVar = this.zzc;
        if (zzmqVar.zze() == 0) {
            return null;
        }
        return zzmqVar.zzf();
    }

    public final boolean zzi() {
        if (this.zzb.zze().isEmpty()) {
            return zzmq.zzi().equals(this.zzc);
        }
        return false;
    }
}
