package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzbze extends zzbzk {
    private String zza;
    private boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final Object zzi;
    private final zzcly zzj;
    private final Activity zzk;
    private zzcoj zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbzl zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    static {
        CollectionUtils.setOf(C5126m4.e.f35834c, C5126m4.e.f35833b, "top-center", "center", C5126m4.e.f35836e, C5126m4.e.f35835d, "bottom-center");
    }

    public zzbze(zzcly zzclyVar, zzbzl zzbzlVar) {
        super(zzclyVar, "resize");
        this.zza = C5126m4.e.f35833b;
        this.zzb = true;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = -1;
        this.zzi = new Object();
        this.zzj = zzclyVar;
        this.zzk = zzclyVar.zzj();
        this.zzo = zzbzlVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public final void zzf(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmD)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmE)).booleanValue()) {
            View view = (View) this.zzj;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmF)).booleanValue()) {
                try {
                    ViewGroup viewGroup2 = this.zzr;
                    zzcly zzclyVar = this.zzj;
                    viewGroup2.addView((View) zzclyVar);
                    zzclyVar.zzaf(this.zzl);
                } catch (IllegalStateException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to add webview back to view hierarchy.", e);
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "MraidCallResizeHandler.collapseInternal");
                }
            } else {
                ViewGroup viewGroup3 = this.zzr;
                zzcly zzclyVar2 = this.zzj;
                viewGroup3.addView((View) zzclyVar2);
                zzclyVar2.zzaf(this.zzl);
            }
        }
        if (z) {
            zzk(BuildConfig.FLAVOR);
            zzbzl zzbzlVar = this.zzo;
            if (zzbzlVar != null) {
                zzbzlVar.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fd A[Catch: all -> 0x0014, TryCatch #1 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:10:0x0017, B:12:0x001f, B:13:0x0024, B:15:0x0026, B:17:0x0030, B:18:0x0035, B:20:0x0037, B:22:0x003d, B:23:0x0042, B:25:0x0044, B:27:0x0052, B:28:0x0063, B:30:0x0071, B:31:0x0082, B:33:0x0090, B:34:0x00a1, B:36:0x00af, B:37:0x00c0, B:39:0x00ce, B:40:0x00dc, B:42:0x00ea, B:43:0x00ec, B:45:0x00f0, B:47:0x00f4, B:49:0x00fa, B:52:0x0102, B:55:0x0128, B:60:0x0136, B:62:0x026d, B:63:0x0272, B:65:0x0274, B:67:0x0291, B:69:0x029d, B:70:0x02d6, B:87:0x038d, B:88:0x03bc, B:90:0x03d4, B:91:0x03f0, B:93:0x03f8, B:94:0x03ff, B:95:0x0426, B:99:0x0429, B:101:0x0457, B:102:0x0469, B:104:0x0394, B:105:0x039b, B:106:0x03a2, B:107:0x03a9, B:108:0x03af, B:109:0x03b6, B:126:0x02d3, B:127:0x046b, B:128:0x0470, B:130:0x0141, B:132:0x0145, B:147:0x01a1, B:148:0x01ab, B:150:0x01fd, B:152:0x0201, B:154:0x0205, B:158:0x0210, B:159:0x021f, B:162:0x0247, B:165:0x0257, B:166:0x024d, B:168:0x0255, B:169:0x023e, B:171:0x0244, B:173:0x01af, B:174:0x01b9, B:176:0x01c0, B:177:0x01cc, B:178:0x01d4, B:179:0x01e7, B:180:0x01f3, B:199:0x025c, B:201:0x0264, B:202:0x0472, B:203:0x0477, B:205:0x0479, B:206:0x047e), top: B:3:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.util.Map r21) {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbze.zza(java.util.Map):void");
    }

    public final void zzb(final boolean z) {
        synchronized (this.zzi) {
            try {
                if (this.zzp != null) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmC)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        zzf(z);
                    } else {
                        zzcgv.zzf.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbzd
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzbze.this.zzf(z);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(int i, int i2, boolean z) {
        synchronized (this.zzi) {
            this.zzc = i;
            this.zzd = i2;
        }
    }

    public final boolean zzd() {
        boolean z;
        synchronized (this.zzi) {
            z = this.zzp != null;
        }
        return z;
    }

    public final void zze(int i, int i2) {
        this.zzc = i;
        this.zzd = i2;
    }
}
