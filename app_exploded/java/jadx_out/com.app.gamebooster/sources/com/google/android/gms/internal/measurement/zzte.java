package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p000.AbstractC12315ns0;
import p000.AbstractC14237zg1;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzte extends zztr {
    private final Uri zza;
    private final zzafc zzb;
    private final AbstractC14237zg1 zzc;
    private final AbstractC12315ns0 zzd;
    private final zzuj zze;
    private final boolean zzf;

    public /* synthetic */ zzte(Uri uri, zzafc zzafcVar, AbstractC14237zg1 abstractC14237zg1, AbstractC12315ns0 abstractC12315ns0, zzuj zzujVar, boolean z, boolean z2, byte[] bArr) {
        this.zza = uri;
        this.zzb = zzafcVar;
        this.zzc = abstractC14237zg1;
        this.zzd = abstractC12315ns0;
        this.zze = zzujVar;
        this.zzf = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zztr) {
            zztr zztrVar = (zztr) obj;
            if (this.zza.equals(zztrVar.zza()) && this.zzb.equals(zztrVar.zzb()) && this.zzc.equals(zztrVar.zzc()) && this.zzd.equals(zztrVar.zzd()) && this.zze.equals(zztrVar.zze()) && this.zzf == zztrVar.zzf()) {
                zztrVar.zzg();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ (true != this.zzf ? 1237 : 1231)) * 1000003) ^ 1237;
    }

    public final String toString() {
        String obj = this.zza.toString();
        int length = obj.length();
        String obj2 = this.zzb.toString();
        int length2 = obj2.length();
        zzuj zzujVar = this.zze;
        AbstractC12315ns0 abstractC12315ns0 = this.zzd;
        String valueOf = String.valueOf(this.zzc);
        String valueOf2 = String.valueOf(abstractC12315ns0);
        String obj3 = zzujVar.toString();
        int length3 = valueOf.length();
        int length4 = valueOf2.length();
        int length5 = obj3.length();
        boolean z = this.zzf;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + length5 + 32 + String.valueOf(z).length() + 22);
        AbstractC8323vk.m35210u(sb, "ProtoDataStoreConfig{uri=", obj, ", schema=", obj2);
        AbstractC8323vk.m35210u(sb, ", handler=", valueOf, ", migrations=", valueOf2);
        sb.append(", variantConfig=");
        sb.append(obj3);
        sb.append(", useGeneratedExtensionRegistry=");
        sb.append(z);
        sb.append(", enableTracing=false}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final Uri zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final zzafc zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final AbstractC14237zg1 zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final AbstractC12315ns0 zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final zzuj zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final boolean zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zztr
    public final boolean zzg() {
        return false;
    }
}
