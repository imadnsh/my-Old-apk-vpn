package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

@SafeParcelable.Class(creator = "ProgramResponseCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbm> CREATOR = new zzgbn();

    @SafeParcelable.VersionField(m16327id = 1)
    public final int zza;

    @SafeParcelable.Field(m16324id = 2)
    public final byte[] zzb;

    @SafeParcelable.Field(m16324id = 3)
    public final int zzc;

    @SafeParcelable.Constructor
    public zzgbm(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) byte[] bArr, @SafeParcelable.Param(m16325id = 3) int i2) {
        this.zza = i;
        this.zzb = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.zzc = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i2);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public zzgbm(byte[] bArr, int i) {
        this(1, null, 1);
    }
}
