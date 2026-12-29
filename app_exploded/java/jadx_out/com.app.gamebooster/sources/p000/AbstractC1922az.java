package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: az */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1922az {

    /* renamed from: a */
    public static final Logger f21593a = Logger.getLogger(AbstractC1922az.class.getName());

    /* renamed from: a */
    public static void m10492a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            f21593a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
        }
    }

    /* renamed from: b */
    public static void m10493b(InputStream inputStream) {
        try {
            m10492a(inputStream);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
