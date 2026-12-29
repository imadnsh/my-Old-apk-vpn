package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ProgramRequestCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbk> CREATOR = new zzgbl();

    @SafeParcelable.VersionField(m16327id = 1)
    public final int zza;

    @SafeParcelable.Field(m16324id = 2)
    public final int zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final String zzc;

    @SafeParcelable.Field(m16324id = 4)
    public final String zzd;

    @SafeParcelable.Field(m16324id = 5)
    public final int zze;

    @SafeParcelable.Constructor
    public zzgbk(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) int i2, @SafeParcelable.Param(m16325id = 5) int i3, @SafeParcelable.Param(m16325id = 3) String str, @SafeParcelable.Param(m16325id = 4) String str2) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = str;
        this.zzd = str2;
        this.zze = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public zzgbk(int i, zzbet zzbetVar, String str, String str2) {
        this(1, 1, zzbetVar.zza(), str, str2);
    }
}
