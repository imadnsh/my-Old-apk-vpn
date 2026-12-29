package p000;

import android.webkit.MimeTypeMap;
import androidx.media3.common.MimeTypes;
import java.util.Map;

/* renamed from: s01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12995s01 {

    /* renamed from: a */
    public static final MimeTypeMap f56620a = MimeTypeMap.getSingleton();

    /* renamed from: b */
    public static final Map f56621b;

    static {
        C13133ss0.m34449b(MimeTypes.IMAGE_HEIF, "heif", MimeTypes.IMAGE_HEIC, "heic");
        f56621b = C13133ss0.m34449b("heif", MimeTypes.IMAGE_HEIF, "heic", MimeTypes.IMAGE_HEIC);
    }
}
