package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdrz extends zzbnj implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdtb {
    public static final zzgzb zza = zzgzb.zzl("2011", "1009", "3010");
    private final String zzb;
    private FrameLayout zzd;
    private FrameLayout zze;
    private final zzher zzf;
    private View zzg;
    private zzdqz zzi;
    private zzbft zzj;
    private zzbnd zzl;
    private boolean zzm;
    private GestureDetector zzo;
    private Map zzc = new HashMap();
    private IObjectWrapper zzk = null;
    private boolean zzn = false;
    private final int zzh = ModuleDescriptor.MODULE_VERSION;

    public zzdrz(FrameLayout frameLayout, FrameLayout frameLayout2, int i) {
        String str;
        this.zzd = frameLayout;
        this.zze = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.zzb = str;
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zza(frameLayout, this);
        com.google.android.gms.ads.internal.zzt.zzC();
        zzchi.zzb(frameLayout, this);
        this.zzf = zzcgv.zzf;
        this.zzj = new zzbft(this.zzd.getContext(), this.zzd);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    private final synchronized void zzr() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznt)).booleanValue() || this.zzi.zzG() == 0) {
            return;
        }
        this.zzo = new GestureDetector(this.zzd.getContext(), new zzdsh(this.zzi, this));
    }

    private final synchronized void zzs() {
        this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdry
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzdrz.this.zzq();
            }
        });
    }

    private final synchronized void zzt(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.zze.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.zze.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] decode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(decode, 0, decode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException e) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Encountered invalid base64 watermark.", e);
                    }
                }
            }
            this.zze.addView(frameLayout);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar == null || !zzdqzVar.zzH()) {
            return;
        }
        this.zzi.zzz();
        this.zzi.zzi(view, this.zzd, zzh(), zzi(), false);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar != null) {
            FrameLayout frameLayout = this.zzd;
            zzdqzVar.zzu(frameLayout, zzh(), zzi(), zzdqz.zzI(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar != null) {
            FrameLayout frameLayout = this.zzd;
            zzdqzVar.zzu(frameLayout, zzh(), zzi(), zzdqz.zzI(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar != null) {
            zzdqzVar.zzk(view, motionEvent, this.zzd);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznt)).booleanValue() && this.zzo != null && this.zzi.zzG() != 0) {
                this.zzo.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zza(String str, IObjectWrapper iObjectWrapper) {
        zzg(str, (View) ObjectWrapper.unwrap(iObjectWrapper), true);
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized IObjectWrapper zzb(String str) {
        return ObjectWrapper.wrap(zzk(str));
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zzc(IObjectWrapper iObjectWrapper) {
        if (this.zzn) {
            return;
        }
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof zzdqz)) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar != null) {
            zzdqzVar.zzh(this);
        }
        zzs();
        zzdqz zzdqzVar2 = (zzdqz) unwrap;
        this.zzi = zzdqzVar2;
        zzdqzVar2.zzg(this);
        this.zzi.zzN(this.zzd);
        this.zzi.zzO(this.zze);
        if (this.zzm) {
            this.zzi.zzP().zzb(this.zzl);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfc)).booleanValue() && !TextUtils.isEmpty(this.zzi.zzK())) {
            zzt(this.zzi.zzK());
        }
        zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zzd() {
        try {
            if (this.zzn) {
                return;
            }
            zzdqz zzdqzVar = this.zzi;
            if (zzdqzVar != null) {
                zzdqzVar.zzh(this);
                this.zzi = null;
            }
            this.zzc.clear();
            this.zzd.removeAllViews();
            this.zze.removeAllViews();
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzg = null;
            this.zzj = null;
            this.zzn = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final FrameLayout zzdB() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zzdC(IObjectWrapper iObjectWrapper) {
        this.zzi.zzx((View) ObjectWrapper.unwrap(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zzdD(IObjectWrapper iObjectWrapper) {
        if (this.zzn) {
            return;
        }
        this.zzk = iObjectWrapper;
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final void zzdE(IObjectWrapper iObjectWrapper) {
        onTouch(this.zzd, (MotionEvent) ObjectWrapper.unwrap(iObjectWrapper));
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zzdF(zzbnd zzbndVar) {
        if (!this.zzn) {
            this.zzm = true;
            this.zzl = zzbndVar;
            zzdqz zzdqzVar = this.zzi;
            if (zzdqzVar != null) {
                zzdqzVar.zzP().zzb(zzbndVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final /* synthetic */ View zzdG() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbnk
    public final synchronized void zze(IObjectWrapper iObjectWrapper, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final zzbft zzf() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized void zzg(String str, View view, boolean z) {
        if (!this.zzn) {
            if (view == null) {
                this.zzc.remove(str);
                return;
            }
            this.zzc.put(str, new WeakReference(view));
            if (!NativeAd.ASSET_ADCHOICES_CONTAINER_VIEW.equals(str) && !"3011".equals(str)) {
                if (com.google.android.gms.ads.internal.util.zzbs.zza(this.zzh)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized Map zzh() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized Map zzi() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized Map zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized View zzk(String str) {
        WeakReference weakReference;
        if (!this.zzn && (weakReference = (WeakReference) this.zzc.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized String zzl() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final IObjectWrapper zzm() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized JSONObject zzn() {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar == null) {
            return null;
        }
        return zzdqzVar.zzv(this.zzd, zzh(), zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzdtb
    public final synchronized JSONObject zzo() {
        zzdqz zzdqzVar = this.zzi;
        if (zzdqzVar == null) {
            return null;
        }
        return zzdqzVar.zzw(this.zzd, zzh(), zzi());
    }

    public final FrameLayout zzp() {
        return this.zzd;
    }

    public final /* synthetic */ void zzq() {
        if (this.zzg == null) {
            View view = new View(this.zzd.getContext());
            this.zzg = view;
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        }
        if (this.zzd != this.zzg.getParent()) {
            this.zzd.addView(this.zzg);
        }
    }
}
