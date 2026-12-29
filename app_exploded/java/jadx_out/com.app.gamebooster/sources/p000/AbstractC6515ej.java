package p000;

import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: ej */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6515ej implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public AbstractC1773ai f44338a;

    /* renamed from: a */
    public static String m29181a(AbstractC1773ai abstractC1773ai, int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(abstractC1773ai.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C10651dg2.f43522b.f46215a;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(abstractC1773ai, 10));
        int i2 = 0;
        for (Object obj : abstractC1773ai) {
            int i3 = i2 + 1;
            Object obj2 = null;
            if (i2 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) ((Map.Entry) next).getValue()).intValue() == i2) {
                        obj2 = next;
                        break;
                    }
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + '[' + i2 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb.append("Content: " + GD0.m2531m(sb3, C5126m4.j.f36039e, '\n'));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.f44338a.mo9311a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f44338a.iterator();
    }
}
