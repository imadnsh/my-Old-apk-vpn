package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;

/* renamed from: uO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8233uO implements InterfaceC12783qk0 {

    /* renamed from: d */
    public static final int[] f58403d = {8, 13, 11, 2, 0, 1, 7};

    /* renamed from: b */
    public C1162RP f58404b;

    /* renamed from: c */
    public boolean f58405c;

    /* renamed from: a */
    public static void m34881a(int i, ArrayList arrayList) {
        if (Uv2.m7480O(f58403d, i, 0, 7) == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    /* renamed from: b */
    public final Format m34882b(Format format) {
        String str;
        if (!this.f58405c || !this.f58404b.m6378c(format)) {
            return format;
        }
        Format.Builder cueReplacementBehavior = format.buildUpon().setSampleMimeType(MimeTypes.APPLICATION_MEDIA3_CUES).setCueReplacementBehavior(this.f58404b.m6377b(format));
        StringBuilder sb = new StringBuilder();
        sb.append(format.sampleMimeType);
        if (format.codecs != null) {
            str = " " + format.codecs;
        } else {
            str = "";
        }
        sb.append(str);
        return cueReplacementBehavior.setCodecs(sb.toString()).setSubsampleOffsetUs(Long.MAX_VALUE).build();
    }
}
