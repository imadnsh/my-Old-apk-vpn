package p000;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Rd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9578Rd0 implements InterfaceC8593zo {

    /* renamed from: a */
    public final C13893xZ1 f13255a;

    /* renamed from: b */
    public final C8112sc f13256b;

    /* renamed from: c */
    public final C9470Pd0 f13257c;

    /* renamed from: d */
    public final boolean f13258d;

    /* renamed from: e */
    public final String f13259e;

    /* renamed from: f */
    public final int f13260f;

    /* renamed from: g */
    public final int f13261g;

    /* renamed from: h */
    public C1711Zq f13262h;

    /* renamed from: i */
    public final int f13263i;

    /* renamed from: j */
    public int f13264j;

    /* renamed from: k */
    public final C9524Qd0 f13265k;

    public C9578Rd0(String str, C13893xZ1 c13893xZ1, C8112sc c8112sc, C9470Pd0 c9470Pd0, boolean z) {
        this.f13255a = c13893xZ1;
        this.f13256b = c8112sc;
        this.f13257c = c9470Pd0;
        this.f13258d = z;
        this.f13259e = str == null ? String.valueOf(hashCode()) : str;
        this.f13260f = ((C8183tc) c13893xZ1.f60442b).f57843c.m16107k();
        this.f13261g = ((C8183tc) c13893xZ1.f60442b).f57843c.m16104h();
        long millis = TimeUnit.SECONDS.toMillis(1L) / (((C8183tc) c13893xZ1.f60442b).f57846f / c13893xZ1.m35803T());
        int i = (int) (millis >= 1 ? millis : 1L);
        this.f13263i = i;
        this.f13264j = i;
        this.f13265k = new C9524Qd0(this);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC8593zo
    /* renamed from: a */
    public final C0025AN mo6444a(int i, int i2, int i3) {
        C9568Qz0 c9568Qz0;
        C8189ti m6448e = m6448e(i2, i3);
        C1711Zq m6449f = m6449f();
        if (m6449f != null) {
            int i4 = m6448e.f57946a;
            int i5 = m6448e.f57947b;
            Integer num = (Integer) m6449f.f19619k.get(Integer.valueOf(i));
            if (num != null) {
                int intValue = num.intValue();
                m6449f.f19618j = intValue;
                C1645Yq c1645Yq = (C1645Yq) m6449f.f19614f.get(num);
                if (c1645Yq == null || c1645Yq.f18849b || !c1645Yq.f18848a.m166A()) {
                    c1645Yq = null;
                }
                if (c1645Yq != null) {
                    C13996y80 c13996y80 = m6449f.f19617i;
                    int i6 = m6449f.f19615g;
                    int m35994j = c13996y80.m35994j(m6449f.f19613e + i6);
                    if (i6 >= m35994j ? !((i6 > intValue || intValue > c13996y80.f60941b) && (intValue < 0 || intValue > m35994j)) : !(i6 > intValue || intValue > m35994j)) {
                        m6449f.m9074e(i4, i5);
                    }
                    c9568Qz0 = new C9568Qz0(c1645Yq.f18848a.clone(), EnumC9686Td0.f14861a);
                } else {
                    m6449f.m9074e(i4, i5);
                    c9568Qz0 = m6449f.m9073c(intValue);
                }
            } else {
                c9568Qz0 = m6449f.m9073c(i);
            }
        } else {
            c9568Qz0 = null;
        }
        if (c9568Qz0 != null) {
            AtomicInteger atomicInteger = AbstractC1430Vc.f16359a;
            C9524Qd0 c9524Qd0 = this.f13265k;
            AbstractC10379bz0.m10865q(c9524Qd0, "animation");
            ConcurrentHashMap concurrentHashMap = AbstractC1430Vc.f16362d;
            if (!concurrentHashMap.contains(c9524Qd0)) {
                concurrentHashMap.put(c9524Qd0, Integer.valueOf((int) (c9524Qd0.f12561a * 0.2f)));
            }
            int ordinal = ((EnumC9686Td0) c9568Qz0.f12838b).ordinal();
            if (ordinal == 0) {
                AbstractC1430Vc.f16359a.incrementAndGet();
            } else if (ordinal == 1) {
                AbstractC1430Vc.f16360b.incrementAndGet();
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC1430Vc.f16361c.incrementAndGet();
            }
        }
        if (c9568Qz0 != null) {
            return (C0025AN) c9568Qz0.f12837a;
        }
        return null;
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: b */
    public final void mo6445b() {
        C1711Zq m6449f = m6449f();
        if (m6449f != null) {
            ConcurrentHashMap concurrentHashMap = C9470Pd0.f11721d;
            String str = this.f13259e;
            AbstractC10379bz0.m10865q(str, "cacheKey");
            C9470Pd0.f11721d.put(str, new C11804kk2(m6449f, new Date()));
        }
        this.f13262h = null;
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: c */
    public final void mo6446c(C8097sN c8097sN, InterfaceC8528yo interfaceC8528yo, C8061ro c8061ro, int i) {
        AbstractC10379bz0.m10865q(c8097sN, "bitmapFramePreparer");
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: d */
    public final void mo6447d(int i, int i2) {
        if (i <= 0 || i2 <= 0 || this.f13260f <= 0 || this.f13261g <= 0) {
            return;
        }
        C8189ti m6448e = m6448e(i, i2);
        C1711Zq m6449f = m6449f();
        if (m6449f != null) {
            int i3 = m6448e.f57946a;
            m6449f.m9074e(i3, i3);
        }
    }

    /* renamed from: e */
    public final C8189ti m6448e(int i, int i2) {
        boolean z = this.f13258d;
        int i3 = this.f13261g;
        int i4 = this.f13260f;
        if (!z) {
            return new C8189ti(i4, i3);
        }
        if (i < i4 || i2 < i3) {
            double d = i4 / i3;
            if (i2 > i) {
                if (i2 > i3) {
                    i2 = i3;
                }
                i4 = (int) (i2 * d);
                i3 = i2;
            } else {
                if (i > i4) {
                    i = i4;
                }
                i3 = (int) (i / d);
                i4 = i;
            }
        }
        return new C8189ti(i4, i3);
    }

    /* renamed from: f */
    public final C1711Zq m6449f() {
        C1711Zq c1711Zq;
        if (this.f13262h == null) {
            C9470Pd0 c9470Pd0 = this.f13257c;
            String str = this.f13259e;
            C8112sc c8112sc = this.f13256b;
            C13893xZ1 c13893xZ1 = this.f13255a;
            AbstractC10379bz0.m10865q(str, "cacheKey");
            ConcurrentHashMap concurrentHashMap = C9470Pd0.f11721d;
            synchronized (concurrentHashMap) {
                C11804kk2 c11804kk2 = (C11804kk2) concurrentHashMap.get(str);
                if (c11804kk2 != null) {
                    concurrentHashMap.remove(str);
                    c1711Zq = c11804kk2.f51102a;
                } else {
                    c1711Zq = new C1711Zq(c9470Pd0.f11722a, c8112sc, new C13996y80(c9470Pd0.f11723b, 5), c13893xZ1, c9470Pd0.f11724c);
                }
            }
            this.f13262h = c1711Zq;
        }
        return this.f13262h;
    }

    @Override // p000.InterfaceC8593zo
    public final void onStop() {
        m6449f();
        mo6445b();
    }
}
