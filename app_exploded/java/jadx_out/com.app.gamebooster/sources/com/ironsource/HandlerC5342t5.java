package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;

/* renamed from: com.ironsource.t5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class HandlerC5342t5 extends Handler {

    /* renamed from: b */
    private static final String f37879b = "DownloadHandler";

    /* renamed from: a */
    InterfaceC5094kd f37880a;

    public HandlerC5342t5(Looper looper) {
        super(looper);
    }

    /* renamed from: a */
    public void m24241a(InterfaceC5094kd interfaceC5094kd) {
        if (interfaceC5094kd == null) {
            throw new IllegalArgumentException();
        }
        this.f37880a = interfaceC5094kd;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC5094kd interfaceC5094kd = this.f37880a;
        if (interfaceC5094kd == null) {
            Logger.m24169i(f37879b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i = message.what;
            if (i == 1016) {
                interfaceC5094kd.mo21258a((C3565P8) message.obj);
            } else {
                this.f37880a.mo21259a((C3565P8) message.obj, new C3403G8(i, C3537Ng.m19204a(i)));
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            Logger.m24169i(f37879b, "handleMessage | Got exception: " + th.getMessage());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* renamed from: a */
    public void m24240a() {
        this.f37880a = null;
    }
}
