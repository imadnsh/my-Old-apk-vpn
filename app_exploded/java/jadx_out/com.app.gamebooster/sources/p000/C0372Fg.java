package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.koin.core.error.NoDefinitionFoundException;

/* renamed from: Fg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0372Fg implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f4449a;

    /* renamed from: b */
    public final /* synthetic */ C13052sM1 f4450b;

    public /* synthetic */ C0372Fg(C13052sM1 c13052sM1, int i) {
        this.f4449a = i;
        this.f4450b = c13052sM1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C1181Rh c1181Rh;
        switch (this.f4449a) {
            case 0:
                C13052sM1 c13052sM1 = this.f4450b;
                AbstractC10379bz0.m10865q(c13052sM1, "<this>");
                try {
                    return Boolean.valueOf(((Context) c13052sM1.m34219a(IF1.f6249a.mo3768b(Context.class), null, null)).getSharedPreferences("app_debug_logging", 0).getBoolean("enabled", false));
                } catch (NoDefinitionFoundException unused) {
                    throw new D01("Can't resolve Context instance. Please use androidContext() function in your KoinApplication configuration.");
                }
            default:
                C13052sM1 c13052sM12 = this.f4450b;
                C7473jU c7473jU = c13052sM12.f56931d;
                Z81 z81 = (Z81) c7473jU.f50022d;
                StringBuilder sb = new StringBuilder("|- (-) Scope - id:'");
                String str = c13052sM12.f56929b;
                sb.append(str);
                sb.append('\'');
                z81.m8828u(sb.toString());
                c13052sM12.f56936i = true;
                LinkedHashSet linkedHashSet = c13052sM12.f56934g;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    ((C7518kB) it.next()).getClass();
                }
                linkedHashSet.clear();
                c13052sM12.f56933f = null;
                ThreadLocal threadLocal = c13052sM12.f56935h;
                if (threadLocal != null && (c1181Rh = (C1181Rh) threadLocal.get()) != null) {
                    c1181Rh.clear();
                }
                c13052sM12.f56935h = null;
                C1320Ts c1320Ts = (C1320Ts) c7473jU.f50020b;
                c1320Ts.getClass();
                C7473jU c7473jU2 = (C7473jU) ((C7473jU) c1320Ts.f15038b).f50021c;
                c7473jU2.getClass();
                AbstractC11189gx0[] abstractC11189gx0Arr = (AbstractC11189gx0[]) ((ConcurrentHashMap) c7473jU2.f50021c).values().toArray(new AbstractC11189gx0[0]);
                ArrayList arrayList = new ArrayList();
                for (AbstractC11189gx0 abstractC11189gx0 : abstractC11189gx0Arr) {
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw GD0.m2522d(it2);
                }
                ((ConcurrentHashMap) c1320Ts.f15040d).remove(str);
                return Ti2.f14964a;
        }
    }
}
