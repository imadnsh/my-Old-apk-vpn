package com.ironsource;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

/* renamed from: com.ironsource.Qf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class RunnableC3590Qf implements Runnable {

    /* renamed from: a */
    private final Handler f29629a;

    /* renamed from: b */
    private final C5269r5 f29630b;

    public RunnableC3590Qf(C5269r5 c5269r5, Handler handler) {
        this.f29630b = c5269r5;
        this.f29629a = handler;
    }

    /* renamed from: a */
    public CallableC5213o6 m19422a(C5269r5 c5269r5, String str, long j) {
        return new CallableC5213o6(c5269r5, str, j);
    }

    @Override // java.lang.Runnable
    public void run() {
        C3565P8 c3565p8 = new C3565P8(this.f29630b.m23546b().getParent(), this.f29630b.m23546b().getName());
        Message m19421a = m19421a();
        m19421a.obj = c3565p8;
        String m19423a = m19423a(c3565p8.getParent());
        if (m19423a == null) {
            m19421a.what = 1020;
            this.f29629a.sendMessage(m19421a);
        } else {
            C5288s5 call = m19422a(new C5269r5(c3565p8, this.f29630b.m23549e(), this.f29630b.m23545a(), this.f29630b.m23547c(), this.f29630b.m23550f(), this.f29630b.m23548d()), m19423a, 3L).call();
            m19421a.what = call.m23670b() == 200 ? C5211o4.f36849l : call.m23670b();
            this.f29629a.sendMessage(m19421a);
        }
    }

    /* renamed from: a */
    public Message m19421a() {
        return new Message();
    }

    /* renamed from: a */
    public String m19423a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }
}
