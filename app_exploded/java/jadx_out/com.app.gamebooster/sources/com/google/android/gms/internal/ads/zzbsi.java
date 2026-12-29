package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "HttpResponseParcelCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbsi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbsi> CREATOR = new zzbsj();

    @SafeParcelable.Field(m16324id = 1)
    public final boolean zza;

    @SafeParcelable.Field(m16324id = 2)
    public final String zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final int zzc;

    @SafeParcelable.Field(m16324id = 4)
    public final byte[] zzd;

    @SafeParcelable.Field(m16324id = 5)
    public final String[] zze;

    @SafeParcelable.Field(m16324id = 6)
    public final String[] zzf;

    @SafeParcelable.Field(m16324id = 7)
    public final boolean zzg;

    @SafeParcelable.Field(m16324id = 8)
    public final long zzh;

    @SafeParcelable.Constructor
    public zzbsi(@SafeParcelable.Param(m16325id = 1) boolean z, @SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) int i, @SafeParcelable.Param(m16325id = 4) byte[] bArr, @SafeParcelable.Param(m16325id = 5) String[] strArr, @SafeParcelable.Param(m16325id = 6) String[] strArr2, @SafeParcelable.Param(m16325id = 7) boolean z2, @SafeParcelable.Param(m16325id = 8) long j) {
        this.zza = z;
        this.zzb = str;
        this.zzc = i;
        this.zzd = bArr;
        this.zze = strArr;
        this.zzf = strArr2;
        this.zzg = z2;
        this.zzh = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        boolean z = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, z);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeStringArray(parcel, 5, this.zze, false);
        SafeParcelWriter.writeStringArray(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeLong(parcel, 8, this.zzh);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
