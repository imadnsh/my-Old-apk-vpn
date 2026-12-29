package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdsz {
    private final zzdxt zza;
    private final zzdwi zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdsz(zzdxt zzdxtVar, zzdwi zzdwiVar) {
        this.zza = zzdxtVar;
        this.zzb = zzdwiVar;
    }

    private static final int zzf(Context context, String str, int i) {
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        com.google.android.gms.ads.internal.client.zzay.zza();
        return com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i);
    }

    public final View zza(final View view, final WindowManager windowManager) throws zzcmn {
        zzcly zza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzb(), null, null);
        zza.zzE().setVisibility(4);
        zza.zzE().setContentDescription("policy_validator");
        zza.zzab("/sendMessageToSdk", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsy
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsz.this.zzb((zzcly) obj, map);
            }
        });
        zza.zzab("/hideValidatorOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdst
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsz.this.zzc(windowManager, view, (zzcly) obj, map);
            }
        });
        zza.zzab("/open", new zzbrg(null, null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(zza);
        zzbqs zzbqsVar = new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsu
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsz.this.zzd(view, windowManager, (zzcly) obj, map);
            }
        };
        zzdwi zzdwiVar = this.zzb;
        zzdwiVar.zzh(weakReference, "/loadNativeAdPolicyViolations", zzbqsVar);
        zzdwiVar.zzh(new WeakReference(zza), "/showValidatorOverlay", zzdsv.zza);
        return zza.zzE();
    }

    public final /* synthetic */ void zzb(zzcly zzclyVar, Map map) {
        this.zzb.zzf("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(WindowManager windowManager, View view, zzcly zzclyVar, Map map) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzd("Hide native ad policy validator overlay.");
        zzclyVar.zzE().setVisibility(8);
        if (zzclyVar.zzE().getWindowToken() != null) {
            windowManager.removeView(zzclyVar.zzE());
        }
        zzclyVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.zzc == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this.zzc);
    }

    public final /* synthetic */ void zzd(final View view, final WindowManager windowManager, zzcly zzclyVar, final Map map) {
        final zzcly zzclyVar2;
        zzclyVar.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdsx
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i, String str, String str2) {
                zzdsz.this.zze(map, z, i, str, str2);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        int zzf = zzf(context, (String) map.get("validator_width"), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjD)).intValue());
        int zzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjE)).intValue());
        int zzf3 = zzf(context, (String) map.get("validator_x"), 0);
        int zzf4 = zzf(context, (String) map.get("validator_y"), 0);
        zzclyVar.zzaf(zzcoj.zzc(zzf, zzf2));
        try {
            zzclyVar.zzD().getSettings().setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjF)).booleanValue());
            zzclyVar.zzD().getSettings().setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjG)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams zzk = com.google.android.gms.ads.internal.util.zzbs.zzk();
        zzk.x = zzf3;
        zzk.y = zzf4;
        windowManager.updateViewLayout(zzclyVar.zzE(), zzk);
        final String str = (String) map.get(C5126m4.i.f35979n);
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i = (("1".equals(str) || CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str)) ? rect.bottom : rect.top) - zzf4;
            zzclyVar2 = zzclyVar;
            this.zzc = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zzdsw
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final /* synthetic */ void onScrollChanged() {
                    Rect rect2 = new Rect();
                    if (view.getGlobalVisibleRect(rect2)) {
                        zzcly zzclyVar3 = zzclyVar2;
                        if (zzclyVar3.zzE().getWindowToken() == null) {
                            return;
                        }
                        int i2 = i;
                        WindowManager.LayoutParams layoutParams = zzk;
                        String str2 = str;
                        if ("1".equals(str2) || CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(str2)) {
                            layoutParams.y = rect2.bottom - i2;
                        } else {
                            layoutParams.y = rect2.top - i2;
                        }
                        windowManager.updateViewLayout(zzclyVar3.zzE(), layoutParams);
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(this.zzc);
            }
        } else {
            zzclyVar2 = zzclyVar;
        }
        String str2 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        zzclyVar2.loadUrl(str2);
    }

    public final /* synthetic */ void zze(Map map, boolean z, int i, String str, String str2) {
        HashMap m34594l = AbstractC13186t92.m34594l("messageType", "validatorHtmlLoaded");
        m34594l.put("id", (String) map.get("id"));
        this.zzb.zzf("sendMessageToNativeJs", m34594l);
    }
}
