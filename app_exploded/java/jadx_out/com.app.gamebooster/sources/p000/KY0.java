package p000;

import androidx.media3.common.MimeTypes;
import java.util.Locale;
import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class KY0 {

    /* renamed from: a */
    public static final Object f8031a = AbstractC10949fW0.m29437j0(new Pair("mkv", MimeTypes.VIDEO_MATROSKA), new Pair("glb", "model/gltf-binary"));

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static final String m4148a(String str) {
        String str2;
        AbstractC10379bz0.m10865q(str, "path");
        int m35601M0 = AbstractC13814x12.m35601M0(str, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        if (m35601M0 < 0 || m35601M0 == str.length() - 1) {
            str2 = null;
        } else {
            str2 = str.substring(m35601M0 + 1);
            AbstractC10379bz0.m10864p(str2, "substring(...)");
        }
        if (str2 == null) {
            return null;
        }
        Locale locale = Locale.US;
        String m35723i = AbstractC8432xM.m35723i(locale, "US", str2, locale, "toLowerCase(...)");
        String str3 = (String) AbstractC12995s01.f56621b.get(m35723i);
        if (str3 == null) {
            str3 = AbstractC12995s01.f56620a.getMimeTypeFromExtension(m35723i);
        }
        return str3 == null ? (String) f8031a.get(m35723i) : str3;
    }
}
