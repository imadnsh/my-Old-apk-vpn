package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdtg implements zzdrm, zzdje {
    private final zzbwv zza;
    private final zzdeu zzb;
    private final zzdgv zzc;
    private final zzdea zzd;
    private final zzdmh zze;
    private final Context zzf;
    private final zzflq zzg;
    private final VersionInfoParcel zzh;
    private final zzfmj zzi;
    private boolean zzj = false;
    private boolean zzk = false;
    private boolean zzl = true;
    private final zzbwr zzm;
    private final zzbws zzn;

    public zzdtg(zzbwr zzbwrVar, zzbws zzbwsVar, zzbwv zzbwvVar, zzdeu zzdeuVar, zzdgv zzdgvVar, zzdea zzdeaVar, zzdmh zzdmhVar, Context context, zzflq zzflqVar, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar) {
        this.zzm = zzbwrVar;
        this.zzn = zzbwsVar;
        this.zza = zzbwvVar;
        this.zzb = zzdeuVar;
        this.zzc = zzdgvVar;
        this.zzd = zzdeaVar;
        this.zze = zzdmhVar;
        this.zzf = context;
        this.zzg = zzflqVar;
        this.zzh = versionInfoParcel;
        this.zzi = zzfmjVar;
    }

    private static final HashMap zzB(Map map) {
        HashMap hashMap = new HashMap();
        if (map == null) {
            return hashMap;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        hashMap.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    private final void zzi(View view) {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null && !zzbwvVar.zzu()) {
                zzbwvVar.zzw(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                    this.zze.zzdv();
                    return;
                }
                return;
            }
            zzbwr zzbwrVar = this.zzm;
            if (zzbwrVar != null && !zzbwrVar.zzq()) {
                zzbwrVar.zzn(ObjectWrapper.wrap(view));
                this.zzd.onAdClicked();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                    this.zze.zzdv();
                    return;
                }
                return;
            }
            zzbws zzbwsVar = this.zzn;
            if (zzbwsVar == null || zzbwsVar.zzo()) {
                return;
            }
            zzbwsVar.zzl(ObjectWrapper.wrap(view));
            this.zzd.onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmz)).booleanValue()) {
                this.zze.zzdv();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call handleClick", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzA() {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null) {
                zzbwvVar.zzC();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call destroy", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zza(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        IObjectWrapper zzq;
        try {
            IObjectWrapper wrap = ObjectWrapper.wrap(view);
            JSONObject jSONObject = this.zzg.zzaj;
            boolean z = true;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcq)).booleanValue() && jSONObject.length() != 0) {
                Map hashMap = map == null ? new HashMap() : map;
                Map hashMap2 = map2 == null ? new HashMap() : map2;
                HashMap hashMap3 = new HashMap();
                hashMap3.putAll(hashMap);
                hashMap3.putAll(hashMap2);
                Iterator<String> keys = jSONObject.keys();
                loop0: while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray optJSONArray = jSONObject.optJSONArray(next);
                    if (optJSONArray != null) {
                        WeakReference weakReference = (WeakReference) hashMap3.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcr)).booleanValue() && next.equals("3010")) {
                                zzbwv zzbwvVar = this.zza;
                                Object obj2 = null;
                                if (zzbwvVar != null) {
                                    try {
                                        zzq = zzbwvVar.zzq();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    zzbwr zzbwrVar = this.zzm;
                                    if (zzbwrVar != null) {
                                        zzq = zzbwrVar.zzw();
                                    } else {
                                        zzbws zzbwsVar = this.zzn;
                                        zzq = zzbwsVar != null ? zzbwsVar.zzu() : null;
                                    }
                                }
                                if (zzq != null) {
                                    obj2 = ObjectWrapper.unwrap(zzq);
                                }
                                if (obj2 != null) {
                                    cls = obj2.getClass();
                                }
                            }
                            try {
                                ArrayList arrayList = new ArrayList();
                                com.google.android.gms.ads.internal.util.zzbp.zza(optJSONArray, arrayList);
                                com.google.android.gms.ads.internal.zzt.zzc();
                                ClassLoader classLoader = this.zzf.getClassLoader();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                        break;
                                    }
                                }
                            } catch (JSONException unused2) {
                                continue;
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.zzl = z;
            HashMap zzB = zzB(map);
            HashMap zzB2 = zzB(map2);
            zzbwv zzbwvVar2 = this.zza;
            if (zzbwvVar2 != null) {
                zzbwvVar2.zzx(wrap, ObjectWrapper.wrap(zzB), ObjectWrapper.wrap(zzB2));
                return;
            }
            zzbwr zzbwrVar2 = this.zzm;
            if (zzbwrVar2 != null) {
                zzbwrVar2.zzy(wrap, ObjectWrapper.wrap(zzB), ObjectWrapper.wrap(zzB2));
                zzbwrVar2.zzo(wrap);
                return;
            }
            zzbws zzbwsVar2 = this.zzn;
            if (zzbwsVar2 != null) {
                zzbwsVar2.zzw(wrap, ObjectWrapper.wrap(zzB), ObjectWrapper.wrap(zzB2));
                zzbwsVar2.zzm(wrap);
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call trackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzb(View view, Map map) {
        try {
            IObjectWrapper wrap = ObjectWrapper.wrap(view);
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar != null) {
                zzbwvVar.zzy(wrap);
                return;
            }
            zzbwr zzbwrVar = this.zzm;
            if (zzbwrVar != null) {
                zzbwrVar.zzs(wrap);
                return;
            }
            zzbws zzbwsVar = this.zzn;
            if (zzbwsVar != null) {
                zzbwsVar.zzq(wrap);
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call untrackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzc(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType) {
        if (this.zzk && this.zzg.zzL) {
            return;
        }
        zzi(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzd(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdI() {
        try {
            zzbwv zzbwvVar = this.zza;
            if (zzbwvVar == null || !zzbwvVar.zzt()) {
                return;
            }
            zzflq zzflqVar = this.zzg;
            if (zzflqVar.zze != 4 && !zzflqVar.zzaD) {
                return;
            }
            zzbwvVar.zzv();
            this.zzb.zza();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to report impression from an adapter", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdJ() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zze(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzf(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType, int i) {
        if (!this.zzk) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.zzg.zzL) {
            zzi(view2);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzg() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzh() {
        return this.zzg.zzL;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzj(View view, MotionEvent motionEvent, View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzk(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final JSONObject zzl(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final JSONObject zzm(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzn() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzo(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzp(zzbou zzbouVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzq() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzr(com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzs(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzt() {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final int zzu() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzv() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzw(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            if (!this.zzj) {
                this.zzj = com.google.android.gms.ads.internal.zzt.zzo().zzg(this.zzf, this.zzh.afmaVersion, this.zzg.zzC.toString(), this.zzi.zzg);
            }
            if (this.zzl) {
                zzbwv zzbwvVar = this.zza;
                if (zzbwvVar == null) {
                    zzbwr zzbwrVar = this.zzm;
                    if (zzbwrVar != null && !zzbwrVar.zzp()) {
                        zzbwrVar.zzm();
                        this.zzb.zza();
                        return;
                    }
                    zzbws zzbwsVar = this.zzn;
                    if (zzbwsVar == null || zzbwsVar.zzn()) {
                        return;
                    }
                    zzbwsVar.zzk();
                    this.zzb.zza();
                    return;
                }
                zzflq zzflqVar = this.zzg;
                if (zzflqVar.zzaD) {
                    if (zzbwvVar.zzt()) {
                        return;
                    }
                    zzbwvVar.zzv();
                    this.zzb.zza();
                    return;
                }
                if (zzbwvVar.zzt() && zzflqVar.zze == 4) {
                    this.zzc.zza();
                } else {
                    zzbwvVar.zzv();
                    this.zzb.zza();
                }
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to call recordImpression", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzx(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final void zzy() {
    }

    @Override // com.google.android.gms.internal.ads.zzdrm
    public final boolean zzz(Bundle bundle) {
        return false;
    }
}
