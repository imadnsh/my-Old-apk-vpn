package p000;

import com.ironsource.C3352Db;
import com.ironsource.C3492L7;
import com.ironsource.C3503M0;
import com.ironsource.C4957dc;
import com.ironsource.C4987f1;
import com.ironsource.C5218ob;
import com.ironsource.C5362u6;
import com.ironsource.C5413x0;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;

/* renamed from: zN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14192zN0 {

    /* renamed from: a */
    public final C3352Db f61800a;

    public C14192zN0(String str) {
        C5218ob.c cVar = new C5218ob.c(new C5413x0(IronSource.EnumC5137a.REWARDED_VIDEO, C3503M0.b.MEDIATION), new C5362u6(), C4957dc.f34873x.m21537d(), new InterfaceC3363E4.a(), C3492L7.f28882a, new C14030yN0(), new C4987f1());
        IronLog.API.info("adUnitId: " + str + ", config: " + cVar.m23312d());
        this.f61800a = new C3352Db(str, cVar.m23312d(), cVar.m23310b(), cVar.m23309a(), cVar.m23315g(), cVar.m23313e(), cVar.m23314f(), cVar.m23311c());
    }
}
