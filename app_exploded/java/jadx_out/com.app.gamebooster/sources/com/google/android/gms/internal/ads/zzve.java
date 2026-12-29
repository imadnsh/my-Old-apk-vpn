package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzve implements zzvs {
    private final zzgwr zza;
    private final zzgwr zzb;
    private boolean zzc;

    public zzve(final int i) {
        zzgwr zzgwrVar = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzvd
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                String zzw;
                zzw = zzvf.zzw(i, "ExoPlayer:MediaCodecAsyncAdapter:");
                return new HandlerThread(zzw);
            }
        };
        zzgwr zzgwrVar2 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzvc
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                String zzw;
                zzw = zzvf.zzw(i, "ExoPlayer:MediaCodecQueueingThread:");
                return new HandlerThread(zzw);
            }
        };
        this.zza = zzgwrVar;
        this.zzb = zzgwrVar2;
        this.zzc = true;
    }

    public final void zza(boolean z) {
        this.zzc = z;
    }

    public final zzvf zzb(zzvr zzvrVar) throws IOException {
        Exception exc;
        MediaCodec mediaCodec;
        zzvv zzwrVar;
        int i;
        zzvf zzvfVar;
        Surface surface;
        zzvy zzvyVar = zzvrVar.zza;
        String str = zzvyVar.zza;
        zzvf zzvfVar2 = null;
        try {
            StringBuilder sb = new StringBuilder(str.length() + 12);
            sb.append("createCodec:");
            sb.append(str);
            Trace.beginSection(sb.toString());
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
            } catch (Exception e) {
                exc = e;
            }
        } catch (Exception e2) {
            exc = e2;
            mediaCodec = null;
        }
        try {
            if (this.zzc && Build.VERSION.SDK_INT >= 36) {
                zzwrVar = new zzwr(mediaCodec);
                i = 4;
                zzvfVar = new zzvf(mediaCodec, (HandlerThread) this.zza.zza(), zzwrVar, zzvrVar.zzf, null);
                Trace.endSection();
                surface = zzvrVar.zzd;
                if (surface == null && zzvyVar.zzh && Build.VERSION.SDK_INT >= 35) {
                    i |= 8;
                }
                zzvfVar.zzt(zzvrVar.zzb, surface, null, i);
                return zzvfVar;
            }
            Trace.endSection();
            surface = zzvrVar.zzd;
            if (surface == null) {
                i |= 8;
            }
            zzvfVar.zzt(zzvrVar.zzb, surface, null, i);
            return zzvfVar;
        } catch (Exception e3) {
            exc = e3;
            zzvfVar2 = zzvfVar;
            if (zzvfVar2 != null) {
                zzvfVar2.zzl();
                throw exc;
            }
            if (mediaCodec == null) {
                throw exc;
            }
            mediaCodec.release();
            throw exc;
        }
        zzwrVar = new zzvi(mediaCodec, (HandlerThread) this.zzb.zza(), new zzdt(zzdp.zza), false);
        i = 0;
        zzvfVar = new zzvf(mediaCodec, (HandlerThread) this.zza.zza(), zzwrVar, zzvrVar.zzf, null);
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final /* bridge */ /* synthetic */ zzvu zzc(zzvr zzvrVar) throws IOException {
        throw null;
    }
}
