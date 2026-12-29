package p000;

import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: aY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10137aY0 {

    /* renamed from: a */
    public static final Pattern f20118a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b */
    public static final HashMap f20119b = new HashMap();

    /* renamed from: c */
    public static int f20120c = -1;

    /* renamed from: a */
    public static void m9277a(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (Util.SDK_INT < 26 && Util.DEVICE.equals("R9") && arrayList.size() == 1 && ((NX0) arrayList.get(0)).f10236a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(NX0.m4995h("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, false));
            }
            Collections.sort(arrayList, new C0880NA(new C12088mV0(16), 3));
        }
        int i = Util.SDK_INT;
        if (i < 21 && arrayList.size() > 1) {
            String str2 = ((NX0) arrayList.get(0)).f10236a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new C0880NA(new C12088mV0(17), 3));
            }
        }
        if (i >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((NX0) arrayList.get(0)).f10236a)) {
            return;
        }
        arrayList.add((NX0) arrayList.remove(0));
    }

    /* renamed from: b */
    public static String m9278b(Format format) {
        Pair m9280d;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(format.sampleMimeType)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) || (m9280d = m9280d(format)) == null) {
            return null;
        }
        int intValue = ((Integer) m9280d.first).intValue();
        if (intValue == 16 || intValue == 256) {
            return "video/hevc";
        }
        if (intValue == 512) {
            return "video/avc";
        }
        if (intValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    /* renamed from: c */
    public static String m9279c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(MimeTypes.AUDIO_AC3) && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03a1 A[Catch: NumberFormatException -> 0x03af, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x03af, blocks: (B:208:0x0352, B:210:0x0366, B:221:0x0384, B:224:0x03a1), top: B:207:0x0352 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0223  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair m9280d(androidx.media3.common.Format r34) {
        /*
            Method dump skipped, instructions count: 2456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10137aY0.m9280d(androidx.media3.common.Format):android.util.Pair");
    }

    /* renamed from: e */
    public static synchronized List m9281e(String str, boolean z, boolean z2) {
        synchronized (AbstractC10137aY0.class) {
            try {
                XX0 xx0 = new XX0(str, z, z2);
                HashMap hashMap = f20119b;
                List list = (List) hashMap.get(xx0);
                if (list != null) {
                    return list;
                }
                int i = Util.SDK_INT;
                ArrayList m9282f = m9282f(xx0, i >= 21 ? new C6454dm(z, z2) : new X81(28));
                if (z && m9282f.isEmpty() && 21 <= i && i <= 23) {
                    m9282f = m9282f(xx0, new X81(28));
                    if (!m9282f.isEmpty()) {
                        Log.m10132w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((NX0) m9282f.get(0)).f10236a);
                    }
                }
                m9277a(str, m9282f);
                AbstractC12315ns0 m32843q = AbstractC12315ns0.m32843q(m9282f);
                hashMap.put(xx0, m32843q);
                return m32843q;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public static ArrayList m9282f(XX0 xx0, YX0 yx0) {
        String m9279c;
        String str;
        String str2;
        NX0 m4995h;
        boolean isAlias;
        XX0 xx02 = xx0;
        boolean z = xx02.f17716b;
        try {
            ArrayList arrayList = new ArrayList();
            String str3 = xx02.f17715a;
            int mo8142g = yx0.mo8142g();
            boolean mo8143r = yx0.mo8143r();
            int i = 0;
            while (i < mo8142g) {
                MediaCodecInfo mo8138c = yx0.mo8138c(i);
                int i2 = Util.SDK_INT;
                if (i2 >= 29) {
                    isAlias = mo8138c.isAlias();
                    if (isAlias) {
                        i++;
                        xx02 = xx0;
                    }
                }
                String name = mo8138c.getName();
                if (m9284h(mo8138c, name, mo8143r, str3) && (m9279c = m9279c(mo8138c, name, str3)) != null) {
                    try {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mo8138c.getCapabilitiesForType(m9279c);
                        boolean mo8140e = yx0.mo8140e("tunneled-playback", m9279c, capabilitiesForType);
                        boolean mo8141f = yx0.mo8141f("tunneled-playback", capabilitiesForType);
                        boolean z2 = xx02.f17717c;
                        if ((z2 || !mo8141f) && (!z2 || mo8140e)) {
                            boolean mo8140e2 = yx0.mo8140e("secure-playback", m9279c, capabilitiesForType);
                            boolean mo8141f2 = yx0.mo8141f("secure-playback", capabilitiesForType);
                            if ((z || !mo8141f2) && (!z || mo8140e2)) {
                                boolean isHardwareAccelerated = i2 >= 29 ? mo8138c.isHardwareAccelerated() : !m9285i(mo8138c, str3);
                                m9285i(mo8138c, str3);
                                if (i2 >= 29) {
                                    mo8138c.isVendor();
                                } else {
                                    String m34111n0 = AbstractC13019s81.m34111n0(mo8138c.getName());
                                    if (!m34111n0.startsWith("omx.google.") && !m34111n0.startsWith("c2.android.")) {
                                        m34111n0.startsWith("c2.google.");
                                    }
                                }
                                if (!(mo8143r && z == mo8140e2) && (mo8143r || z)) {
                                    boolean z3 = isHardwareAccelerated;
                                    str2 = name;
                                    if (!mo8143r && mo8140e2) {
                                        str = m9279c;
                                        try {
                                            arrayList.add(NX0.m4995h(str2 + ".secure", str3, str, capabilitiesForType, z3, true));
                                            break;
                                        } catch (Exception e) {
                                            e = e;
                                            if (Util.SDK_INT <= 23 || arrayList.isEmpty()) {
                                                Log.m10128e("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                throw e;
                                            }
                                            Log.m10128e("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                            i++;
                                            xx02 = xx0;
                                        }
                                    }
                                } else {
                                    str = m9279c;
                                    try {
                                        m4995h = NX0.m4995h(name, str3, str, capabilitiesForType, isHardwareAccelerated, false);
                                        str2 = name;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str2 = name;
                                    }
                                    try {
                                        arrayList.add(m4995h);
                                    } catch (Exception e3) {
                                        e = e3;
                                        str = str;
                                        if (Util.SDK_INT <= 23) {
                                        }
                                        Log.m10128e("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                        throw e;
                                    }
                                }
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str = m9279c;
                        str2 = name;
                    }
                }
                i++;
                xx02 = xx0;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new MediaCodecUtil$DecoderQueryException("Failed to query underlying media codecs", e5);
        }
    }

    /* renamed from: g */
    public static C11081gG1 m9283g(VX0 vx0, Format format, boolean z, boolean z2) {
        Iterable m9281e;
        String str = format.sampleMimeType;
        vx0.getClass();
        List m9281e2 = m9281e(str, z, z2);
        String m9278b = m9278b(format);
        if (m9278b == null) {
            C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
            m9281e = C11081gG1.f45491e;
        } else {
            vx0.getClass();
            m9281e = m9281e(m9278b, z, z2);
        }
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        m32841n.m29211d(m9281e2);
        m32841n.m29211d(m9281e);
        return m32841n.m31341g();
    }

    /* renamed from: h */
    public static boolean m9284h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z && str.endsWith(".secure")) {
            return false;
        }
        int i = Util.SDK_INT;
        if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && Constants.REFERRER_API_SAMSUNG.equals(Util.MANUFACTURER))) {
            String str3 = Util.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        if (i == 19 && "OMX.SEC.vp8.dec".equals(str) && Constants.REFERRER_API_SAMSUNG.equals(Util.MANUFACTURER)) {
            String str4 = Util.DEVICE;
            if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                return false;
            }
        }
        if (i == 19 && Util.DEVICE.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i <= 23 && MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* renamed from: i */
    public static boolean m9285i(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (Util.SDK_INT >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (MimeTypes.isAudio(str)) {
            return true;
        }
        String m34111n0 = AbstractC13019s81.m34111n0(mediaCodecInfo.getName());
        if (m34111n0.startsWith("arc.")) {
            return false;
        }
        if (m34111n0.startsWith("omx.google.") || m34111n0.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((m34111n0.startsWith("omx.sec.") && m34111n0.contains(".sw.")) || m34111n0.equals("omx.qcom.video.decoder.hevcswvdec") || m34111n0.startsWith("c2.android.") || m34111n0.startsWith("c2.google.")) {
            return true;
        }
        return (m34111n0.startsWith("omx.") || m34111n0.startsWith("c2.")) ? false : true;
    }

    /* renamed from: j */
    public static int m9286j() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i;
        if (f20120c == -1) {
            int i2 = 0;
            List m9281e = m9281e("video/avc", false, false);
            NX0 nx0 = m9281e.isEmpty() ? null : (NX0) m9281e.get(0);
            if (nx0 != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = nx0.f10239d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = codecProfileLevelArr[i2].level;
                    if (i4 != 1 && i4 != 2) {
                        switch (i4) {
                            case 8:
                            case 16:
                            case 32:
                                i = 101376;
                                break;
                            case 64:
                                i = 202752;
                                break;
                            case 128:
                            case 256:
                                i = 414720;
                                break;
                            case 512:
                                i = 921600;
                                break;
                            case 1024:
                                i = 1310720;
                                break;
                            case 2048:
                            case 4096:
                                i = 2097152;
                                break;
                            case 8192:
                                i = 2228224;
                                break;
                            case 16384:
                                i = 5652480;
                                break;
                            case 32768:
                            case C1848C.DEFAULT_BUFFER_SEGMENT_SIZE /* 65536 */:
                                i = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i = 35651584;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                    } else {
                        i = 25344;
                    }
                    i3 = Math.max(i, i3);
                    i2++;
                }
                i2 = Math.max(i3, Util.SDK_INT >= 21 ? 345600 : 172800);
            }
            f20120c = i2;
        }
        return f20120c;
    }
}
