package com.ironsource;

import android.util.Pair;
import com.ironsource.InterfaceC3617S7;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;

/* renamed from: com.ironsource.Y5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class RunnableC3723Y5 implements Runnable {

    /* renamed from: e */
    private static final String f30225e = "Content-Type";

    /* renamed from: f */
    private static final String f30226f = "application/json";

    /* renamed from: a */
    private InterfaceC3617S7 f30227a;

    /* renamed from: b */
    String f30228b;

    /* renamed from: c */
    String f30229c;

    /* renamed from: d */
    ArrayList<C3526N5> f30230d;

    public RunnableC3723Y5(InterfaceC3617S7 interfaceC3617S7, String str, String str2, ArrayList<C3526N5> arrayList) {
        this.f30227a = interfaceC3617S7;
        this.f30228b = str;
        this.f30229c = str2;
        this.f30230d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC3617S7.a m19574a;
        InterfaceC3617S7.a aVar = new InterfaceC3617S7.a(this.f30230d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            C5038he m23691b = C5291s8.m23691b(this.f30229c, this.f30228b, arrayList);
            m19574a = aVar.m19575a(m23691b.m21931a()).m19573a(m23691b.f35188a);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("EventsSender failed to send events - " + e.getLocalizedMessage());
            m19574a = aVar.m19575a(e instanceof C4920bd).m19574a(e);
        }
        InterfaceC3617S7 interfaceC3617S7 = this.f30227a;
        if (interfaceC3617S7 != null) {
            interfaceC3617S7.mo17791a(m19574a);
        }
    }
}
