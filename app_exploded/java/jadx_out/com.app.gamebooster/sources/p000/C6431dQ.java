package p000;

import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;

/* renamed from: dQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6431dQ extends AbstractC7674mQ implements Comparable {

    /* renamed from: e */
    public final int f43333e;

    /* renamed from: f */
    public final boolean f43334f;

    /* renamed from: g */
    public final String f43335g;

    /* renamed from: h */
    public final C6693hQ f43336h;

    /* renamed from: i */
    public final boolean f43337i;

    /* renamed from: j */
    public final int f43338j;

    /* renamed from: k */
    public final int f43339k;

    /* renamed from: l */
    public final int f43340l;

    /* renamed from: m */
    public final boolean f43341m;

    /* renamed from: n */
    public final boolean f43342n;

    /* renamed from: o */
    public final int f43343o;

    /* renamed from: p */
    public final int f43344p;

    /* renamed from: q */
    public final boolean f43345q;

    /* renamed from: r */
    public final int f43346r;

    /* renamed from: s */
    public final int f43347s;

    /* renamed from: t */
    public final int f43348t;

    /* renamed from: u */
    public final int f43349u;

    /* renamed from: v */
    public final boolean f43350v;

    /* renamed from: w */
    public final boolean f43351w;

    public C6431dQ(int i, TrackGroup trackGroup, int i2, C6693hQ c6693hQ, int i3, boolean z, C2014cQ c2014cQ, int i4) {
        super(i, trackGroup, i2);
        int i5;
        int i6;
        int i7;
        this.f43336h = c6693hQ;
        int i8 = c6693hQ.f46287d ? 24 : 16;
        int i9 = 0;
        this.f43341m = false;
        this.f43335g = C7804oQ.m32986f(this.f52464d.language);
        this.f43337i = UG1.m7297a(i3, false);
        int i10 = 0;
        while (true) {
            i5 = Integer.MAX_VALUE;
            if (i10 >= c6693hQ.preferredAudioLanguages.size()) {
                i6 = 0;
                i10 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = C7804oQ.m32985c(this.f52464d, (String) c6693hQ.preferredAudioLanguages.get(i10), false);
                if (i6 > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f43339k = i10;
        this.f43338j = i6;
        int i11 = this.f52464d.roleFlags;
        int i12 = c6693hQ.preferredAudioRoleFlags;
        this.f43340l = (i11 == 0 || i11 != i12) ? Integer.bitCount(i11 & i12) : Integer.MAX_VALUE;
        Format format = this.f52464d;
        int i13 = format.roleFlags;
        this.f43342n = i13 == 0 || (i13 & 1) != 0;
        this.f43345q = (format.selectionFlags & 1) != 0;
        int i14 = format.channelCount;
        this.f43346r = i14;
        this.f43347s = format.sampleRate;
        int i15 = format.bitrate;
        this.f43348t = i15;
        this.f43334f = (i15 == -1 || i15 <= c6693hQ.maxAudioBitrate) && (i14 == -1 || i14 <= c6693hQ.maxAudioChannelCount) && c2014cQ.apply(format);
        String[] systemLanguageCodes = Util.getSystemLanguageCodes();
        int i16 = 0;
        while (true) {
            if (i16 >= systemLanguageCodes.length) {
                i7 = 0;
                i16 = Integer.MAX_VALUE;
                break;
            } else {
                i7 = C7804oQ.m32985c(this.f52464d, systemLanguageCodes[i16], false);
                if (i7 > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f43343o = i16;
        this.f43344p = i7;
        int i17 = 0;
        while (true) {
            if (i17 < c6693hQ.preferredAudioMimeTypes.size()) {
                String str = this.f52464d.sampleMimeType;
                if (str != null && str.equals(c6693hQ.preferredAudioMimeTypes.get(i17))) {
                    i5 = i17;
                    break;
                }
                i17++;
            } else {
                break;
            }
        }
        this.f43349u = i5;
        this.f43350v = (i3 & 384) == 128;
        this.f43351w = (i3 & 64) == 64;
        Format format2 = this.f52464d;
        boolean z2 = this.f43334f;
        C6693hQ c6693hQ2 = this.f43336h;
        if (UG1.m7297a(i3, c6693hQ2.f46289f) && ((z2 || c6693hQ2.f46286c) && (c6693hQ2.audioOffloadPreferences.audioOffloadMode != 2 || C7804oQ.m32987g(c6693hQ2, i3, format2)))) {
            i9 = (!UG1.m7297a(i3, false) || !z2 || format2.bitrate == -1 || c6693hQ2.forceHighestSupportedBitrate || c6693hQ2.forceLowestBitrate || (!c6693hQ2.f46290g && z) || c6693hQ2.audioOffloadPreferences.audioOffloadMode == 2 || (i8 & i3) == 0) ? 1 : 2;
        }
        this.f43333e = i9;
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: a */
    public final int mo28815a() {
        return this.f43333e;
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: b */
    public final boolean mo28816b(AbstractC7674mQ abstractC7674mQ) {
        int i;
        String str;
        C6431dQ c6431dQ = (C6431dQ) abstractC7674mQ;
        Format format = c6431dQ.f52464d;
        this.f43336h.getClass();
        Format format2 = this.f52464d;
        int i2 = format2.channelCount;
        if (i2 == -1 || i2 != format.channelCount) {
            return false;
        }
        return (this.f43341m || ((str = format2.sampleMimeType) != null && TextUtils.equals(str, format.sampleMimeType))) && (i = format2.sampleRate) != -1 && i == format.sampleRate && this.f43350v == c6431dQ.f43350v && this.f43351w == c6431dQ.f43351w;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C6431dQ c6431dQ) {
        boolean z = this.f43337i;
        boolean z2 = this.f43334f;
        AbstractC8883Eg1 mo1940a = (z2 && z) ? C7804oQ.f53974j : C7804oQ.f53974j.mo1940a();
        boolean z3 = c6431dQ.f43337i;
        int i = c6431dQ.f43348t;
        AbstractC0817MA mo4081c = AbstractC0817MA.f9205a.mo4081c(z, z3);
        Integer valueOf = Integer.valueOf(this.f43339k);
        Integer valueOf2 = Integer.valueOf(c6431dQ.f43339k);
        X61 x61 = X61.f17412c;
        AbstractC0817MA mo4080b = mo4081c.mo4080b(valueOf, valueOf2, x61).mo4079a(this.f43338j, c6431dQ.f43338j).mo4079a(this.f43340l, c6431dQ.f43340l).mo4081c(this.f43345q, c6431dQ.f43345q).mo4081c(this.f43342n, c6431dQ.f43342n).mo4080b(Integer.valueOf(this.f43343o), Integer.valueOf(c6431dQ.f43343o), x61).mo4079a(this.f43344p, c6431dQ.f43344p).mo4081c(z2, c6431dQ.f43334f).mo4080b(Integer.valueOf(this.f43349u), Integer.valueOf(c6431dQ.f43349u), x61);
        boolean z4 = this.f43336h.forceLowestBitrate;
        int i2 = this.f43348t;
        if (z4) {
            mo4080b = mo4080b.mo4080b(Integer.valueOf(i2), Integer.valueOf(i), C7804oQ.f53974j.mo1940a());
        }
        AbstractC0817MA mo4080b2 = mo4080b.mo4081c(this.f43350v, c6431dQ.f43350v).mo4081c(this.f43351w, c6431dQ.f43351w).mo4080b(Integer.valueOf(this.f43346r), Integer.valueOf(c6431dQ.f43346r), mo1940a).mo4080b(Integer.valueOf(this.f43347s), Integer.valueOf(c6431dQ.f43347s), mo1940a);
        if (Util.areEqual(this.f43335g, c6431dQ.f43335g)) {
            mo4080b2 = mo4080b2.mo4080b(Integer.valueOf(i2), Integer.valueOf(i), mo1940a);
        }
        return mo4080b2.mo4083e();
    }
}
