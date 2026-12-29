package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.impl.C2953R;
import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.HashMap;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcif extends FrameLayout implements zzchw {
    final zzcit zza;
    private final zzcir zzb;
    private final FrameLayout zzc;
    private final View zzd;
    private final zzbkg zze;
    private final long zzf;
    private final zzchx zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String[] zzo;
    private Bitmap zzp;
    private final ImageView zzq;
    private boolean zzr;

    public zzcif(Context context, zzcir zzcirVar, int i, boolean z, zzbkg zzbkgVar, zzciq zzciqVar, zzeaw zzeawVar) {
        super(context);
        zzchx zzchvVar;
        zzbkg zzbkgVar2;
        zzchx zzchxVar;
        this.zzb = zzcirVar;
        this.zze = zzbkgVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.zzc = frameLayout;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzt)).booleanValue()) {
            frameLayout.setBackgroundColor(-16777216);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        Preconditions.checkNotNull(zzcirVar.zzk());
        zzchy zzchyVar = zzcirVar.zzk().zza;
        zzcis zzcisVar = new zzcis(context, zzcirVar.zzs(), zzcirVar.zzm(), zzbkgVar, zzcirVar.zzi());
        if (i == 3) {
            zzchxVar = new zzcln(context, zzcisVar);
            zzbkgVar2 = zzbkgVar;
        } else {
            if (i == 2) {
                zzchvVar = new zzcjj(context, zzcisVar, zzcirVar, z, zzchy.zza(zzcirVar), zzciqVar, zzeawVar);
                zzbkgVar2 = zzbkgVar;
            } else {
                zzbkgVar2 = zzbkgVar;
                zzchvVar = new zzchv(context, zzcirVar, z, zzchy.zza(zzcirVar), zzciqVar, new zzcis(context, zzcirVar.zzs(), zzcirVar.zzm(), zzbkgVar, zzcirVar.zzi()), zzeawVar);
            }
            zzchxVar = zzchvVar;
        }
        this.zzg = zzchxVar;
        View view = new View(context);
        this.zzd = view;
        view.setBackgroundColor(0);
        frameLayout.addView(zzchxVar, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaz)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaw)).booleanValue()) {
            zzD();
        }
        this.zzq = new ImageView(context);
        this.zzf = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaB)).longValue();
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzay)).booleanValue();
        this.zzk = booleanValue;
        if (zzbkgVar2 != null) {
            zzbkgVar2.zzd("spinner_used", true != booleanValue ? "0" : "1");
        }
        this.zza = new zzcit(this);
        zzchxVar.zzb(this);
    }

    private final boolean zzJ() {
        return this.zzq.getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzK, reason: merged with bridge method [inline-methods] */
    public final void zzI(String str, String... strArr) {
        HashMap hashMap = new HashMap();
        Integer zzl = zzl();
        if (zzl != null) {
            hashMap.put("playerId", zzl.toString());
        }
        hashMap.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                hashMap.put(str2, str3);
                str2 = null;
            }
        }
        this.zzb.zze("onVideoEvent", hashMap);
    }

    private final void zzL() {
        zzcir zzcirVar = this.zzb;
        if (zzcirVar.zzj() == null || !this.zzi || this.zzj) {
            return;
        }
        zzcirVar.zzj().getWindow().clearFlags(128);
        this.zzi = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41169h, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void finalize() throws Throwable {
        try {
            this.zza.zza();
            final zzchx zzchxVar = this.zzg;
            if (zzchxVar != null) {
                zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcic
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzchx.this.zzd();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.zza.zzb();
        } else {
            this.zza.zza();
            this.zzm = this.zzl;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcie
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcif.this.zzG(z);
            }
        });
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzchw
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.zza.zzb();
            z = true;
        } else {
            this.zza.zza();
            this.zzm = this.zzl;
            z = false;
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcib(this, z));
    }

    public final void zzA(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzB(i);
    }

    public final void zzB(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzC(i);
    }

    public final void zzC(MotionEvent motionEvent) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.dispatchTouchEvent(motionEvent);
    }

    public final void zzD() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        TextView textView = new TextView(zzchxVar.getContext());
        Resources zzg = com.google.android.gms.ads.internal.zzt.zzh().zzg();
        textView.setText(String.valueOf(zzg == null ? "AdMob - " : zzg.getString(C2953R.string.watermark_label_prefix)).concat(zzchxVar.zza()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout frameLayout = this.zzc;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.bringChildToFront(textView);
    }

    public final void zzE() {
        this.zza.zza();
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            zzchxVar.zzd();
        }
        zzL();
    }

    public final void zzF() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        long zzh = zzchxVar.zzh();
        if (this.zzl == zzh || zzh <= 0) {
            return;
        }
        float f = zzh / 1000.0f;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
            zzI("timeupdate", "time", String.valueOf(f), "totalBytes", String.valueOf(zzchxVar.zzo()), "qoeCachedBytes", String.valueOf(zzchxVar.zzn()), "qoeLoadedBytes", String.valueOf(zzchxVar.zzm()), "droppedFrames", String.valueOf(zzchxVar.zzp()), "reportTime", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
        } else {
            zzI("timeupdate", "time", String.valueOf(f));
        }
        this.zzl = zzh;
    }

    public final /* synthetic */ void zzG(boolean z) {
        zzI("windowFocusChanged", "hasWindowFocus", String.valueOf(z));
    }

    public final /* synthetic */ void zzH() {
        zzI("firstFrameRendered", new String[0]);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zza() {
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzchz(this));
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzb() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null && this.zzm == 0) {
            zzI("canplaythrough", "duration", String.valueOf(zzchxVar.zzg() / 1000.0f), "videoWidth", String.valueOf(zzchxVar.zzk()), "videoHeight", String.valueOf(zzchxVar.zzl()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzc() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcL)).booleanValue()) {
            this.zza.zzb();
        }
        zzcir zzcirVar = this.zzb;
        if (zzcirVar.zzj() != null && !this.zzi) {
            boolean z = (zzcirVar.zzj().getWindow().getAttributes().flags & 128) != 0;
            this.zzj = z;
            if (!z) {
                zzcirVar.zzj().getWindow().addFlags(128);
                this.zzi = true;
            }
        }
        this.zzh = true;
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzd() {
        zzI("pause", new String[0]);
        zzL();
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zze() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcL)).booleanValue()) {
            this.zza.zza();
        }
        zzI(C5126m4.i.f35972j0, new String[0]);
        zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzf(String str, String str2) {
        zzI("error", "what", str, "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzg(String str, String str2) {
        zzI("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzh() {
        if (this.zzr && this.zzp != null && !zzJ()) {
            ImageView imageView = this.zzq;
            imageView.setImageBitmap(this.zzp);
            imageView.invalidate();
            FrameLayout frameLayout = this.zzc;
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(imageView);
        }
        this.zza.zza();
        this.zzm = this.zzl;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new zzcia(this));
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzi() {
        if (this.zzh && zzJ()) {
            this.zzc.removeView(this.zzq);
        }
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null || this.zzp == null) {
            return;
        }
        long elapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
        if (zzchxVar.getBitmap(this.zzp) != null) {
            this.zzr = true;
        }
        long elapsedRealtime2 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - elapsedRealtime;
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            StringBuilder sb = new StringBuilder(String.valueOf(elapsedRealtime2).length() + 26);
            sb.append("Spinner frame grab took ");
            sb.append(elapsedRealtime2);
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
        if (elapsedRealtime2 > this.zzf) {
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.zzk = false;
            this.zzp = null;
            zzbkg zzbkgVar = this.zze;
            if (zzbkgVar != null) {
                zzbkgVar.zzd("spinner_jank", Long.toString(elapsedRealtime2));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzj(int i, int i2) {
        if (this.zzk) {
            zzbji zzbjiVar = zzbjr.zzaA;
            int max = Math.max(i / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue(), 1);
            int max2 = Math.max(i2 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue(), 1);
            Bitmap bitmap = this.zzp;
            if (bitmap != null && bitmap.getWidth() == max && this.zzp.getHeight() == max2) {
                return;
            }
            this.zzp = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            this.zzr = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchw
    public final void zzk() {
        this.zzd.setVisibility(4);
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcid
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcif.this.zzH();
            }
        });
    }

    public final Integer zzl() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            return zzchxVar.zzw();
        }
        return null;
    }

    public final void zzm(int i) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaz)).booleanValue()) {
            this.zzc.setBackgroundColor(i);
            this.zzd.setBackgroundColor(i);
        }
    }

    public final void zzn(int i, int i2, int i3, int i4) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            int length = String.valueOf(i).length();
            StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(i2).length() + 3 + String.valueOf(i3).length() + 3 + String.valueOf(i4).length());
            AbstractC13186t92.m34598p(i, i2, "Set video bounds to x:", ";y:", sb);
            sb.append(";w:");
            sb.append(i3);
            sb.append(";h:");
            sb.append(i4);
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        }
        if (i3 == 0 || i4 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        this.zzc.setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void zzo(String str, String[] strArr) {
        this.zzn = str;
        this.zzo = strArr;
    }

    public final void zzp(float f, float f2) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar != null) {
            zzchxVar.zzj(f, f2);
        }
    }

    public final void zzq(Integer num) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        if (TextUtils.isEmpty(this.zzn)) {
            zzI("no_src", new String[0]);
        } else {
            zzchxVar.zzx(this.zzn, this.zzo, num);
        }
    }

    public final void zzr() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzf();
    }

    public final void zzs() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zze();
    }

    public final void zzt(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzi(i);
    }

    public final void zzu() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zza(true);
        zzchxVar.zzq();
    }

    public final void zzv() {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zza(false);
        zzchxVar.zzq();
    }

    public final void zzw(float f) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzb.zzb(f);
        zzchxVar.zzq();
    }

    public final void zzx(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzy(i);
    }

    public final void zzy(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzz(i);
    }

    public final void zzz(int i) {
        zzchx zzchxVar = this.zzg;
        if (zzchxVar == null) {
            return;
        }
        zzchxVar.zzA(i);
    }
}
