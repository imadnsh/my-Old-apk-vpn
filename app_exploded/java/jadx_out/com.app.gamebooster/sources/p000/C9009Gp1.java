package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* renamed from: Gp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C9009Gp1 implements AQ1, InterfaceC1516Ws {

    /* renamed from: a */
    public final String f5284a;

    /* renamed from: b */
    public final InterfaceC9798Vf0 f5285b;

    /* renamed from: c */
    public final int f5286c;

    /* renamed from: d */
    public int f5287d = -1;

    /* renamed from: e */
    public final String[] f5288e;

    /* renamed from: f */
    public final List[] f5289f;

    /* renamed from: g */
    public final boolean[] f5290g;

    /* renamed from: h */
    public Object f5291h;

    /* renamed from: i */
    public final Object f5292i;

    /* renamed from: j */
    public final Object f5293j;

    /* renamed from: k */
    public final Object f5294k;

    public C9009Gp1(String str, InterfaceC9798Vf0 interfaceC9798Vf0, int i) {
        this.f5284a = str;
        this.f5285b = interfaceC9798Vf0;
        this.f5286c = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.f5288e = strArr;
        int i3 = this.f5286c;
        this.f5289f = new List[i3];
        this.f5290g = new boolean[i3];
        this.f5291h = C13157t00.f57499a;
        OM0 om0 = OM0.f10862b;
        final int i4 = 0;
        this.f5292i = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: Fp1

            /* renamed from: b */
            public final /* synthetic */ C9009Gp1 f4537b;

            {
                this.f4537b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                InterfaceC14014yF0[] childSerializers;
                ArrayList arrayList;
                InterfaceC14014yF0[] typeParametersSerializers;
                switch (i4) {
                    case 0:
                        InterfaceC9798Vf0 interfaceC9798Vf02 = this.f4537b.f5285b;
                        return (interfaceC9798Vf02 == null || (childSerializers = interfaceC9798Vf02.childSerializers()) == null) ? AbstractC11188gw2.f45938b : childSerializers;
                    case 1:
                        InterfaceC9798Vf0 interfaceC9798Vf03 = this.f4537b.f5285b;
                        if (interfaceC9798Vf03 == null || (typeParametersSerializers = interfaceC9798Vf03.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (InterfaceC14014yF0 interfaceC14014yF0 : typeParametersSerializers) {
                                arrayList.add(interfaceC14014yF0.getDescriptor());
                            }
                        }
                        return Uv2.m7526r(arrayList);
                    default:
                        C9009Gp1 c9009Gp1 = this.f4537b;
                        return Integer.valueOf(QF0.m5953G(c9009Gp1, (AQ1[]) c9009Gp1.f5293j.getValue()));
                }
            }
        });
        final int i5 = 1;
        this.f5293j = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: Fp1

            /* renamed from: b */
            public final /* synthetic */ C9009Gp1 f4537b;

            {
                this.f4537b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                InterfaceC14014yF0[] childSerializers;
                ArrayList arrayList;
                InterfaceC14014yF0[] typeParametersSerializers;
                switch (i5) {
                    case 0:
                        InterfaceC9798Vf0 interfaceC9798Vf02 = this.f4537b.f5285b;
                        return (interfaceC9798Vf02 == null || (childSerializers = interfaceC9798Vf02.childSerializers()) == null) ? AbstractC11188gw2.f45938b : childSerializers;
                    case 1:
                        InterfaceC9798Vf0 interfaceC9798Vf03 = this.f4537b.f5285b;
                        if (interfaceC9798Vf03 == null || (typeParametersSerializers = interfaceC9798Vf03.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (InterfaceC14014yF0 interfaceC14014yF0 : typeParametersSerializers) {
                                arrayList.add(interfaceC14014yF0.getDescriptor());
                            }
                        }
                        return Uv2.m7526r(arrayList);
                    default:
                        C9009Gp1 c9009Gp1 = this.f4537b;
                        return Integer.valueOf(QF0.m5953G(c9009Gp1, (AQ1[]) c9009Gp1.f5293j.getValue()));
                }
            }
        });
        final int i6 = 2;
        this.f5294k = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0(this) { // from class: Fp1

            /* renamed from: b */
            public final /* synthetic */ C9009Gp1 f4537b;

            {
                this.f4537b = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                InterfaceC14014yF0[] childSerializers;
                ArrayList arrayList;
                InterfaceC14014yF0[] typeParametersSerializers;
                switch (i6) {
                    case 0:
                        InterfaceC9798Vf0 interfaceC9798Vf02 = this.f4537b.f5285b;
                        return (interfaceC9798Vf02 == null || (childSerializers = interfaceC9798Vf02.childSerializers()) == null) ? AbstractC11188gw2.f45938b : childSerializers;
                    case 1:
                        InterfaceC9798Vf0 interfaceC9798Vf03 = this.f4537b.f5285b;
                        if (interfaceC9798Vf03 == null || (typeParametersSerializers = interfaceC9798Vf03.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (InterfaceC14014yF0 interfaceC14014yF0 : typeParametersSerializers) {
                                arrayList.add(interfaceC14014yF0.getDescriptor());
                            }
                        }
                        return Uv2.m7526r(arrayList);
                    default:
                        C9009Gp1 c9009Gp1 = this.f4537b;
                        return Integer.valueOf(QF0.m5953G(c9009Gp1, (AQ1[]) c9009Gp1.f5293j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC1516Ws
    /* renamed from: a */
    public final Set mo538a() {
        return this.f5291h.keySet();
    }

    @Override // p000.AQ1
    /* renamed from: b */
    public QF0 mo106b() {
        return H12.f5431f;
    }

    @Override // p000.AQ1
    /* renamed from: c */
    public final boolean mo107c() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.AQ1
    /* renamed from: d */
    public final int mo108d(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        Integer num = (Integer) this.f5291h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p000.AQ1
    /* renamed from: e */
    public final int mo109e() {
        return this.f5286c;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Lazy] */
    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9009Gp1) {
            AQ1 aq1 = (AQ1) obj;
            if (this.f5284a.equals(aq1.mo113i()) && Arrays.equals((AQ1[]) this.f5293j.getValue(), (AQ1[]) ((C9009Gp1) obj).f5293j.getValue())) {
                int mo109e = aq1.mo109e();
                int i2 = this.f5286c;
                if (i2 == mo109e) {
                    for (0; i < i2; i + 1) {
                        i = (AbstractC10379bz0.m10859k(mo112h(i).mo113i(), aq1.mo112h(i).mo113i()) && AbstractC10379bz0.m10859k(mo112h(i).mo106b(), aq1.mo112h(i).mo106b())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: f */
    public final String mo110f(int i) {
        return this.f5288e[i];
    }

    @Override // p000.AQ1
    /* renamed from: g */
    public final List mo111g(int i) {
        List list = this.f5289f[i];
        return list == null ? C12994s00.f56619a : list;
    }

    @Override // p000.AQ1
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AQ1
    /* renamed from: h */
    public AQ1 mo112h(int i) {
        return ((InterfaceC14014yF0[]) this.f5292i.getValue())[i].getDescriptor();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public int hashCode() {
        return ((Number) this.f5294k.getValue()).intValue();
    }

    @Override // p000.AQ1
    /* renamed from: i */
    public final String mo113i() {
        return this.f5284a;
    }

    @Override // p000.AQ1
    public boolean isInline() {
        return false;
    }

    @Override // p000.AQ1
    /* renamed from: j */
    public final boolean mo114j(int i) {
        return this.f5290g[i];
    }

    /* renamed from: k */
    public final void m2796k(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "name");
        int i = this.f5287d + 1;
        this.f5287d = i;
        String[] strArr = this.f5288e;
        strArr[i] = str;
        this.f5290g[i] = z;
        this.f5289f[i] = null;
        if (i == this.f5286c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.f5291h = hashMap;
        }
    }

    public String toString() {
        return AbstractC8207tz.m34802X0(C10987fk0.m29598w0(0, this.f5286c), ", ", this.f5284a.concat("("), ")", new C11599jV0(this, 16), 24);
    }
}
