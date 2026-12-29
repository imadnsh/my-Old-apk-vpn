package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: mc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12104mc0 {

    /* renamed from: a */
    public final ArrayList f52605a;

    public C12104mc0(InterfaceC11615jc0... interfaceC11615jc0Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC11615jc0 interfaceC11615jc0 : interfaceC11615jc0Arr) {
            String mo31636b = interfaceC11615jc0.mo31636b();
            Object obj = linkedHashMap.get(mo31636b);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(mo31636b, obj);
            }
            ((List) obj).add(interfaceC11615jc0);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(GD0.m2531m(AbstractC0804Lz.m4597n("'", str, "' must be unique. Actual [ ["), AbstractC8207tz.m34802X0(list, null, null, null, null, 63), ']').toString());
            }
            AbstractC8539yz.m36252x0(list, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.f52605a = arrayList2;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC11615jc0) arrayList2.get(i)).getClass();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12104mc0) {
            return AbstractC10379bz0.m10859k(this.f52605a, ((C12104mc0) obj).f52605a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f52605a.hashCode();
    }
}
