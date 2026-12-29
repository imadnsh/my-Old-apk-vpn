package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p000.C10456cU1;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdvr extends zzbnw {
    private final Context zza;
    private final zzdre zzb;
    private zzdsd zzc;
    private zzdqz zzd;

    public zzdvr(Context context, zzdre zzdreVar, zzdsd zzdsdVar, zzdqz zzdqzVar) {
        this.zza = context;
        this.zzb = zzdreVar;
        this.zzc = zzdsdVar;
        this.zzd = zzdqzVar;
    }

    public final /* synthetic */ zzdqz zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zze(String str) {
        return (String) this.zzb.zzad().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbng zzf(String str) {
        return (zzbng) this.zzb.zzaa().get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final List zzg() {
        try {
            zzdre zzdreVar = this.zzb;
            C10456cU1 zzaa = zzdreVar.zzaa();
            C10456cU1 zzad = zzdreVar.zzad();
            String[] strArr = new String[zzaa.f22544c + zzad.f22544c];
            int i = 0;
            for (int i2 = 0; i2 < zzaa.f22544c; i2++) {
                strArr[i] = (String) zzaa.m11054f(i2);
                i++;
            }
            for (int i3 = 0; i3 < zzad.f22544c; i3++) {
                strArr[i] = (String) zzad.m11054f(i3);
                i++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final String zzh() {
        return this.zzb.zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzi(String str) {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zza(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzj() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final com.google.android.gms.ads.internal.client.zzea zzk() {
        return this.zzb.zzy();
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzl() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null) {
            zzdqzVar.zzd();
        }
        this.zzd = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final IObjectWrapper zzm() {
        return ObjectWrapper.wrap(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzn(IObjectWrapper iObjectWrapper) {
        zzdsd zzdsdVar;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof ViewGroup) || (zzdsdVar = this.zzc) == null || !zzdsdVar.zzd((ViewGroup) unwrap)) {
            return false;
        }
        this.zzb.zzT().zzaq(new zzdvq(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzo() {
        zzdqz zzdqzVar = this.zzd;
        if (zzdqzVar != null && !zzdqzVar.zzM()) {
            return false;
        }
        zzdre zzdreVar = this.zzb;
        return zzdreVar.zzW() != null && zzdreVar.zzT() == null;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzp() {
        zzdre zzdreVar = this.zzb;
        zzemy zzZ = zzdreVar.zzZ();
        if (zzZ == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to start OMID session before creation.");
            return false;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzd(zzZ.zza());
        if (zzdreVar.zzW() == null) {
            return true;
        }
        zzdreVar.zzW().zze("onSdkLoaded", new C1969bi(0));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzq(IObjectWrapper iObjectWrapper) {
        zzdqz zzdqzVar;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof View) || this.zzb.zzZ() == null || (zzdqzVar = this.zzd) == null) {
            return;
        }
        zzdqzVar.zzN((View) unwrap);
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final void zzr() {
        try {
            String zzac = this.zzb.zzac();
            if (Objects.equals(zzac, "Google")) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Illegal argument specified for omid partner name.");
            } else if (TextUtils.isEmpty(zzac)) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Not starting OMID session. OM partner name has not been configured.");
            } else {
                zzdqz zzdqzVar = this.zzd;
                if (zzdqzVar != null) {
                    zzdqzVar.zzL(zzac, false);
                }
            }
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final zzbnd zzs() throws RemoteException {
        try {
            return this.zzd.zzP().zza();
        } catch (NullPointerException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbnx
    public final boolean zzt(IObjectWrapper iObjectWrapper) {
        zzdsd zzdsdVar;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof ViewGroup) || (zzdsdVar = this.zzc) == null || !zzdsdVar.zze((ViewGroup) unwrap)) {
            return false;
        }
        this.zzb.zzU().zzaq(new zzdvq(this, NativeCustomFormatAd.ASSET_NAME_VIDEO));
        return true;
    }
}
