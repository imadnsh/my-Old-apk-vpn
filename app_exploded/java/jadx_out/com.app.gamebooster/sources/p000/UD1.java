package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class UD1 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public List f15284f;

    /* renamed from: g */
    public List f15285g;

    /* renamed from: h */
    public List f15286h;

    /* renamed from: i */
    public P31 f15287i;

    /* renamed from: j */
    public P31 f15288j;

    /* renamed from: k */
    public P31 f15289k;

    /* renamed from: l */
    public Set f15290l;

    /* renamed from: m */
    public P31 f15291m;

    /* renamed from: n */
    public int f15292n;

    /* renamed from: o */
    public /* synthetic */ N11 f15293o;

    /* renamed from: p */
    public final /* synthetic */ VD1 f15294p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UD1(VD1 vd1, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f15294p = vd1;
    }

    /* renamed from: d */
    public static final void m7293d(VD1 vd1, List list, List list2, List list3, P31 p31, P31 p312, P31 p313, P31 p314) {
        char c;
        long j;
        long j2;
        synchronized (vd1.f16136d) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    C0752LC c0752lc = (C0752LC) list3.get(i);
                    c0752lc.m4288a();
                    vd1.m7614L(c0752lc);
                }
                list3.clear();
                Object[] objArr = p31.f11324b;
                long[] jArr = p31.f11323a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i2];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j3 & 255) < 128) {
                                    C0752LC c0752lc2 = (C0752LC) objArr[(i2 << 3) + i4];
                                    c0752lc2.m4288a();
                                    vd1.m7614L(c0752lc2);
                                }
                                j3 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                p31.m5520b();
                Object[] objArr2 = p312.f11324b;
                long[] jArr2 = p312.f11323a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr2[i5];
                        if ((((~j4) << c) & j4 & j2) != j2) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & j) < 128) {
                                    ((C0752LC) objArr2[(i5 << 3) + i7]).m4294g();
                                }
                                j4 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                p312.m5520b();
                p313.m5520b();
                Object[] objArr3 = p314.f11324b;
                long[] jArr3 = p314.f11323a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j5 = jArr3[i8];
                        if ((((~j5) << c) & j5 & j2) != j2) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j5 & j) < 128) {
                                    C0752LC c0752lc3 = (C0752LC) objArr3[(i8 << 3) + i10];
                                    c0752lc3.m4288a();
                                    vd1.m7614L(c0752lc3);
                                }
                                j5 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                p314.m5520b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public static final void m7294g(List list, VD1 vd1) {
        list.clear();
        synchronized (vd1.f16136d) {
            try {
                ArrayList arrayList = vd1.f16144l;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    list.add((AbstractC13327u21) arrayList.get(i));
                }
                vd1.f16144l.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        UD1 ud1 = new UD1(this.f15294p, (InterfaceC8489yF) obj3);
        ud1.f15293o = (N11) obj2;
        ud1.invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a5 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0143 -> B:6:0x014b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01f9 -> B:20:0x00a0). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UD1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
