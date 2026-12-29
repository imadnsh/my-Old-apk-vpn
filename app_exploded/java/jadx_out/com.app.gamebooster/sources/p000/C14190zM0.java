package p000;

import java.util.logging.Logger;

/* renamed from: zM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14190zM0 {

    /* renamed from: a */
    public final String f61795a;

    /* renamed from: b */
    public volatile Logger f61796b;

    public C14190zM0(Class cls) {
        this.f61795a = cls.getName();
    }

    /* renamed from: a */
    public final Logger m36307a() {
        Logger logger = this.f61796b;
        if (logger != null) {
            return logger;
        }
        synchronized (this) {
            try {
                Logger logger2 = this.f61796b;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f61795a);
                this.f61796b = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
