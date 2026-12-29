package p000;

import java.util.List;

/* renamed from: hc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6705hc implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final C7969qc f46401a;

    public C6705hc(C7969qc c7969qc) {
        this.f46401a = c7969qc;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC9674Sy0) list.get(0)).mo937c(i));
            int m7475H = Uv2.m7475H(list);
            int i2 = 1;
            if (1 <= m7475H) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC9674Sy0) list.get(i2)).mo937c(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == m7475H) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p000.InterfaceC12255nX0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC9674Sy0) list.get(0)).mo935N(i));
            int m7475H = Uv2.m7475H(list);
            int i2 = 1;
            if (1 <= m7475H) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC9674Sy0) list.get(i2)).mo935N(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == m7475H) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        AbstractC10837eo1 abstractC10837eo1;
        int i;
        AbstractC10837eo1 abstractC10837eo12;
        int i2;
        int i3;
        int size = list.size();
        AbstractC10837eo1[] abstractC10837eo1Arr = new AbstractC10837eo1[size];
        List list2 = list;
        int size2 = list2.size();
        long j2 = 0;
        int i4 = 0;
        while (true) {
            abstractC10837eo1 = null;
            i = 1;
            if (i4 >= size2) {
                break;
            }
            InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list.get(i4);
            Object mo3081t = interfaceC11440iX0.mo3081t();
            C7620lc c7620lc = mo3081t instanceof C7620lc ? (C7620lc) mo3081t : null;
            if (c7620lc != null && ((Boolean) c7620lc.f51663a.getValue()).booleanValue()) {
                abstractC10837eo1Arr[i4] = interfaceC11440iX0.mo936P(j);
                j2 = (r8.f44410b & 4294967295L) | (r8.f44409a << 32);
            }
            i4++;
        }
        int size3 = list2.size();
        for (int i5 = 0; i5 < size3; i5++) {
            InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) list.get(i5);
            if (abstractC10837eo1Arr[i5] == null) {
                abstractC10837eo1Arr[i5] = interfaceC11440iX02.mo936P(j);
            }
        }
        if (interfaceC12584pX0.mo1144z()) {
            i2 = (int) (j2 >> 32);
        } else {
            if (size == 0) {
                abstractC10837eo12 = null;
            } else {
                abstractC10837eo12 = abstractC10837eo1Arr[0];
                int i6 = size - 1;
                if (i6 != 0) {
                    int i7 = abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0;
                    if (1 <= i6) {
                        int i8 = 1;
                        while (true) {
                            AbstractC10837eo1 abstractC10837eo13 = abstractC10837eo1Arr[i8];
                            int i9 = abstractC10837eo13 != null ? abstractC10837eo13.f44409a : 0;
                            if (i7 < i9) {
                                abstractC10837eo12 = abstractC10837eo13;
                                i7 = i9;
                            }
                            if (i8 == i6) {
                                break;
                            }
                            i8++;
                        }
                    }
                }
            }
            i2 = abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0;
        }
        if (interfaceC12584pX0.mo1144z()) {
            i3 = (int) (j2 & 4294967295L);
        } else {
            if (size != 0) {
                abstractC10837eo1 = abstractC10837eo1Arr[0];
                int i10 = size - 1;
                if (i10 != 0) {
                    int i11 = abstractC10837eo1 != null ? abstractC10837eo1.f44410b : 0;
                    if (1 <= i10) {
                        while (true) {
                            AbstractC10837eo1 abstractC10837eo14 = abstractC10837eo1Arr[i];
                            int i12 = abstractC10837eo14 != null ? abstractC10837eo14.f44410b : 0;
                            if (i11 < i12) {
                                abstractC10837eo1 = abstractC10837eo14;
                                i11 = i12;
                            }
                            if (i == i10) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            i3 = abstractC10837eo1 != null ? abstractC10837eo1.f44410b : 0;
        }
        if (!interfaceC12584pX0.mo1144z()) {
            this.f46401a.f55690b.setValue(new C9024Gx0((i2 << 32) | (i3 & 4294967295L)));
        }
        return interfaceC12584pX0.mo3059R(i2, i3, C13157t00.f57499a, new C6639gc(abstractC10837eo1Arr, this, i2, i3));
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC9674Sy0) list.get(0)).mo932E(i));
            int m7475H = Uv2.m7475H(list);
            int i2 = 1;
            if (1 <= m7475H) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC9674Sy0) list.get(i2)).mo932E(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == m7475H) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // p000.InterfaceC12255nX0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, List list, int i) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC9674Sy0) list.get(0)).mo934L(i));
            int m7475H = Uv2.m7475H(list);
            int i2 = 1;
            if (1 <= m7475H) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC9674Sy0) list.get(i2)).mo934L(i));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i2 == m7475H) {
                        break;
                    }
                    i2++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }
}
