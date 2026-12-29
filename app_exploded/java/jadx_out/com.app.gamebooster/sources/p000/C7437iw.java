package p000;

import android.content.Context;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.util.ArrayList;

/* renamed from: iw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7437iw implements InterfaceC10914fE1, W01 {

    /* renamed from: a */
    public final Context f49648a;

    public /* synthetic */ C7437iw(Context context) {
        this.f49648a = context;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new IY0(this.f49648a, 1);
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        if (!(unsatisfiedLinkError instanceof C13074sX1)) {
            return false;
        }
        AbstractC6925S.m30751h("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.f49648a.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            AbstractC6925S.m30751h("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int length = abstractC13237tX1Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AbstractC13237tX1 abstractC13237tX1 = abstractC13237tX1Arr[i];
            if (abstractC13237tX1 instanceof C0723Kl) {
                C0723Kl c0723Kl = (C0723Kl) abstractC13237tX1;
                try {
                    for (Gj2 gj2 : c0723Kl.mo3309f()) {
                        if (!new File(file, gj2.f5202a).exists()) {
                            arrayList.add(gj2.f5202a);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        AbstractC6925S.m30751h("SoLoader", "No libraries missing from " + file);
                        return false;
                    }
                    AbstractC6925S.m30751h("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                    c0723Kl.mo3307d(0);
                } catch (Exception e) {
                    AbstractC6925S.m30752i("SoLoader", "Encountered an exception while recovering from /data/app failure ", e);
                    return false;
                }
            } else {
                i++;
            }
        }
        for (AbstractC13237tX1 abstractC13237tX12 : abstractC13237tX1Arr) {
            if ((abstractC13237tX12 instanceof C2019cU) && !(abstractC13237tX12 instanceof C0723Kl)) {
                C2019cU c2019cU = (C2019cU) abstractC13237tX12;
                c2019cU.f22536b = 1 | c2019cU.f22536b;
            }
        }
        AbstractC6925S.m30751h("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
