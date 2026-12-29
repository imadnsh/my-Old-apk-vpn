package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import java.io.IOException;

/* renamed from: Ys1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9987Ys1 implements InterfaceC12397oL1 {

    /* renamed from: a */
    public final int f18877a;

    /* renamed from: b */
    public final /* synthetic */ C10362bt1 f18878b;

    public C9987Ys1(C10362bt1 c10362bt1, int i) {
        this.f18878b = c10362bt1;
        this.f18877a = i;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        int i = this.f18877a;
        C10362bt1 c10362bt1 = this.f18878b;
        C12232nL1 c12232nL1 = c10362bt1.f22122t[i];
        InterfaceC7815oX interfaceC7815oX = c12232nL1.f53146h;
        if (interfaceC7815oX != null && interfaceC7815oX.getState() == 1) {
            throw ((DrmSession$DrmSessionException) Assertions.checkNotNull(c12232nL1.f53146h.getError()));
        }
        C0495HS c0495hs = c10362bt1.f22114l;
        int m8201b = c10362bt1.f22106d.m8201b(c10362bt1.f22092D);
        IOException iOException = (IOException) c0495hs.f5795c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) c0495hs.f5794b;
        if (handlerC10611dQ0 != null) {
            if (m8201b == Integer.MIN_VALUE) {
                m8201b = handlerC10611dQ0.f43352a;
            }
            IOException iOException2 = handlerC10611dQ0.f43356e;
            if (iOException2 != null && handlerC10611dQ0.f43357f > m8201b) {
                throw iOException2;
            }
        }
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    public final int mo3313b(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        C10362bt1 c10362bt1 = this.f18878b;
        if (c10362bt1.m10749D()) {
            return -3;
        }
        int i2 = this.f18877a;
        c10362bt1.m10755z(i2);
        int m32691t = c10362bt1.f22122t[i2].m32691t(c11197gz2, c0616jm, i, c10362bt1.f22101M);
        if (m32691t == -3) {
            c10362bt1.m10746A(i2);
        }
        return m32691t;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        C10362bt1 c10362bt1 = this.f18878b;
        if (c10362bt1.m10749D()) {
            return 0;
        }
        int i = this.f18877a;
        c10362bt1.m10755z(i);
        C12232nL1 c12232nL1 = c10362bt1.f22122t[i];
        int m32685n = c12232nL1.m32685n(j, c10362bt1.f22101M);
        c12232nL1.m32695x(m32685n);
        if (m32685n == 0) {
            c10362bt1.m10746A(i);
        }
        return m32685n;
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        C10362bt1 c10362bt1 = this.f18878b;
        return !c10362bt1.m10749D() && c10362bt1.f22122t[this.f18877a].m32687p(c10362bt1.f22101M);
    }
}
