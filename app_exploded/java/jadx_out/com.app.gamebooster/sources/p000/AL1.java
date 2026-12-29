package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AL1 implements DL1 {

    /* renamed from: a */
    public final EL1 f187a;

    /* renamed from: b */
    public boolean f188b;

    /* renamed from: c */
    public Bundle f189c;

    /* renamed from: d */
    public final C13497v42 f190d;

    public AL1(EL1 el1, InterfaceC13449uo2 interfaceC13449uo2) {
        AbstractC10379bz0.m10865q(el1, "savedStateRegistry");
        this.f187a = el1;
        this.f190d = AbstractC13019s81.m34078U(new C6552fG(interfaceC13449uo2, 28));
    }

    @Override // p000.DL1
    /* renamed from: a */
    public final Bundle mo155a() {
        Bundle m29569i = C10987fk0.m29569i((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f189c;
        if (bundle != null) {
            m29569i.putAll(bundle);
        }
        for (Map.Entry entry : ((BL1) this.f190d.getValue()).f996a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle mo155a = ((C1600YA) ((C13865xL1) entry.getValue()).f60298a.f56942f).mo155a();
            if (!mo155a.isEmpty()) {
                AbstractC10379bz0.m10865q(str, "key");
                m29569i.putBundle(str, mo155a);
            }
        }
        this.f188b = false;
        return m29569i;
    }

    /* renamed from: b */
    public final void m156b() {
        if (this.f188b) {
            return;
        }
        Bundle m1857a = this.f187a.m1857a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle m29569i = C10987fk0.m29569i((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f189c;
        if (bundle != null) {
            m29569i.putAll(bundle);
        }
        if (m1857a != null) {
            m29569i.putAll(m1857a);
        }
        this.f189c = m29569i;
        this.f188b = true;
    }
}
