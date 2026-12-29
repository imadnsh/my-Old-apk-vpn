package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

@SafeParcelable.Class(creator = "NonagonRequestParcelCreator")
@SafeParcelable.Reserved({15, 16})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcch extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcch> CREATOR = new zzcci();

    @SafeParcelable.Field(m16324id = 1)
    public final Bundle zza;

    @SafeParcelable.Field(m16324id = 2)
    public final VersionInfoParcel zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final ApplicationInfo zzc;

    @SafeParcelable.Field(m16324id = 4)
    public final String zzd;

    @SafeParcelable.Field(m16324id = 5)
    public final List zze;

    @SafeParcelable.Field(m16324id = 6)
    public final PackageInfo zzf;

    @SafeParcelable.Field(m16324id = 7)
    public final String zzg;

    @SafeParcelable.Field(m16324id = 9)
    public final String zzh;

    @SafeParcelable.Field(m16324id = 10)
    public zzfof zzi;

    @SafeParcelable.Field(m16324id = 11)
    public String zzj;

    @SafeParcelable.Field(m16324id = 12)
    public final boolean zzk;

    @SafeParcelable.Field(m16324id = 13)
    public final boolean zzl;

    @SafeParcelable.Field(m16324id = 14)
    public final Bundle zzm;

    @SafeParcelable.Constructor
    public zzcch(@SafeParcelable.Param(m16325id = 1) Bundle bundle, @SafeParcelable.Param(m16325id = 2) VersionInfoParcel versionInfoParcel, @SafeParcelable.Param(m16325id = 3) ApplicationInfo applicationInfo, @SafeParcelable.Param(m16325id = 4) String str, @SafeParcelable.Param(m16325id = 5) List list, @SafeParcelable.Param(m16325id = 6) PackageInfo packageInfo, @SafeParcelable.Param(m16325id = 7) String str2, @SafeParcelable.Param(m16325id = 9) String str3, @SafeParcelable.Param(m16325id = 10) zzfof zzfofVar, @SafeParcelable.Param(m16325id = 11) String str4, @SafeParcelable.Param(m16325id = 12) boolean z, @SafeParcelable.Param(m16325id = 13) boolean z2, @SafeParcelable.Param(m16325id = 14) Bundle bundle2) {
        this.zza = bundle;
        this.zzb = versionInfoParcel;
        this.zzd = str;
        this.zzc = applicationInfo;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = zzfofVar;
        this.zzj = str4;
        this.zzk = z;
        this.zzl = z2;
        this.zzm = bundle2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBundle(parcel, 1, bundle, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeStringList(parcel, 5, this.zze, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 9, this.zzh, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzi, i, false);
        SafeParcelWriter.writeString(parcel, 11, this.zzj, false);
        SafeParcelWriter.writeBoolean(parcel, 12, this.zzk);
        SafeParcelWriter.writeBoolean(parcel, 13, this.zzl);
        SafeParcelWriter.writeBundle(parcel, 14, this.zzm, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
