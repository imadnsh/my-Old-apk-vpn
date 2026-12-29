package p000;

import android.os.Bundle;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EL1 {

    /* renamed from: a */
    public final GL1 f3302a;

    /* renamed from: b */
    public C1043Pe f3303b;

    public EL1(GL1 gl1) {
        this.f3302a = gl1;
    }

    /* renamed from: a */
    public final Bundle m1857a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        GL1 gl1 = this.f3302a;
        if (!gl1.f4903b) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = (Bundle) gl1.f4909h;
        if (bundle == null) {
            return null;
        }
        Bundle m1304T = bundle.containsKey(str) ? Cg2.m1304T(bundle, str) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            gl1.f4909h = null;
        }
        return m1304T;
    }

    /* renamed from: b */
    public final DL1 m1858b() {
        DL1 dl1;
        GL1 gl1 = this.f3302a;
        synchronized (((C10737e91) gl1.f4907f)) {
            Iterator it = ((LinkedHashMap) gl1.f4908g).entrySet().iterator();
            do {
                dl1 = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                DL1 dl12 = (DL1) entry.getValue();
                if (AbstractC10379bz0.m10859k(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    dl1 = dl12;
                }
            } while (dl1 == null);
        }
        return dl1;
    }

    /* renamed from: c */
    public final void m1859c(String str, DL1 dl1) {
        AbstractC10379bz0.m10865q(dl1, IronSourceConstants.EVENTS_PROVIDER);
        GL1 gl1 = this.f3302a;
        synchronized (((C10737e91) gl1.f4907f)) {
            if (((LinkedHashMap) gl1.f4908g).containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            ((LinkedHashMap) gl1.f4908g).put(str, dl1);
        }
    }

    /* renamed from: d */
    public final void m1860d() {
        if (!this.f3302a.f4904c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C1043Pe c1043Pe = this.f3303b;
        if (c1043Pe == null) {
            c1043Pe = new C1043Pe(this);
        }
        this.f3303b = c1043Pe;
        try {
            C10441cN0.class.getDeclaredConstructor(null);
            C1043Pe c1043Pe2 = this.f3303b;
            if (c1043Pe2 != null) {
                ((LinkedHashSet) c1043Pe2.f11729b).add(C10441cN0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + C10441cN0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
