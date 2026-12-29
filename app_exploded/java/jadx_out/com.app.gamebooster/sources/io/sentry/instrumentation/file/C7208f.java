package io.sentry.instrumentation.file;

import java.io.File;
import java.io.InputStreamReader;

/* renamed from: io.sentry.instrumentation.file.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7208f extends InputStreamReader {
    public C7208f(String str) {
        super(new C7206d(str != null ? new File(str) : null));
    }

    public C7208f(File file) {
        super(new C7206d(file));
    }
}
