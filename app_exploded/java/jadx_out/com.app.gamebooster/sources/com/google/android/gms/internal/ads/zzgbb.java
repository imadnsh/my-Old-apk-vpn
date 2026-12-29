package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "GassRequestParcelCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbb> CREATOR = new zzgbc();

    @SafeParcelable.VersionField(m16327id = 1)
    public final int zza;

    @SafeParcelable.Field(m16324id = 2)
    public final String zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final String zzc;

    @SafeParcelable.Constructor
    public zzgbb(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) String str2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public zzgbb(String str, String str2) {
        this(1, str, str2);
    }
}
