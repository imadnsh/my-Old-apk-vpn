package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import com.google.android.gms.internal.ads.zzbiw;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfnz implements zzfny {
    private final ConcurrentHashMap zza;
    private final zzfof zzb;
    private final zzfob zzc = new zzfob();

    public zzfnz(zzfof zzfofVar) {
        this.zza = new ConcurrentHashMap(zzfofVar.zzd);
        this.zzb = zzfofVar;
    }

    private final void zzf() {
        Parcelable.Creator<zzfof> creator = zzfof.CREATOR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhA)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            zzfof zzfofVar = this.zzb;
            sb.append(zzfofVar.zzb);
            sb.append(" PoolCollection");
            sb.append(this.zzc.zzg());
            int i = 0;
            for (Map.Entry entry : this.zza.entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((zzfoi) entry.getKey()).hashCode());
                sb.append("    ");
                for (int i2 = 0; i2 < ((zzfnx) entry.getValue()).zzc(); i2++) {
                    sb.append("[O]");
                }
                for (int zzc = ((zzfnx) entry.getValue()).zzc(); zzc < zzfofVar.zzd; zzc++) {
                    sb.append("[ ]");
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                sb.append(((zzfnx) entry.getValue()).zzg());
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            while (i < zzfofVar.zzc) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            String sb2 = sb.toString();
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd(sb2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final synchronized zzfoh zza(zzfoi zzfoiVar) {
        zzfoh zzfohVar;
        try {
            zzfnx zzfnxVar = (zzfnx) this.zza.get(zzfoiVar);
            if (zzfnxVar != null) {
                zzfohVar = zzfnxVar.zzb();
                if (zzfohVar == null) {
                    this.zzc.zzb();
                }
                zzfov zzh = zzfnxVar.zzh();
                if (zzfohVar != null) {
                    zzbiw.zzb.zzc zzs = zzbiw.zzb.zzs();
                    zzbiw.zzb.zza.C8619zza zzs2 = zzbiw.zzb.zza.zzs();
                    zzs2.zzc(zzbiw.zzb.zzd.IN_MEMORY);
                    zzbiw.zzb.zze.zza zzq = zzbiw.zzb.zze.zzq();
                    zzq.zzc(zzh.zza);
                    zzq.zzg(zzh.zzb);
                    zzs2.zzh(zzq);
                    zzs.zzh(zzs2);
                    zzfohVar.zza.zza().zzd().zzj(zzs.zzbu());
                }
                zzf();
            } else {
                this.zzc.zza();
                zzf();
                zzfohVar = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzfohVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final synchronized boolean zzb(zzfoi zzfoiVar, zzfoh zzfohVar) {
        boolean zza;
        try {
            ConcurrentHashMap concurrentHashMap = this.zza;
            zzfnx zzfnxVar = (zzfnx) concurrentHashMap.get(zzfoiVar);
            zzfohVar.zzd = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            if (zzfnxVar == null) {
                zzfof zzfofVar = this.zzb;
                zzfnx zzfnxVar2 = new zzfnx(zzfofVar.zzd, zzfofVar.zze * 1000);
                if (concurrentHashMap.size() == zzfofVar.zzc) {
                    int i = zzfofVar.zzg;
                    int i2 = i - 1;
                    zzfoi zzfoiVar2 = null;
                    if (i == 0) {
                        throw null;
                    }
                    long j = Long.MAX_VALUE;
                    if (i2 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry.getValue()).zzd() < j) {
                                j = ((zzfnx) entry.getValue()).zzd();
                                zzfoiVar2 = (zzfoi) entry.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    } else if (i2 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry2.getValue()).zze() < j) {
                                j = ((zzfnx) entry2.getValue()).zze();
                                zzfoiVar2 = (zzfoi) entry2.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    } else if (i2 == 2) {
                        int i3 = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((zzfnx) entry3.getValue()).zzf() < i3) {
                                i3 = ((zzfnx) entry3.getValue()).zzf();
                                zzfoiVar2 = (zzfoi) entry3.getKey();
                            }
                        }
                        if (zzfoiVar2 != null) {
                            concurrentHashMap.remove(zzfoiVar2);
                        }
                    }
                    this.zzc.zzd();
                }
                concurrentHashMap.put(zzfoiVar, zzfnxVar2);
                this.zzc.zzc();
                zzfnxVar = zzfnxVar2;
            }
            zza = zzfnxVar.zza(zzfohVar);
            zzfob zzfobVar = this.zzc;
            zzfobVar.zze();
            zzfoa zzf = zzfobVar.zzf();
            zzfov zzh = zzfnxVar.zzh();
            zzbiw.zzb.zzc zzs = zzbiw.zzb.zzs();
            zzbiw.zzb.zza.C8619zza zzs2 = zzbiw.zzb.zza.zzs();
            zzs2.zzc(zzbiw.zzb.zzd.IN_MEMORY);
            zzbiw.zzb.zzg.zza zzs3 = zzbiw.zzb.zzg.zzs();
            zzs3.zzc(zzf.zza);
            zzs3.zzg(zzf.zzb);
            zzs3.zzk(zzh.zzb);
            zzs2.zzn(zzs3);
            zzs.zzh(zzs2);
            zzfohVar.zza.zza().zzd().zzk(zzs.zzbu());
            zzf();
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final synchronized boolean zzc(zzfoi zzfoiVar) {
        zzfnx zzfnxVar = (zzfnx) this.zza.get(zzfoiVar);
        if (zzfnxVar == null) {
            return true;
        }
        return zzfnxVar.zzc() < this.zzb.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    @Deprecated
    public final zzfoi zzd(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, com.google.android.gms.ads.internal.client.zzx zzxVar) {
        zzfof zzfofVar = this.zzb;
        return new zzfoj(zzmVar, str, new zzcck(zzfofVar.zza).zza().zzj, zzfofVar.zzf, zzxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfny
    public final zzfof zze() {
        return this.zzb;
    }
}
