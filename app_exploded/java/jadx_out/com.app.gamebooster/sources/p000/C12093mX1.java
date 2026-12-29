package p000;

import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: mX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12093mX1 {

    /* renamed from: a */
    public final Function1 f52538a;

    /* renamed from: b */
    public Object f52539b;

    /* renamed from: c */
    public A31 f52540c;

    /* renamed from: j */
    public boolean f52547j;

    /* renamed from: k */
    public int f52548k;

    /* renamed from: d */
    public int f52541d = -1;

    /* renamed from: e */
    public final O31 f52542e = AbstractC11188gw2.m29909k();

    /* renamed from: f */
    public final O31 f52543f = new O31();

    /* renamed from: g */
    public final P31 f52544g = new P31();

    /* renamed from: h */
    public final X31 f52545h = new X31(new C8024rR[16]);

    /* renamed from: i */
    public final C6480eC f52546i = new C6480eC(this, 1);

    /* renamed from: l */
    public final O31 f52549l = AbstractC11188gw2.m29909k();

    /* renamed from: m */
    public final HashMap f52550m = new HashMap();

    public C12093mX1(Function1 function1) {
        this.f52538a = function1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        if (((p000.AbstractC12670q02) r11).m33464e(2) == false) goto L137;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x052b  */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32493a(java.util.Set r46) {
        /*
            Method dump skipped, instructions count: 1635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12093mX1.m32493a(java.util.Set):boolean");
    }

    /* renamed from: b */
    public final void m32494b(Object obj, int i, Object obj2, A31 a31) {
        int i2;
        if (this.f52548k > 0) {
            return;
        }
        int m70c = a31.m70c(obj);
        if (m70c < 0) {
            m70c = ~m70c;
            i2 = -1;
        } else {
            i2 = a31.f39c[m70c];
        }
        a31.f38b[m70c] = obj;
        a31.f39c[m70c] = i;
        if ((obj instanceof C8024rR) && i2 != i) {
            C7958qR m33820i = ((C8024rR) obj).m33820i();
            this.f52550m.put(obj, m33820i.f55522f);
            A31 a312 = m33820i.f55521e;
            O31 o31 = this.f52549l;
            AbstractC11188gw2.m29884R(o31, obj);
            Object[] objArr = a312.f38b;
            long[] jArr = a312.f37a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                InterfaceC12507p02 interfaceC12507p02 = (InterfaceC12507p02) objArr[(i3 << 3) + i5];
                                if (interfaceC12507p02 instanceof AbstractC12670q02) {
                                    ((AbstractC12670q02) interfaceC12507p02).m33465g(2);
                                }
                                AbstractC11188gw2.m29900f(o31, interfaceC12507p02, obj);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        }
                    }
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof AbstractC12670q02) {
                ((AbstractC12670q02) obj).m33465g(2);
            }
            AbstractC11188gw2.m29900f(this.f52542e, obj, obj2);
        }
    }

    /* renamed from: c */
    public final void m32495c(Object obj, Object obj2) {
        O31 o31 = this.f52542e;
        AbstractC11188gw2.m29882P(o31, obj2, obj);
        if (!(obj2 instanceof C8024rR) || o31.m5131c(obj2)) {
            return;
        }
        AbstractC11188gw2.m29884R(this.f52549l, obj2);
        this.f52550m.remove(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32496d() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12093mX1.m32496d():void");
    }
}
