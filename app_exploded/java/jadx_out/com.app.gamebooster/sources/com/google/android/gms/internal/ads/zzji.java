package com.google.android.gms.internal.ads;

import java.util.Locale;
import p000.AbstractC0804Lz;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzji {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;

    public final String toString() {
        int i = this.zza;
        int i2 = this.zzb;
        int i3 = this.zzc;
        int i4 = this.zzd;
        int i5 = this.zze;
        int i6 = this.zzf;
        int i7 = this.zzg;
        int i8 = this.zzh;
        int i9 = this.zzi;
        int i10 = this.zzj;
        long j = this.zzk;
        int i11 = this.zzl;
        String str = zzfq.zza;
        Locale locale = Locale.US;
        StringBuilder m2533o = GD0.m2533o(i, "DecoderCounters {\n decoderInits=", i2, ",\n decoderReleases=", "\n queuedInputBuffers=");
        AbstractC0804Lz.m4601r(i3, i4, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", m2533o);
        AbstractC0804Lz.m4601r(i5, i6, "\n skippedOutputBuffers=", "\n droppedBuffers=", m2533o);
        AbstractC0804Lz.m4601r(i7, i8, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", m2533o);
        AbstractC0804Lz.m4601r(i9, i10, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", m2533o);
        m2533o.append(j);
        m2533o.append("\n videoFrameProcessingOffsetCount=");
        m2533o.append(i11);
        m2533o.append("\n}");
        return m2533o.toString();
    }

    public final synchronized void zza() {
    }
}
