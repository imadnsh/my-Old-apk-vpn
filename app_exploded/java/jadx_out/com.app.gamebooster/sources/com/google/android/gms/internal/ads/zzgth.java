package com.google.android.gms.internal.ads;

import android.os.IBinder;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgth extends zzgui {
    private final IBinder zza;
    private final String zzb;
    private final int zzc;
    private final float zzd;
    private final int zze;
    private final String zzf;

    public /* synthetic */ zzgth(IBinder iBinder, String str, int i, float f, int i2, int i3, int i4, String str2, int i5, String str3, String str4, String str5, byte[] bArr) {
        this.zza = iBinder;
        this.zzb = str;
        this.zzc = i;
        this.zzd = f;
        this.zze = i5;
        this.zzf = str4;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgui) {
            zzgui zzguiVar = (zzgui) obj;
            if (this.zza.equals(zzguiVar.zza()) && ((str = this.zzb) != null ? str.equals(zzguiVar.zzb()) : zzguiVar.zzb() == null) && this.zzc == zzguiVar.zzc() && Float.floatToIntBits(this.zzd) == Float.floatToIntBits(zzguiVar.zzd())) {
                zzguiVar.zze();
                zzguiVar.zzf();
                zzguiVar.zzg();
                zzguiVar.zzh();
                if (this.zze == zzguiVar.zzi()) {
                    zzguiVar.zzj();
                    String str2 = this.zzf;
                    if (str2 != null ? str2.equals(zzguiVar.zzk()) : zzguiVar.zzk() == null) {
                        zzguiVar.zzl();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        int hashCode2 = (((((hashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.zzc) * 1000003) ^ Float.floatToIntBits(this.zzd);
        int i = this.zze;
        String str2 = this.zzf;
        return ((((hashCode2 * (-429739981)) ^ i) * (-721379959)) ^ (str2 != null ? str2.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String obj = this.zza.toString();
        int length = obj.length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        int i = this.zzc;
        int length3 = String.valueOf(i).length();
        float f = this.zzd;
        int length4 = String.valueOf(f).length();
        int i2 = this.zze;
        int length5 = String.valueOf(i2).length();
        String str2 = this.zzf;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 16 + length3 + 23 + length4 + 74 + length5 + 33 + String.valueOf(str2).length() + 30);
        AbstractC8323vk.m35210u(sb, "OverlayDisplayShowRequest{windowToken=", obj, ", appId=", str);
        sb.append(", layoutGravity=");
        sb.append(i);
        sb.append(", layoutVerticalMargin=");
        sb.append(f);
        MA2.m4664m(i2, ", displayMode=0, triggerMode=0, theme=0, sessionToken=null, windowWidthPx=", ", deeplinkUrl=null, adFieldEnifd=", str2, sb);
        sb.append(", thirdPartyAuthCallerId=null}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final IBinder zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final float zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final int zzf() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final int zzg() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final String zzh() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final int zzi() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final String zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final String zzk() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgui
    public final String zzl() {
        return null;
    }
}
