package p000;

import java.io.File;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fj2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f4492a;

    /* renamed from: b */
    public final /* synthetic */ File f4493b;

    /* renamed from: c */
    public final /* synthetic */ C10403c70 f4494c;

    /* renamed from: d */
    public final /* synthetic */ Hj2 f4495d;

    public Fj2(Hj2 hj2, boolean z, File file, C10403c70 c10403c70) {
        this.f4495d = hj2;
        this.f4492a = z;
        this.f4493b = file;
        this.f4494c = c10403c70;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = this.f4495d.f22535a;
        AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "starting syncer worker");
        C10403c70 c10403c70 = this.f4494c;
        boolean z = this.f4492a;
        try {
            if (z) {
                try {
                    AbstractC14148z42.m36274c(file);
                } catch (Throwable th) {
                    AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "releasing dso store lock for " + file + " (from syncer thread)");
                    c10403c70.close();
                    throw th;
                }
            }
            Hj2.m3306i(this.f4493b, (byte) 1, z);
            AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "releasing dso store lock for " + file + " (from syncer thread)");
            c10403c70.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
