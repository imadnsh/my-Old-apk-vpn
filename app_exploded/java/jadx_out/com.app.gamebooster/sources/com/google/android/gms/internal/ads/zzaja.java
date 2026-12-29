package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaja extends zzajc {
    private long zzb;
    private long[] zzc;
    private long[] zzd;

    public zzaja() {
        super(new zzagl());
        this.zzb = C1848C.TIME_UNSET;
        this.zzc = new long[0];
        this.zzd = new long[0];
    }

    private static Double zzg(zzey zzeyVar) {
        return Double.valueOf(Double.longBitsToDouble(zzeyVar.zzD()));
    }

    private static String zzh(zzey zzeyVar) {
        int zzt = zzeyVar.zzt();
        int zzg = zzeyVar.zzg();
        zzeyVar.zzk(zzt);
        return new String(zzeyVar.zzi(), zzg, zzt);
    }

    private static HashMap zzi(zzey zzeyVar) {
        int zzH = zzeyVar.zzH();
        HashMap hashMap = new HashMap(zzH);
        for (int i = 0; i < zzH; i++) {
            String zzh = zzh(zzeyVar);
            Object zzj = zzj(zzeyVar, zzeyVar.zzs());
            if (zzj != null) {
                hashMap.put(zzh, zzj);
            }
        }
        return hashMap;
    }

    private static Object zzj(zzey zzeyVar, int i) {
        if (i == 0) {
            return zzg(zzeyVar);
        }
        if (i == 1) {
            return Boolean.valueOf(zzeyVar.zzs() == 1);
        }
        if (i == 2) {
            return zzh(zzeyVar);
        }
        if (i != 3) {
            if (i == 8) {
                return zzi(zzeyVar);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) zzg(zzeyVar).doubleValue());
                zzeyVar.zzk(2);
                return date;
            }
            int zzH = zzeyVar.zzH();
            ArrayList arrayList = new ArrayList(zzH);
            for (int i2 = 0; i2 < zzH; i2++) {
                Object zzj = zzj(zzeyVar, zzeyVar.zzs());
                if (zzj != null) {
                    arrayList.add(zzj);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String zzh = zzh(zzeyVar);
            int zzs = zzeyVar.zzs();
            if (zzs == 9) {
                return hashMap;
            }
            Object zzj2 = zzj(zzeyVar, zzs);
            if (zzj2 != null) {
                hashMap.put(zzh, zzj2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) {
        if (zzeyVar.zzs() == 2 && "onMetaData".equals(zzh(zzeyVar)) && zzeyVar.zzd() != 0 && zzeyVar.zzs() == 8) {
            HashMap zzi = zzi(zzeyVar);
            Object obj = zzi.get("duration");
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (doubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    this.zzb = (long) (doubleValue * 1000000.0d);
                }
            }
            Object obj2 = zzi.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.zzc = new long[size];
                    this.zzd = new long[size];
                    for (int i = 0; i < size; i++) {
                        Object obj5 = list.get(i);
                        Object obj6 = list2.get(i);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.zzc = new long[0];
                            this.zzd = new long[0];
                            break;
                        }
                        this.zzc[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.zzd[i] = ((Double) obj5).longValue();
                    }
                }
            }
        }
        return false;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final long[] zzd() {
        return this.zzc;
    }

    public final long[] zze() {
        return this.zzd;
    }
}
