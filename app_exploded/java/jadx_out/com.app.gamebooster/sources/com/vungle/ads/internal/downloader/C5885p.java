package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.executor.C5934d;
import java.util.concurrent.locks.ReentrantLock;
import p000.C10319bf0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.downloader.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C5885p extends C10319bf0 implements InterfaceC13254te0 {
    public C5885p(C5890u c5890u) {
        super(0, 0, C5890u.class, c5890u, "getOrCreatePreDownloader", "getOrCreatePreDownloader()Lcom/vungle/ads/internal/downloader/AssetDownloader;");
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C5878i c5878i;
        C5890u c5890u = (C5890u) this.receiver;
        C5878i c5878i2 = c5890u.f41688h;
        if (c5878i2 != null) {
            return c5878i2;
        }
        ReentrantLock reentrantLock = c5890u.f41683c;
        reentrantLock.lock();
        try {
            if (c5890u.f41685e) {
                c5878i = null;
            } else {
                C5878i c5878i3 = c5890u.f41688h;
                if (c5878i3 == null) {
                    c5878i3 = new C5878i(((C5934d) c5890u.f41681a).f41797g, c5890u.f41682b);
                    c5890u.f41688h = c5878i3;
                }
                c5878i = c5878i3;
            }
            return c5878i;
        } finally {
            reentrantLock.unlock();
        }
    }
}
