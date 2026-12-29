package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FL1 {

    /* renamed from: a */
    public final GL1 f4170a;

    /* renamed from: b */
    public final EL1 f4171b;

    public FL1(GL1 gl1) {
        this.f4170a = gl1;
        this.f4171b = new EL1(gl1);
    }

    /* renamed from: a */
    public final void m2255a(Bundle bundle) {
        GL1 gl1 = this.f4170a;
        HL1 hl1 = (HL1) gl1.f4905d;
        if (!gl1.f4902a) {
            gl1.m2559c();
        }
        if (((ZN0) hl1.getLifecycle()).f19234d.compareTo(FN0.f4191d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + ((ZN0) hl1.getLifecycle()).f19234d).toString());
        }
        if (gl1.f4903b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundle2 = Cg2.m1304T(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        gl1.f4909h = bundle2;
        gl1.f4903b = true;
    }

    /* renamed from: b */
    public final void m2256b(Bundle bundle) {
        GL1 gl1 = this.f4170a;
        Bundle m29569i = C10987fk0.m29569i((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = (Bundle) gl1.f4909h;
        if (bundle2 != null) {
            m29569i.putAll(bundle2);
        }
        synchronized (((C10737e91) gl1.f4907f)) {
            for (Map.Entry entry : ((LinkedHashMap) gl1.f4908g).entrySet()) {
                String str = (String) entry.getKey();
                Bundle mo155a = ((DL1) entry.getValue()).mo155a();
                AbstractC10379bz0.m10865q(str, "key");
                m29569i.putBundle(str, mo155a);
            }
        }
        if (m29569i.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", m29569i);
    }
}
