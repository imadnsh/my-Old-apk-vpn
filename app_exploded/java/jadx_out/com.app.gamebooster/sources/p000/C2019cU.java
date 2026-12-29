package p000;

import android.os.StrictMode;
import com.facebook.soloader.AbstractC2949d;
import com.facebook.soloader.SoLoader;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* renamed from: cU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2019cU extends AbstractC13237tX1 {

    /* renamed from: a */
    public final File f22535a;

    /* renamed from: b */
    public int f22536b;

    /* renamed from: c */
    public final List f22537c = Arrays.asList(new String[0]);

    public C2019cU(File file, int i) {
        this.f22535a = file;
        this.f22536b = i;
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: b */
    public String mo4174b() {
        return "DirectorySoSource";
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: c */
    public int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (SoLoader.f26863b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        boolean contains = this.f22537c.contains(str);
        File file = this.f22535a;
        if (contains) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " is on the denyList, skip loading from ");
            m4816w.append(file.getCanonicalPath());
            AbstractC12586pY0.m33284l(m4816w.toString());
            return 0;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null) {
            StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(str, " file not found on ");
            m4816w2.append(file.getCanonicalPath());
            AbstractC12586pY0.m33271N("SoLoader", m4816w2.toString());
            return 0;
        }
        String canonicalPath = file2.getCanonicalPath();
        AbstractC12586pY0.m33284l(str + " file found at " + canonicalPath);
        if ((i & 1) != 0 && (this.f22536b & 2) != 0) {
            AbstractC12586pY0.m33284l(str + " loaded implicitly");
            return 2;
        }
        if ((this.f22536b & 1) != 0) {
            C8109sZ c8109sZ = new C8109sZ();
            c8109sZ.f57053a = file2;
            File file3 = c8109sZ.f57053a;
            FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file3), file3);
            c8109sZ.f57054b = m31037g;
            c8109sZ.f57055c = m31037g.getChannel();
            try {
                AbstractC2949d.m16289b(str, c8109sZ, i, threadPolicy);
                c8109sZ.close();
            } catch (Throwable th) {
                try {
                    c8109sZ.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            AbstractC12586pY0.m33284l("Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f26863b.m29152v(i, canonicalPath);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw AbstractC12937rh0.m33923q(str, e);
        }
    }

    @Override // p000.AbstractC13237tX1
    public String toString() {
        String name;
        File file = this.f22535a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(mo4174b());
        sb.append("[root = ");
        sb.append(name);
        sb.append(" flags = ");
        return AbstractC8323vk.m35204o(sb, this.f22536b, ']');
    }
}
