package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: uz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8272uz extends Uv2 {
    /* renamed from: t0 */
    public static int m35021t0(Iterable iterable, int i) {
        AbstractC10379bz0.m10865q(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    /* renamed from: u0 */
    public static ArrayList m35022u0(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0((Iterable) it.next(), arrayList);
        }
        return arrayList;
    }
}
