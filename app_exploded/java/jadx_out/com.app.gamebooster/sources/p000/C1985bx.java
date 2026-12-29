package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: bx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1985bx implements InterfaceC8096sM {

    /* renamed from: a */
    public final C12220nF1 f22168a;

    /* renamed from: b */
    public final Function1 f22169b;

    /* renamed from: c */
    public final C0463H f22170c;

    /* renamed from: d */
    public final LinkedHashMap f22171d;

    /* renamed from: e */
    public final LinkedHashMap f22172e;

    /* renamed from: f */
    public final LinkedHashMap f22173f;

    public C1985bx(C12220nF1 c12220nF1, Function1 function1) {
        AbstractC10379bz0.m10865q(c12220nF1, "jClass");
        this.f22168a = c12220nF1;
        this.f22169b = function1;
        C0463H c0463h = new C0463H(this, 8);
        this.f22170c = c0463h;
        U70 m34892i0 = AbstractC13386uQ1.m34892i0(AbstractC8207tz.m34787I0(c12220nF1.m32660d()), c0463h);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0840MX c0840mx = new C0840MX(m34892i0);
        while (c0840mx.hasNext()) {
            Object next = c0840mx.next();
            C12352o41 m35104c = ((C13690wF1) next).m35104c();
            Object obj = linkedHashMap.get(m35104c);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(m35104c, obj);
            }
            ((List) obj).add(next);
        }
        this.f22171d = linkedHashMap;
        U70 m34892i02 = AbstractC13386uQ1.m34892i0(AbstractC8207tz.m34787I0(this.f22168a.m32658b()), this.f22169b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C0840MX c0840mx2 = new C0840MX(m34892i02);
        while (c0840mx2.hasNext()) {
            Object next2 = c0840mx2.next();
            linkedHashMap2.put(((C13201tF1) next2).m35104c(), next2);
        }
        this.f22172e = linkedHashMap2;
        ArrayList m32662f = this.f22168a.m32662f();
        Function1 function12 = this.f22169b;
        ArrayList arrayList = new ArrayList();
        Iterator it = m32662f.iterator();
        while (it.hasNext()) {
            Object next3 = it.next();
            if (((Boolean) function12.invoke(next3)).booleanValue()) {
                arrayList.add(next3);
            }
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next4 = it2.next();
            linkedHashMap3.put(((C14177zF1) next4).m35104c(), next4);
        }
        this.f22173f = linkedHashMap3;
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: a */
    public final Set mo10808a() {
        U70 m34892i0 = AbstractC13386uQ1.m34892i0(AbstractC8207tz.m34787I0(this.f22168a.m32660d()), this.f22170c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0840MX c0840mx = new C0840MX(m34892i0);
        while (c0840mx.hasNext()) {
            linkedHashSet.add(((C13690wF1) c0840mx.next()).m35104c());
        }
        return linkedHashSet;
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: b */
    public final C13201tF1 mo10809b(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return (C13201tF1) this.f22172e.get(c12352o41);
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: c */
    public final Set mo10810c() {
        return this.f22173f.keySet();
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: d */
    public final Set mo10811d() {
        U70 m34892i0 = AbstractC13386uQ1.m34892i0(AbstractC8207tz.m34787I0(this.f22168a.m32658b()), this.f22169b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0840MX c0840mx = new C0840MX(m34892i0);
        while (c0840mx.hasNext()) {
            linkedHashSet.add(((C13201tF1) c0840mx.next()).m35104c());
        }
        return linkedHashSet;
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: e */
    public final C14177zF1 mo10812e(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return (C14177zF1) this.f22173f.get(c12352o41);
    }

    @Override // p000.InterfaceC8096sM
    /* renamed from: f */
    public final Collection mo10813f(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        List list = (List) this.f22171d.get(c12352o41);
        return list != null ? list : C12994s00.f56619a;
    }
}
