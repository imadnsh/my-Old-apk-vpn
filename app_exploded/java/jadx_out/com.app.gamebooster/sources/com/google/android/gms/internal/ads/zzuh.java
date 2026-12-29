package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzuh extends zzwf implements zzmj {
    private final Context zzb;
    private final zzsc zzc;
    private final zzsm zzd;
    private final zzvq zze;
    private int zzf;
    private boolean zzg;
    private zzv zzh;
    private zzv zzi;
    private long zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private boolean zzs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzuh(Context context, zzvs zzvsVar, zzwh zzwhVar, boolean z, Handler handler, zzsd zzsdVar, zzsm zzsmVar) {
        super(context.getApplicationContext(), 1, zzvsVar, zzwhVar, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        zzvq zzvqVar = Build.VERSION.SDK_INT >= 35 ? new zzvq(zzvp.zzb) : null;
        this.zzb = context.getApplicationContext();
        this.zzd = zzsmVar;
        this.zze = zzvqVar;
        this.zzo = -1000;
        this.zzc = new zzsc(handler, zzsdVar);
        this.zzq = C1848C.TIME_UNSET;
        this.zzr = C1848C.TIME_UNSET;
        this.zzs = false;
    }

    private static List zzbo(zzwh zzwhVar, zzv zzvVar, boolean z, zzsm zzsmVar) throws zzwj {
        zzvy zza;
        return zzvVar.zzp == null ? zzgzb.zzi() : (!zzsmVar.zzd(zzvVar) || (zza = zzwp.zza(MimeTypes.AUDIO_RAW, false, false)) == null) ? zzwp.zzc(zzwhVar, zzvVar, false, false) : zzgzb.zzj(zza);
    }

    private final void zzbp() {
        long zzg = this.zzd.zzg(zzac());
        if (zzg != Long.MIN_VALUE) {
            if (!this.zzk) {
                zzg = Math.max(this.zzj, zzg);
            }
            this.zzj = zzg;
            this.zzk = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzA(long j, boolean z, boolean z2) throws zzjr {
        super.zzA(j, z, z2);
        this.zzd.zzC();
        this.zzj = j;
        this.zzq = C1848C.TIME_UNSET;
        this.zzr = C1848C.TIME_UNSET;
        this.zzs = false;
        this.zzm = false;
        this.zzn = false;
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzB() {
        this.zzd.zzi();
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzC() {
        zzbp();
        this.zzp = false;
        this.zzd.zzB();
        this.zzn = false;
        this.zzr = C1848C.TIME_UNSET;
        this.zzs = false;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzD() {
        this.zzl = true;
        this.zzh = null;
        this.zzq = C1848C.TIME_UNSET;
        this.zzn = false;
        try {
            this.zzd.zzC();
            super.zzD();
        } catch (Throwable th) {
            super.zzD();
            throw th;
        } finally {
            this.zzc.zzg(((zzwf) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzE() {
        this.zzm = false;
        this.zzn = false;
        this.zzq = C1848C.TIME_UNSET;
        try {
            super.zzE();
            if (this.zzl) {
                this.zzl = false;
                this.zzd.zzD();
            }
        } catch (Throwable th) {
            if (this.zzl) {
                this.zzl = false;
                this.zzd.zzD();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzF() {
        zzvq zzvqVar;
        this.zzd.zzE();
        if (Build.VERSION.SDK_INT < 35 || (zzvqVar = this.zze) == null) {
            return;
        }
        zzvqVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzni, com.google.android.gms.internal.ads.zznk
    public final String zzV() {
        return "MediaCodecAudioRenderer";
    }

    public final /* synthetic */ zzsc zzaB() {
        return this.zzc;
    }

    public final /* synthetic */ zzvq zzaC() {
        return this.zze;
    }

    public final /* synthetic */ void zzaD(boolean z) {
        this.zzm = true;
    }

    public final /* synthetic */ void zzaE(boolean z) {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzab() {
        if (this.zzd.zzn()) {
            this.zzr = C1848C.TIME_UNSET;
            this.zzs = true;
            return true;
        }
        if (!this.zzs || !this.zzp || !zzT() || zzcX()) {
            return false;
        }
        long zzb = zzM().zzb();
        long j = this.zzr;
        if (j != C1848C.TIME_UNSET) {
            return zzb - j < 100;
        }
        this.zzr = zzb;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzac() {
        return super.zzac() && this.zzd.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj {
        int i;
        boolean z;
        String str = zzvVar.zzp;
        if (!zzas.zza(str)) {
            return 128;
        }
        int i2 = zzvVar.zzQ;
        boolean zzbl = zzwf.zzbl(zzvVar);
        if (!zzbl || (i2 != 0 && zzwp.zza(MimeTypes.AUDIO_RAW, false, false) == null)) {
            i = 0;
        } else {
            zzsm zzsmVar = this.zzd;
            zzra zzf = zzsmVar.zzf(zzvVar);
            if (zzf.zzb) {
                i = true != zzf.zzc ? 512 : 1536;
                if (zzf.zzd) {
                    i |= 2048;
                }
            } else {
                i = 0;
            }
            if (zzsmVar.zzd(zzvVar)) {
                return i | 172;
            }
        }
        if (MimeTypes.AUDIO_RAW.equals(str) && !this.zzd.zzd(zzvVar)) {
            return Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        zzsm zzsmVar2 = this.zzd;
        if (!zzsmVar2.zzd(zzfq.zzB(2, zzvVar.zzI, zzvVar.zzK))) {
            return Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        List zzbo = zzbo(zzwhVar, zzvVar, false, zzsmVar2);
        if (zzbo.isEmpty()) {
            return Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        if (!zzbl) {
            return Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        }
        zzvy zzvyVar = (zzvy) zzbo.get(0);
        Context context = this.zzb;
        boolean zzc = zzvyVar.zzc(context, zzvVar);
        if (!zzc) {
            for (int i3 = 1; i3 < zzbo.size(); i3++) {
                zzvy zzvyVar2 = (zzvy) zzbo.get(i3);
                if (zzvyVar2.zzc(context, zzvVar)) {
                    zzc = true;
                    z = false;
                    zzvyVar = zzvyVar2;
                    break;
                }
            }
        }
        z = true;
        int i4 = true != zzc ? 3 : 4;
        int i5 = 8;
        if (zzc && zzvyVar.zze(zzvVar)) {
            i5 = 16;
        }
        return i4 | i5 | 32 | (true != zzvyVar.zzg ? 0 : 64) | (true != z ? 0 : 128) | i;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj {
        return zzwp.zze(this.zzb, zzbo(zzwhVar, zzvVar, false, this.zzd), zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzah(zzv zzvVar) {
        zzK();
        return this.zzd.zzd(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvr zzai(zzvy zzvyVar, zzv zzvVar, MediaCrypto mediaCrypto, float f) {
        zzv[] zzJ = zzJ();
        int length = zzJ.length;
        int i = zzvVar.zzq;
        if (length != 1) {
            for (zzv zzvVar2 : zzJ) {
                if (zzvyVar.zzf(zzvVar, zzvVar2).zzd != 0) {
                    i = Math.max(i, zzvVar2.zzq);
                }
            }
        }
        String str = zzvyVar.zza;
        this.zzf = i;
        int i2 = zzal.zza;
        this.zzg = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = zzvyVar.zzc;
        int i3 = this.zzf;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i4 = zzvVar.zzI;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = zzvVar.zzK;
        mediaFormat.setInteger("sample-rate", i5);
        zzek.zza(mediaFormat, zzvVar.zzs);
        zzek.zzb(mediaFormat, "max-input-size", i3);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        String str3 = zzvVar.zzp;
        if (MimeTypes.AUDIO_AC4.equals(str3)) {
            Pair zze = zzdr.zze(zzvVar);
            if (zze != null) {
                zzek.zzb(mediaFormat, "profile", ((Integer) zze.first).intValue());
                zzek.zzb(mediaFormat, "level", ((Integer) zze.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        zzsm zzsmVar = this.zzd;
        if (zzsmVar.zze(zzfq.zzB(4, i4, i5)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzo));
        }
        if (Objects.equals(str3, "audio/iamf")) {
            zzqp zzs = zzsmVar.zzs();
            if (zzs == null) {
                zzeh.zzc("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                int zza = zzuf.zza(zzs);
                int bitCount = Integer.bitCount(zza);
                mediaFormat.setInteger("channel-mask", zza);
                mediaFormat.setInteger("max-output-channel-count", bitCount);
            }
        }
        zzbk(mediaFormat);
        this.zzi = (!MimeTypes.AUDIO_RAW.equals(zzvyVar.zzb) || MimeTypes.AUDIO_RAW.equals(str3)) ? null : zzvVar;
        return zzvr.zza(zzvyVar, mediaFormat, zzvVar, null, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        int i;
        int i2;
        zzjj zzf = zzvyVar.zzf(zzvVar, zzvVar2);
        int i3 = zzf.zze;
        if (zzaH(zzvVar2)) {
            i3 |= 32768;
        }
        String str = zzvyVar.zza;
        if (zzvVar2.zzq > this.zzf) {
            i3 |= 64;
        }
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = zzf.zzd;
        }
        return new zzjj(str, zzvVar, zzvVar2, i2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final long zzak(long j, long j2, boolean z) {
        zzsm zzsmVar = this.zzd;
        boolean z2 = false;
        if (zzsmVar.zzn() && this.zzq != C1848C.TIME_UNSET) {
            z2 = true;
        }
        if (!this.zzp) {
            if (z2 || super.zzac()) {
                return C1848C.MICROS_PER_SECOND;
            }
            return 10000L;
        }
        long zzy = zzsmVar.zzy();
        if (this.zzn && z2 && zzy != C1848C.TIME_UNSET) {
            return Math.max(10000L, (long) ((Math.min(zzy, this.zzq - j) / (zzj() != null ? zzj().zzb : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        int i = -1;
        for (zzv zzvVar2 : zzvVarArr) {
            int i2 = zzvVar2.zzK;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            MediaFormat zzaM = zzaM();
            i = (zzaM == null || !zzaM.containsKey("sample-rate")) ? -1 : zzaM.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzam(String str, zzvr zzvrVar, long j, long j2) {
        this.zzc.zzb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzan(String str) {
        this.zzc.zzf(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzao(Exception exc) {
        zzeh.zzf("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzap(zzme zzmeVar) throws zzjr {
        zzv zzvVar = zzmeVar.zzb;
        zzvVar.getClass();
        this.zzh = zzvVar;
        zzjj zzap = super.zzap(zzmeVar);
        this.zzc.zzc(zzvVar, zzap);
        return zzap;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaq(zzv zzvVar, MediaFormat mediaFormat) throws zzjr {
        int integer;
        zzv zzvVar2 = this.zzi;
        zzhcn zzhcnVar = null;
        if (zzvVar2 != null) {
            zzvVar = zzvVar2;
        } else if (zzaK() != null) {
            mediaFormat.getClass();
            int integer2 = MimeTypes.AUDIO_RAW.equals(zzvVar.zzp) ? zzvVar.zzL : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? zzfq.zzC(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            int integer3 = mediaFormat.getInteger("channel-count");
            int i = zzvVar.zzJ;
            if (i == -1 || zzvVar.zzI != integer3) {
                i = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer3) {
                i = integer;
            }
            zzt zztVar = new zzt();
            zztVar.zzo(MimeTypes.AUDIO_RAW);
            zztVar.zzK(integer2);
            zztVar.zzL(zzvVar.zzM);
            zztVar.zzM(zzvVar.zzN);
            zztVar.zzl(zzvVar.zzl);
            zztVar.zza(zzvVar.zza);
            zztVar.zzc(zzvVar.zzb);
            zztVar.zzd(zzvVar.zzc);
            zztVar.zze(zzvVar.zzd);
            zztVar.zzf(zzvVar.zze);
            zztVar.zzg(zzvVar.zzf);
            zztVar.zzH(integer3);
            zztVar.zzI(i);
            zztVar.zzJ(mediaFormat.getInteger("sample-rate"));
            zzvVar = zztVar.zzQ();
            if (this.zzg) {
                zzhcnVar = zzaic.zza(zzvVar.zzI);
            }
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                if (zzaJ()) {
                    zzK();
                }
                zzgvz.zzh(i2 >= 29);
            }
            zzsm zzsmVar = this.zzd;
            zzse zzseVar = new zzse(zzvVar);
            zzseVar.zza(zzhcnVar);
            zzseVar.zzb(zzN());
            zzseVar.zzc(zzO());
            zzsmVar.zzh(zzseVar.zzd());
            zzbf();
        } catch (zzsh e) {
            throw zzQ(e, e.zza, false, 5001);
        }
    }

    public final void zzar() {
        this.zzk = true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzas() {
        this.zzd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzat(long j, long j2, zzvu zzvuVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr {
        byteBuffer.getClass();
        this.zzq = C1848C.TIME_UNSET;
        if (this.zzi != null && (i2 & 2) != 0) {
            zzvuVar.getClass();
            zzvuVar.zzc(i, false);
            return true;
        }
        if (z) {
            if (zzvuVar != null) {
                zzvuVar.zzc(i, false);
            }
            ((zzwf) this).zza.zzf += i3;
            this.zzd.zzj();
            return true;
        }
        try {
            if (!this.zzd.zzk(byteBuffer, j3, i3)) {
                this.zzq = j3;
                return false;
            }
            if (zzvuVar != null) {
                zzvuVar.zzc(i, false);
            }
            ((zzwf) this).zza.zze += i3;
            return true;
        } catch (zzsi e) {
            zzv zzvVar2 = this.zzh;
            if (zzaJ()) {
                zzK();
            }
            throw zzQ(e, zzvVar2, false, 5001);
        } catch (zzsl e2) {
            if (zzaJ()) {
                zzK();
            }
            throw zzQ(e2, zzvVar, e2.zzb, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzau(zzjg zzjgVar) {
        this.zzc.zzn(zzjgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzav() throws zzjr {
        try {
            this.zzd.zzl();
            if (zzbg() != C1848C.TIME_UNSET) {
                this.zzq = zzbg();
            }
        } catch (zzsl e) {
            throw zzQ(e, e.zzc, e.zzb, true != zzaJ() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaw(long j) {
        this.zzd.zzx(j);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzax(zzjc zzjcVar) {
        zzv zzvVar;
        if (Build.VERSION.SDK_INT < 29 || (zzvVar = zzjcVar.zza) == null || !Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_OPUS) || !zzaJ()) {
            return;
        }
        ByteBuffer byteBuffer = zzjcVar.zze;
        byteBuffer.getClass();
        zzv zzvVar2 = zzjcVar.zza;
        zzvVar2.getClass();
        int i = zzvVar2.zzM;
        if (byteBuffer.remaining() == 8) {
            this.zzd.zzz(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C1848C.NANOS_PER_SECOND));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzni
    public final zzmj zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final long zzg() {
        if (zze() == 2) {
            zzbp();
        }
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final boolean zzh() {
        boolean z = this.zzm;
        this.zzm = false;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzi(zzav zzavVar) {
        this.zzd.zzo(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final zzav zzj() {
        return this.zzd.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public final void zzx(int i, Object obj) throws zzjr {
        zzvq zzvqVar;
        if (i == 2) {
            zzsm zzsmVar = this.zzd;
            obj.getClass();
            zzsmVar.zzA(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            zzd zzdVar = (zzd) obj;
            zzsm zzsmVar2 = this.zzd;
            zzdVar.getClass();
            zzsmVar2.zzr(zzdVar);
            return;
        }
        if (i == 6) {
            zze zzeVar = (zze) obj;
            zzsm zzsmVar3 = this.zzd;
            zzeVar.getClass();
            zzsmVar3.zzu(zzeVar);
            return;
        }
        if (i == 12) {
            this.zzd.zzv((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.zzo = ((Integer) obj).intValue();
            zzvu zzaK = zzaK();
            if (zzaK == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzo));
            zzaK.zzp(bundle);
            return;
        }
        if (i == 19) {
            zzsm zzsmVar4 = this.zzd;
            obj.getClass();
            zzsmVar4.zzw(((Integer) obj).intValue());
            return;
        }
        if (i == 9) {
            zzsm zzsmVar5 = this.zzd;
            obj.getClass();
            zzsmVar5.zzq(((Boolean) obj).booleanValue());
        } else {
            if (i != 10) {
                super.zzx(i, obj);
                return;
            }
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            this.zzd.zzt(intValue);
            if (Build.VERSION.SDK_INT < 35 || (zzvqVar = this.zze) == null) {
                return;
            }
            zzvqVar.zza(intValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzy(boolean z, boolean z2) throws zzjr {
        super.zzy(z, z2);
        this.zzc.zza(((zzwf) this).zza);
        zzK();
        zzsm zzsmVar = this.zzd;
        zzsmVar.zzb(zzL());
        zzsmVar.zzc(zzM());
        zzsmVar.zza(new zzug(this, null));
    }
}
