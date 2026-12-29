package p000;

import java.util.SplittableRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: YL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1612YL extends AbstractC12462ol2 {

    /* renamed from: g */
    public static final long f18494g;

    /* renamed from: h */
    public static final /* synthetic */ int f18495h = 0;

    /* renamed from: i */
    public static final /* synthetic */ int f18496i = 0;

    /* renamed from: j */
    public static final /* synthetic */ int f18497j = 0;

    /* renamed from: b */
    public final C1683ZP f18498b;

    /* renamed from: c */
    public final InterfaceC11878l91 f18499c;

    /* renamed from: d */
    public final C8497yN f18500d;

    /* renamed from: e */
    public final ReentrantLock f18501e;

    /* renamed from: f */
    public final /* synthetic */ int f18502f;

    static {
        f18494g = (r0.getNano() / 100) + (AbstractC12951rl2.f56442a.getEpochSecond() * 10000000);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1612YL(int i, AbstractC0392G abstractC0392G) {
        this(i, abstractC0392G, (byte) 0);
        this.f18502f = 1;
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public UUID mo6038a() {
        long j;
        long j2;
        switch (this.f18502f) {
            case 0:
                throw new UnsupportedOperationException("Unsuported operation for DCE Security UUID factory");
            default:
                ReentrantLock reentrantLock = this.f18501e;
                reentrantLock.lock();
                try {
                    long asLong = (this.f18498b.getAsLong() - f18494g) & 1152921504606846975L;
                    long asLong2 = this.f18499c.getAsLong();
                    long applyAsLong = this.f18500d.applyAsLong(asLong) & 16383;
                    switch (this.f18502f) {
                        case 2:
                            j = (asLong & 4095) | ((1152921504606842880L & asLong) << 4);
                            j2 = 24576;
                            break;
                        default:
                            j = ((asLong & 4294967295L) << 32) | ((1152640029630136320L & asLong) >>> 48) | ((281470681743360L & asLong) >>> 16);
                            j2 = 4096;
                            break;
                    }
                    return new UUID(j | j2, (((asLong2 & 281474976710655L) | (applyAsLong << 48)) & 4611686018427387903L) | Long.MIN_VALUE);
                } finally {
                    reentrantLock.unlock();
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1612YL(C1547XL c1547xl, byte b) {
        this(7, c1547xl, (byte) 0);
        this.f18502f = 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1612YL(C1547XL c1547xl) {
        this(3, c1547xl, (byte) 0);
        this.f18502f = 0;
        new AtomicInteger();
    }

    public C1612YL(int i, AbstractC0392G abstractC0392G, byte b) {
        super(i);
        int m5168u;
        Object c6757iP;
        C1683ZP c1683zp;
        this.f18501e = new ReentrantLock();
        if (((C1683ZP) abstractC0392G.f4717b) == null) {
            String property = System.getProperty("os.name");
            if (property != null && property.toLowerCase().startsWith("win")) {
                c1683zp = new C1683ZP(1);
            } else {
                c1683zp = new C1683ZP(0);
            }
            abstractC0392G.f4717b = c1683zp;
        }
        this.f18498b = (C1683ZP) abstractC0392G.f4717b;
        if (((InterfaceC11878l91) abstractC0392G.f4718c) == null) {
            String m6206D = R81.m6206D("node");
            if ("mac".equalsIgnoreCase(m6206D)) {
                c6757iP = new C6757iP(2);
            } else if ("hash".equalsIgnoreCase(m6206D)) {
                c6757iP = new C6757iP(1);
            } else if ("random".equalsIgnoreCase(m6206D)) {
                c6757iP = new C11030fy1();
            } else {
                String m6206D2 = R81.m6206D("node");
                Long l = null;
                if (m6206D2 != null) {
                    try {
                        l = Long.decode(m6206D2);
                    } catch (NumberFormatException unused) {
                    }
                }
                if (l != null) {
                    final long longValue = l.longValue() & 281474976710655L;
                    c6757iP = new InterfaceC11878l91() { // from class: F
                        @Override // java.util.function.LongSupplier
                        public final long getAsLong() {
                            return longValue;
                        }
                    };
                } else {
                    c6757iP = new C6757iP(0);
                }
            }
            abstractC0392G.f4718c = c6757iP;
        }
        this.f18499c = (InterfaceC11878l91) abstractC0392G.f4718c;
        if (((C8497yN) abstractC0392G.f4719d) == null) {
            C8497yN c8497yN = new C8497yN();
            c8497yN.f61089b = -1L;
            C0941O5 c0941o5 = C8497yN.f61087c;
            synchronized (c0941o5) {
                m5168u = c0941o5.m5168u(Math.abs(new SplittableRandom().nextInt()) % 16384);
            }
            c8497yN.f61088a = new AtomicInteger(m5168u);
            abstractC0392G.f4719d = c8497yN;
        }
        this.f18500d = (C8497yN) abstractC0392G.f4719d;
    }
}
