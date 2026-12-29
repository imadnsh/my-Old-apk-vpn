package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import p000.C9670Sw0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzewg implements zzfdv {
    private final zzfdv zza;
    private final zzfmj zzb;
    private final Context zzc;
    private final zzcgh zzd;

    public zzewg(zzeyj zzeyjVar, zzfmj zzfmjVar, Context context, zzcgh zzcghVar) {
        this.zza = zzeyjVar;
        this.zzb = zzfmjVar;
        this.zzc = context;
        this.zzd = zzcghVar;
    }

    private static final int zzd(WindowInsets windowInsets, int i) {
        RoundedCorner roundedCorner;
        int radius;
        roundedCorner = windowInsets.getRoundedCorner(i);
        if (roundedCorner == null) {
            return 0;
        }
        radius = roundedCorner.getRadius();
        return radius;
    }

    private static final int zze(int i, float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0;
        }
        return (int) Math.ceil(i / f);
    }

    private static final C9670Sw0 zzf(C9670Sw0 c9670Sw0, float f) {
        return f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? C9670Sw0.f14251e : C9670Sw0.m6813c((int) Math.ceil(c9670Sw0.f14252a / f), (int) Math.ceil(c9670Sw0.f14253b / f), (int) Math.ceil(c9670Sw0.f14254c / f), (int) Math.ceil(c9670Sw0.f14255d / f));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        return zzheh.zzk(this.zza.zza(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzewf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzewg.this.zzc((zzfee) obj);
            }
        }, zzcgv.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 7;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v1 com.google.android.gms.internal.ads.zzewh, still in use, count: 4, list:
          (r3v1 com.google.android.gms.internal.ads.zzewh) from 0x02f0: MOVE (r21v0 com.google.android.gms.internal.ads.zzewh) = (r3v1 com.google.android.gms.internal.ads.zzewh)
          (r3v1 com.google.android.gms.internal.ads.zzewh) from 0x01ad: MOVE (r21v4 com.google.android.gms.internal.ads.zzewh) = (r3v1 com.google.android.gms.internal.ads.zzewh)
          (r3v1 com.google.android.gms.internal.ads.zzewh) from 0x01d6: MOVE (r21v5 com.google.android.gms.internal.ads.zzewh) = (r3v1 com.google.android.gms.internal.ads.zzewh)
          (r3v1 com.google.android.gms.internal.ads.zzewh) from 0x0182: MOVE (r21v7 com.google.android.gms.internal.ads.zzewh) = (r3v1 com.google.android.gms.internal.ads.zzewh)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final com.google.android.gms.internal.ads.zzewh zzc(com.google.android.gms.internal.ads.zzfee r27) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzewg.zzc(com.google.android.gms.internal.ads.zzfee):com.google.android.gms.internal.ads.zzewh");
    }
}
