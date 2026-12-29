package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* renamed from: fW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10949fW0 extends AbstractC11112gW0 {
    /* renamed from: h0 */
    public static Object m29435h0(Object obj, Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        if (map instanceof InterfaceC10133aW0) {
            return ((InterfaceC10133aW0) map).m9275k();
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException(AbstractC9327Mm1.m4810q(obj, "Key ", " is missing in the map."));
    }

    /* renamed from: i0 */
    public static HashMap m29436i0(Pair... pairArr) {
        HashMap hashMap = new HashMap(AbstractC11112gW0.m29786e0(pairArr.length));
        m29444q0(hashMap, pairArr);
        return hashMap;
    }

    /* renamed from: j0 */
    public static Map m29437j0(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return C13157t00.f57499a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(pairArr.length));
        m29444q0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* renamed from: k0 */
    public static Map m29438k0(String str, Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        LinkedHashMap m29450w0 = m29450w0(map);
        m29450w0.remove(str);
        return m29440m0(m29450w0);
    }

    /* renamed from: l0 */
    public static LinkedHashMap m29439l0(Pair... pairArr) {
        AbstractC10379bz0.m10865q(pairArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(pairArr.length));
        m29444q0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* renamed from: m0 */
    public static final Map m29440m0(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        return size != 0 ? size != 1 ? linkedHashMap : AbstractC11112gW0.m29788g0(linkedHashMap) : C13157t00.f57499a;
    }

    /* renamed from: n0 */
    public static LinkedHashMap m29441n0(Map map, Map map2) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, AdaptyImmutableMapTypeAdapterFactory.MAP);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* renamed from: o0 */
    public static Map m29442o0(Map map, Pair pair) {
        AbstractC10379bz0.m10865q(map, "<this>");
        if (map.isEmpty()) {
            return AbstractC11112gW0.m29787f0(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.f51157a, pair.f51158b);
        return linkedHashMap;
    }

    /* renamed from: p0 */
    public static void m29443p0(HashMap hashMap, Iterable iterable) {
        AbstractC10379bz0.m10865q(hashMap, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            hashMap.put(pair.f51157a, pair.f51158b);
        }
    }

    /* renamed from: q0 */
    public static final void m29444q0(HashMap hashMap, Pair[] pairArr) {
        AbstractC10379bz0.m10865q(pairArr, "pairs");
        for (Pair pair : pairArr) {
            hashMap.put(pair.f51157a, pair.f51158b);
        }
    }

    /* renamed from: r0 */
    public static List m29445r0(Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        int size = map.size();
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (size == 0) {
            return c12994s00;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return c12994s00;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return Uv2.m7483R(new Pair(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    /* renamed from: s0 */
    public static Map m29446s0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = interfaceC12571pQ1.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.f51157a, pair.f51158b);
        }
        return m29440m0(linkedHashMap);
    }

    /* renamed from: t0 */
    public static Map m29447t0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return C13157t00.f57499a;
        }
        if (size == 1) {
            return AbstractC11112gW0.m29787f0((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(arrayList.size()));
        m29443p0(linkedHashMap, arrayList);
        return linkedHashMap;
    }

    /* renamed from: u0 */
    public static Map m29448u0(Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? m29450w0(map) : AbstractC11112gW0.m29788g0(map) : C13157t00.f57499a;
    }

    /* renamed from: v0 */
    public static Map m29449v0(Pair[] pairArr) {
        int length = pairArr.length;
        if (length == 0) {
            return C13157t00.f57499a;
        }
        if (length == 1) {
            return AbstractC11112gW0.m29787f0(pairArr[0]);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(pairArr.length));
        m29444q0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    /* renamed from: w0 */
    public static LinkedHashMap m29450w0(Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        return new LinkedHashMap(map);
    }
}
