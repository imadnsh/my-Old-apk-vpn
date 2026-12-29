package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.l6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class HandlerC5106l6 extends Handler {

    /* renamed from: a */
    private final ConcurrentHashMap<String, InterfaceC5094kd> f35453a;

    public HandlerC5106l6(Looper looper) {
        super(looper);
        this.f35453a = new ConcurrentHashMap<>();
    }

    /* renamed from: a */
    private boolean m22248a(int i) {
        return i == 1016 || i == 1015;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            C3565P8 c3565p8 = (C3565P8) message.obj;
            String path = c3565p8.getPath();
            InterfaceC5094kd interfaceC5094kd = this.f35453a.get(path);
            if (interfaceC5094kd == null) {
                return;
            }
            if (m22248a(message.what)) {
                interfaceC5094kd.mo21258a(c3565p8);
            } else {
                int i = message.what;
                interfaceC5094kd.mo21259a(c3565p8, new C3403G8(i, C3537Ng.m19204a(i)));
            }
            this.f35453a.remove(path);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* renamed from: a */
    public void m22249a(String str, InterfaceC5094kd interfaceC5094kd) {
        if (str == null || interfaceC5094kd == null) {
            return;
        }
        this.f35453a.put(str, interfaceC5094kd);
    }
}
