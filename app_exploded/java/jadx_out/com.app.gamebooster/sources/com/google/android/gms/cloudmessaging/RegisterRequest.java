package com.google.android.gms.cloudmessaging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "RegisterRequestCreator")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RegisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new zzx();

    @SafeParcelable.Field(getter = "getSenderId", m16324id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getGmpAppId", m16324id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getApiKey", m16324id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getInstallationId", m16324id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getInstallationAuthToken", m16324id = 5)
    private final String zze;

    @SafeParcelable.Field(getter = "getAppVersion", m16324id = 6)
    private int zzf;

    @SafeParcelable.Field(getter = "getSdkVersion", m16324id = 7)
    private final String zzg;

    @SafeParcelable.Constructor
    public RegisterRequest(@SafeParcelable.Param(m16325id = 1) String str, @SafeParcelable.Param(m16325id = 2) String str2, @SafeParcelable.Param(m16325id = 3) String str3, @SafeParcelable.Param(m16325id = 4) String str4, @SafeParcelable.Param(m16325id = 5) String str5, @SafeParcelable.Param(m16325id = 6) int i, @SafeParcelable.Param(m16325id = 7) String str6) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = i;
        this.zzg = str6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final void zza(int i) {
        this.zzf = i;
    }

    public RegisterRequest(String str, String str2, String str3, String str4, String str5, String str6) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzg = str6;
    }
}
