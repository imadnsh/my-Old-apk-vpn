package com.ironsource;

import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;

/* renamed from: com.ironsource.q1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5246q1 implements InterfaceC3410Gf<JSONArray> {

    /* renamed from: a */
    private final List<C5227p1> f37055a = new ArrayList();

    /* renamed from: com.ironsource.q1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37056a;

        static {
            int[] iArr = new int[EnumC3392Ff.values().length];
            try {
                iArr[EnumC3392Ff.f28445a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3392Ff.f28446b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37056a = iArr;
        }
    }

    @Override // com.ironsource.InterfaceC5271r7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONArray mo19251a(EnumC3392Ff enumC3392Ff) {
        AbstractC10379bz0.m10865q(enumC3392Ff, C5126m4.a.f35779t);
        int i = a.f37056a[enumC3392Ff.ordinal()];
        if (i == 1) {
            List<C5227p1> m23434b = m23434b();
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m23434b, 10));
            Iterator<T> it = m23434b.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5227p1) it.next()).m23388d());
            }
            return new JSONArray((Collection) arrayList);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<C5227p1> m23433a = m23433a();
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m23433a, 10));
        Iterator<T> it2 = m23433a.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C5227p1) it2.next()).m23387c());
        }
        return new JSONArray((Collection) arrayList2);
    }

    /* renamed from: a */
    public final void m23435a(C5227p1 c5227p1) {
        AbstractC10379bz0.m10865q(c5227p1, "event");
        this.f37055a.add(c5227p1);
    }

    /* renamed from: a */
    private final List<C5227p1> m23433a() {
        List<C5227p1> list = this.f37055a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C5227p1 c5227p1 = (C5227p1) obj;
            if (c5227p1.m23389e() != EnumC3356Df.f28311b && c5227p1.m23389e() != EnumC3356Df.f28315f) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C5227p1) it.next()).m23385a());
        }
        Set m34829y1 = AbstractC8207tz.m34829y1(arrayList2);
        List<C5227p1> list2 = this.f37055a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            C5227p1 c5227p12 = (C5227p1) obj2;
            if (c5227p12.m23389e() == EnumC3356Df.f28311b && !m34829y1.contains(c5227p12.m23385a())) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* renamed from: b */
    private final List<C5227p1> m23434b() {
        List<C5227p1> list = this.f37055a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C5227p1) obj).m23389e() != EnumC3356Df.f28315f) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
