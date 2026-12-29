package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "InitializationParamsCreator")
@SafeParcelable.Reserved({4, 5, 6})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdb> CREATOR = new zzdc();

    @SafeParcelable.Field(m16324id = 1)
    public final long zza;

    @SafeParcelable.Field(m16324id = 2)
    public final long zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final boolean zzc;

    @SafeParcelable.Field(m16324id = 7)
    public final Bundle zzd;

    @SafeParcelable.Field(m16324id = 8)
    public final String zze;

    @SafeParcelable.Constructor
    public zzdb(@SafeParcelable.Param(m16325id = 1) long j, @SafeParcelable.Param(m16325id = 2) long j2, @SafeParcelable.Param(m16325id = 3) boolean z, @SafeParcelable.Param(m16325id = 7) Bundle bundle, @SafeParcelable.Param(m16325id = 8) String str) {
        this.zza = j;
        this.zzb = j2;
        this.zzc = z;
        this.zzd = bundle;
        this.zze = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        long j = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, j);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzc);
        SafeParcelWriter.writeBundle(parcel, 7, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 8, this.zze, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
