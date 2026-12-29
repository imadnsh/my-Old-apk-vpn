package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.media3.common.MimeTypes;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import org.apache.commons.net.bsd.RCommandClient;
import org.apache.commons.net.bsd.RLoginClient;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzvy {
    public static final /* synthetic */ int zzi = 0;
    private static final zzgwr zzj = zzgwu.zza(zzvx.zza);
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final MediaCodecInfo.CodecCapabilities zzd;
    public final boolean zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    private final boolean zzk;
    private int zzl;
    private int zzm;
    private float zzn;

    public zzvy(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        str.getClass();
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = codecCapabilities;
        this.zzg = z;
        this.zze = z4;
        this.zzf = z6;
        this.zzh = z7;
        this.zzk = zzas.zzb(str2);
        this.zzn = -3.4028235E38f;
        this.zzl = -1;
        this.zzm = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (r3.equals("Fairphone") == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.ads.zzvy zza(java.lang.String r12, java.lang.String r13, java.lang.String r14, android.media.MediaCodecInfo.CodecCapabilities r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        /*
            com.google.android.gms.internal.ads.zzvy r0 = new com.google.android.gms.internal.ads.zzvy
            r1 = 1
            r2 = 0
            if (r15 == 0) goto L10
            java.lang.String r3 = "adaptive-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L10
            r8 = r1
            goto L11
        L10:
            r8 = r2
        L11:
            if (r15 == 0) goto L1d
            java.lang.String r3 = "tunneled-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L1d
            r9 = r1
            goto L1e
        L1d:
            r9 = r2
        L1e:
            if (r15 == 0) goto L2a
            java.lang.String r3 = "secure-playback"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L2a
            r10 = r1
            goto L2b
        L2a:
            r10 = r2
        L2b:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 35
            if (r3 < r4) goto L8c
            if (r15 == 0) goto L8c
            java.lang.String r3 = "detached-surface"
            boolean r3 = r15.isFeatureSupported(r3)
            if (r3 == 0) goto L8c
            com.google.android.gms.internal.ads.zzgwr r3 = com.google.android.gms.internal.ads.zzvy.zzj
            java.lang.Object r3 = r3.zza()
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L4e
            int r3 = r3.intValue()
            r4 = 202604(0x3176c, float:2.83909E-40)
            if (r3 <= r4) goto L5a
        L4e:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r11 = r1
            r1 = r12
            goto L97
        L5a:
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r4 = "Xiaomi"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = "OPPO"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = "realme"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = "motorola"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = "LENOVO"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L8c
            java.lang.String r4 = "Fairphone"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L4e
        L8c:
            r1 = r12
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r11 = r2
            r2 = r13
        L97:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvy.zza(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.internal.ads.zzvy");
    }

    private final boolean zzj(zzv zzvVar) {
        String str = this.zzb;
        return str.equals(zzvVar.zzp) || str.equals(zzwp.zzg(zzvVar));
    }

    private final boolean zzk(Context context, zzv zzvVar, boolean z) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        zzdq zzf = zzdr.zzf(zzvVar);
        String str = zzvVar.zzp;
        char c = 65535;
        if (str != null && str.equals("video/mv-hevc")) {
            String zzh = zzas.zzh(this.zzc);
            if (zzh.equals("video/mv-hevc")) {
                return true;
            }
            if (zzh.equals("video/hevc")) {
                int i = zzwp.zza;
                String zzk = zzgv.zzk(zzvVar.zzs);
                if (zzk == null) {
                    zzf = null;
                } else {
                    String trim = zzk.trim();
                    String str2 = zzfq.zza;
                    zzf = zzdr.zzg(zzk, trim.split("\\.", -1), zzvVar.zzG);
                }
            }
        }
        if (zzf == null) {
            return true;
        }
        if (!zzf.zzc()) {
            return false;
        }
        int zza = zzf.zza();
        int zzb = zzf.zzb();
        int i2 = 8;
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            String str3 = this.zzb;
            int hashCode = str3.hashCode();
            if (hashCode != -1662735862) {
                if (hashCode != -1662541442) {
                    if (hashCode == 1331836730 && str3.equals("video/avc")) {
                        c = 0;
                    }
                } else if (str3.equals("video/hevc")) {
                    c = 1;
                }
            } else if (str3.equals("video/av01")) {
                c = 2;
            }
            if (c == 0) {
                zzb = 0;
                zza = 8;
            } else if (c == 1 || c == 2) {
                zzb = 0;
                zza = 2;
            }
        }
        if (!this.zzk && !this.zzb.equals(MimeTypes.AUDIO_AC4) && zza != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] zzb2 = zzb();
        String str4 = this.zzb;
        if (str4.equals(MimeTypes.AUDIO_AC4) && zzb2.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities != null && (audioCapabilities = codecCapabilities.getAudioCapabilities()) != null && audioCapabilities.getMaxInputChannelCount() > 18) {
                i2 = 16;
            }
            zzb2 = zzfq.zzS(context) ? new MediaCodecInfo.CodecProfileLevel[]{zzwp.zzf(IronSourceError.ERROR_RV_LOAD_DURING_LOAD, i2)} : new MediaCodecInfo.CodecProfileLevel[]{zzwp.zzf(FTPReply.PATHNAME_CREATED, i2), zzwp.zzf(RLoginClient.DEFAULT_PORT, i2), zzwp.zzf(RCommandClient.DEFAULT_PORT, i2), zzwp.zzf(IronSourceError.ERROR_RV_LOAD_DURING_LOAD, i2), zzwp.zzf(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, i2)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzb2) {
            if (codecProfileLevel.profile == zza && (codecProfileLevel.level >= zzb || !z)) {
                int i3 = zzal.zza;
                if ("video/hevc".equals(str4) && zza == 2) {
                    String str5 = Build.DEVICE;
                    if (!"sailfish".equals(str5) && !"marlin".equals(str5)) {
                    }
                }
                return true;
            }
        }
        String str6 = zzvVar.zzk;
        String str7 = this.zzc;
        zzn(AbstractC8432xM.m35722h(new StringBuilder(str7.length() + String.valueOf(str6).length() + 22), "codec.profileLevel, ", str6, ", ", str7));
        return false;
    }

    private final boolean zzl(zzv zzvVar) {
        return (Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_FLAC) && zzvVar.zzL == 22 && Build.VERSION.SDK_INT < 34 && this.zza.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static Point zzm(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zzfq.zza;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    private final void zzn(String str) {
        String str2 = zzfq.zza;
        String str3 = this.zzb;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length();
        String str4 = this.zza;
        StringBuilder sb = new StringBuilder(str4.length() + length3 + 14 + 2 + length + 3 + length2 + 1);
        AbstractC8323vk.m35210u(sb, "NoSupport [", str, "] [", str4);
        AbstractC8323vk.m35210u(sb, ", ", str3, "] [", str2);
        sb.append(C5126m4.j.f36039e);
        zzeh.zza("MediaCodecInfo", sb.toString());
    }

    private static boolean zzo(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point zzm = zzm(videoCapabilities, i, i2);
        int i3 = zzm.x;
        int i4 = zzm.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double floor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, floor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
    }

    public final String toString() {
        return this.zza;
    }

    public final MediaCodecInfo.CodecProfileLevel[] zzb() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public final boolean zzc(Context context, zzv zzvVar) {
        int i;
        if (!zzj(zzvVar) || !zzk(context, zzvVar, true) || !zzl(zzvVar)) {
            return false;
        }
        if (this.zzk) {
            int i2 = zzvVar.zzw;
            if (i2 <= 0 || (i = zzvVar.zzx) <= 0) {
                return true;
            }
            return zzg(i2, i, zzvVar.zzA);
        }
        int i3 = zzvVar.zzK;
        if (i3 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
            if (codecCapabilities == null) {
                zzn("sampleRate.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                zzn("sampleRate.aCaps");
                return false;
            }
            if (!audioCapabilities.isSampleRateSupported(i3)) {
                zzn(AbstractC13186t92.m34591i(i3, "sampleRate.support, ", new StringBuilder(String.valueOf(i3).length() + 20)));
                return false;
            }
        }
        int i4 = zzvVar.zzI;
        if (i4 != -1) {
            MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.zzd;
            if (codecCapabilities2 == null) {
                zzn("channelCount.caps");
                return false;
            }
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities2.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                zzn("channelCount.aCaps");
                return false;
            }
            String str = this.zza;
            String str2 = this.zzb;
            int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
            if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2)) {
                int i5 = MimeTypes.AUDIO_AC3.equals(str2) ? 6 : MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                StringBuilder sb = new StringBuilder(MA2.m4656e(String.valueOf(maxInputChannelCount).length() + str.length() + 32 + 4, 1, String.valueOf(i5)));
                sb.append("AssumedMaxChannelAdjustment: ");
                sb.append(str);
                sb.append(", [");
                sb.append(maxInputChannelCount);
                sb.append(" to ");
                sb.append(i5);
                sb.append(C5126m4.j.f36039e);
                zzeh.zzc("MediaCodecInfo", sb.toString());
                maxInputChannelCount = i5;
            }
            if (maxInputChannelCount < i4) {
                zzn(AbstractC13186t92.m34591i(i4, "channelCount.support, ", new StringBuilder(String.valueOf(i4).length() + 22)));
                return false;
            }
        }
        return true;
    }

    public final boolean zzd(Context context, zzv zzvVar) {
        return zzj(zzvVar) && zzk(context, zzvVar, false) && zzl(zzvVar);
    }

    public final boolean zze(zzv zzvVar) {
        if (this.zzk) {
            return this.zze;
        }
        zzdq zzf = zzdr.zzf(zzvVar);
        return zzf != null && zzf.zzc() && zzf.zza() == 42;
    }

    public final zzjj zzf(zzv zzvVar, zzv zzvVar2) {
        zzv zzvVar3;
        zzv zzvVar4;
        int i;
        String str = zzvVar.zzp;
        String str2 = zzvVar2.zzp;
        int i2 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.zzk) {
            if (zzvVar.zzB != zzvVar2.zzB) {
                i2 |= 1024;
            }
            boolean z = (zzvVar.zzw == zzvVar2.zzw && zzvVar.zzx == zzvVar2.zzx) ? false : true;
            if (!this.zze && z) {
                i2 |= 512;
            }
            zzi zziVar = zzvVar.zzG;
            if ((!zzi.zza(zziVar) || !zzi.zza(zzvVar2.zzG)) && !Objects.equals(zziVar, zzvVar2.zzG)) {
                i2 |= 2048;
            }
            String str3 = this.zza;
            int i3 = zzal.zza;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !zzvVar.zzd(zzvVar2)) {
                i2 |= 2;
            }
            int i4 = zzvVar.zzy;
            if (i4 != -1 && (i = zzvVar.zzz) != -1 && i4 == zzvVar2.zzy && i == zzvVar2.zzz && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(str2, MimeTypes.VIDEO_DOLBY_VISION)) {
                Pair zze = zzdr.zze(zzvVar);
                Pair zze2 = zzdr.zze(zzvVar2);
                if (zze == null || zze2 == null || !((Integer) zze.first).equals(zze2.first)) {
                    i2 = 2;
                }
            }
            if (i2 == 0) {
                return new zzjj(str3, zzvVar, zzvVar2, true == zzvVar.zzd(zzvVar2) ? 3 : 2, 0);
            }
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
        } else {
            zzvVar3 = zzvVar;
            zzvVar4 = zzvVar2;
            if (zzvVar3.zzI != zzvVar4.zzI) {
                i2 |= 4096;
            }
            if (zzvVar3.zzK != zzvVar4.zzK) {
                i2 |= 8192;
            }
            if (zzvVar3.zzL != zzvVar4.zzL) {
                i2 |= 16384;
            }
            if (i2 == 0) {
                String str4 = this.zzb;
                if (str4.equals(MimeTypes.AUDIO_AAC) || str4.equals(MimeTypes.AUDIO_AC4)) {
                    Pair zze3 = zzdr.zze(zzvVar3);
                    Pair zze4 = zzdr.zze(zzvVar4);
                    if (zze3 != null && zze4 != null) {
                        int intValue = ((Integer) zze3.first).intValue();
                        int intValue2 = ((Integer) zze4.first).intValue();
                        if (intValue == 42 && intValue2 == 42) {
                            return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                        }
                        if (str4.equals(MimeTypes.AUDIO_AC4) && zze3.equals(zze4)) {
                            return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                        }
                    }
                }
            }
            if (i2 == 0) {
                String str5 = this.zzb;
                if (str5.equals(MimeTypes.AUDIO_E_AC3_JOC) || str5.equals(MimeTypes.AUDIO_E_AC3)) {
                    return new zzjj(this.zza, zzvVar3, zzvVar4, 3, 0);
                }
            }
            if (!zzvVar3.zzd(zzvVar4)) {
                i2 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.zzb)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new zzjj(this.zza, zzvVar3, zzvVar4, 1, 0);
            }
        }
        return new zzjj(this.zza, zzvVar3, zzvVar4, 0, i2);
    }

    public final boolean zzg(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null) {
            zzn("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            zzn("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int zza = zzwa.zza(videoCapabilities, i, i2, d);
            if (zza != 2) {
                if (zza == 1) {
                    StringBuilder sb = new StringBuilder(MA2.m4656e(String.valueOf(i).length() + 20, 1, String.valueOf(i2)) + String.valueOf(d).length());
                    AbstractC13186t92.m34598p(i, i2, "sizeAndRate.cover, ", "x", sb);
                    sb.append("@");
                    sb.append(d);
                    zzn(sb.toString());
                    return false;
                }
            }
            return true;
        }
        if (!zzo(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.zza;
                int i3 = zzal.zza;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && zzo(videoCapabilities, i2, i, d)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + MA2.m4652a(i, 22) + 1 + String.valueOf(d).length());
                    AbstractC13186t92.m34598p(i, i2, "sizeAndRate.rotated, ", "x", sb2);
                    sb2.append("@");
                    sb2.append(d);
                    String sb3 = sb2.toString();
                    String str2 = this.zzb;
                    int length = str.length();
                    String str3 = zzfq.zza;
                    int length2 = String.valueOf(str2).length();
                    StringBuilder sb4 = new StringBuilder(sb3.length() + 19 + length + 2 + length2 + 3 + String.valueOf(str3).length() + 1);
                    sb4.append("AssumedSupport [");
                    sb4.append(sb3);
                    sb4.append("] [");
                    sb4.append(str);
                    AbstractC8323vk.m35210u(sb4, ", ", str2, "] [", str3);
                    sb4.append(C5126m4.j.f36039e);
                    zzeh.zza("MediaCodecInfo", sb4.toString());
                }
            }
            StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + MA2.m4652a(i, 22) + 1 + String.valueOf(d).length());
            AbstractC13186t92.m34598p(i, i2, "sizeAndRate.support, ", "x", sb5);
            sb5.append("@");
            sb5.append(d);
            zzn(sb5.toString());
            return false;
        }
        return true;
    }

    public final float zzh(int i, int i2) {
        if (!this.zzk) {
            return -3.4028235E38f;
        }
        float f = this.zzn;
        if (f != -3.4028235E38f && this.zzl == i && this.zzm == i2) {
            return f;
        }
        float f2 = 1024.0f;
        if (!zzg(i, i2, 1024.0d)) {
            float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            while (true) {
                float f4 = f2 - f3;
                if (Math.abs(f4) <= 5.0f) {
                    break;
                }
                float f5 = (f4 / 2.0f) + f3;
                boolean zzg = zzg(i, i2, f5);
                if (true == zzg) {
                    f3 = f5;
                }
                if (true != zzg) {
                    f2 = f5;
                }
            }
            f2 = f3;
        }
        this.zzn = f2;
        this.zzl = i;
        this.zzm = i2;
        return f2;
    }

    public final Point zzi(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.zzd;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return zzm(videoCapabilities, i, i2);
    }
}
