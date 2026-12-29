package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcjj extends zzchx implements TextureView.SurfaceTextureListener, zzcih {
    private final zzcir zzc;
    private final zzcis zzd;
    private final zzciq zze;
    private final zzeaw zzf;
    private zzchw zzg;
    private Surface zzh;
    private zzcii zzi;
    private String zzj;
    private String[] zzk;
    private boolean zzl;
    private int zzm;
    private zzcip zzn;
    private final boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private float zzt;

    public zzcjj(Context context, zzcis zzcisVar, zzcir zzcirVar, boolean z, boolean z2, zzciq zzciqVar, zzeaw zzeawVar) {
        super(context);
        this.zzm = 1;
        this.zzc = zzcirVar;
        this.zzd = zzcisVar;
        this.zzo = z;
        this.zze = zzciqVar;
        zzcisVar.zza(this);
        this.zzf = zzeawVar;
    }

    private final boolean zzT() {
        zzcii zzciiVar = this.zzi;
        return (zzciiVar == null || !zzciiVar.zzB() || this.zzl) ? false : true;
    }

    private final boolean zzU() {
        return zzT() && this.zzm != 1;
    }

    private final void zzV(boolean z, Integer num) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null && !z) {
            zzciiVar.zzn(num);
            return;
        }
        if (this.zzj == null || this.zzh == null) {
            return;
        }
        if (z) {
            if (!zzT()) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zzciiVar.zzw();
                zzW();
            }
        }
        if (this.zzj.startsWith("cache:")) {
            zzcke zzr = this.zzc.zzr(this.zzj);
            if (zzr instanceof zzckn) {
                zzcii zza = ((zzckn) zzr).zza();
                this.zzi = zza;
                zza.zzn(num);
                if (!this.zzi.zzB()) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(zzr instanceof zzckk)) {
                    String valueOf = String.valueOf(this.zzj);
                    int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Stream cache miss: ".concat(valueOf));
                    return;
                }
                zzckk zzckkVar = (zzckk) zzr;
                String zzF = zzF();
                ByteBuffer zzu = zzckkVar.zzu();
                boolean zzt = zzckkVar.zzt();
                String zzs = zzckkVar.zzs();
                if (zzs == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Stream cache URL is null.");
                    return;
                } else {
                    zzcii zzE = zzE(num);
                    this.zzi = zzE;
                    zzE.zzr(new Uri[]{Uri.parse(zzs)}, zzF, zzu, zzt);
                }
            }
        } else {
            this.zzi = zzE(num);
            String zzF2 = zzF();
            Uri[] uriArr = new Uri[this.zzk.length];
            int i5 = 0;
            while (true) {
                String[] strArr = this.zzk;
                if (i5 >= strArr.length) {
                    break;
                }
                uriArr[i5] = Uri.parse(strArr[i5]);
                i5++;
            }
            this.zzi.zzq(uriArr, zzF2);
        }
        this.zzi.zzs(this);
        zzX(this.zzh, false);
        if (this.zzi.zzB()) {
            int zzC = this.zzi.zzC();
            this.zzm = zzC;
            if (zzC == 3) {
                zzY();
            }
        }
    }

    private final void zzW() {
        if (this.zzi != null) {
            zzX(null, true);
            zzcii zzciiVar = this.zzi;
            if (zzciiVar != null) {
                zzciiVar.zzs(null);
                this.zzi.zzt();
                this.zzi = null;
            }
            this.zzm = 1;
            this.zzl = false;
            this.zzp = false;
            this.zzq = false;
        }
    }

    private final void zzX(Surface surface, boolean z) {
        if (surface != null && !surface.isValid()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Trying to set an invalid surface to player adapter.");
            return;
        }
        zzcii zzciiVar = this.zzi;
        if (zzciiVar == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzciiVar.zzu(surface, z);
        } catch (IOException e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
    }

    private final void zzY() {
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzH();
            }
        });
        zzq();
        this.zzd.zzb();
        if (this.zzq) {
            zze();
        }
    }

    private static String zzZ(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(MA2.m4672u(str.length(), 1, String.valueOf(canonicalName).length(), 1, String.valueOf(message).length()));
        AbstractC8323vk.m35210u(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    private final void zzaa() {
        zzab(this.zzr, this.zzs);
    }

    private final void zzab(int i, int i2) {
        float f = i2 > 0 ? i / i2 : 1.0f;
        if (this.zzt != f) {
            this.zzt = f;
            requestLayout();
        }
    }

    private final void zzac() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzM(true);
        }
    }

    private final void zzad() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzM(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41169h, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // com.google.android.gms.internal.ads.zzchx, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f = this.zzt;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.zzn == null) {
            float f2 = measuredWidth;
            float f3 = f2 / measuredHeight;
            if (f > f3) {
                measuredHeight = (int) (f2 / f);
            }
            if (f < f3) {
                measuredWidth = (int) (measuredHeight * f);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzc(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zzeaw zzeawVar;
        if (this.zzo) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpo)).booleanValue() && (zzeawVar = this.zzf) != null) {
                zzeav zza = zzeawVar.zza();
                zza.zzc("action", "svp_aepv");
                zza.zzd();
            }
            zzcip zzcipVar = new zzcip(getContext());
            this.zzn = zzcipVar;
            zzcipVar.zzb(surfaceTexture, i, i2);
            zzcip zzcipVar2 = this.zzn;
            zzcipVar2.start();
            SurfaceTexture zze = zzcipVar2.zze();
            if (zze != null) {
                surfaceTexture = zze;
            } else {
                this.zzn.zzd();
                this.zzn = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzh = surface;
        if (this.zzi == null) {
            zzV(false, null);
        } else {
            zzX(surface, true);
            if (!this.zze.zza) {
                zzac();
            }
        }
        if (this.zzr == 0 || this.zzs == 0) {
            zzab(i, i2);
        } else {
            zzaa();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzM();
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzf();
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzd();
            this.zzn = null;
        }
        if (this.zzi != null) {
            zzad();
            Surface surface = this.zzh;
            if (surface != null) {
                surface.release();
            }
            this.zzh = null;
            zzX(null, true);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzO();
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i, final int i2) {
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzc(i, i2);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcje
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzN(i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzd.zzd(this);
        this.zza.zzb(surfaceTexture, this.zzg);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 46);
        sb.append("AdExoPlayerView3 window visibility changed to ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzP(i);
            }
        });
        super.onWindowVisibilityChanged(i);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzA(int i) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzy(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzB(int i) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzz(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzC(int i) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzA(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzD() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzS();
            }
        });
    }

    public final zzcii zzE(Integer num) {
        zzciq zzciqVar = this.zze;
        zzcir zzcirVar = this.zzc;
        zzclg zzclgVar = new zzclg(zzcirVar.getContext(), zzciqVar, zzcirVar, num);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("ExoPlayerAdapter initialized.");
        return zzclgVar;
    }

    public final String zzF() {
        zzcir zzcirVar = this.zzc;
        return com.google.android.gms.ads.internal.zzt.zzc().zze(zzcirVar.getContext(), zzcirVar.zzs().afmaVersion);
    }

    public final /* synthetic */ void zzG() {
        float zzc = this.zzb.zzc();
        zzcii zzciiVar = this.zzi;
        if (zzciiVar == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzciiVar.zzv(zzc, false);
        } catch (IOException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("", e);
        }
    }

    public final /* synthetic */ void zzH() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzb();
        }
    }

    public final /* synthetic */ void zzI() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zze();
        }
    }

    public final /* synthetic */ void zzJ(String str) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzf("ExoPlayerAdapter error", str);
        }
    }

    public final /* synthetic */ void zzK() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzc();
        }
    }

    public final /* synthetic */ void zzL() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzd();
        }
    }

    public final /* synthetic */ void zzM() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zza();
        }
    }

    public final /* synthetic */ void zzN(int i, int i2) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzj(i, i2);
        }
    }

    public final /* synthetic */ void zzO() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzh();
        }
    }

    public final /* synthetic */ void zzP(int i) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.onWindowVisibilityChanged(i);
        }
    }

    public final /* synthetic */ void zzQ(boolean z, long j) {
        this.zzc.zzu(z, j);
    }

    public final /* synthetic */ void zzR(String str) {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzg("ExoPlayerAdapter exception", str);
        }
    }

    public final /* synthetic */ void zzS() {
        zzchw zzchwVar = this.zzg;
        if (zzchwVar != null) {
            zzchwVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final String zza() {
        return "ExoPlayer/2".concat(true != this.zzo ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzb(zzchw zzchwVar) {
        this.zzg = zzchwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzc(String str) {
        if (str != null) {
            zzx(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzd() {
        if (zzT()) {
            this.zzi.zzw();
            zzW();
        }
        zzcis zzcisVar = this.zzd;
        zzcisVar.zzf();
        this.zzb.zze();
        zzcisVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zze() {
        if (!zzU()) {
            this.zzq = true;
            return;
        }
        if (this.zze.zza) {
            zzac();
        }
        this.zzi.zzE(true);
        this.zzd.zze();
        this.zzb.zzd();
        this.zza.zza();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzK();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzf() {
        if (zzU()) {
            if (this.zze.zza) {
                zzad();
            }
            this.zzi.zzE(false);
            this.zzd.zzf();
            this.zzb.zze();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcjj.this.zzL();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzg() {
        if (zzU()) {
            return (int) this.zzi.zzH();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzh() {
        if (zzU()) {
            return (int) this.zzi.zzD();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzi(int i) {
        if (zzU()) {
            this.zzi.zzx(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzj(float f, float f2) {
        zzcip zzcipVar = this.zzn;
        if (zzcipVar != null) {
            zzcipVar.zzf(f, f2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzk() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzl() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzm() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzI();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzn() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzJ();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzo() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzK();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzp() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzL();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx, com.google.android.gms.internal.ads.zzciu
    public final void zzq() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcji
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzG();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzr(final boolean z, final long j) {
        if (this.zzc != null) {
            zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcjj.this.zzQ(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzs(int i) {
        if (this.zzm != i) {
            this.zzm = i;
            if (i == 3) {
                zzY();
                return;
            }
            if (i != 4) {
                return;
            }
            if (this.zze.zza) {
                zzad();
            }
            this.zzd.zzf();
            this.zzb.zze();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzciz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcjj.this.zzI();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzt(int i, int i2) {
        this.zzr = i;
        this.zzs = i2;
        zzaa();
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzu(String str, Exception exc) {
        final String zzZ = zzZ(str, exc);
        String concat = "ExoPlayerAdapter error: ".concat(zzZ);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
        this.zzl = true;
        if (this.zze.zza) {
            zzad();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcja
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzJ(zzZ);
            }
        });
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzv(String str, Exception exc) {
        final String zzZ = zzZ("onLoadException", exc);
        String concat = "ExoPlayerAdapter exception: ".concat(zzZ);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcix
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcjj.this.zzR(zzZ);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final Integer zzw() {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            return zzciiVar.zzj();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzx(String str, String[] strArr, Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.zzk = new String[]{str};
        } else {
            this.zzk = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.zzj;
        boolean z = false;
        if (this.zze.zzk && str2 != null && !str.equals(str2) && this.zzm == 4) {
            z = true;
        }
        this.zzj = str;
        zzV(z, num);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzy(int i) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzF(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzz(int i) {
        zzcii zzciiVar = this.zzi;
        if (zzciiVar != null) {
            zzciiVar.zzG(i);
        }
    }
}
