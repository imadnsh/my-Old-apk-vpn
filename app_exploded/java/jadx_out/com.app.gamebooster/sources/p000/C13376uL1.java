package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: uL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13376uL1 implements InterfaceC13213tL1 {

    /* renamed from: a */
    public final Function1 f58378a;

    /* renamed from: b */
    public final O31 f58379b;

    /* renamed from: c */
    public O31 f58380c;

    public C13376uL1(Map map, Function1 function1) {
        O31 o31;
        this.f58378a = function1;
        if (map == null || map.isEmpty()) {
            o31 = null;
        } else {
            o31 = new O31(map.size());
            for (Map.Entry entry : map.entrySet()) {
                o31.m5141m(entry.getKey(), entry.getValue());
            }
        }
        this.f58379b = o31;
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: a */
    public final InterfaceC13050sL1 mo1164a(String str, InterfaceC13254te0 interfaceC13254te0) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!AbstractC10379bz0.m10830M(str.charAt(i))) {
                O31 o31 = this.f58380c;
                if (o31 == null) {
                    long[] jArr = XL1.f17624a;
                    o31 = new O31();
                    this.f58380c = o31;
                }
                Object m5135g = o31.m5135g(str);
                if (m5135g == null) {
                    m5135g = new ArrayList();
                    o31.m5141m(str, m5135g);
                }
                ((List) m5135g).add(interfaceC13254te0);
                return new C12555pI1(o31, str, interfaceC13254te0, 1);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: c */
    public final boolean mo1166c(Object obj) {
        return ((Boolean) this.f58378a.invoke(obj)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    @Override // p000.InterfaceC13213tL1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map mo1167d() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13376uL1.mo1167d():java.util.Map");
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: e */
    public final Object mo1168e(String str) {
        O31 o31 = this.f58379b;
        List list = o31 != null ? (List) o31.m5139k(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && o31 != null) {
            List subList = list.subList(1, list.size());
            int m5134f = o31.m5134f(str);
            if (m5134f < 0) {
                m5134f = ~m5134f;
            }
            Object[] objArr = o31.f10620c;
            Object obj = objArr[m5134f];
            o31.f10619b[m5134f] = str;
            objArr[m5134f] = subList;
        }
        return list.get(0);
    }
}
