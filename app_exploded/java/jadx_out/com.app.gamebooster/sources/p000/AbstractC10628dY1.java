package p000;

import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: dY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10628dY1 {

    /* renamed from: a */
    public static final ArrayList f43430a;

    /* renamed from: b */
    public static final ArrayList f43431b;

    /* renamed from: c */
    public static final Object f43432c;

    /* renamed from: d */
    public static final LinkedHashMap f43433d;

    /* renamed from: e */
    public static final Set f43434e;

    /* renamed from: f */
    public static final Set f43435f;

    /* renamed from: g */
    public static final ZX1 f43436g;

    /* renamed from: h */
    public static final Object f43437h;

    /* renamed from: i */
    public static final LinkedHashMap f43438i;

    /* renamed from: j */
    public static final HashSet f43439j;

    /* renamed from: k */
    public static final LinkedHashMap f43440k;

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> m32280R0 = AbstractC7626li.m32280R0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m32280R0, 10));
        for (String str : m32280R0) {
            String m32650c = EnumC12215nD0.BOOLEAN.m32650c();
            AbstractC10379bz0.m10864p(m32650c, "getDesc(...)");
            arrayList.add(C13750wg1.m35491e("java/util/Collection", str, "Ljava/util/Collection;", m32650c));
        }
        f43430a = arrayList;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ZX1) it.next()).f19399e);
        }
        f43431b = arrayList2;
        ArrayList arrayList3 = f43430a;
        ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((ZX1) it2.next()).f19396b.m32911b());
        }
        String concat = "java/util/".concat("Collection");
        EnumC12215nD0 enumC12215nD0 = EnumC12215nD0.BOOLEAN;
        String m32650c2 = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c2, "getDesc(...)");
        ZX1 m35491e = C13750wg1.m35491e(concat, "contains", "Ljava/lang/Object;", m32650c2);
        EnumC10464cY1 enumC10464cY1 = EnumC10464cY1.f22589d;
        Pair pair = new Pair(m35491e, enumC10464cY1);
        String concat2 = "java/util/".concat("Collection");
        String m32650c3 = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c3, "getDesc(...)");
        Pair pair2 = new Pair(C13750wg1.m35491e(concat2, "remove", "Ljava/lang/Object;", m32650c3), enumC10464cY1);
        String concat3 = "java/util/".concat("Map");
        String m32650c4 = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c4, "getDesc(...)");
        Pair pair3 = new Pair(C13750wg1.m35491e(concat3, "containsKey", "Ljava/lang/Object;", m32650c4), enumC10464cY1);
        String concat4 = "java/util/".concat("Map");
        String m32650c5 = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c5, "getDesc(...)");
        Pair pair4 = new Pair(C13750wg1.m35491e(concat4, "containsValue", "Ljava/lang/Object;", m32650c5), enumC10464cY1);
        String concat5 = "java/util/".concat("Map");
        String m32650c6 = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c6, "getDesc(...)");
        Pair pair5 = new Pair(C13750wg1.m35491e(concat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", m32650c6), enumC10464cY1);
        Pair pair6 = new Pair(C13750wg1.m35491e("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), EnumC10464cY1.f22590e);
        ZX1 m35491e2 = C13750wg1.m35491e("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        EnumC10464cY1 enumC10464cY12 = EnumC10464cY1.f22587b;
        Pair pair7 = new Pair(m35491e2, enumC10464cY12);
        Pair pair8 = new Pair(C13750wg1.m35491e("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), enumC10464cY12);
        String concat6 = "java/util/".concat("List");
        EnumC12215nD0 enumC12215nD02 = EnumC12215nD0.INT;
        String m32650c7 = enumC12215nD02.m32650c();
        AbstractC10379bz0.m10864p(m32650c7, "getDesc(...)");
        ZX1 m35491e3 = C13750wg1.m35491e(concat6, "indexOf", "Ljava/lang/Object;", m32650c7);
        EnumC10464cY1 enumC10464cY13 = EnumC10464cY1.f22588c;
        Pair pair9 = new Pair(m35491e3, enumC10464cY13);
        String concat7 = "java/util/".concat("List");
        String m32650c8 = enumC12215nD02.m32650c();
        AbstractC10379bz0.m10864p(m32650c8, "getDesc(...)");
        Map m29437j0 = AbstractC10949fW0.m29437j0(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(C13750wg1.m35491e(concat7, "lastIndexOf", "Ljava/lang/Object;", m32650c8), enumC10464cY13));
        f43432c = m29437j0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(m29437j0.size()));
        for (Map.Entry entry : m29437j0.entrySet()) {
            linkedHashMap.put(((ZX1) entry.getKey()).f19399e, entry.getValue());
        }
        f43433d = linkedHashMap;
        LinkedHashSet m32220t0 = AbstractC11920lS1.m32220t0(f43432c.keySet(), f43430a);
        ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(m32220t0, 10));
        Iterator it3 = m32220t0.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((ZX1) it3.next()).f19396b);
        }
        f43434e = AbstractC8207tz.m34829y1(arrayList5);
        ArrayList arrayList6 = new ArrayList(AbstractC8272uz.m35021t0(m32220t0, 10));
        Iterator it4 = m32220t0.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((ZX1) it4.next()).f19399e);
        }
        f43435f = AbstractC8207tz.m34829y1(arrayList6);
        EnumC12215nD0 enumC12215nD03 = EnumC12215nD0.INT;
        String m32650c9 = enumC12215nD03.m32650c();
        AbstractC10379bz0.m10864p(m32650c9, "getDesc(...)");
        ZX1 m35491e4 = C13750wg1.m35491e("java/util/List", "removeAt", m32650c9, "Ljava/lang/Object;");
        f43436g = m35491e4;
        String concat8 = "java/lang/".concat("Number");
        String m32650c10 = EnumC12215nD0.BYTE.m32650c();
        AbstractC10379bz0.m10864p(m32650c10, "getDesc(...)");
        Pair pair10 = new Pair(C13750wg1.m35491e(concat8, "toByte", "", m32650c10), C12352o41.m32908e("byteValue"));
        String concat9 = "java/lang/".concat("Number");
        String m32650c11 = EnumC12215nD0.SHORT.m32650c();
        AbstractC10379bz0.m10864p(m32650c11, "getDesc(...)");
        Pair pair11 = new Pair(C13750wg1.m35491e(concat9, "toShort", "", m32650c11), C12352o41.m32908e("shortValue"));
        String concat10 = "java/lang/".concat("Number");
        String m32650c12 = enumC12215nD03.m32650c();
        AbstractC10379bz0.m10864p(m32650c12, "getDesc(...)");
        Pair pair12 = new Pair(C13750wg1.m35491e(concat10, "toInt", "", m32650c12), C12352o41.m32908e("intValue"));
        String concat11 = "java/lang/".concat("Number");
        String m32650c13 = EnumC12215nD0.LONG.m32650c();
        AbstractC10379bz0.m10864p(m32650c13, "getDesc(...)");
        Pair pair13 = new Pair(C13750wg1.m35491e(concat11, "toLong", "", m32650c13), C12352o41.m32908e("longValue"));
        String concat12 = "java/lang/".concat("Number");
        String m32650c14 = EnumC12215nD0.FLOAT.m32650c();
        AbstractC10379bz0.m10864p(m32650c14, "getDesc(...)");
        Pair pair14 = new Pair(C13750wg1.m35491e(concat12, "toFloat", "", m32650c14), C12352o41.m32908e("floatValue"));
        String concat13 = "java/lang/".concat("Number");
        String m32650c15 = EnumC12215nD0.DOUBLE.m32650c();
        AbstractC10379bz0.m10864p(m32650c15, "getDesc(...)");
        Pair pair15 = new Pair(C13750wg1.m35491e(concat13, "toDouble", "", m32650c15), C12352o41.m32908e("doubleValue"));
        Pair pair16 = new Pair(m35491e4, C12352o41.m32908e("remove"));
        String concat14 = "java/lang/".concat("CharSequence");
        String m32650c16 = enumC12215nD03.m32650c();
        AbstractC10379bz0.m10864p(m32650c16, "getDesc(...)");
        String m32650c17 = EnumC12215nD0.CHAR.m32650c();
        AbstractC10379bz0.m10864p(m32650c17, "getDesc(...)");
        Map m29437j02 = AbstractC10949fW0.m29437j0(pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(C13750wg1.m35491e(concat14, "get", m32650c16, m32650c17), C12352o41.m32908e("charAt")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicInteger"), "load", "", "I"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicInteger"), C5126m4.i.f35951X, "I", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicInteger"), "exchange", "I", "I"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicInteger"), "fetchAndAdd", "I", "I"), C12352o41.m32908e("getAndAdd")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicInteger"), "addAndFetch", "I", "I"), C12352o41.m32908e("addAndGet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLong"), "load", "", "J"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLong"), C5126m4.i.f35951X, "J", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLong"), "exchange", "J", "J"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLong"), "fetchAndAdd", "J", "J"), C12352o41.m32908e("getAndAdd")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLong"), "addAndFetch", "J", "J"), C12352o41.m32908e("addAndGet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "load", "", "Z"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicBoolean"), C5126m4.i.f35951X, "Z", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "exchange", "Z", "Z"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReference"), "load", "", "Ljava/lang/Object;"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReference"), C5126m4.i.f35951X, "Ljava/lang/Object;", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "loadAt", "I", "I"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "storeAt", "II", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "exchangeAt", "II", "I"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), C12352o41.m32908e("compareAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), C12352o41.m32908e("getAndAdd")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), C12352o41.m32908e("addAndGet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "loadAt", "I", "J"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "storeAt", "IJ", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "exchangeAt", "IJ", "J"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), C12352o41.m32908e("compareAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), C12352o41.m32908e("getAndAdd")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), C12352o41.m32908e("addAndGet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), C12352o41.m32908e("get")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), C12352o41.m32908e("set")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), C12352o41.m32908e("getAndSet")), new Pair(C13750wg1.m35491e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), C12352o41.m32908e("compareAndSet")));
        f43437h = m29437j02;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(m29437j02.size()));
        for (Map.Entry entry2 : m29437j02.entrySet()) {
            linkedHashMap2.put(((ZX1) entry2.getKey()).f19399e, entry2.getValue());
        }
        f43438i = linkedHashMap2;
        ?? r0 = f43437h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r0.entrySet()) {
            ZX1 zx1 = (ZX1) entry3.getKey();
            C12352o41 c12352o41 = (C12352o41) entry3.getValue();
            String str2 = zx1.f19395a;
            String str3 = zx1.f19397c;
            String str4 = zx1.f19398d;
            AbstractC10379bz0.m10865q(str2, "classInternalName");
            AbstractC10379bz0.m10865q(c12352o41, "name");
            String str5 = c12352o41 + '(' + str3 + ')' + str4;
            AbstractC10379bz0.m10865q(str5, "jvmDescriptor");
            linkedHashSet.add(str2 + FilenameUtils.EXTENSION_SEPARATOR + str5);
        }
        Set keySet = f43437h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = keySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((ZX1) it5.next()).f19396b);
        }
        f43439j = hashSet;
        Set<Map.Entry> entrySet = f43437h.entrySet();
        ArrayList arrayList7 = new ArrayList(AbstractC8272uz.m35021t0(entrySet, 10));
        for (Map.Entry entry4 : entrySet) {
            arrayList7.add(new Pair(((ZX1) entry4.getKey()).f19396b, entry4.getValue()));
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList7, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m29786e0);
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            Pair pair17 = (Pair) it6.next();
            linkedHashMap3.put((C12352o41) pair17.f51158b, (C12352o41) pair17.f51157a);
        }
        f43440k = linkedHashMap3;
    }
}
