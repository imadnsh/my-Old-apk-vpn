package p000;

import android.os.StrictMode;
import com.facebook.soloader.SoLoader;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;

/* renamed from: aU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1754aU extends AbstractC13237tX1 {

    /* renamed from: a */
    public C11197gz2 f20067a;

    /* renamed from: b */
    public HashSet f20068b;

    @Override // p000.AbstractC13237tX1
    /* renamed from: b */
    public final String mo4174b() {
        return "DirectSplitSoSource";
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: c */
    public final int mo4175c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        String str2;
        HashSet hashSet = this.f20068b;
        if (hashSet == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!hashSet.contains(str)) {
            return 0;
        }
        HashSet hashSet2 = this.f20068b;
        if (hashSet2 == null || this.f20067a == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (hashSet2.contains(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(SoLoader.f26865d.getApplicationInfo().sourceDir);
            sb.append("!/lib/");
            str2 = GD0.m2530l((String) this.f20067a.f45979b, "/", sb, str);
        } else {
            str2 = null;
        }
        str2.getClass();
        System.load(str2);
        return 1;
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: d */
    public final void mo3307d(int i) {
        InputStream open = SoLoader.f26865d.getAssets().open("base.soloader-manifest");
        try {
            this.f20067a = C11197gz2.m29958t(open);
            if (open != null) {
                open.close();
            }
            this.f20068b = new HashSet((List) this.f20067a.f45980c);
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
