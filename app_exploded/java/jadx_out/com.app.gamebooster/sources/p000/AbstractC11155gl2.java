package p000;

import com.adjust.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: gl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11155gl2 {

    /* renamed from: a */
    public static final Charset f45811a = Charset.forName("US-ASCII");

    static {
        Charset.forName(Constants.ENCODING);
    }

    /* renamed from: a */
    public static void m29830a(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            throw new IOException(AbstractC8432xM.m35718d(file, "not a readable directory: "));
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                m29830a(file2);
            }
            if (!file2.delete()) {
                throw new IOException(AbstractC8432xM.m35718d(file2, "failed to delete file: "));
            }
        }
    }
}
