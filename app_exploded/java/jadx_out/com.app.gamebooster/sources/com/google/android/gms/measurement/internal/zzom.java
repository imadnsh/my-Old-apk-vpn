package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "UploadBatchParcelCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzom extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzom> CREATOR = new zzon();

    @SafeParcelable.Field(m16324id = 1)
    public final long zza;

    @SafeParcelable.Field(m16324id = 2)
    public byte[] zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final String zzc;

    @SafeParcelable.Field(m16324id = 4)
    public final Bundle zzd;

    @SafeParcelable.Field(m16324id = 5)
    public final int zze;

    @SafeParcelable.Field(m16324id = 6)
    public final long zzf;

    @SafeParcelable.Field(m16324id = 7)
    public String zzg;

    @SafeParcelable.Constructor
    public zzom(@SafeParcelable.Param(m16325id = 1) long j, @SafeParcelable.Param(m16325id = 2) byte[] bArr, @SafeParcelable.Param(m16325id = 3) String str, @SafeParcelable.Param(m16325id = 4) Bundle bundle, @SafeParcelable.Param(m16325id = 5) int i, @SafeParcelable.Param(m16325id = 6) long j2, @SafeParcelable.Param(m16325id = 7) String str2) {
        this.zza = j;
        this.zzb = bArr;
        this.zzc = str;
        this.zzd = bundle;
        this.zze = i;
        this.zzf = j2;
        this.zzg = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        long j = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, j);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeBundle(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.writeLong(parcel, 6, this.zzf);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
