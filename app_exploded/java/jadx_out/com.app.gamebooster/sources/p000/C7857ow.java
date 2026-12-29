package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: ow */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7857ow extends AbstractC10579dB0 {

    /* renamed from: e */
    public final /* synthetic */ int f54430e;

    /* renamed from: f */
    public final C7770nu f54431f;

    public /* synthetic */ C7857ow(C7770nu c7770nu, int i) {
        this.f54430e = i;
        this.f54431f = c7770nu;
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: i */
    public final boolean mo7316i() {
        switch (this.f54430e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.AbstractC10579dB0
    /* renamed from: j */
    public final void mo7317j(Throwable th) {
        switch (this.f54430e) {
            case 0:
                C12209nB0 m28791h = m28791h();
                C7770nu c7770nu = this.f54431f;
                Throwable mo29988r = c7770nu.mo29988r(m28791h);
                if (c7770nu.m32867x()) {
                    C0231DU c0231du = (C0231DU) c7770nu.f53603d;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0231DU.f2697h;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(c0231du);
                        C7894pV c7894pV = AbstractC12602pe0.f54946c;
                        if (AbstractC10379bz0.m10859k(obj, c7894pV)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c0231du, c7894pV, mo29988r)) {
                                if (atomicReferenceFieldUpdater.get(c0231du) != c7894pV) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c0231du, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(c0231du) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                c7770nu.mo30169j(mo29988r);
                if (!c7770nu.m32867x()) {
                    c7770nu.m32860n();
                    break;
                }
                break;
            default:
                this.f54431f.resumeWith(Ti2.f14964a);
                break;
        }
    }
}
