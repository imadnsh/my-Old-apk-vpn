package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: At1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8693At1 {

    /* renamed from: a */
    public InterfaceC7602lM f626a;

    /* renamed from: b */
    public N01 f627b;

    /* renamed from: c */
    public C0621JR f628c;

    /* renamed from: e */
    public int f630e;

    /* renamed from: h */
    public final C11251hK0 f633h;

    /* renamed from: i */
    public final C12352o41 f634i;

    /* renamed from: j */
    public final AbstractC13206tI0 f635j;

    /* renamed from: k */
    public final /* synthetic */ C8747Bt1 f636k;

    /* renamed from: d */
    public InterfaceC14276zt1 f629d = null;

    /* renamed from: f */
    public Og2 f631f = Og2.f11047a;

    /* renamed from: g */
    public boolean f632g = true;

    public C8693At1(C8747Bt1 c8747Bt1) {
        this.f636k = c8747Bt1;
        this.f626a = c8747Bt1.mo521f();
        this.f627b = c8747Bt1.mo916k();
        this.f628c = c8747Bt1.getVisibility();
        this.f630e = c8747Bt1.mo908b();
        this.f633h = c8747Bt1.f1383u;
        this.f634i = c8747Bt1.getName();
        this.f635j = c8747Bt1.getType();
    }

    /* renamed from: a */
    public static /* synthetic */ void m351a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i == 1) {
            objArr[1] = "setOwner";
        } else if (i == 2) {
            objArr[1] = "setOriginal";
        } else if (i == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i == 5) {
            objArr[1] = "setReturnType";
        } else if (i == 7) {
            objArr[1] = "setModality";
        } else if (i == 9) {
            objArr[1] = "setVisibility";
        } else if (i == 11) {
            objArr[1] = "setKind";
        } else if (i == 19) {
            objArr[1] = "setName";
        } else if (i == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i == 16) {
            objArr[1] = "setSubstitution";
        } else if (i != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: b */
    public final C8747Bt1 m352b() {
        C11251hK0 c11251hK0;
        C11251hK0 c11251hK02;
        C8801Ct1 c8801Ct1;
        C9125It1 c9125It1;
        Qg2 qg2;
        InterfaceC13254te0 interfaceC13254te0;
        C11251hK0 c11251hK03;
        C11251hK0 c11251hK04;
        InterfaceC7602lM interfaceC7602lM = this.f626a;
        N01 n01 = this.f627b;
        C0621JR c0621jr = this.f628c;
        InterfaceC14276zt1 interfaceC14276zt1 = this.f629d;
        int i = this.f630e;
        C12352o41 c12352o41 = this.f634i;
        C8747Bt1 c8747Bt1 = this.f636k;
        C8747Bt1 mo901J0 = c8747Bt1.mo901J0(interfaceC7602lM, n01, c0621jr, interfaceC14276zt1, i, c12352o41);
        List typeParameters = c8747Bt1.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        Qg2 m29893b0 = AbstractC11188gw2.m29893b0(typeParameters, this.f631f, mo901J0, arrayList);
        Rl2 rl2 = Rl2.f13335e;
        AbstractC13206tI0 abstractC13206tI0 = this.f635j;
        AbstractC13206tI0 m6080i = m29893b0.m6080i(abstractC13206tI0, rl2);
        if (m6080i != null) {
            Rl2 rl22 = Rl2.f13334d;
            AbstractC13206tI0 m6080i2 = m29893b0.m6080i(abstractC13206tI0, rl22);
            if (m6080i2 != null) {
                mo901J0.mo904N0(m6080i2);
            }
            C11251hK0 c11251hK05 = this.f633h;
            if (c11251hK05 != null) {
                C11251hK0 mo910c = c11251hK05.mo910c(m29893b0);
                c11251hK0 = mo910c != null ? mo910c : null;
            }
            C11251hK0 c11251hK06 = c8747Bt1.f1384v;
            if (c11251hK06 != null) {
                AbstractC13206tI0 m6080i3 = m29893b0.m6080i(c11251hK06.getType(), rl22);
                if (m6080i3 == null) {
                    c11251hK04 = null;
                } else {
                    c11251hK06.m30037H0();
                    c11251hK04 = new C11251hK0(mo901J0, new Q40(mo901J0, m6080i3), c11251hK06.getAnnotations());
                }
                c11251hK02 = c11251hK04;
            } else {
                c11251hK02 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (C11251hK0 c11251hK07 : c8747Bt1.f1382t) {
                AbstractC13206tI0 m6080i4 = m29893b0.m6080i(c11251hK07.getType(), Rl2.f13334d);
                if (m6080i4 == null) {
                    c11251hK03 = null;
                } else {
                    C12352o41 m31900F0 = ((C7522kF) c11251hK07.m30037H0()).m31900F0();
                    c11251hK07.m30037H0();
                    c11251hK03 = new C11251hK0(mo901J0, new C7522kF(mo901J0, m6080i4, m31900F0), c11251hK07.getAnnotations());
                }
                if (c11251hK03 != null) {
                    arrayList2.add(c11251hK03);
                }
            }
            mo901J0.m905O0(m6080i, arrayList, c11251hK0, c11251hK02, arrayList2);
            C8801Ct1 c8801Ct12 = c8747Bt1.f1386x;
            C13252td1 c13252td1 = IX1.f6443j9;
            if (c8801Ct12 == null) {
                c8801Ct1 = null;
            } else {
                InterfaceC1368Ud annotations = c8801Ct12.getAnnotations();
                N01 n012 = this.f627b;
                C0621JR visibility = c8747Bt1.f1386x.getVisibility();
                if (this.f630e == 2 && AbstractC0696KR.m4123e(AbstractC0696KR.m4124f(visibility.f7134a.mo5122m()))) {
                    visibility = AbstractC0696KR.f7913h;
                }
                C0621JR c0621jr2 = visibility;
                C8801Ct1 c8801Ct13 = c8747Bt1.f1386x;
                boolean z = c8801Ct13.f58696f;
                boolean z2 = c8801Ct13.f58697g;
                boolean z3 = c8801Ct13.f58700j;
                int i2 = this.f630e;
                InterfaceC14276zt1 interfaceC14276zt12 = this.f629d;
                c8801Ct1 = new C8801Ct1(mo901J0, annotations, n012, c0621jr2, z, z2, z3, i2, interfaceC14276zt12 == null ? null : interfaceC14276zt12.getGetter(), c13252td1);
            }
            if (c8801Ct1 != null) {
                C8801Ct1 c8801Ct14 = c8747Bt1.f1386x;
                AbstractC13206tI0 abstractC13206tI02 = c8801Ct14.f2266n;
                c8801Ct1.f58703m = C8747Bt1.m893K0(m29893b0, c8801Ct14);
                c8801Ct1.m1412K0(abstractC13206tI02 != null ? m29893b0.m6080i(abstractC13206tI02, Rl2.f13335e) : null);
            }
            C9125It1 c9125It12 = c8747Bt1.f1387y;
            if (c9125It12 == null) {
                c9125It1 = null;
            } else {
                InterfaceC1368Ud annotations2 = c9125It12.getAnnotations();
                N01 n013 = this.f627b;
                C0621JR visibility2 = c8747Bt1.f1387y.getVisibility();
                if (this.f630e == 2 && AbstractC0696KR.m4123e(AbstractC0696KR.m4124f(visibility2.f7134a.mo5122m()))) {
                    visibility2 = AbstractC0696KR.f7913h;
                }
                C0621JR c0621jr3 = visibility2;
                C9125It1 c9125It13 = c8747Bt1.f1387y;
                boolean z4 = c9125It13.f58696f;
                boolean z5 = c9125It13.f58697g;
                boolean z6 = c9125It13.f58700j;
                int i3 = this.f630e;
                InterfaceC14276zt1 interfaceC14276zt13 = this.f629d;
                c9125It1 = new C9125It1(mo901J0, annotations2, n013, c0621jr3, z4, z5, z6, i3, interfaceC14276zt13 == null ? null : interfaceC14276zt13.getSetter(), c13252td1);
            }
            if (c9125It1 != null) {
                qg2 = m29893b0;
                List m8657L0 = AbstractC9958Ye0.m8657L0(c9125It1, c8747Bt1.f1387y.mo1413z(), qg2, false, false, null);
                if (m8657L0 == null) {
                    m8657L0 = Collections.singletonList(C9125It1.m3689J0(c9125It1, AbstractC0557IR.m3544e(this.f626a).m30018o(), ((Ml2) c8747Bt1.f1387y.mo1413z().get(0)).getAnnotations()));
                }
                if (m8657L0.size() != 1) {
                    throw new IllegalStateException();
                }
                c9125It1.f58703m = C8747Bt1.m893K0(qg2, c8747Bt1.f1387y);
                Ml2 ml2 = (Ml2) m8657L0.get(0);
                if (ml2 == null) {
                    C9125It1.m3690t0(6);
                    throw null;
                }
                c9125It1.f6671n = ml2;
            } else {
                qg2 = m29893b0;
            }
            C13990y60 c13990y60 = c8747Bt1.f1388z;
            C13990y60 c13990y602 = c13990y60 == null ? null : new C13990y60(c13990y60.getAnnotations(), mo901J0);
            C13990y60 c13990y603 = c8747Bt1.f1368A;
            mo901J0.m902L0(c8801Ct1, c9125It1, c13990y602, c13990y603 != null ? new C13990y60(c13990y603.getAnnotations(), mo901J0) : null);
            if (this.f632g) {
                int i4 = C14049yW1.f61227c;
                C14049yW1 m8935n = AbstractC1676ZI.m8935n();
                Iterator it = c8747Bt1.mo913g().iterator();
                while (it.hasNext()) {
                    m8935n.add(((InterfaceC14276zt1) it.next()).mo910c(qg2));
                }
                mo901J0.f1374l = m8935n;
            }
            if (c8747Bt1.isConst() && (interfaceC13254te0 = c8747Bt1.f1371i) != null) {
                mo901J0.m903M0(c8747Bt1.f1370h, interfaceC13254te0);
            }
            return mo901J0;
        }
        return null;
    }
}
