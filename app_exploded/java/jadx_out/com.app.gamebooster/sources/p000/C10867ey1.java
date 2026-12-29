package p000;

import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: ey1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10867ey1 extends AbstractC0263E {
    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        InterfaceC0130C interfaceC0130C = this.f3089b;
        ReentrantLock reentrantLock = this.f3090c;
        reentrantLock.lock();
        try {
            if (!(interfaceC0130C instanceof C0198D)) {
                return m33080b(interfaceC0130C.nextLong(), interfaceC0130C.nextLong());
            }
            byte[] m1431a = ((C0198D) interfaceC0130C).m1431a(16);
            return m33080b(IK1.m3500y0(0, m1431a, 8), IK1.m3500y0(8, m1431a, 16));
        } finally {
            reentrantLock.unlock();
        }
    }
}
