package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class L50 {

    /* renamed from: a */
    public static final LinkedHashMap f8422a;

    /* renamed from: b */
    public static final Map f8423b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f8422a = linkedHashMap;
        m4272b(CZ1.f2067x, m4271a("java.util.ArrayList", "java.util.LinkedList"));
        m4272b(CZ1.f2068y, m4271a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        m4272b(CZ1.f2069z, m4271a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        C9576Rc0 c9576Rc0 = new C9576Rc0("java.util.function.Function");
        m4272b(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()), m4271a("java.util.function.UnaryOperator"));
        C9576Rc0 c9576Rc02 = new C9576Rc0("java.util.function.BiFunction");
        m4272b(new C7576kx(c9576Rc02.m6439b(), c9576Rc02.f13237a.m6762f()), m4271a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((C7576kx) entry.getKey()).m32095a(), ((C7576kx) entry.getValue()).m32095a()));
        }
        f8423b = AbstractC10949fW0.m29447t0(arrayList);
    }

    /* renamed from: a */
    public static ArrayList m4271a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            C9576Rc0 c9576Rc0 = new C9576Rc0(str);
            arrayList.add(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static void m4272b(C7576kx c7576kx, ArrayList arrayList) {
        for (Object obj : arrayList) {
            f8422a.put(obj, c7576kx);
        }
    }
}
