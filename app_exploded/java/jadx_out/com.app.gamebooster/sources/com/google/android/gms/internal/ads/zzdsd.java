package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdsd {
    static final ImageView.ScaleType zza = ImageView.ScaleType.CENTER_INSIDE;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzfmj zzc;
    private final zzdrj zzd;
    private final zzdre zze;
    private final zzdsr zzf;
    private final zzdsz zzg;
    private final Executor zzh;
    private final Executor zzi;
    private final zzbmv zzj;
    private final zzdrb zzk;

    public zzdsd(com.google.android.gms.ads.internal.util.zzg zzgVar, zzfmj zzfmjVar, zzdrj zzdrjVar, zzdre zzdreVar, zzdsr zzdsrVar, zzdsz zzdszVar, Executor executor, Executor executor2, zzdrb zzdrbVar) {
        this.zzb = zzgVar;
        this.zzc = zzfmjVar;
        this.zzj = zzfmjVar.zzj;
        this.zzd = zzdrjVar;
        this.zze = zzdreVar;
        this.zzf = zzdsrVar;
        this.zzg = zzdszVar;
        this.zzh = executor;
        this.zzi = executor2;
        this.zzk = zzdrbVar;
    }

    private static void zzh(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    private final boolean zzi(ViewGroup viewGroup, boolean z) {
        View zzJ = z ? this.zze.zzJ() : this.zze.zzK();
        if (zzJ == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (zzJ.getParent() instanceof ViewGroup) {
            ((ViewGroup) zzJ.getParent()).removeView(zzJ);
        }
        viewGroup.addView(zzJ, ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeY)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }

    public final void zza(final zzdtb zzdtbVar) {
        this.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzdsd.this.zzf(zzdtbVar);
            }
        });
    }

    public final void zzb(zzdtb zzdtbVar) {
        zzdsr zzdsrVar;
        if (zzdtbVar == null || (zzdsrVar = this.zzf) == null || zzdtbVar.zzdB() == null || !this.zzd.zzb()) {
            return;
        }
        try {
            zzdtbVar.zzdB().addView(zzdsrVar.zza());
        } catch (zzcmn e) {
            com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
        }
    }

    public final void zzc(zzdtb zzdtbVar) {
        if (zzdtbVar == null) {
            return;
        }
        Context context = zzdtbVar.zzdG().getContext();
        if (com.google.android.gms.ads.internal.util.zzbs.zzi(context, this.zzd.zza)) {
            if (!(context instanceof Activity)) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Activity context is needed for policy validator.");
                return;
            }
            zzdsz zzdszVar = this.zzg;
            if (zzdszVar == null || zzdtbVar.zzdB() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(zzdszVar.zza(zzdtbVar.zzdB(), windowManager), com.google.android.gms.ads.internal.util.zzbs.zzk());
            } catch (zzcmn e) {
                com.google.android.gms.ads.internal.util.zze.zzb("web view can not be obtained", e);
            }
        }
    }

    public final boolean zzd(ViewGroup viewGroup) {
        return zzi(viewGroup, true);
    }

    public final boolean zze(ViewGroup viewGroup) {
        return zzi(viewGroup, false);
    }

    public final /* synthetic */ void zzf(zzdtb zzdtbVar) {
        ViewGroup viewGroup;
        View view;
        final ViewGroup viewGroup2;
        zzbnd zza2;
        Drawable drawable;
        zzdrj zzdrjVar = this.zzd;
        if (zzdrjVar.zze() || zzdrjVar.zzc()) {
            String[] strArr = {NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW, "3011"};
            for (int i = 0; i < 2; i++) {
                View zzk = zzdtbVar.zzk(strArr[i]);
                if (zzk instanceof ViewGroup) {
                    viewGroup = (ViewGroup) zzk;
                    break;
                }
            }
        }
        viewGroup = null;
        Context context = zzdtbVar.zzdG().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        zzdre zzdreVar = this.zze;
        if (zzdreVar.zzA() != null) {
            view = zzdreVar.zzA();
            zzbmv zzbmvVar = this.zzj;
            if (zzbmvVar != null && viewGroup == null) {
                zzh(layoutParams, zzbmvVar.zze);
                view.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (zzdreVar.zzz() instanceof zzbmo) {
            zzbmo zzbmoVar = (zzbmo) zzdreVar.zzz();
            if (viewGroup == null) {
                zzh(layoutParams, zzbmoVar.zzh());
                viewGroup = null;
            }
            View zzbmpVar = new zzbmp(context, zzbmoVar, layoutParams);
            zzbmpVar.setContentDescription((CharSequence) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeW));
            view = zzbmpVar;
        } else {
            view = null;
        }
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view);
            } else {
                com.google.android.gms.ads.formats.zza zzaVar = new com.google.android.gms.ads.formats.zza(zzdtbVar.zzdG().getContext());
                zzaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                zzaVar.addView(view);
                FrameLayout zzdB = zzdtbVar.zzdB();
                if (zzdB != null) {
                    zzdB.addView(zzaVar);
                }
            }
            zzdtbVar.zzg(zzdtbVar.zzl(), view, true);
        }
        zzgzb zzgzbVar = zzdrz.zza;
        int size = zzgzbVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                viewGroup2 = null;
                break;
            }
            View zzk2 = zzdtbVar.zzk((String) zzgzbVar.get(i2));
            i2++;
            if (zzk2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) zzk2;
                break;
            }
        }
        this.zzi.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdsb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzdsd.this.zzg(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (zzi(viewGroup2, true)) {
            if (zzdreVar.zzT() != null) {
                zzdreVar.zzT().zzaq(new zzdsa(zzdtbVar, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlN)).booleanValue() && zzi(viewGroup2, false)) {
            if (zzdreVar.zzU() != null) {
                zzdreVar.zzU().zzaq(new zzdsa(zzdtbVar, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View zzdG = zzdtbVar.zzdG();
        Context context2 = zzdG != null ? zzdG.getContext() : null;
        if (context2 == null || (zza2 = this.zzk.zza()) == null) {
            return;
        }
        try {
            IObjectWrapper zzg = zza2.zzg();
            if (zzg == null || (drawable = (Drawable) ObjectWrapper.unwrap(zzg)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            IObjectWrapper zzm = zzdtbVar.zzm();
            if (zzm != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzht)).booleanValue()) {
                    imageView.setScaleType((ImageView.ScaleType) ObjectWrapper.unwrap(zzm));
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    viewGroup2.addView(imageView);
                }
            }
            imageView.setScaleType(zza);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Could not get main image drawable");
        }
    }

    public final /* synthetic */ void zzg(ViewGroup viewGroup) {
        zzdre zzdreVar = this.zze;
        if (zzdreVar.zzJ() != null) {
            boolean z = viewGroup != null;
            if (zzdreVar.zzx() == 2 || zzdreVar.zzx() == 1) {
                this.zzb.zzr(this.zzc.zzg, String.valueOf(zzdreVar.zzx()), z);
            } else if (zzdreVar.zzx() == 6) {
                com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzb;
                String str = this.zzc.zzg;
                zzgVar.zzr(str, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION, z);
                zzgVar.zzr(str, "1", z);
            }
        }
    }
}
