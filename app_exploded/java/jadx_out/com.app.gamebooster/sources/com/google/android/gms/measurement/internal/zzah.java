package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new zzai();

    @SafeParcelable.Field(m16324id = 2)
    public String zza;

    @SafeParcelable.Field(m16324id = 3)
    public String zzb;

    @SafeParcelable.Field(m16324id = 4)
    public zzpl zzc;

    @SafeParcelable.Field(m16324id = 5)
    public long zzd;

    @SafeParcelable.Field(m16324id = 6)
    public boolean zze;

    @SafeParcelable.Field(m16324id = 7)
    public String zzf;

    @SafeParcelable.Field(m16324id = 8)
    public final zzbh zzg;

    @SafeParcelable.Field(m16324id = 9)
    public long zzh;

    @SafeParcelable.Field(m16324id = 10)
    public zzbh zzi;

    @SafeParcelable.Field(m16324id = 11)
    public final long zzj;

    @SafeParcelable.Field(m16324id = 12)
    public final zzbh zzk;

    public zzah(zzah zzahVar) {
        Preconditions.checkNotNull(zzahVar);
        this.zza = zzahVar.zza;
        this.zzb = zzahVar.zzb;
        this.zzc = zzahVar.zzc;
        this.zzd = zzahVar.zzd;
        this.zze = zzahVar.zze;
        this.zzf = zzahVar.zzf;
        this.zzg = zzahVar.zzg;
        this.zzh = zzahVar.zzh;
        this.zzi = zzahVar.zzi;
        this.zzj = zzahVar.zzj;
        this.zzk = zzahVar.zzk;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzc, i, false);
        SafeParcelWriter.writeLong(parcel, 5, this.zzd);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zze);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzg, i, false);
        SafeParcelWriter.writeLong(parcel, 9, this.zzh);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i, false);
        SafeParcelWriter.writeLong(parcel, 11, this.zzj);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzk, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzah(@SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) String str2, @SafeParcelable.Param(m16325id = 4) zzpl zzplVar, @SafeParcelable.Param(m16325id = 5) long j, @SafeParcelable.Param(m16325id = 6) boolean z, @SafeParcelable.Param(m16325id = 7) String str3, @SafeParcelable.Param(m16325id = 8) zzbh zzbhVar, @SafeParcelable.Param(m16325id = 9) long j2, @SafeParcelable.Param(m16325id = 10) zzbh zzbhVar2, @SafeParcelable.Param(m16325id = 11) long j3, @SafeParcelable.Param(m16325id = 12) zzbh zzbhVar3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzplVar;
        this.zzd = j;
        this.zze = z;
        this.zzf = str3;
        this.zzg = zzbhVar;
        this.zzh = j2;
        this.zzi = zzbhVar2;
        this.zzj = j3;
        this.zzk = zzbhVar3;
    }
}
