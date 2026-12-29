package p000;

import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: fG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10918fG1 {

    /* renamed from: a */
    public final C10251bA2 f44848a;

    /* renamed from: b */
    public final T41 f44849b;

    /* renamed from: c */
    public final PH1 f44850c;

    /* renamed from: d */
    public final C13893xZ1 f44851d;

    /* renamed from: e */
    public final C0688KJ f44852e;

    /* renamed from: f */
    public final C1040Pb f44853f;

    /* renamed from: g */
    public final C1473WC f44854g;

    /* renamed from: h */
    public final C9076Hw0 f44855h = new C9076Hw0(23);

    /* renamed from: i */
    public final C10121aQ0 f44856i = new C10121aQ0();

    /* renamed from: j */
    public final C7473jU f44857j;

    public C10918fG1() {
        int i = 23;
        C7473jU c7473jU = new C7473jU(new C13454uq1(20), new Z81(i), new TA1(i), false, 6);
        this.f44857j = c7473jU;
        C1320Ts c1320Ts = new C1320Ts(c7473jU);
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21692b = new K71(22);
        c10251bA2.f21691a = c1320Ts;
        this.f44848a = c10251bA2;
        this.f44849b = new T41(14);
        this.f44850c = new PH1(0);
        this.f44851d = new C13893xZ1(28);
        this.f44852e = new C0688KJ(0);
        this.f44853f = new C1040Pb();
        this.f44854g = new C1473WC(1);
        List asList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        PH1 ph1 = this.f44850c;
        synchronized (ph1) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) ph1.f11464a);
                ((ArrayList) ph1.f11464a).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) ph1.f11464a).add((String) it2.next());
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (!arrayList.contains(str)) {
                        ((ArrayList) ph1.f11464a).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final void m29407a(Class cls, J00 j00) {
        T41 t41 = this.f44849b;
        synchronized (t41) {
            ((ArrayList) t41.f14375b).add(new K00(cls, j00));
        }
    }

    /* renamed from: b */
    public final void m29408b(Class cls, SH1 sh1) {
        C13893xZ1 c13893xZ1 = this.f44851d;
        synchronized (c13893xZ1) {
            ((ArrayList) c13893xZ1.f60442b).add(new TH1(cls, sh1));
        }
    }

    /* renamed from: c */
    public final void m29409c(Class cls, Class cls2, W01 w01) {
        C10251bA2 c10251bA2 = this.f44848a;
        synchronized (c10251bA2) {
            C1320Ts c1320Ts = (C1320Ts) c10251bA2.f21691a;
            synchronized (c1320Ts) {
                try {
                    R21 r21 = new R21(cls, cls2, w01);
                    ArrayList arrayList = (ArrayList) c1320Ts.f15038b;
                    arrayList.add(arrayList.size(), r21);
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((HashMap) ((K71) c10251bA2.f21692b).f7670b).clear();
        }
    }

    /* renamed from: d */
    public final void m29410d(String str, Class cls, Class cls2, NH1 nh1) {
        PH1 ph1 = this.f44850c;
        synchronized (ph1) {
            ph1.m5581h(str).add(new OH1(cls, cls2, nh1));
        }
    }

    /* renamed from: e */
    public final ArrayList m29411e() {
        ArrayList arrayList;
        C1473WC c1473wc = this.f44854g;
        synchronized (c1473wc) {
            arrayList = c1473wc.f16786a;
        }
        if (arrayList.isEmpty()) {
            throw new Registry$MissingComponentException() { // from class: com.bumptech.glide.Registry$NoImageHeaderParserException
            };
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List m29412f(Object obj) {
        List list;
        C10251bA2 c10251bA2 = this.f44848a;
        c10251bA2.getClass();
        Class<?> cls = obj.getClass();
        synchronized (c10251bA2) {
            X01 x01 = (X01) ((HashMap) ((K71) c10251bA2.f21692b).f7670b).get(cls);
            list = x01 == null ? null : x01.f17357a;
            if (list == null) {
                list = Collections.unmodifiableList(((C1320Ts) c10251bA2.f21691a).m7116R(cls));
                if (((X01) ((HashMap) ((K71) c10251bA2.f21692b).f7670b).put(cls, new X01(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (list.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = list.size();
        List list2 = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i = 0; i < size; i++) {
            V01 v01 = (V01) list.get(i);
            if (v01.mo296a(obj)) {
                if (z) {
                    list2 = new ArrayList(size - i);
                    z = false;
                }
                list2.add(v01);
            }
        }
        if (!list2.isEmpty()) {
            return list2;
        }
        throw new Registry$NoModelLoaderAvailableException("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
    }

    /* renamed from: g */
    public final InterfaceC0549IJ m29413g(Object obj) {
        InterfaceC0549IJ mo3039b;
        C0688KJ c0688kj = this.f44852e;
        synchronized (c0688kj) {
            try {
                H02.m2940o(obj);
                InterfaceC0486HJ interfaceC0486HJ = (InterfaceC0486HJ) c0688kj.f7847a.get(obj.getClass());
                if (interfaceC0486HJ == null) {
                    Iterator it = c0688kj.f7847a.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC0486HJ interfaceC0486HJ2 = (InterfaceC0486HJ) it.next();
                        if (interfaceC0486HJ2.mo3038a().isAssignableFrom(obj.getClass())) {
                            interfaceC0486HJ = interfaceC0486HJ2;
                            break;
                        }
                    }
                }
                if (interfaceC0486HJ == null) {
                    interfaceC0486HJ = C0688KJ.f7846b;
                }
                mo3039b = interfaceC0486HJ.mo3039b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return mo3039b;
    }

    /* renamed from: h */
    public final void m29414h(InterfaceC0486HJ interfaceC0486HJ) {
        C0688KJ c0688kj = this.f44852e;
        synchronized (c0688kj) {
            c0688kj.f7847a.put(interfaceC0486HJ.mo3038a(), interfaceC0486HJ);
        }
    }

    /* renamed from: i */
    public final void m29415i(Class cls, Class cls2, ZH1 zh1) {
        C1040Pb c1040Pb = this.f44853f;
        synchronized (c1040Pb) {
            c1040Pb.f11669a.add(new C13253td2(cls, cls2, zh1));
        }
    }
}
