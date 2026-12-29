package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.ironsource.C5266r2;

@SafeParcelable.Class(creator = "GoogleCertificatesLookupResponseCreator")
@SafeParcelable.Reserved({6})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();

    @SafeParcelable.Field(getter = "getResult", m16324id = 1)
    private final boolean zza;

    @SafeParcelable.Field(getter = "getErrorMessage", m16324id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getStatusValue", m16324id = 3)
    private final int zzc;

    @SafeParcelable.Field(getter = "getFirstPartyStatusValue", m16324id = 4)
    private final int zzd;

    @SafeParcelable.Field(defaultValue = C5266r2.f37148f, getter = "getSourceStampTimestampSeconds", m16324id = 5)
    private final long zze;

    @SafeParcelable.Constructor
    public zzr(@SafeParcelable.Param(m16325id = 1) boolean z, @SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) int i, @SafeParcelable.Param(m16325id = 4) int i2, @SafeParcelable.Param(m16325id = 5) long j) {
        this.zza = z;
        this.zzb = str;
        this.zzc = zzz.zza(i) - 1;
        this.zzd = zzc.zza(i2) - 1;
        this.zze = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeInt(parcel, 4, this.zzd);
        SafeParcelWriter.writeLong(parcel, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final boolean zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final long zzc() {
        return this.zze;
    }

    public final int zzd() {
        return zzz.zza(this.zzc);
    }

    public final int zze() {
        return zzc.zza(this.zzd);
    }
}
