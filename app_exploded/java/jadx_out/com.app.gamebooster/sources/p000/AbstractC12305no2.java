package p000;

import java.io.Closeable;
import java.util.Iterator;

/* renamed from: no2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12305no2 {
    private final C12471oo2 impl = new C12471oo2();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(autoCloseable, "closeable");
        C12471oo2 c12471oo2 = this.impl;
        if (c12471oo2 != null) {
            if (c12471oo2.f54289d) {
                C12471oo2.m33081b(autoCloseable);
                return;
            }
            synchronized (c12471oo2.f54286a) {
                autoCloseable2 = (AutoCloseable) c12471oo2.f54287b.put(str, autoCloseable);
            }
            C12471oo2.m33081b(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        C12471oo2 c12471oo2 = this.impl;
        if (c12471oo2 != null && !c12471oo2.f54289d) {
            c12471oo2.f54289d = true;
            synchronized (c12471oo2.f54286a) {
                try {
                    Iterator it = c12471oo2.f54287b.values().iterator();
                    while (it.hasNext()) {
                        C12471oo2.m33081b((AutoCloseable) it.next());
                    }
                    Iterator it2 = c12471oo2.f54288c.iterator();
                    while (it2.hasNext()) {
                        C12471oo2.m33081b((AutoCloseable) it2.next());
                    }
                    c12471oo2.f54288c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        AbstractC10379bz0.m10865q(str, "key");
        C12471oo2 c12471oo2 = this.impl;
        if (c12471oo2 == null) {
            return null;
        }
        synchronized (c12471oo2.f54286a) {
            t = (T) c12471oo2.f54287b.get(str);
        }
        return t;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        AbstractC10379bz0.m10865q(autoCloseable, "closeable");
        C12471oo2 c12471oo2 = this.impl;
        if (c12471oo2 != null) {
            c12471oo2.m33082a(autoCloseable);
        }
    }

    @InterfaceC7607lR
    public /* synthetic */ void addCloseable(Closeable closeable) {
        AbstractC10379bz0.m10865q(closeable, "closeable");
        C12471oo2 c12471oo2 = this.impl;
        if (c12471oo2 != null) {
            c12471oo2.m33082a(closeable);
        }
    }
}
