package p000;

import android.media.MediaDescription;
import android.net.Uri;

/* renamed from: gY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC11116gY0 {
    /* renamed from: a */
    public static Uri m29795a(MediaDescription mediaDescription) {
        return mediaDescription.getMediaUri();
    }

    /* renamed from: b */
    public static void m29796b(MediaDescription.Builder builder, Uri uri) {
        builder.setMediaUri(uri);
    }
}
