package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.MA2;

@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();

    @SafeParcelable.VersionField(m16327id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", m16324id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", m16324id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", m16324id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", m16324id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", m16324id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", m16324id = 5)
    private final int zzg;

    @SafeParcelable.Field(getter = "getCallingPackages", m16324id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", m16324id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", m16324id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", m16324id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", m16324id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", m16324id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", m16324id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", m16324id = 18)
    private final boolean zzo;

    @SafeParcelable.Constructor
    public WakeLockEvent(@SafeParcelable.Param(m16325id = 1) int i, @SafeParcelable.Param(m16325id = 2) long j, @SafeParcelable.Param(m16325id = 11) int i2, @SafeParcelable.Param(m16325id = 4) String str, @SafeParcelable.Param(m16325id = 5) int i3, @SafeParcelable.Param(m16325id = 6) List list, @SafeParcelable.Param(m16325id = 12) String str2, @SafeParcelable.Param(m16325id = 8) long j2, @SafeParcelable.Param(m16325id = 14) int i4, @SafeParcelable.Param(m16325id = 10) String str3, @SafeParcelable.Param(m16325id = 13) String str4, @SafeParcelable.Param(m16325id = 15) float f, @SafeParcelable.Param(m16325id = 16) long j3, @SafeParcelable.Param(m16325id = 17) String str5, @SafeParcelable.Param(m16325id = 18) boolean z) {
        this.zza = i;
        this.zzb = j;
        this.zzc = i2;
        this.zzd = str;
        this.zze = str3;
        this.zzf = str5;
        this.zzg = i3;
        this.zzh = list;
        this.zzi = str2;
        this.zzj = j2;
        this.zzk = i4;
        this.zzl = str4;
        this.zzm = f;
        this.zzn = j3;
        this.zzo = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zzg);
        SafeParcelWriter.writeStringList(parcel, 6, this.zzh, false);
        SafeParcelWriter.writeLong(parcel, 8, this.zzj);
        SafeParcelWriter.writeString(parcel, 10, this.zze, false);
        SafeParcelWriter.writeInt(parcel, 11, this.zzc);
        SafeParcelWriter.writeString(parcel, 12, this.zzi, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeInt(parcel, 14, this.zzk);
        SafeParcelWriter.writeFloat(parcel, 15, this.zzm);
        SafeParcelWriter.writeLong(parcel, 16, this.zzn);
        SafeParcelWriter.writeString(parcel, 17, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzo);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String zzc() {
        List list = this.zzh;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i = this.zzk;
        String str = this.zze;
        String str2 = this.zzl;
        float f = this.zzm;
        String str3 = this.zzf;
        int i2 = this.zzg;
        String str4 = this.zzd;
        boolean z = this.zzo;
        int length = String.valueOf(i).length() + String.valueOf(i2).length() + String.valueOf(str4).length() + 2 + 1 + String.valueOf(join).length() + 1;
        if (str == null) {
            str = "";
        }
        int m4656e = MA2.m4656e(length + 1, 1, str);
        if (str2 == null) {
            str2 = "";
        }
        int length2 = String.valueOf(f).length() + MA2.m4656e(m4656e, 1, str2) + 1;
        String str5 = str3 != null ? str3 : "";
        StringBuilder sb = new StringBuilder(MA2.m4656e(length2, 1, str5) + String.valueOf(z).length());
        AbstractC8432xM.m35733s(i2, "\t", str4, "\t", sb);
        AbstractC8432xM.m35733s(i, "\t", join, "\t", sb);
        AbstractC8323vk.m35210u(sb, "\t", str, "\t", str2);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }
}
