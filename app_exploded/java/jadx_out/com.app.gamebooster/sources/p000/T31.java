package p000;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class T31 extends OW1 {

    /* renamed from: n */
    public static final int[] f14361n = new int[0];

    /* renamed from: e */
    public final Function1 f14362e;

    /* renamed from: f */
    public final Function1 f14363f;

    /* renamed from: g */
    public int f14364g;

    /* renamed from: h */
    public P31 f14365h;

    /* renamed from: i */
    public ArrayList f14366i;

    /* renamed from: j */
    public TW1 f14367j;

    /* renamed from: k */
    public int[] f14368k;

    /* renamed from: l */
    public int f14369l;

    /* renamed from: m */
    public boolean f14370m;

    public T31(long j, TW1 tw1, Function1 function1, Function1 function12) {
        super(j, tw1);
        this.f14362e = function1;
        this.f14363f = function12;
        this.f14367j = TW1.f14744e;
        this.f14368k = f14361n;
        this.f14369l = 1;
    }

    /* renamed from: A */
    public final void m6906A(long j) {
        synchronized (VW1.f16303c) {
            this.f14367j = this.f14367j.m7013j(j);
        }
    }

    /* renamed from: B */
    public void mo6907B(P31 p31) {
        this.f14365h = p31;
    }

    /* renamed from: C */
    public T31 mo3865C(Function1 function1, Function1 function12) {
        if (this.f10927c) {
            AbstractC9119Iq1.m3678a("Cannot use a disposed snapshot");
        }
        if (this.f14370m && this.f10928d < 0) {
            AbstractC9119Iq1.m3679b("Unsupported operation on a disposed or applied snapshot");
        }
        m6906A(mo5219g());
        Object obj = VW1.f16303c;
        synchronized (obj) {
            try {
                long j = VW1.f16305e;
                long j2 = 1;
                VW1.f16305e = j + j2;
                VW1.f16304d = VW1.f16304d.m7013j(j);
                TW1 mo5216d = mo5216d();
                mo5226r(mo5216d.m7013j(j));
                try {
                    C12690q71 c12690q71 = new C12690q71(j, VW1.m7644d(mo5216d, mo5219g() + j2, j), VW1.m7651k(function1, mo5217e(), true), VW1.m7652l(function12, mo5221i()), this);
                    if (this.f14370m || this.f10927c) {
                        return c12690q71;
                    }
                    long mo5219g = mo5219g();
                    synchronized (obj) {
                        long j3 = VW1.f16305e;
                        VW1.f16305e = j3 + j2;
                        mo5227s(j3);
                        VW1.f16304d = VW1.f16304d.m7013j(mo5219g());
                    }
                    mo5226r(VW1.m7644d(mo5216d(), mo5219g + j2, mo5219g()));
                    return c12690q71;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p000.OW1
    /* renamed from: b */
    public final void mo5215b() {
        VW1.f16304d = VW1.f16304d.m7010b(mo5219g()).m7009a(this.f14367j);
    }

    @Override // p000.OW1
    /* renamed from: c */
    public void mo3866c() {
        if (this.f10927c) {
            return;
        }
        this.f10927c = true;
        synchronized (VW1.f16303c) {
            m5224o();
        }
        mo3868l();
    }

    @Override // p000.OW1
    /* renamed from: f */
    public boolean mo5218f() {
        return false;
    }

    @Override // p000.OW1
    /* renamed from: h */
    public int mo5220h() {
        return this.f14364g;
    }

    @Override // p000.OW1
    /* renamed from: i */
    public Function1 mo5221i() {
        return this.f14363f;
    }

    @Override // p000.OW1
    /* renamed from: k */
    public void mo3867k() {
        this.f14369l++;
    }

    @Override // p000.OW1
    /* renamed from: l */
    public void mo3868l() {
        if (this.f14369l <= 0) {
            AbstractC9119Iq1.m3678a("no pending nested snapshots");
        }
        int i = this.f14369l - 1;
        this.f14369l = i;
        if (i != 0 || this.f14370m) {
            return;
        }
        P31 mo6909x = mo6909x();
        if (mo6909x != null) {
            if (this.f14370m) {
                AbstractC9119Iq1.m3679b("Unsupported operation on a snapshot that has been applied");
            }
            mo6907B(null);
            long mo5219g = mo5219g();
            Object[] objArr = mo6909x.f11324b;
            long[] jArr = mo6909x.f11323a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (AbstractC12833r02 mo4179d = ((InterfaceC12507p02) objArr[(i2 << 3) + i4]).mo4179d(); mo4179d != null; mo4179d = mo4179d.f55900b) {
                                    long j2 = mo4179d.f55899a;
                                    if (j2 == mo5219g || AbstractC8207tz.m34790L0(this.f14367j, Long.valueOf(j2))) {
                                        NL1 nl1 = VW1.f16301a;
                                        mo4179d.f55899a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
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
            }
        }
        m5214a();
    }

    @Override // p000.OW1
    /* renamed from: m */
    public void mo3869m() {
        if (this.f14370m || this.f10927c) {
            return;
        }
        m6908v();
    }

    @Override // p000.OW1
    /* renamed from: n */
    public void mo5223n(InterfaceC12507p02 interfaceC12507p02) {
        P31 mo6909x = mo6909x();
        if (mo6909x == null) {
            P31 p31 = YL1.f18506a;
            mo6909x = new P31();
            mo6907B(mo6909x);
        }
        mo6909x.m5519a(interfaceC12507p02);
    }

    @Override // p000.OW1
    /* renamed from: p */
    public final void mo5225p() {
        int length = this.f14368k.length;
        for (int i = 0; i < length; i++) {
            VW1.m7661u(this.f14368k[i]);
        }
        m5224o();
    }

    @Override // p000.OW1
    /* renamed from: t */
    public void mo5228t(int i) {
        this.f14364g = i;
    }

    @Override // p000.OW1
    /* renamed from: u */
    public OW1 mo3870u(Function1 function1) {
        if (this.f10927c) {
            AbstractC9119Iq1.m3678a("Cannot use a disposed snapshot");
        }
        if (this.f14370m && this.f10928d < 0) {
            AbstractC9119Iq1.m3679b("Unsupported operation on a disposed or applied snapshot");
        }
        long mo5219g = mo5219g();
        m6906A(mo5219g());
        Object obj = VW1.f16303c;
        synchronized (obj) {
            try {
                long j = VW1.f16305e;
                long j2 = 1;
                VW1.f16305e = j + j2;
                VW1.f16304d = VW1.f16304d.m7013j(j);
                try {
                    C12853r71 c12853r71 = new C12853r71(j, VW1.m7644d(mo5216d(), mo5219g + j2, j), VW1.m7651k(function1, mo5217e(), true), this);
                    if (this.f14370m || this.f10927c) {
                        return c12853r71;
                    }
                    long mo5219g2 = mo5219g();
                    synchronized (obj) {
                        long j3 = VW1.f16305e;
                        VW1.f16305e = j3 + j2;
                        mo5227s(j3);
                        VW1.f16304d = VW1.f16304d.m7013j(mo5219g());
                    }
                    mo5226r(VW1.m7644d(mo5216d(), mo5219g2 + j2, mo5219g()));
                    return c12853r71;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* renamed from: v */
    public final void m6908v() {
        long j;
        m6906A(mo5219g());
        if (this.f14370m || this.f10927c) {
            return;
        }
        long mo5219g = mo5219g();
        synchronized (VW1.f16303c) {
            long j2 = VW1.f16305e;
            j = 1;
            VW1.f16305e = j2 + j;
            mo5227s(j2);
            VW1.f16304d = VW1.f16304d.m7013j(mo5219g());
        }
        mo5226r(VW1.m7644d(mo5216d(), mo5219g + j, mo5219g()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1 A[LOOP:1: B:31:0x00af->B:32:0x00b1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:37:0x00c0, B:39:0x00d0, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x00f8, B:50:0x0106, B:56:0x0117, B:59:0x0121, B:61:0x012b, B:63:0x0135, B:65:0x013b, B:67:0x0145, B:73:0x014d, B:75:0x0150, B:77:0x0154, B:79:0x015b, B:81:0x0167, B:87:0x010e), top: B:36:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0154 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:37:0x00c0, B:39:0x00d0, B:42:0x00dc, B:44:0x00e8, B:46:0x00f2, B:48:0x00f8, B:50:0x0106, B:56:0x0117, B:59:0x0121, B:61:0x012b, B:63:0x0135, B:65:0x013b, B:67:0x0145, B:73:0x014d, B:75:0x0150, B:77:0x0154, B:79:0x015b, B:81:0x0167, B:87:0x010e), top: B:36:0x00c0 }] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.AbstractC0492HP mo3871w() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T31.mo3871w():HP");
    }

    /* renamed from: x */
    public P31 mo6909x() {
        return this.f14365h;
    }

    @Override // p000.OW1
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public Function1 mo5217e() {
        return this.f14362e;
    }

    /* renamed from: z */
    public final AbstractC0492HP m6911z(long j, P31 p31, HashMap hashMap, TW1 tw1) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        TW1 tw12;
        Object[] objArr;
        long[] jArr;
        TW1 tw13;
        Object[] objArr2;
        long[] jArr2;
        int i;
        long j2;
        ArrayList arrayList4;
        AbstractC12833r02 mo4180f;
        TW1 m7012f = mo5216d().m7013j(mo5219g()).m7012f(this.f14367j);
        Object[] objArr3 = p31.f11324b;
        long[] jArr3 = p31.f11323a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j3 = jArr3[i2];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            InterfaceC12507p02 interfaceC12507p02 = (InterfaceC12507p02) objArr3[(i2 << 3) + i4];
                            jArr2 = jArr3;
                            AbstractC12833r02 mo4179d = interfaceC12507p02.mo4179d();
                            i = i4;
                            ArrayList arrayList5 = arrayList3;
                            AbstractC12833r02 m7659s = VW1.m7659s(mo4179d, j, tw1);
                            if (m7659s == null) {
                                tw13 = m7012f;
                                arrayList4 = arrayList2;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayList2;
                                j2 = j3;
                                AbstractC12833r02 m7659s2 = VW1.m7659s(mo4179d, mo5219g(), m7012f);
                                if (m7659s2 == null) {
                                    tw13 = m7012f;
                                } else {
                                    tw13 = m7012f;
                                    if (m7659s2.f55899a != 1 && !m7659s.equals(m7659s2)) {
                                        AbstractC12833r02 m7659s3 = VW1.m7659s(mo4179d, mo5219g(), mo5216d());
                                        if (m7659s3 == null) {
                                            VW1.m7658r();
                                            throw null;
                                        }
                                        if (hashMap == null || (mo4180f = (AbstractC12833r02) hashMap.get(m7659s)) == null) {
                                            mo4180f = interfaceC12507p02.mo4180f(m7659s2, m7659s, m7659s3);
                                        }
                                        if (mo4180f == null) {
                                            return new PW1(this);
                                        }
                                        if (!mo4180f.equals(m7659s3)) {
                                            if (mo4180f.equals(m7659s)) {
                                                ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                                arrayList6.add(new Pair(interfaceC12507p02, m7659s.mo7956b(mo5219g())));
                                                arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                                arrayList2.add(interfaceC12507p02);
                                                arrayList3 = arrayList6;
                                            } else {
                                                arrayList3 = arrayList5 == null ? new ArrayList() : arrayList5;
                                                arrayList3.add(!mo4180f.equals(m7659s2) ? new Pair(interfaceC12507p02, mo4180f) : new Pair(interfaceC12507p02, m7659s2.mo7956b(mo5219g())));
                                                arrayList2 = arrayList4;
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList4;
                        } else {
                            tw13 = m7012f;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i = i4;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i4 = i + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        m7012f = tw13;
                    }
                    tw12 = m7012f;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    tw12 = m7012f;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i2 == length) {
                    arrayList = arrayList3;
                    break;
                }
                i2++;
                jArr3 = jArr;
                objArr3 = objArr;
                m7012f = tw12;
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            m6908v();
            int size = arrayList3.size();
            for (int i5 = 0; i5 < size; i5++) {
                Pair pair = (Pair) arrayList3.get(i5);
                InterfaceC12507p02 interfaceC12507p022 = (InterfaceC12507p02) pair.f51157a;
                AbstractC12833r02 abstractC12833r02 = (AbstractC12833r02) pair.f51158b;
                abstractC12833r02.f55899a = j;
                synchronized (VW1.f16303c) {
                    abstractC12833r02.f55900b = interfaceC12507p022.mo4179d();
                    interfaceC12507p022.mo4177b(abstractC12833r02);
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                p31.m5530l((InterfaceC12507p02) arrayList2.get(i6));
            }
            ArrayList arrayList7 = this.f14366i;
            if (arrayList7 != null) {
                arrayList2 = AbstractC8207tz.m34810f1(arrayList2, arrayList7);
            }
            this.f14366i = arrayList2;
        }
        return QW1.f12508A;
    }
}
