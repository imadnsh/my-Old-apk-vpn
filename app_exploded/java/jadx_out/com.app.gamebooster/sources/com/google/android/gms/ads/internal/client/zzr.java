package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "AdSizeParcelCreator")
@SafeParcelable.Reserved({1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();

    @SafeParcelable.Field(m16324id = 2)
    public final String zza;

    @SafeParcelable.Field(m16324id = 3)
    public final int zzb;

    @SafeParcelable.Field(m16324id = 4)
    public final int zzc;

    @SafeParcelable.Field(m16324id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(m16324id = 6)
    public final int zze;

    @SafeParcelable.Field(m16324id = 7)
    public final int zzf;

    @SafeParcelable.Field(m16324id = 8)
    public final zzr[] zzg;

    @SafeParcelable.Field(m16324id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(m16324id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(m16324id = 11)
    public boolean zzj;

    @SafeParcelable.Field(m16324id = 12)
    public boolean zzk;

    @SafeParcelable.Field(m16324id = 13)
    public boolean zzl;

    @SafeParcelable.Field(m16324id = 14)
    public boolean zzm;

    @SafeParcelable.Field(m16324id = 15)
    public boolean zzn;

    @SafeParcelable.Field(m16324id = 16)
    public boolean zzo;

    @SafeParcelable.Field(m16324id = 17)
    public boolean zzp;

    public zzr() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return (int) (zze(displayMetrics) * displayMetrics.density);
    }

    public static zzr zzb() {
        return new zzr("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false, false);
    }

    public static zzr zzc() {
        return new zzr("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public static zzr zzd() {
        return new zzr("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false, false);
    }

    private static int zze(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, str, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzb);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.writeInt(parcel, 6, this.zze);
        SafeParcelWriter.writeInt(parcel, 7, this.zzf);
        SafeParcelWriter.writeTypedArray(parcel, 8, this.zzg, i, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzh);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 12, this.zzk);
        SafeParcelWriter.writeBoolean(parcel, 13, this.zzl);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 15, this.zzn);
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzo);
        SafeParcelWriter.writeBoolean(parcel, 17, this.zzp);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public zzr(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzr(android.content.Context r13, com.google.android.gms.ads.AdSize[] r14) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.client.zzr.<init>(android.content.Context, com.google.android.gms.ads.AdSize[]):void");
    }

    @SafeParcelable.Constructor
    public zzr(@SafeParcelable.Param(m16325id = 2) String str, @SafeParcelable.Param(m16325id = 3) int i, @SafeParcelable.Param(m16325id = 4) int i2, @SafeParcelable.Param(m16325id = 5) boolean z, @SafeParcelable.Param(m16325id = 6) int i3, @SafeParcelable.Param(m16325id = 7) int i4, @SafeParcelable.Param(m16325id = 8) zzr[] zzrVarArr, @SafeParcelable.Param(m16325id = 9) boolean z2, @SafeParcelable.Param(m16325id = 10) boolean z3, @SafeParcelable.Param(m16325id = 11) boolean z4, @SafeParcelable.Param(m16325id = 12) boolean z5, @SafeParcelable.Param(m16325id = 13) boolean z6, @SafeParcelable.Param(m16325id = 14) boolean z7, @SafeParcelable.Param(m16325id = 15) boolean z8, @SafeParcelable.Param(m16325id = 16) boolean z9, @SafeParcelable.Param(m16325id = 17) boolean z10) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = z;
        this.zze = i3;
        this.zzf = i4;
        this.zzg = zzrVarArr;
        this.zzh = z2;
        this.zzi = z3;
        this.zzj = z4;
        this.zzk = z5;
        this.zzl = z6;
        this.zzm = z7;
        this.zzn = z8;
        this.zzo = z9;
        this.zzp = z10;
    }
}
