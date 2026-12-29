package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziim implements zziiz {
    private final zziii zza;
    private final zzijk zzb;
    private final boolean zzc;
    private final zzign zzd;

    private zziim(zzijk zzijkVar, zzign zzignVar, zziii zziiiVar) {
        this.zzb = zzijkVar;
        this.zzc = zziiiVar instanceof zzigy;
        this.zzd = zzignVar;
        this.zza = zziiiVar;
    }

    public static zziim zzh(zzijk zzijkVar, zzign zzignVar, zziii zziiiVar) {
        return new zziim(zzijkVar, zzignVar, zziiiVar);
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final Object zza() {
        zziii zziiiVar = this.zza;
        return zziiiVar instanceof zzihc ? ((zzihc) zziiiVar).zzbg() : zziiiVar.zzcZ().zzbt();
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzihc) obj).zzt.equals(((zzihc) obj2).zzt)) {
            return false;
        }
        if (this.zzc) {
            return ((zzigy) obj).zza.equals(((zzigy) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zzc(Object obj) {
        int hashCode = ((zzihc) obj).zzt.hashCode();
        return this.zzc ? (hashCode * 53) + ((zzigy) obj).zza.zza.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzd(Object obj, Object obj2) {
        zzija.zzF(this.zzb, obj, obj2);
        if (this.zzc) {
            zzija.zzE(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zze(Object obj) {
        int zzh;
        int zzh2 = ((zzihc) obj).zzt.zzh();
        if (!this.zzc) {
            return zzh2;
        }
        zzije zzijeVar = ((zzigy) obj).zza.zza;
        int size = zzijeVar.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry zzb = zzijeVar.zzb(i2);
            zzigq zza = ((zzijb) zzb).zza();
            Object value = zzb.getValue();
            if (zza.zzc() != zzijy.MESSAGE || zza.zzd() || zza.zze()) {
                zzh = zzigr.zzh(zza, value);
            } else if (value instanceof zzihs) {
                int zza2 = ((zzijb) zzb).zza().zza();
                int numberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int m35190a = AbstractC8323vk.m35190a(zza2, 9, 352) >>> 6;
                int numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(24) * 9;
                int zzb2 = ((zzihs) value).zzb();
                int i3 = (352 - numberOfLeadingZeros) >>> 6;
                zzh = ((352 - numberOfLeadingZeros3) >>> 6) + (AbstractC8323vk.m35190a(zzb2, 9, 352) >>> 6) + zzb2 + ((352 - numberOfLeadingZeros2) >>> 6) + m35190a + i3 + i3;
            } else {
                int zza3 = ((zzijb) zzb).zza().zza();
                int numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(8) * 9;
                int i4 = (352 - numberOfLeadingZeros4) >>> 6;
                zzh = AbstractC0804Lz.m4608y((352 - (Integer.numberOfLeadingZeros(16) * 9)) >>> 6, AbstractC8323vk.m35190a(zza3, 9, 352) >>> 6, i4 + i4, ((352 - (Integer.numberOfLeadingZeros(24) * 9)) >>> 6) + zzigh.zzF((zziii) value));
            }
            i += zzh;
        }
        return zzh2 + i;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzf(Object obj, zzigi zzigiVar) throws IOException {
        Iterator zzc = ((zzigy) obj).zza.zzc();
        while (zzc.hasNext()) {
            Map.Entry entry = (Map.Entry) zzc.next();
            zzigq zzigqVar = (zzigq) entry.getKey();
            if (zzigqVar.zzc() != zzijy.MESSAGE || zzigqVar.zzd() || zzigqVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzihq) {
                zzigiVar.zzv(zzigqVar.zza(), ((zzihq) entry).zza().zzc());
            } else {
                zzigiVar.zzv(zzigqVar.zza(), entry.getValue());
            }
        }
        ((zzihc) obj).zzt.zzf(zzigiVar);
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzg(Object obj, zzigc zzigcVar, zzigm zzigmVar) throws IOException {
        zzijm.zzj(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zzifl zziflVar) throws IOException {
        zzihc zzihcVar = (zzihc) obj;
        if (zzihcVar.zzt == zzijl.zza()) {
            zzihcVar.zzt = zzijl.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzk(Object obj) {
        ((zzihc) obj).zzt.zzd();
        ((zzigy) obj).zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzl(Object obj) {
        return ((zzigy) obj).zza.zzd();
    }
}
