package com.google.android.gms.cloudmessaging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "UnregisterRequestCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class UnregisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UnregisterRequest> CREATOR = new zzag();

    @SafeParcelable.Field(getter = "getProjectId", m16324id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getApiKey", m16324id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getInstallationId", m16324id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getInstallationAuthToken", m16324id = 4)
    private final String zzd;

    @SafeParcelable.Constructor
    public UnregisterRequest(@SafeParcelable.Param(m16325id = 1) String str, @SafeParcelable.Param(m16325id = 2) String str2, @SafeParcelable.Param(m16325id = 3) String str3, @SafeParcelable.Param(m16325id = 4) String str4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
