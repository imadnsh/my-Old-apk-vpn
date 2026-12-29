package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "GassEventParcelCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgay extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgay> CREATOR = new zzgaz();

    @SafeParcelable.VersionField(m16327id = 1)
    public final int zza;

    @SafeParcelable.Field(m16324id = 2)
    public final byte[] zzb;

    @SafeParcelable.Constructor
    public zzgay(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) byte[] bArr) {
        this.zza = i;
        this.zzb = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public zzgay(byte[] bArr) {
        this(1, bArr);
    }
}
