package p000;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: Ek0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8890Ek0 implements InterfaceC10027Zl1 {

    /* renamed from: a */
    public final C8782Ck0 f3674a;

    /* renamed from: b */
    public final C14086yk0 f3675b;

    /* renamed from: c */
    public static final Pattern f3650c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d */
    public static final Pattern f3651d = Pattern.compile("VIDEO=\"(.+?)\"");

    /* renamed from: e */
    public static final Pattern f3652e = Pattern.compile("AUDIO=\"(.+?)\"");

    /* renamed from: f */
    public static final Pattern f3653f = Pattern.compile("SUBTITLES=\"(.+?)\"");

    /* renamed from: g */
    public static final Pattern f3654g = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");

    /* renamed from: h */
    public static final Pattern f3655h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: i */
    public static final Pattern f3656i = Pattern.compile("CHANNELS=\"(.+?)\"");

    /* renamed from: j */
    public static final Pattern f3657j = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: k */
    public static final Pattern f3658k = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: l */
    public static final Pattern f3659l = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: m */
    public static final Pattern f3660m = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: n */
    public static final Pattern f3661n = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: o */
    public static final Pattern f3662o = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: p */
    public static final Pattern f3663p = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: q */
    public static final Pattern f3664q = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: r */
    public static final Pattern f3665r = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: s */
    public static final Pattern f3666s = m1956b("CAN-SKIP-DATERANGES");

    /* renamed from: t */
    public static final Pattern f3667t = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: u */
    public static final Pattern f3668u = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: v */
    public static final Pattern f3669v = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: w */
    public static final Pattern f3670w = m1956b("CAN-BLOCK-RELOAD");

    /* renamed from: x */
    public static final Pattern f3671x = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: y */
    public static final Pattern f3672y = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: z */
    public static final Pattern f3673z = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: A */
    public static final Pattern f3622A = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: B */
    public static final Pattern f3623B = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: C */
    public static final Pattern f3624C = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: D */
    public static final Pattern f3625D = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: E */
    public static final Pattern f3626E = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: F */
    public static final Pattern f3627F = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: G */
    public static final Pattern f3628G = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: H */
    public static final Pattern f3629H = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: I */
    public static final Pattern f3630I = Pattern.compile("KEYFORMAT=\"(.+?)\"");

    /* renamed from: J */
    public static final Pattern f3631J = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");

    /* renamed from: K */
    public static final Pattern f3632K = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: L */
    public static final Pattern f3633L = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: M */
    public static final Pattern f3634M = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: N */
    public static final Pattern f3635N = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: O */
    public static final Pattern f3636O = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: P */
    public static final Pattern f3637P = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: Q */
    public static final Pattern f3638Q = Pattern.compile("GROUP-ID=\"(.+?)\"");

    /* renamed from: R */
    public static final Pattern f3639R = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");

    /* renamed from: S */
    public static final Pattern f3640S = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: T */
    public static final Pattern f3641T = m1956b("AUTOSELECT");

    /* renamed from: U */
    public static final Pattern f3642U = m1956b("DEFAULT");

    /* renamed from: V */
    public static final Pattern f3643V = m1956b("FORCED");

    /* renamed from: W */
    public static final Pattern f3644W = m1956b("INDEPENDENT");

    /* renamed from: X */
    public static final Pattern f3645X = m1956b("GAP");

    /* renamed from: Y */
    public static final Pattern f3646Y = m1956b("PRECISE");

    /* renamed from: Z */
    public static final Pattern f3647Z = Pattern.compile("VALUE=\"(.+?)\"");

    /* renamed from: a0 */
    public static final Pattern f3648a0 = Pattern.compile("IMPORT=\"(.+?)\"");

    /* renamed from: b0 */
    public static final Pattern f3649b0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public C8890Ek0(C8782Ck0 c8782Ck0, C14086yk0 c14086yk0) {
        this.f3674a = c8782Ck0;
        this.f3675b = c14086yk0;
    }

    /* renamed from: b */
    public static Pattern m1956b(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    /* renamed from: c */
    public static DrmInitData m1957c(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            schemeDataArr2[i] = schemeDataArr[i].copyWithData(null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    /* renamed from: d */
    public static DrmInitData.SchemeData m1958d(String str, String str2, HashMap hashMap) {
        String m1964j = m1964j(str, f3631J, "1", hashMap);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f3632K;
        if (equals) {
            String m1965k = m1965k(str, pattern, hashMap);
            return new DrmInitData.SchemeData(C1848C.WIDEVINE_UUID, MimeTypes.VIDEO_MP4, Base64.decode(m1965k.substring(m1965k.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C1848C.WIDEVINE_UUID, "hls", Util.getUtf8Bytes(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(m1964j)) {
            return null;
        }
        String m1965k2 = m1965k(str, pattern, hashMap);
        byte[] decode = Base64.decode(m1965k2.substring(m1965k2.indexOf(44)), 0);
        UUID uuid = C1848C.PLAYREADY_UUID;
        return new DrmInitData.SchemeData(uuid, MimeTypes.VIDEO_MP4, AbstractC13100sh0.m34369q(uuid, decode));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0625  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C14086yk0 m1959e(p000.C8782Ck0 r110, p000.C14086yk0 r111, p000.C7473jU r112, java.lang.String r113) {
        /*
            Method dump skipped, instructions count: 2269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8890Ek0.m1959e(Ck0, yk0, jU, java.lang.String):yk0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static C8782Ck0 m1960f(C7473jU c7473jU, String str) {
        int i;
        ArrayList arrayList;
        char c;
        ArrayList arrayList2;
        C8728Bk0 c8728Bk0;
        String str2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int parseInt;
        String str3;
        C8728Bk0 c8728Bk02;
        String str4;
        C8728Bk0 c8728Bk03;
        ArrayList arrayList5;
        int i2;
        ArrayList arrayList6;
        int i3;
        int i4;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Uri resolveToUri;
        String str5 = str;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean m31533r = c7473jU.m31533r();
            Pattern pattern = f3632K;
            ArrayList arrayList18 = arrayList14;
            Pattern pattern2 = f3637P;
            int i5 = -1;
            boolean z3 = z;
            if (!m31533r) {
                ArrayList arrayList19 = arrayList15;
                ArrayList arrayList20 = arrayList11;
                ArrayList arrayList21 = arrayList12;
                ArrayList arrayList22 = arrayList13;
                ArrayList arrayList23 = arrayList17;
                ArrayList arrayList24 = arrayList16;
                boolean z4 = z2;
                ArrayList arrayList25 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                    C8728Bk0 c8728Bk04 = (C8728Bk0) arrayList10.get(i6);
                    Uri uri = c8728Bk04.f1260a;
                    Format format = c8728Bk04.f1261b;
                    if (hashSet.add(uri)) {
                        Assertions.checkState(format.metadata == null);
                        arrayList25.add(new C8728Bk0(c8728Bk04.f1260a, format.buildUpon().setMetadata(new Metadata(new C9376Nk0(null, null, (List) Assertions.checkNotNull((ArrayList) hashMap.get(c8728Bk04.f1260a))))).build(), c8728Bk04.f1262c, c8728Bk04.f1263d, c8728Bk04.f1264e, c8728Bk04.f1265f));
                    }
                }
                int i7 = 0;
                Format format2 = null;
                List list = null;
                while (i7 < arrayList19.size()) {
                    ArrayList arrayList26 = arrayList19;
                    String str6 = (String) arrayList26.get(i7);
                    String m1965k = m1965k(str6, f3638Q, hashMap2);
                    String m1965k2 = m1965k(str6, pattern2, hashMap2);
                    Format.Builder builder = new Format.Builder();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m1965k);
                    int i8 = i7;
                    sb.append(":");
                    sb.append(m1965k2);
                    Format.Builder containerMimeType = builder.setId(sb.toString()).setLabel(m1965k2).setContainerMimeType(MimeTypes.APPLICATION_M3U8);
                    boolean m1961g = m1961g(str6, f3642U);
                    int i9 = m1961g;
                    if (m1961g(str6, f3643V)) {
                        i9 = (m1961g ? 1 : 0) | 2;
                    }
                    int i10 = i9;
                    if (m1961g(str6, f3641T)) {
                        i10 = (i9 == true ? 1 : 0) | 4;
                    }
                    Format.Builder selectionFlags = containerMimeType.setSelectionFlags(i10);
                    String m1964j = m1964j(str6, f3639R, null, hashMap2);
                    if (TextUtils.isEmpty(m1964j)) {
                        arrayList = arrayList25;
                        i = 0;
                    } else {
                        String[] split = Util.split(m1964j, ",");
                        i = Util.contains(split, "public.accessibility.describes-video") ? 512 : 0;
                        arrayList = arrayList25;
                        if (Util.contains(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i |= 4096;
                        }
                        if (Util.contains(split, "public.accessibility.describes-music-and-sound")) {
                            i |= 1024;
                        }
                        if (Util.contains(split, "public.easy-to-read")) {
                            i |= 8192;
                        }
                    }
                    Format.Builder language = selectionFlags.setRoleFlags(i).setLanguage(m1964j(str6, f3636O, null, hashMap2));
                    String m1964j2 = m1964j(str6, pattern, null, hashMap2);
                    Uri resolveToUri2 = m1964j2 == null ? null : UriUtil.resolveToUri(str5, m1964j2);
                    arrayList19 = arrayList26;
                    Metadata metadata = new Metadata(new C9376Nk0(m1965k, m1965k2, Collections.EMPTY_LIST));
                    String m1965k3 = m1965k(str6, f3634M, hashMap2);
                    switch (m1965k3.hashCode()) {
                        case -959297733:
                            if (m1965k3.equals("SUBTITLES")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -333210994:
                            if (m1965k3.equals("CLOSED-CAPTIONS")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 62628790:
                            if (m1965k3.equals("AUDIO")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 81665115:
                            if (m1965k3.equals("VIDEO")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            arrayList2 = arrayList20;
                            int i11 = 0;
                            while (true) {
                                if (i11 < arrayList10.size()) {
                                    c8728Bk0 = (C8728Bk0) arrayList10.get(i11);
                                    if (!m1965k.equals(c8728Bk0.f1264e)) {
                                        i11++;
                                    }
                                } else {
                                    c8728Bk0 = null;
                                }
                            }
                            if (c8728Bk0 != null) {
                                String codecsOfType = Util.getCodecsOfType(c8728Bk0.f1261b.codecs, 3);
                                language.setCodecs(codecsOfType);
                                str2 = MimeTypes.getMediaMimeType(codecsOfType);
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = MimeTypes.TEXT_VTT;
                            }
                            language.setSampleMimeType(str2).setMetadata(metadata);
                            if (resolveToUri2 != null) {
                                arrayList3 = arrayList22;
                                arrayList3.add(new C8674Ak0(resolveToUri2, language.build(), m1965k2));
                                break;
                            } else {
                                arrayList3 = arrayList22;
                                Log.m10132w("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            }
                        case 1:
                            arrayList4 = arrayList21;
                            arrayList2 = arrayList20;
                            String m1965k4 = m1965k(str6, f3640S, hashMap2);
                            if (m1965k4.startsWith("CC")) {
                                parseInt = Integer.parseInt(m1965k4.substring(2));
                                str3 = MimeTypes.APPLICATION_CEA608;
                            } else {
                                parseInt = Integer.parseInt(m1965k4.substring(7));
                                str3 = MimeTypes.APPLICATION_CEA708;
                            }
                            if (list == null) {
                                list = new ArrayList();
                            }
                            language.setSampleMimeType(str3).setAccessibilityChannel(parseInt);
                            list.add(language.build());
                            arrayList21 = arrayList4;
                            arrayList3 = arrayList22;
                            break;
                        case 2:
                            arrayList2 = arrayList20;
                            int i12 = 0;
                            while (true) {
                                if (i12 < arrayList10.size()) {
                                    c8728Bk02 = (C8728Bk0) arrayList10.get(i12);
                                    int i13 = i12;
                                    if (!m1965k.equals(c8728Bk02.f1263d)) {
                                        i12 = i13 + 1;
                                    }
                                } else {
                                    c8728Bk02 = null;
                                }
                            }
                            if (c8728Bk02 != null) {
                                String codecsOfType2 = Util.getCodecsOfType(c8728Bk02.f1261b.codecs, 1);
                                language.setCodecs(codecsOfType2);
                                str4 = MimeTypes.getMediaMimeType(codecsOfType2);
                            } else {
                                str4 = null;
                            }
                            C8728Bk0 c8728Bk05 = c8728Bk02;
                            String m1964j3 = m1964j(str6, f3656i, null, hashMap2);
                            if (m1964j3 != null) {
                                language.setChannelCount(Integer.parseInt(Util.splitAtFirst(m1964j3, "/")[0]));
                                if (MimeTypes.AUDIO_E_AC3.equals(str4) && m1964j3.endsWith("/JOC")) {
                                    language.setCodecs(MimeTypes.CODEC_E_AC3_JOC);
                                    str4 = MimeTypes.AUDIO_E_AC3_JOC;
                                }
                            }
                            language.setSampleMimeType(str4);
                            if (resolveToUri2 != null) {
                                language.setMetadata(metadata);
                                arrayList21.add(new C8674Ak0(resolveToUri2, language.build(), m1965k2));
                                arrayList3 = arrayList22;
                                break;
                            } else {
                                arrayList4 = arrayList21;
                                if (c8728Bk05 != null) {
                                    format2 = language.build();
                                }
                                arrayList21 = arrayList4;
                                arrayList3 = arrayList22;
                            }
                            break;
                        case 3:
                            int i14 = 0;
                            while (true) {
                                if (i14 < arrayList10.size()) {
                                    c8728Bk03 = (C8728Bk0) arrayList10.get(i14);
                                    if (!m1965k.equals(c8728Bk03.f1262c)) {
                                        i14++;
                                    }
                                } else {
                                    c8728Bk03 = null;
                                }
                            }
                            if (c8728Bk03 != null) {
                                Format format3 = c8728Bk03.f1261b;
                                String codecsOfType3 = Util.getCodecsOfType(format3.codecs, 2);
                                language.setCodecs(codecsOfType3).setSampleMimeType(MimeTypes.getMediaMimeType(codecsOfType3)).setWidth(format3.width).setHeight(format3.height).setFrameRate(format3.frameRate);
                            }
                            if (resolveToUri2 != null) {
                                language.setMetadata(metadata);
                                arrayList2 = arrayList20;
                                arrayList2.add(new C8674Ak0(resolveToUri2, language.build(), m1965k2));
                                arrayList3 = arrayList22;
                                break;
                            }
                        default:
                            arrayList3 = arrayList22;
                            arrayList2 = arrayList20;
                            break;
                    }
                    i7 = i8 + 1;
                    arrayList25 = arrayList;
                    str5 = str;
                    arrayList20 = arrayList2;
                    arrayList22 = arrayList3;
                }
                ArrayList arrayList27 = arrayList25;
                ArrayList arrayList28 = arrayList22;
                ArrayList arrayList29 = arrayList20;
                if (z3) {
                    list = Collections.EMPTY_LIST;
                }
                return new C8782Ck0(str, arrayList23, arrayList27, arrayList29, arrayList21, arrayList28, arrayList18, format2, list, z4, hashMap2, arrayList24);
            }
            String m31535t = c7473jU.m31535t();
            if (m31535t.startsWith("#EXT")) {
                arrayList17.add(m31535t);
            }
            boolean startsWith = m31535t.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList30 = arrayList17;
            if (m31535t.startsWith("#EXT-X-DEFINE")) {
                hashMap2.put(m1965k(m31535t, pattern2, hashMap2), m1965k(m31535t, f3647Z, hashMap2));
            } else {
                if (m31535t.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList9 = arrayList15;
                    arrayList8 = arrayList11;
                    arrayList7 = arrayList12;
                    arrayList6 = arrayList13;
                    arrayList5 = arrayList16;
                    z = z3;
                    z2 = true;
                } else if (m31535t.startsWith("#EXT-X-MEDIA")) {
                    arrayList15.add(m31535t);
                } else if (m31535t.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData m1958d = m1958d(m31535t, m1964j(m31535t, f3630I, "identity", hashMap2), hashMap2);
                    if (m1958d != null) {
                        String m1965k5 = m1965k(m31535t, f3629H, hashMap2);
                        arrayList16.add(new DrmInitData(("SAMPLE-AES-CENC".equals(m1965k5) || "SAMPLE-AES-CTR".equals(m1965k5)) ? C1848C.CENC_TYPE_cenc : C1848C.CENC_TYPE_cbcs, m1958d));
                    }
                } else if (m31535t.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                    boolean contains = z3 | m31535t.contains("CLOSED-CAPTIONS=NONE");
                    int i15 = startsWith ? 16384 : 0;
                    int parseInt2 = Integer.parseInt(m1965k(m31535t, f3655h, Collections.EMPTY_MAP));
                    Matcher matcher = f3650c.matcher(m31535t);
                    if (matcher.find()) {
                        arrayList5 = arrayList16;
                        i2 = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)));
                    } else {
                        arrayList5 = arrayList16;
                        i2 = -1;
                    }
                    boolean z5 = z2;
                    String m1964j4 = m1964j(m31535t, f3657j, null, hashMap2);
                    arrayList6 = arrayList13;
                    String m1964j5 = m1964j(m31535t, f3658k, null, hashMap2);
                    if (m1964j5 != null) {
                        String[] split2 = Util.split(m1964j5, "x");
                        int parseInt3 = Integer.parseInt(split2[0]);
                        int parseInt4 = Integer.parseInt(split2[1]);
                        if (parseInt3 <= 0 || parseInt4 <= 0) {
                            parseInt4 = -1;
                        } else {
                            i5 = parseInt3;
                        }
                        i4 = parseInt4;
                        i3 = i5;
                    } else {
                        i3 = -1;
                        i4 = -1;
                    }
                    arrayList7 = arrayList12;
                    arrayList8 = arrayList11;
                    String m1964j6 = m1964j(m31535t, f3659l, null, hashMap2);
                    float parseFloat = m1964j6 != null ? Float.parseFloat(m1964j6) : -1.0f;
                    arrayList9 = arrayList15;
                    String m1964j7 = m1964j(m31535t, f3651d, null, hashMap2);
                    String m1964j8 = m1964j(m31535t, f3652e, null, hashMap2);
                    String m1964j9 = m1964j(m31535t, f3653f, null, hashMap2);
                    String m1964j10 = m1964j(m31535t, f3654g, null, hashMap2);
                    if (startsWith) {
                        resolveToUri = UriUtil.resolveToUri(str5, m1965k(m31535t, pattern, hashMap2));
                    } else {
                        if (!c7473jU.m31533r()) {
                            throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        resolveToUri = UriUtil.resolveToUri(str5, m1966l(c7473jU.m31535t(), hashMap2));
                    }
                    Uri uri2 = resolveToUri;
                    arrayList10.add(new C8728Bk0(uri2, new Format.Builder().setId(arrayList10.size()).setContainerMimeType(MimeTypes.APPLICATION_M3U8).setCodecs(m1964j4).setAverageBitrate(i2).setPeakBitrate(parseInt2).setWidth(i3).setHeight(i4).setFrameRate(parseFloat).setRoleFlags(i15).build(), m1964j7, m1964j8, m1964j9, m1964j10));
                    ArrayList arrayList31 = (ArrayList) hashMap.get(uri2);
                    if (arrayList31 == null) {
                        arrayList31 = new ArrayList();
                        hashMap.put(uri2, arrayList31);
                    }
                    arrayList31.add(new C9322Mk0(i2, parseInt2, m1964j7, m1964j8, m1964j9, m1964j10));
                    z = contains;
                    z2 = z5;
                }
                arrayList14 = arrayList18;
                arrayList17 = arrayList30;
                arrayList16 = arrayList5;
                arrayList13 = arrayList6;
                arrayList12 = arrayList7;
                arrayList11 = arrayList8;
                arrayList15 = arrayList9;
            }
            arrayList9 = arrayList15;
            arrayList8 = arrayList11;
            arrayList7 = arrayList12;
            arrayList6 = arrayList13;
            arrayList5 = arrayList16;
            z = z3;
            arrayList14 = arrayList18;
            arrayList17 = arrayList30;
            arrayList16 = arrayList5;
            arrayList13 = arrayList6;
            arrayList12 = arrayList7;
            arrayList11 = arrayList8;
            arrayList15 = arrayList9;
        }
    }

    /* renamed from: g */
    public static boolean m1961g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    /* renamed from: h */
    public static double m1962h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Double.parseDouble((String) Assertions.checkNotNull(matcher.group(1)));
        }
        return -9.223372036854776E18d;
    }

    /* renamed from: i */
    public static long m1963i(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Long.parseLong((String) Assertions.checkNotNull(matcher.group(1)));
        }
        return -1L;
    }

    /* renamed from: j */
    public static String m1964j(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) Assertions.checkNotNull(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m1966l(str2, map);
    }

    /* renamed from: k */
    public static String m1965k(String str, Pattern pattern, Map map) {
        String m1964j = m1964j(str, pattern, null, map);
        if (m1964j != null) {
            return m1964j;
        }
        throw ParserException.createForMalformedManifest("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    /* renamed from: l */
    public static String m1966l(String str, Map map) {
        Matcher matcher = f3649b0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069 A[Catch: all -> 0x0096, LOOP:0: B:13:0x0069->B:38:0x0069, LOOP_START, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    @Override // p000.InterfaceC10027Zl1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC8836Dk0 mo1967a(android.net.Uri r7, p000.C1021PJ r8) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8890Ek0.mo1967a(android.net.Uri, PJ):Dk0");
    }
}
