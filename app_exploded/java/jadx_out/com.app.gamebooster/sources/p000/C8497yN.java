package p000;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.LongUnaryOperator;

/* renamed from: yN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8497yN implements LongUnaryOperator {

    /* renamed from: c */
    public static final C0941O5 f61087c = new C0941O5(12);

    /* renamed from: a */
    public AtomicInteger f61088a;

    /* renamed from: b */
    public long f61089b;

    @Override // java.util.function.LongUnaryOperator
    public final long applyAsLong(long j) {
        int updateAndGet;
        AtomicInteger atomicInteger = this.f61088a;
        if (j > this.f61089b) {
            this.f61089b = j;
            updateAndGet = atomicInteger.get();
        } else {
            this.f61089b = j;
            if (atomicInteger.incrementAndGet() > 16383) {
                atomicInteger.set(0);
            }
            updateAndGet = atomicInteger.updateAndGet(new C8433xN(0));
        }
        return updateAndGet;
    }
}
