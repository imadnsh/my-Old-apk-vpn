package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BL0 {

    /* renamed from: a */
    public final Object f987a;

    /* renamed from: b */
    public Object f988b;

    /* renamed from: c */
    public final Object f989c;

    /* renamed from: d */
    public final Object f990d;

    /* renamed from: e */
    public final Object f991e;

    /* renamed from: f */
    public final Object f992f;

    /* renamed from: g */
    public final Object f993g;

    /* renamed from: h */
    public final Object f994h;

    /* renamed from: i */
    public final Object f995i;

    public BL0() {
        long[] jArr = XL1.f17624a;
        this.f987a = new O31();
        P31 p31 = YL1.f18506a;
        this.f989c = new P31();
        this.f990d = new ArrayList();
        this.f991e = new ArrayList();
        this.f992f = new ArrayList();
        this.f993g = new ArrayList();
        this.f994h = new ArrayList();
        this.f995i = new C14026yL0(this);
    }

    /* renamed from: g */
    public static int m514g(int[] iArr, IL0 il0) {
        int mo3528l = il0.mo3528l();
        int mo3519c = il0.mo3519c() + mo3528l;
        int i = 0;
        while (mo3528l < mo3519c) {
            int mo3523g = il0.mo3523g() + iArr[mo3528l];
            iArr[mo3528l] = mo3523g;
            i = Math.max(i, mo3523g);
            mo3528l++;
        }
        return i;
    }

    /* renamed from: a */
    public BL0 m515a(InterfaceC7602lM interfaceC7602lM, List list, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, Bm2 bm2, AbstractC1188Rn abstractC1188Rn) {
        AbstractC10379bz0.m10865q(list, "typeParameterProtos");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(bm2, "versionRequirementTable");
        AbstractC10379bz0.m10865q(abstractC1188Rn, "metadataVersion");
        C0834MR c0834mr = (C0834MR) this.f987a;
        int i = abstractC1188Rn.f13346b;
        if ((i != 1 || abstractC1188Rn.f13347c < 4) && i <= 1) {
            bm2 = (Bm2) this.f991e;
        }
        return new BL0(c0834mr, interfaceC12681q41, interfaceC7602lM, qu1, bm2, abstractC1188Rn, (InterfaceC1685ZR) this.f993g, (C12936rg2) this.f994h, list);
    }

    /* renamed from: c */
    public void m516c(int i, Object obj) {
        GD0.m2537s(((O31) this.f987a).m5135g(obj));
    }

    /* renamed from: d */
    public long m517d() {
        ArrayList arrayList = (ArrayList) this.f994h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        GD0.m2537s(arrayList.get(0));
        throw null;
    }

    /* renamed from: e */
    public void m518e(int i, int i2, ArrayList arrayList, C0473H9 c0473h9, AbstractC0000A abstractC0000A, boolean z, int i3, boolean z2, int i4, int i5) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        Throwable th;
        ArrayList arrayList4 = (ArrayList) this.f991e;
        ArrayList arrayList5 = (ArrayList) this.f990d;
        P31 p31 = (P31) this.f989c;
        O31 o31 = (O31) this.f987a;
        ArrayList arrayList6 = (ArrayList) this.f993g;
        ArrayList arrayList7 = (ArrayList) this.f992f;
        C0473H9 c0473h92 = (C0473H9) this.f988b;
        this.f988b = c0473h9;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            IL0 il0 = (IL0) arrayList.get(i6);
            int mo3520d = il0.mo3520d();
            for (int i7 = 0; i7 < mo3520d; i7++) {
                il0.mo3524h(i7);
            }
        }
        if (o31.m5137i()) {
            m519f();
            return;
        }
        boolean z3 = z || !z2;
        Object[] objArr = o31.f10619b;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        boolean z4 = z3;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j = jArr[i8];
                Object[] objArr2 = objArr;
                long[] jArr2 = jArr;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    long j2 = j;
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((j2 & 255) < 128) {
                            p31.m5519a(objArr2[(i8 << 3) + i10]);
                        }
                        j2 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                objArr = objArr2;
                jArr = jArr2;
            }
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            IL0 il02 = (IL0) arrayList.get(i11);
            p31.m5530l(il02.getKey());
            int mo3520d2 = il02.mo3520d();
            for (int i12 = 0; i12 < mo3520d2; i12++) {
                il02.mo3524h(i12);
            }
            GD0.m2537s(((O31) this.f987a).m5139k(il02.getKey()));
        }
        int[] iArr = new int[i3];
        if (z4 && c0473h92 != null) {
            if (!arrayList5.isEmpty()) {
                if (arrayList5.size() > 1) {
                    AbstractC8471xz.m35964w0(arrayList5, new AL0(c0473h92, 2));
                }
                if (arrayList5.size() > 0) {
                    IL0 il03 = (IL0) arrayList5.get(0);
                    m514g(iArr, il03);
                    Object m5135g = o31.m5135g(il03.getKey());
                    AbstractC10379bz0.m10862n(m5135g);
                    GD0.m2537s(m5135g);
                    il03.mo3527k(0);
                    throw null;
                }
                AbstractC7626li.m32299r0(0, iArr);
            }
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    AbstractC8471xz.m35964w0(arrayList4, new AL0(c0473h92, 0));
                }
                if (arrayList4.size() > 0) {
                    IL0 il04 = (IL0) arrayList4.get(0);
                    m514g(iArr, il04);
                    Object m5135g2 = o31.m5135g(il04.getKey());
                    AbstractC10379bz0.m10862n(m5135g2);
                    GD0.m2537s(m5135g2);
                    il04.mo3527k(0);
                    throw null;
                }
                AbstractC7626li.m32299r0(0, iArr);
            }
        }
        Object[] objArr3 = p31.f11324b;
        long[] jArr3 = p31.f11323a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            th = null;
            int i13 = 0;
            while (true) {
                long j3 = jArr3[i13];
                arrayList2 = arrayList4;
                arrayList3 = arrayList5;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j3 & 255) < 128) {
                            GD0.m2537s(o31.m5135g(objArr3[(i13 << 3) + i15]));
                        }
                        j3 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                }
                i13++;
                arrayList4 = arrayList2;
                arrayList5 = arrayList3;
            }
        } else {
            arrayList2 = arrayList4;
            arrayList3 = arrayList5;
            th = null;
        }
        if (!arrayList7.isEmpty()) {
            if (arrayList7.size() > 1) {
                AbstractC8471xz.m35964w0(arrayList7, new AL0(c0473h9, 3));
            }
            if (arrayList7.size() > 0) {
                IL0 il05 = (IL0) arrayList7.get(0);
                Object m5135g3 = o31.m5135g(il05.getKey());
                AbstractC10379bz0.m10862n(m5135g3);
                GD0.m2537s(m5135g3);
                m514g(iArr, il05);
                if (!z) {
                    throw th;
                }
                ((IL0) AbstractC8207tz.m34795Q0(arrayList)).mo3527k(0);
                throw th;
            }
            AbstractC7626li.m32299r0(0, iArr);
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                AbstractC8471xz.m35964w0(arrayList6, new AL0(c0473h9, 1));
            }
            if (arrayList6.size() > 0) {
                IL0 il06 = (IL0) arrayList6.get(0);
                Object m5135g4 = o31.m5135g(il06.getKey());
                AbstractC10379bz0.m10862n(m5135g4);
                GD0.m2537s(m5135g4);
                m514g(iArr, il06);
                throw th;
            }
        }
        Collections.reverse(arrayList7);
        arrayList.addAll(0, arrayList7);
        arrayList.addAll(arrayList6);
        arrayList3.clear();
        arrayList2.clear();
        arrayList7.clear();
        arrayList6.clear();
        p31.m5520b();
    }

    /* renamed from: f */
    public void m519f() {
        O31 o31 = (O31) this.f987a;
        if (o31.m5138j()) {
            Object[] objArr = o31.f10620c;
            long[] jArr = o31.f10618a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                GD0.m2537s(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            o31.m5129a();
        }
    }

    public BL0(C0834MR c0834mr, InterfaceC12681q41 interfaceC12681q41, InterfaceC7602lM interfaceC7602lM, QU1 qu1, Bm2 bm2, AbstractC1188Rn abstractC1188Rn, InterfaceC1685ZR interfaceC1685ZR, C12936rg2 c12936rg2, List list) {
        String mo8962f;
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(interfaceC7602lM, "containingDeclaration");
        AbstractC10379bz0.m10865q(bm2, "versionRequirementTable");
        AbstractC10379bz0.m10865q(abstractC1188Rn, "metadataVersion");
        AbstractC10379bz0.m10865q(list, "typeParameters");
        this.f987a = c0834mr;
        this.f988b = interfaceC12681q41;
        this.f989c = interfaceC7602lM;
        this.f990d = qu1;
        this.f991e = bm2;
        this.f992f = abstractC1188Rn;
        this.f993g = interfaceC1685ZR;
        this.f994h = new C12936rg2(this, c12936rg2, list, "Deserializer for \"" + interfaceC7602lM.getName() + '\"', (interfaceC1685ZR == null || (mo8962f = interfaceC1685ZR.mo8962f()) == null) ? "[container not found]" : mo8962f);
        this.f995i = new VY0(this);
    }
}
