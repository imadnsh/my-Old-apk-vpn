package p000;

import com.vungle.ads.internal.session.C6259b;
import io.sentry.AbstractC6855S1;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* renamed from: ax2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10212ax2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21587a;

    /* renamed from: b */
    public final /* synthetic */ File f21588b;

    public /* synthetic */ RunnableC10212ax2(File file, int i) {
        this.f21587a = i;
        this.f21588b = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21587a) {
            case 0:
                C6259b.m28325b(this.f21588b);
                break;
            default:
                File[] listFiles = this.f21588b.listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        if (file.lastModified() < AbstractC6855S1.f47537f - TimeUnit.MINUTES.toMillis(5L)) {
                            AbstractC7386b.m31266g(file);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
