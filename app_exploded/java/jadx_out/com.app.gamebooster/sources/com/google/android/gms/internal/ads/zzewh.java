package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.C4933c7;
import java.util.ArrayList;
import p000.C9670Sw0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzewh implements zzfdt {
    public final com.google.android.gms.ads.internal.client.zzr zza;
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;
    public final String zzh;
    public final int zzi;
    public final boolean zzj;
    public final C9670Sw0 zzk;
    public final zzewe zzl;

    public zzewh(com.google.android.gms.ads.internal.client.zzr zzrVar, String str, boolean z, String str2, float f, int i, int i2, String str3, int i3, boolean z2, C9670Sw0 c9670Sw0, zzewe zzeweVar) {
        Preconditions.checkNotNull(zzrVar, "the adSize must not be null");
        this.zza = zzrVar;
        this.zzb = str;
        this.zzc = z;
        this.zzd = str2;
        this.zze = f;
        this.zzf = i;
        this.zzg = i2;
        this.zzh = str3;
        this.zzi = i3;
        this.zzj = z2;
        this.zzk = c9670Sw0;
        this.zzl = zzeweVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.zza;
        Bundle bundle = (Bundle) obj;
        int i = zzrVar.zze;
        zzfmy.zzb(bundle, "smart_w", "full", i == -1);
        int i2 = zzrVar.zzb;
        zzfmy.zzb(bundle, "smart_h", "auto", i2 == -2);
        zzfmy.zzd(bundle, "ene", true, zzrVar.zzj);
        zzfmy.zzb(bundle, "rafmt", "102", zzrVar.zzm);
        zzfmy.zzb(bundle, "rafmt", "108", zzrVar.zzp);
        zzfmy.zzb(bundle, "rafmt", "103", zzrVar.zzn);
        zzfmy.zzb(bundle, "rafmt", "105", zzrVar.zzo);
        zzfmy.zzd(bundle, "inline_adaptive_slot", true, this.zzj);
        zzfmy.zzd(bundle, "interscroller_slot", true, zzrVar.zzo);
        zzfmy.zze(bundle, "format", this.zzb);
        zzfmy.zzb(bundle, "fluid", "height", this.zzc);
        zzfmy.zzb(bundle, "sz", this.zzd, !TextUtils.isEmpty(r6));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt(C4933c7.f34620G0, this.zzg);
        String str = this.zzh;
        zzfmy.zzb(bundle, "sc", str, true ^ TextUtils.isEmpty(str));
        int i3 = this.zzi;
        if (i3 != -1) {
            bundle.putInt("u_mso", i3);
        }
        C9670Sw0 c9670Sw0 = this.zzk;
        if (c9670Sw0 != null) {
            bundle.putInt("sam_t", c9670Sw0.f14253b);
            bundle.putInt("sam_b", c9670Sw0.f14255d);
            bundle.putInt("sam_l", c9670Sw0.f14252a);
            bundle.putInt("sam_r", c9670Sw0.f14254c);
        }
        zzewe zzeweVar = this.zzl;
        if (zzeweVar != null) {
            bundle.putInt("rc_tl", zzeweVar.zza);
            bundle.putInt("rc_tr", zzeweVar.zzb);
            bundle.putInt("rc_bl", zzeweVar.zzc);
            bundle.putInt("rc_br", zzeweVar.zzd);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i2);
            bundle2.putInt("width", i);
            bundle2.putBoolean("is_fluid_height", zzrVar.zzi);
            arrayList.add(bundle2);
        } else {
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.zzi);
                bundle3.putInt("height", zzrVar2.zzb);
                bundle3.putInt("width", zzrVar2.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
