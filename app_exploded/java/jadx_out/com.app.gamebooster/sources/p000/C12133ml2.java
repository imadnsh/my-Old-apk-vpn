package p000;

import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;

/* renamed from: ml2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12133ml2 extends AbstractC12462ol2 {

    /* renamed from: b */
    public AbstractC12462ol2 f52722b = null;

    /* renamed from: c */
    public final Supplier f52723c;

    /* renamed from: d */
    public static final ReentrantLock f52699d = new ReentrantLock();

    /* renamed from: e */
    public static final C8403x f52700e = new C8403x(1);

    /* renamed from: f */
    public static final C8403x f52701f = new C8403x(3);

    /* renamed from: g */
    public static final C8403x f52702g = new C8403x(8);

    /* renamed from: h */
    public static final C8403x f52703h = new C8403x(9);

    /* renamed from: i */
    public static final C8403x f52704i = new C8403x(10);

    /* renamed from: j */
    public static final C8403x f52705j = new C8403x(11);

    /* renamed from: k */
    public static final C8403x f52706k = new C8403x(13);

    /* renamed from: l */
    public static final C8403x f52707l = new C8403x(14);

    /* renamed from: m */
    public static final C8403x f52708m = new C8403x(15);

    /* renamed from: n */
    public static final C8403x f52709n = new C8403x(16);

    /* renamed from: o */
    public static final C8403x f52710o = new C8403x(12);

    /* renamed from: p */
    public static final C8403x f52711p = new C8403x(17);

    /* renamed from: q */
    public static final C8403x f52712q = new C8403x(18);

    /* renamed from: r */
    public static final C8403x f52713r = new C8403x(19);

    /* renamed from: s */
    public static final C8403x f52714s = new C8403x(20);

    /* renamed from: t */
    public static final C8403x f52715t = new C8403x(21);

    /* renamed from: u */
    public static final C8403x f52716u = new C8403x(22);

    /* renamed from: v */
    public static final C8403x f52717v = new C8403x(23);

    /* renamed from: w */
    public static final C8403x f52718w = new C8403x(24);

    /* renamed from: x */
    public static final C8403x f52719x = new C8403x(2);

    /* renamed from: y */
    public static final C8403x f52720y = new C8403x(4);

    /* renamed from: z */
    public static final C8403x f52721z = new C8403x(5);

    /* renamed from: A */
    public static final C8403x f52697A = new C8403x(6);

    /* renamed from: B */
    public static final C8403x f52698B = new C8403x(7);

    public C12133ml2(Supplier supplier) {
        this.f52723c = supplier;
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        AbstractC12462ol2 abstractC12462ol2 = this.f52722b;
        if (abstractC12462ol2 == null) {
            ReentrantLock reentrantLock = f52699d;
            reentrantLock.lock();
            try {
                if (this.f52722b == null) {
                    this.f52722b = (AbstractC12462ol2) this.f52723c.get();
                }
                AbstractC12462ol2 abstractC12462ol22 = this.f52722b;
                reentrantLock.unlock();
                abstractC12462ol2 = abstractC12462ol22;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        return abstractC12462ol2.mo6038a();
    }
}
