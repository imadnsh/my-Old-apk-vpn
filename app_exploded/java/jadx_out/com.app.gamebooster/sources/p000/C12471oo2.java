package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* renamed from: oo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12471oo2 {

    /* renamed from: a */
    public final C10084a91 f54286a = new C10084a91();

    /* renamed from: b */
    public final LinkedHashMap f54287b = new LinkedHashMap();

    /* renamed from: c */
    public final LinkedHashSet f54288c = new LinkedHashSet();

    /* renamed from: d */
    public volatile boolean f54289d;

    /* renamed from: b */
    public static void m33081b(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC13186t92.m34599q(autoCloseable);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: a */
    public final void m33082a(AutoCloseable autoCloseable) {
        AbstractC10379bz0.m10865q(autoCloseable, "closeable");
        if (this.f54289d) {
            m33081b(autoCloseable);
            return;
        }
        synchronized (this.f54286a) {
            this.f54288c.add(autoCloseable);
        }
    }
}
