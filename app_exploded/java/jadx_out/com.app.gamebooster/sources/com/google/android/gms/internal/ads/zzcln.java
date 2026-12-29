package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcln extends zzchx {
    private final zzcis zzc;
    private zzclo zzd;
    private Uri zze;
    private zzchw zzf;
    private boolean zzg;
    private int zzh;

    public zzcln(Context context, zzcis zzcisVar) {
        super(context);
        this.zzh = 1;
        this.zzg = false;
        this.zzc = zzcisVar;
        zzcisVar.zza(this);
    }

    private final boolean zzu() {
        int i = this.zzh;
        return (i == 1 || i == 2 || this.zzd == null) ? false : true;
    }

    private final void zzv(int i) {
        if (i == 4) {
            this.zzc.zze();
            this.zzb.zzd();
        } else if (this.zzh == 4) {
            this.zzc.zzf();
            this.zzb.zze();
        }
        this.zzh = i;
    }

    @Override // com.google.android.gms.internal.ads.zzchx, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41169h, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.google.android.gms.internal.ads.zzchx, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public final String toString() {
        String name = zzcln.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return GD0.m2530l(name, "@", new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), hexString);
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final String zza() {
        return "ImmersivePlayer";
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzb(zzchw zzchwVar) {
        this.zzf = zzchwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzc(String str) {
        if (str != null) {
            Uri parse = Uri.parse(str);
            this.zze = parse;
            this.zzd = new zzclo(parse.toString());
            zzv(3);
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcln.this.zzr();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzd() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView stop");
        zzclo zzcloVar = this.zzd;
        if (zzcloVar != null) {
            zzcloVar.zzd();
            this.zzd = null;
            zzv(1);
        }
        this.zzc.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zze() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView play");
        if (zzu()) {
            this.zzd.zzb();
            zzv(4);
            this.zza.zza();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcln.this.zzs();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzf() {
        com.google.android.gms.ads.internal.util.zze.zza("AdImmersivePlayerView pause");
        if (zzu() && this.zzd.zza()) {
            this.zzd.zzc();
            zzv(5);
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcll
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcln.this.zzt();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzg() {
        return zzu() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzh() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzi(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("AdImmersivePlayerView seek ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final void zzj(float f, float f2) {
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzk() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzl() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzm() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzn() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final long zzo() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzchx
    public final int zzp() {
        return zzu() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzchx, com.google.android.gms.internal.ads.zzciu
    public final void zzq() {
        if (this.zzd != null) {
            this.zzb.zzc();
        }
    }

    public final /* synthetic */ void zzr() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            zzchwVar.zzb();
        }
    }

    public final /* synthetic */ void zzs() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            if (!this.zzg) {
                zzchwVar.zzk();
                this.zzg = true;
            }
            this.zzf.zzc();
        }
    }

    public final /* synthetic */ void zzt() {
        zzchw zzchwVar = this.zzf;
        if (zzchwVar != null) {
            zzchwVar.zzd();
        }
    }
}
