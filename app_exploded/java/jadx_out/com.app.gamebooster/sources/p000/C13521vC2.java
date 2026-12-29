package p000;

import android.content.Context;
import java.io.File;

/* renamed from: vC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13521vC2 {

    /* renamed from: a */
    public final Context f58900a;

    public C13521vC2(Context context) {
        this.f58900a = context;
    }

    /* renamed from: a */
    public static long m35097a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j += m35097a(file2);
            }
        }
        return j;
    }
}
