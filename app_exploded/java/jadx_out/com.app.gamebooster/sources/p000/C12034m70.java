package p000;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.apache.commons.p027io.IOUtils;

/* renamed from: m70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12034m70 {

    /* renamed from: a */
    public final String f52136a;

    /* renamed from: b */
    public final HashMap f52137b = new HashMap();

    public C12034m70(String str) {
        this.f52136a = str;
    }

    /* renamed from: a */
    public final File m32390a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int indexOf = encodedPath.indexOf(47, 1);
        if (indexOf == -1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4807n(uri, "Unable to find path from root: "));
        }
        String decode = Uri.decode(encodedPath.substring(1, indexOf));
        String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
        File file = (File) this.f52137b.get(decode);
        if (file == null) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4807n(uri, "Unable to find configured root for "));
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            String path = canonicalFile.getPath();
            String path2 = file.getPath();
            if (FileProvider.m9577a(path).startsWith(FileProvider.m9577a(path2) + IOUtils.DIR_SEPARATOR_UNIX)) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException(AbstractC8432xM.m35718d(file2, "Failed to resolve canonical path for "));
        }
    }
}
