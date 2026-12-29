package p000;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;

/* renamed from: aQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1750aQ implements Wc2 {

    /* renamed from: a */
    public final Resources f20045a;

    public C1750aQ(Resources resources) {
        this.f20045a = (Resources) Assertions.checkNotNull(resources);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m9264a(androidx.media3.common.Format r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.language
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r1 != 0) goto L32
            java.lang.String r1 = "und"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L13
            goto L32
        L13:
            int r1 = androidx.media3.common.util.Util.SDK_INT
            r3 = 21
            if (r1 < r3) goto L1e
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r0)
            goto L24
        L1e:
            java.util.Locale r1 = new java.util.Locale
            r1.<init>(r0)
            r0 = r1
        L24:
            java.util.Locale r1 = androidx.media3.common.util.Util.getDefaultDisplayLocale()
            java.lang.String r0 = r0.getDisplayName(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L34
        L32:
            r0 = r2
            goto L55
        L34:
            r3 = 1
            r4 = 0
            int r3 = r0.offsetByCodePoints(r4, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.IndexOutOfBoundsException -> L55
            r5.<init>()     // Catch: java.lang.IndexOutOfBoundsException -> L55
            java.lang.String r4 = r0.substring(r4, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            java.lang.String r1 = r4.toUpperCase(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            r5.append(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            java.lang.String r1 = r0.substring(r3)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            r5.append(r1)     // Catch: java.lang.IndexOutOfBoundsException -> L55
            java.lang.String r0 = r5.toString()     // Catch: java.lang.IndexOutOfBoundsException -> L55
        L55:
            java.lang.String r1 = r6.m9265b(r7)
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.String r0 = r6.m9267d(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L73
            java.lang.String r0 = r7.label
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L70
            goto L72
        L70:
            java.lang.String r2 = r7.label
        L72:
            r0 = r2
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1750aQ.m9264a(androidx.media3.common.Format):java.lang.String");
    }

    /* renamed from: b */
    public final String m9265b(Format format) {
        int i = format.roleFlags & 2;
        Resources resources = this.f20045a;
        String string = i != 0 ? resources.getString(2131951854) : "";
        if ((format.roleFlags & 4) != 0) {
            string = m9267d(string, resources.getString(2131951857));
        }
        if ((format.roleFlags & 8) != 0) {
            string = m9267d(string, resources.getString(2131951856));
        }
        return (format.roleFlags & 1088) != 0 ? m9267d(string, resources.getString(2131951855)) : string;
    }

    /* renamed from: c */
    public final String m9266c(Format format) {
        String m9264a;
        int trackType = MimeTypes.getTrackType(format.sampleMimeType);
        if (trackType == -1) {
            if (MimeTypes.getVideoMediaMimeType(format.codecs) == null) {
                if (MimeTypes.getAudioMediaMimeType(format.codecs) == null) {
                    if (format.width == -1 && format.height == -1) {
                        if (format.channelCount == -1 && format.sampleRate == -1) {
                            trackType = -1;
                        }
                    }
                }
                trackType = 1;
            }
            trackType = 2;
        }
        Resources resources = this.f20045a;
        if (trackType == 2) {
            String m9265b = m9265b(format);
            int i = format.width;
            int i2 = format.height;
            String string = (i == -1 || i2 == -1) ? "" : resources.getString(2131951853, Integer.valueOf(i), Integer.valueOf(i2));
            int i3 = format.bitrate;
            m9264a = m9267d(m9265b, string, i3 != -1 ? resources.getString(2131951851, Float.valueOf(i3 / 1000000.0f)) : "");
        } else if (trackType == 1) {
            String m9264a2 = m9264a(format);
            int i4 = format.channelCount;
            String string2 = (i4 == -1 || i4 < 1) ? "" : i4 != 1 ? i4 != 2 ? (i4 == 6 || i4 == 7) ? resources.getString(2131951863) : i4 != 8 ? resources.getString(2131951862) : resources.getString(2131951864) : resources.getString(2131951861) : resources.getString(2131951852);
            int i5 = format.bitrate;
            m9264a = m9267d(m9264a2, string2, i5 != -1 ? resources.getString(2131951851, Float.valueOf(i5 / 1000000.0f)) : "");
        } else {
            m9264a = m9264a(format);
        }
        if (m9264a.length() != 0) {
            return m9264a;
        }
        String str = format.language;
        return (str == null || str.trim().isEmpty()) ? resources.getString(2131951865) : resources.getString(2131951866, str);
    }

    /* renamed from: d */
    public final String m9267d(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f20045a.getString(2131951850, str, str2);
            }
        }
        return str;
    }
}
