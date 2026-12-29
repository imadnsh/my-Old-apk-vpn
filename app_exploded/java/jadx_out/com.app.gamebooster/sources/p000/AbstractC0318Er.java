package p000;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* renamed from: Er */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0318Er {

    /* renamed from: a */
    public static final Object f3763a;

    /* renamed from: b */
    public static final LinkedHashMap f3764b;

    /* renamed from: c */
    public static final Set f3765c;

    /* renamed from: d */
    public static final Set f3766d;

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, java.util.Map] */
    static {
        C9630Sc0 c9630Sc0 = FZ1.f4355j;
        Pair pair = new Pair(c9630Sc0.m6758a(C12352o41.m32908e("name")).m6763g(), GZ1.f5074d);
        Pair pair2 = new Pair(c9630Sc0.m6758a(C12352o41.m32908e(MediationMetaData.KEY_ORDINAL)).m6763g(), C12352o41.m32908e(MediationMetaData.KEY_ORDINAL));
        Pair pair3 = new Pair(AbstractC9028Gz0.m2893r(FZ1.f4315C, "size"), C12352o41.m32908e("size"));
        C9576Rc0 c9576Rc0 = FZ1.f4319G;
        Map m29437j0 = AbstractC10949fW0.m29437j0(pair, pair2, pair3, new Pair(AbstractC9028Gz0.m2893r(c9576Rc0, "size"), C12352o41.m32908e("size")), new Pair(FZ1.f4347e.m6758a(C12352o41.m32908e("length")).m6763g(), C12352o41.m32908e("length")), new Pair(AbstractC9028Gz0.m2893r(c9576Rc0, "keys"), C12352o41.m32908e("keySet")), new Pair(AbstractC9028Gz0.m2893r(c9576Rc0, AdaptyCustomAssetTypeAdapterFactory.VALUES), C12352o41.m32908e(AdaptyCustomAssetTypeAdapterFactory.VALUES)), new Pair(AbstractC9028Gz0.m2893r(c9576Rc0, RemoteConfigConstants.ResponseFieldKey.ENTRIES), C12352o41.m32908e("entrySet")), new Pair(AbstractC9028Gz0.m2893r(FZ1.f4340a0, "size"), C12352o41.m32908e("length")), new Pair(AbstractC9028Gz0.m2893r(FZ1.f4342b0, "size"), C12352o41.m32908e("length")), new Pair(AbstractC9028Gz0.m2893r(FZ1.f4344c0, "size"), C12352o41.m32908e("length")));
        f3763a = m29437j0;
        Set<Map.Entry> entrySet = m29437j0.entrySet();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(entrySet, 10));
        for (Map.Entry entry : entrySet) {
            arrayList.add(new Pair(((C9576Rc0) entry.getKey()).f13237a.m6762f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair4 = (Pair) it.next();
            C12352o41 c12352o41 = (C12352o41) pair4.f51158b;
            Object obj = linkedHashMap.get(c12352o41);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c12352o41, obj);
            }
            ((List) obj).add((C12352o41) pair4.f51157a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), AbstractC8207tz.m34791M0((Iterable) entry2.getValue()));
        }
        f3764b = linkedHashMap2;
        ?? r0 = f3763a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r0.entrySet()) {
            String str = JA0.f6870a;
            C7576kx m3750f = JA0.m3750f(((C9576Rc0) entry3.getKey()).m6439b().f13237a);
            AbstractC10379bz0.m10862n(m3750f);
            linkedHashSet.add(m3750f.m32095a().m6438a((C12352o41) entry3.getValue()));
        }
        Set keySet = f3763a.keySet();
        f3765c = keySet;
        Set set = keySet;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(set, 10));
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C9576Rc0) it2.next()).f13237a.m6762f());
        }
        f3766d = AbstractC8207tz.m34829y1(arrayList2);
    }
}
