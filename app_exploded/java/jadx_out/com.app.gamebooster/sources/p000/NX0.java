package p000;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NX0 {

    /* renamed from: a */
    public final String f10236a;

    /* renamed from: b */
    public final String f10237b;

    /* renamed from: c */
    public final String f10238c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f10239d;

    /* renamed from: e */
    public final boolean f10240e;

    /* renamed from: f */
    public final boolean f10241f;

    /* renamed from: g */
    public final boolean f10242g;

    /* renamed from: h */
    public final boolean f10243h;

    public NX0(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        this.f10236a = (String) Assertions.checkNotNull(str);
        this.f10237b = str2;
        this.f10238c = str3;
        this.f10239d = codecCapabilities;
        this.f10242g = z;
        this.f10240e = z2;
        this.f10241f = z3;
        this.f10243h = MimeTypes.isVideo(str2);
    }

    /* renamed from: a */
    public static boolean m4994a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(Util.ceilDivide(i, widthAlignment) * widthAlignment, Util.ceilDivide(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ("Nexus 10".equals(r3) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r8) == false) goto L17;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.NX0 m4995h(java.lang.String r8, java.lang.String r9, java.lang.String r10, android.media.MediaCodecInfo.CodecCapabilities r11, boolean r12, boolean r13) {
        /*
            NX0 r0 = new NX0
            r1 = 0
            r2 = 1
            if (r11 == 0) goto L39
            java.lang.String r3 = "adaptive-playback"
            boolean r3 = r11.isFeatureSupported(r3)
            if (r3 == 0) goto L39
            int r3 = androidx.media3.common.util.Util.SDK_INT
            r4 = 22
            if (r3 > r4) goto L37
            java.lang.String r3 = androidx.media3.common.util.Util.MODEL
            java.lang.String r4 = "ODROID-XU3"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L26
            java.lang.String r4 = "Nexus 10"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L37
        L26:
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder"
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L39
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r3 = r3.equals(r8)
            if (r3 == 0) goto L37
            goto L39
        L37:
            r6 = r2
            goto L3a
        L39:
            r6 = r1
        L3a:
            r3 = 21
            if (r11 == 0) goto L48
            int r4 = androidx.media3.common.util.Util.SDK_INT
            if (r4 < r3) goto L48
            java.lang.String r4 = "tunneled-playback"
            boolean r4 = r11.isFeatureSupported(r4)
        L48:
            if (r13 != 0) goto L60
            if (r11 == 0) goto L59
            int r13 = androidx.media3.common.util.Util.SDK_INT
            if (r13 < r3) goto L59
            java.lang.String r13 = "secure-playback"
            boolean r13 = r11.isFeatureSupported(r13)
            if (r13 == 0) goto L59
            goto L60
        L59:
            r7 = r1
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r1 = r8
            goto L66
        L60:
            r7 = r2
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r2 = r9
        L66:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.NX0.m4995h(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean):NX0");
    }

    /* renamed from: b */
    public final C0762LM m4996b(Format format, Format format2) {
        Format format3;
        Format format4;
        int i = !Util.areEqual(format.sampleMimeType, format2.sampleMimeType) ? 8 : 0;
        if (this.f10243h) {
            if (format.rotationDegrees != format2.rotationDegrees) {
                i |= 1024;
            }
            if (!this.f10240e && (format.width != format2.width || format.height != format2.height)) {
                i |= 512;
            }
            if ((!ColorInfo.isEquivalentToAssumedSdrDefault(format.colorInfo) || !ColorInfo.isEquivalentToAssumedSdrDefault(format2.colorInfo)) && !Util.areEqual(format.colorInfo, format2.colorInfo)) {
                i |= 2048;
            }
            if (Util.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f10236a) && !format.initializationDataEquals(format2)) {
                i |= 2;
            }
            if (i == 0) {
                return new C0762LM(this.f10236a, format, format2, format.initializationDataEquals(format2) ? 3 : 2, 0);
            }
            format3 = format;
            format4 = format2;
        } else {
            format3 = format;
            format4 = format2;
            if (format3.channelCount != format4.channelCount) {
                i |= 4096;
            }
            if (format3.sampleRate != format4.sampleRate) {
                i |= 8192;
            }
            if (format3.pcmEncoding != format4.pcmEncoding) {
                i |= 16384;
            }
            String str = this.f10237b;
            if (i == 0 && MimeTypes.AUDIO_AAC.equals(str)) {
                Pair m9280d = AbstractC10137aY0.m9280d(format3);
                Pair m9280d2 = AbstractC10137aY0.m9280d(format4);
                if (m9280d != null && m9280d2 != null) {
                    int intValue = ((Integer) m9280d.first).intValue();
                    int intValue2 = ((Integer) m9280d2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C0762LM(this.f10236a, format3, format4, 3, 0);
                    }
                }
            }
            if (!format3.initializationDataEquals(format4)) {
                i |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str)) {
                i |= 2;
            }
            if (i == 0) {
                return new C0762LM(this.f10236a, format3, format4, 1, 0);
            }
        }
        return new C0762LM(this.f10236a, format3, format4, 0, i);
    }

    /* renamed from: c */
    public final boolean m4997c(Format format, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair m9280d = AbstractC10137aY0.m9280d(format);
        if (m9280d != null) {
            int intValue = ((Integer) m9280d.first).intValue();
            int intValue2 = ((Integer) m9280d.second).intValue();
            boolean equals = MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType);
            int i = 8;
            String str = this.f10237b;
            if (equals) {
                if ("video/avc".equals(str)) {
                    intValue = 8;
                } else if ("video/hevc".equals(str)) {
                    intValue = 2;
                }
                intValue2 = 0;
            }
            if (this.f10243h || intValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10239d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (Util.SDK_INT <= 23 && MimeTypes.VIDEO_VP9.equals(str) && codecProfileLevelArr.length == 0) {
                    int intValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
                    if (intValue3 >= 180000000) {
                        i = 1024;
                    } else if (intValue3 >= 120000000) {
                        i = 512;
                    } else if (intValue3 >= 60000000) {
                        i = 256;
                    } else if (intValue3 >= 30000000) {
                        i = 128;
                    } else if (intValue3 >= 18000000) {
                        i = 64;
                    } else if (intValue3 >= 12000000) {
                        i = 32;
                    } else if (intValue3 >= 7200000) {
                        i = 16;
                    } else if (intValue3 < 3600000) {
                        i = intValue3 >= 1800000 ? 4 : intValue3 >= 800000 ? 2 : 1;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                    if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z)) {
                        if ("video/hevc".equals(str) && 2 == intValue) {
                            String str2 = Util.DEVICE;
                            if (!"sailfish".equals(str2) && !"marlin".equals(str2)) {
                            }
                        }
                    }
                }
                m5001g("codec.profileLevel, " + format.codecs + ", " + this.f10238c);
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m4998d(Format format) {
        int i;
        String str = format.sampleMimeType;
        String str2 = this.f10237b;
        if ((!str2.equals(str) && !str2.equals(AbstractC10137aY0.m9278b(format))) || !m4997c(format, true)) {
            return false;
        }
        if (this.f10243h) {
            int i2 = format.width;
            if (i2 > 0 && (i = format.height) > 0) {
                if (Util.SDK_INT >= 21) {
                    return m5000f(i2, i, format.frameRate);
                }
                boolean z = i2 * i <= AbstractC10137aY0.m9286j();
                if (!z) {
                    m5001g("legacyFrameSize, " + format.width + "x" + format.height);
                }
                return z;
            }
        } else {
            int i3 = Util.SDK_INT;
            if (i3 >= 21) {
                int i4 = format.sampleRate;
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10239d;
                if (i4 != -1) {
                    if (codecCapabilities == null) {
                        m5001g("sampleRate.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        m5001g("sampleRate.aCaps");
                        return false;
                    }
                    if (!audioCapabilities.isSampleRateSupported(i4)) {
                        m5001g("sampleRate.support, " + i4);
                        return false;
                    }
                }
                int i5 = format.channelCount;
                if (i5 != -1) {
                    if (codecCapabilities == null) {
                        m5001g("channelCount.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        m5001g("channelCount.aCaps");
                        return false;
                    }
                    int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i3 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str2) && !MimeTypes.AUDIO_AMR_NB.equals(str2) && !MimeTypes.AUDIO_AMR_WB.equals(str2) && !MimeTypes.AUDIO_AAC.equals(str2) && !MimeTypes.AUDIO_VORBIS.equals(str2) && !MimeTypes.AUDIO_OPUS.equals(str2) && !MimeTypes.AUDIO_RAW.equals(str2) && !MimeTypes.AUDIO_FLAC.equals(str2) && !MimeTypes.AUDIO_ALAW.equals(str2) && !MimeTypes.AUDIO_MLAW.equals(str2) && !MimeTypes.AUDIO_MSGSM.equals(str2))) {
                        int i6 = MimeTypes.AUDIO_AC3.equals(str2) ? 6 : MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
                        StringBuilder m35206q = AbstractC8323vk.m35206q("AssumedMaxChannelAdjustment: ", this.f10236a, ", [", maxInputChannelCount, " to ");
                        m35206q.append(i6);
                        m35206q.append(C5126m4.j.f36039e);
                        Log.m10132w("MediaCodecInfo", m35206q.toString());
                        maxInputChannelCount = i6;
                    }
                    if (maxInputChannelCount < i5) {
                        m5001g("channelCount.support, " + i5);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m4999e(Format format) {
        if (this.f10243h) {
            return this.f10240e;
        }
        Pair m9280d = AbstractC10137aY0.m9280d(format);
        return m9280d != null && ((Integer) m9280d.first).intValue() == 42;
    }

    /* renamed from: f */
    public final boolean m5000f(int i, int i2, double d) {
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f10239d;
        if (codecCapabilities == null) {
            m5001g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m5001g("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Util.SDK_INT;
        if (i3 >= 29) {
            int m5646a = (i3 < 29 || ((bool = AbstractC13426uh0.f58591e) != null && bool.booleanValue())) ? 0 : PX0.m5646a(videoCapabilities, i, i2, d);
            if (m5646a == 2) {
                return true;
            }
            if (m5646a == 1) {
                StringBuilder m2533o = GD0.m2533o(i, "sizeAndRate.cover, ", i2, "x", "@");
                m2533o.append(d);
                m5001g(m2533o.toString());
                return false;
            }
        }
        if (!m4994a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.f10236a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Util.DEVICE)) && m4994a(videoCapabilities, i2, i, d)) {
                    StringBuilder m2533o2 = GD0.m2533o(i, "sizeAndRate.rotated, ", i2, "x", "@");
                    m2533o2.append(d);
                    StringBuilder m34593k = AbstractC13186t92.m34593k("AssumedSupport [", m2533o2.toString(), "] [", str, ", ");
                    m34593k.append(this.f10237b);
                    m34593k.append("] [");
                    m34593k.append(Util.DEVICE_DEBUG_INFO);
                    m34593k.append(C5126m4.j.f36039e);
                    Log.m10126d("MediaCodecInfo", m34593k.toString());
                }
            }
            StringBuilder m2533o3 = GD0.m2533o(i, "sizeAndRate.support, ", i2, "x", "@");
            m2533o3.append(d);
            m5001g(m2533o3.toString());
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public final void m5001g(String str) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("NoSupport [", str, "] [");
        m4597n.append(this.f10236a);
        m4597n.append(", ");
        m4597n.append(this.f10237b);
        m4597n.append("] [");
        m4597n.append(Util.DEVICE_DEBUG_INFO);
        m4597n.append(C5126m4.j.f36039e);
        Log.m10126d("MediaCodecInfo", m4597n.toString());
    }

    public final String toString() {
        return this.f10236a;
    }
}
