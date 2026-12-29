package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.hls.SampleQueueMappingException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Hk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9052Hk0 implements InterfaceC12397oL1 {

    /* renamed from: a */
    public final int f5955a;

    /* renamed from: b */
    public final C9268Lk0 f5956b;

    /* renamed from: c */
    public int f5957c = -1;

    public C9052Hk0(C9268Lk0 c9268Lk0, int i) {
        this.f5956b = c9268Lk0;
        this.f5955a = i;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        int i = this.f5957c;
        C9268Lk0 c9268Lk0 = this.f5956b;
        if (i == -2) {
            c9268Lk0.m4496u();
            throw new SampleQueueMappingException(AbstractC8323vk.m35203n("Unable to bind a sample queue to TrackGroup with MIME type ", c9268Lk0.f8877I.m7690a(this.f5955a).getFormat(0).sampleMimeType, "."));
        }
        if (i == -1) {
            c9268Lk0.m4480D();
            return;
        }
        if (i != -3) {
            c9268Lk0.m4480D();
            C9214Kk0 c9214Kk0 = c9268Lk0.f8914v[i];
            InterfaceC7815oX interfaceC7815oX = c9214Kk0.f53146h;
            if (interfaceC7815oX != null && interfaceC7815oX.getState() == 1) {
                throw ((DrmSession$DrmSessionException) Assertions.checkNotNull(c9214Kk0.f53146h.getError()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (((p000.C12946rk0) r6.get(0)).f56412K == false) goto L52;
     */
    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo3313b(p000.C11197gz2 r20, p000.C0616JM r21, int r22) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9052Hk0.mo3313b(gz2, JM, int):int");
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        Object next;
        Object obj;
        if (!m3316e()) {
            return 0;
        }
        int i = this.f5957c;
        C9268Lk0 c9268Lk0 = this.f5956b;
        if (c9268Lk0.m4478B()) {
            return 0;
        }
        C9214Kk0 c9214Kk0 = c9268Lk0.f8914v[i];
        int m32685n = c9214Kk0.m32685n(j, c9268Lk0.f8888T);
        ArrayList arrayList = c9268Lk0.f8906n;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                obj = AbstractC8323vk.m35196g(1, arrayList);
            }
            obj = null;
        } else {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            }
            obj = null;
        }
        C12946rk0 c12946rk0 = (C12946rk0) obj;
        if (c12946rk0 != null && !c12946rk0.f56412K) {
            m32685n = Math.min(m32685n, c12946rk0.m33954d(i) - c9214Kk0.m32683l());
        }
        c9214Kk0.m32695x(m32685n);
        return m32685n;
    }

    /* renamed from: d */
    public final void m3315d() {
        Assertions.checkArgument(this.f5957c == -1);
        C9268Lk0 c9268Lk0 = this.f5956b;
        c9268Lk0.m4496u();
        Assertions.checkNotNull(c9268Lk0.f8879K);
        int[] iArr = c9268Lk0.f8879K;
        int i = this.f5955a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (c9268Lk0.f8878J.contains(c9268Lk0.f8877I.m7690a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = c9268Lk0.f8882N;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.f5957c = i2;
    }

    /* renamed from: e */
    public final boolean m3316e() {
        int i = this.f5957c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        if (this.f5957c == -3) {
            return true;
        }
        if (!m3316e()) {
            return false;
        }
        int i = this.f5957c;
        C9268Lk0 c9268Lk0 = this.f5956b;
        return !c9268Lk0.m4478B() && c9268Lk0.f8914v[i].m32687p(c9268Lk0.f8888T);
    }
}
