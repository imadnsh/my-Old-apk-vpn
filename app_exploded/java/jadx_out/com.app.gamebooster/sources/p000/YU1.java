package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YU1 implements InterfaceC12397oL1 {

    /* renamed from: a */
    public int f18595a;

    /* renamed from: b */
    public boolean f18596b;

    /* renamed from: c */
    public final /* synthetic */ C10132aV1 f18597c;

    public YU1(C10132aV1 c10132aV1) {
        this.f18597c = c10132aV1;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        C10132aV1 c10132aV1 = this.f18597c;
        if (c10132aV1.f20103k) {
            return;
        }
        C0495HS c0495hs = c10132aV1.f20101i;
        IOException iOException = (IOException) c0495hs.f5795c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) c0495hs.f5794b;
        if (handlerC10611dQ0 != null) {
            int i = handlerC10611dQ0.f43352a;
            IOException iOException2 = handlerC10611dQ0.f43356e;
            if (iOException2 != null && handlerC10611dQ0.f43357f > i) {
                throw iOException2;
            }
        }
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    public final int mo3313b(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        m8627d();
        C10132aV1 c10132aV1 = this.f18597c;
        boolean z = c10132aV1.f20104l;
        if (z && c10132aV1.f20105m == null) {
            this.f18595a = 2;
        }
        int i2 = this.f18595a;
        if (i2 == 2) {
            c0616jm.m7985e(4);
            return -4;
        }
        if ((i & 2) != 0 || i2 == 0) {
            c11197gz2.f45980c = c10132aV1.f20102j;
            this.f18595a = 1;
            return -5;
        }
        if (!z) {
            return -3;
        }
        Assertions.checkNotNull(c10132aV1.f20105m);
        c0616jm.m7985e(1);
        c0616jm.f7067g = 0L;
        if ((i & 4) == 0) {
            c0616jm.m3792v(c10132aV1.f20106n);
            c0616jm.f7065e.put(c10132aV1.f20105m, 0, c10132aV1.f20106n);
        }
        if ((i & 1) == 0) {
            this.f18595a = 2;
        }
        return -4;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        m8627d();
        if (j <= 0 || this.f18595a == 2) {
            return 0;
        }
        this.f18595a = 2;
        return 1;
    }

    /* renamed from: d */
    public final void m8627d() {
        if (this.f18596b) {
            return;
        }
        C10132aV1 c10132aV1 = this.f18597c;
        c10132aV1.f20097e.m35461a(new C11279hY0(1, MimeTypes.getTrackType(c10132aV1.f20102j.sampleMimeType), c10132aV1.f20102j, 0, null, Util.usToMs(0L), C1848C.TIME_UNSET));
        this.f18596b = true;
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        return this.f18597c.f20104l;
    }
}
