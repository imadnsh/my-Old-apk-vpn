package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

@SafeParcelable.Class(creator = "EventParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = new zzbi();

    @SafeParcelable.Field(m16324id = 2)
    public final String zza;

    @SafeParcelable.Field(m16324id = 3)
    public final zzbf zzb;

    @SafeParcelable.Field(m16324id = 4)
    public final String zzc;

    @SafeParcelable.Field(m16324id = 5)
    public final long zzd;

    @SafeParcelable.Field(m16324id = 6)
    public final long zze;

    public zzbh(zzbh zzbhVar, long j, long j2) {
        Preconditions.checkNotNull(zzbhVar);
        this.zza = zzbhVar.zza;
        this.zzb = zzbhVar.zzb;
        this.zzc = zzbhVar.zzc;
        this.zzd = j;
        this.zze = j2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        String str = this.zzc;
        int length = String.valueOf(str).length();
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        AbstractC8323vk.m35210u(sb, "origin=", str, ",name=", str2);
        return AbstractC0804Lz.m4595l(",params=", valueOf, sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzbi.zza(this, parcel, i);
    }

    @SafeParcelable.Constructor
    public zzbh(@SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) zzbf zzbfVar, @SafeParcelable.Param(m16325id = 4) String str2, @SafeParcelable.Param(m16325id = 5) long j, @SafeParcelable.Param(m16325id = 6) long j2) {
        this.zza = str;
        this.zzb = zzbfVar;
        this.zzc = str2;
        this.zzd = j;
        this.zze = j2;
    }
}
