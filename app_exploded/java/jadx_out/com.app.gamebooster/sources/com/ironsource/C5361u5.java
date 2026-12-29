package com.ironsource;

import android.os.Handler;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.ironsource.u5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5361u5 implements InterfaceC3546O7 {

    /* renamed from: e */
    private static final int f37968e = 5;

    /* renamed from: f */
    private static C5361u5 f37969f;

    /* renamed from: a */
    private HandlerC5342t5 f37970a;

    /* renamed from: b */
    private final JSONObject f37971b;

    /* renamed from: c */
    private Thread f37972c;

    /* renamed from: d */
    private final String f37973d;

    private C5361u5(String str, C5032h8 c5032h8, JSONObject jSONObject) {
        this.f37973d = str;
        this.f37970a = new HandlerC5342t5(c5032h8.m21890b());
        this.f37971b = jSONObject;
        IronSourceStorageUtils.deleteFolder(m24348b());
        IronSourceStorageUtils.makeDir(m24348b());
    }

    /* renamed from: a */
    public static synchronized C5361u5 m24346a(String str, C5032h8 c5032h8, JSONObject jSONObject) {
        C5361u5 c5361u5;
        synchronized (C5361u5.class) {
            try {
                if (f37969f == null) {
                    f37969f = new C5361u5(str, c5032h8, jSONObject);
                }
                c5361u5 = f37969f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5361u5;
    }

    /* renamed from: b */
    private Thread m24349b(C3565P8 c3565p8, String str, int i, int i2, Handler handler) {
        if (i <= 0) {
            i = this.f37971b.optInt("connectionTimeout", 5);
        }
        if (i2 <= 0) {
            i2 = this.f37971b.optInt("readTimeout", 5);
        }
        boolean optBoolean = this.f37971b.optBoolean(C5211o4.f36837H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return m24347a(new C5269r5(c3565p8, str, (int) timeUnit.toMillis(i), (int) timeUnit.toMillis(i2), optBoolean, m24348b()), handler);
    }

    /* renamed from: c */
    public boolean m24351c() {
        Thread thread = this.f37972c;
        return thread != null && thread.isAlive();
    }

    /* renamed from: d */
    public synchronized void m24352d() {
        f37969f = null;
        HandlerC5342t5 handlerC5342t5 = this.f37970a;
        if (handlerC5342t5 != null) {
            handlerC5342t5.m24240a();
            this.f37970a = null;
        }
    }

    @Override // com.ironsource.InterfaceC3546O7
    /* renamed from: a */
    public void mo19236a(InterfaceC5094kd interfaceC5094kd) {
        this.f37970a.m24241a(interfaceC5094kd);
    }

    /* renamed from: a */
    private Thread m24347a(C5269r5 c5269r5, Handler handler) {
        return new Thread(new RunnableC3590Qf(c5269r5, handler));
    }

    @Override // com.ironsource.InterfaceC3546O7
    /* renamed from: a */
    public void mo19235a(C3565P8 c3565p8, String str, int i, int i2, Handler handler) {
        m24349b(c3565p8, str, i, i2, handler).start();
    }

    /* renamed from: b */
    private String m24348b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.f37973d, C5211o4.f36833D);
    }

    @Override // com.ironsource.InterfaceC3546O7
    /* renamed from: a */
    public void mo19234a(C3565P8 c3565p8, String str, int i, int i2) {
        m24349b(c3565p8, str, i, i2, this.f37970a).start();
    }

    @Override // com.ironsource.InterfaceC3546O7
    /* renamed from: a */
    public void mo19233a(C3565P8 c3565p8, String str) {
        int optInt = this.f37971b.optInt("connectionTimeout", 5);
        int optInt2 = this.f37971b.optInt("readTimeout", 5);
        boolean optBoolean = this.f37971b.optBoolean(C5211o4.f36837H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread m24347a = m24347a(new C5269r5(c3565p8, str, (int) timeUnit.toMillis(optInt), (int) timeUnit.toMillis(optInt2), optBoolean, m24348b()), this.f37970a);
        this.f37972c = m24347a;
        m24347a.start();
    }

    /* renamed from: a */
    public String m24350a() {
        return this.f37973d;
    }
}
