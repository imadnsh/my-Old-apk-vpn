package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: vT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13555vT1 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public /* synthetic */ C14205zT1 f59078f;

    /* renamed from: g */
    public /* synthetic */ AbstractC10356br1 f59079g;

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C13555vT1 c13555vT1 = new C13555vT1(3, (InterfaceC8489yF) obj3);
        c13555vT1.f59078f = (C14205zT1) obj;
        c13555vT1.f59079g = (AbstractC10356br1) obj2;
        return c13555vT1.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C14205zT1 c14205zT1 = this.f59078f;
        AbstractC10356br1 abstractC10356br1 = this.f59079g;
        Set keySet = abstractC10356br1.mo3409a().keySet();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((C10037Zq1) it.next()).f19626a);
        }
        Map<String, ?> all = c14205zT1.f61843a.getAll();
        AbstractC10379bz0.m10864p(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set set = c14205zT1.f61844b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = AbstractC8207tz.m34829y1((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry3.getKey())) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        I31 m10744c = abstractC10356br1.m10744c();
        for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
            String str = (String) entry4.getKey();
            Object value2 = entry4.getValue();
            if (value2 instanceof Boolean) {
                AbstractC10379bz0.m10865q(str, "name");
                m10744c.m3414h(new C10037Zq1(str), value2);
            } else if (value2 instanceof Float) {
                AbstractC10379bz0.m10865q(str, "name");
                m10744c.m3414h(new C10037Zq1(str), value2);
            } else if (value2 instanceof Integer) {
                AbstractC10379bz0.m10865q(str, "name");
                m10744c.m3414h(new C10037Zq1(str), value2);
            } else if (value2 instanceof Long) {
                AbstractC10379bz0.m10865q(str, "name");
                m10744c.m3414h(new C10037Zq1(str), value2);
            } else if (value2 instanceof String) {
                m10744c.m3414h(AbstractC11188gw2.m29889Z(str), value2);
            } else if (value2 instanceof Set) {
                C10037Zq1 m29891a0 = AbstractC11188gw2.m29891a0(str);
                AbstractC10379bz0.m10863o(value2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                m10744c.m3414h(m29891a0, (Set) value2);
            }
        }
        return m10744c.m10745d();
    }
}
