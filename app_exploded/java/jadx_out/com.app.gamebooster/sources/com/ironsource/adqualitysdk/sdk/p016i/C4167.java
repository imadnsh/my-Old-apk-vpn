package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.צ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4167 implements InterfaceC4806 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4154 f31981;

    public C4167(C4154 c4154) {
        this.f31981 = c4154;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4806
    /* renamed from: ﾒ */
    public final void mo20549() {
        HashMap hashMap;
        C3880s.f30895 = AbstractC4622.m20895().mo20904();
        AbstractC4364.f32631 = AbstractC4622.m20895().mo20905();
        this.f31981.f31948.f31928 = AbstractC4622.m20895().mo20911();
        AbstractC4050.m20625(StringFog.decrypt("u9rgJykiilqK+O8nLSabRw==\n", "+LWOSUxB/jU=\n"), StringFog.decrypt("iLxA6aMjA1qr9VrmqDsDVaC8Se2lbwlbortW67UgGEc=\n", "zNUziMFPajQ=\n"));
        C4145 c4145 = this.f31981.f31948;
        c4145.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = (c4145.f31934 != null ? new ArrayList(c4145.f31934) : new ArrayList()).iterator();
        while (it.hasNext()) {
            C4656 c4656 = (C4656) it.next();
            if (c4145.m20682(c4656.f33685.f32710)) {
                arrayList.add(c4656);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C4656 c46562 = (C4656) it2.next();
            String str = C4145.f31922;
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("kcvlFG1D0g+ygg==\n", "1aKWdQ8vu2E=\n"));
            sb.append(c46562.f33685.f32709);
            AbstractC4050.m20628(str, str, AbstractC4697.m20998("0+MJx+NWvmCc8g==\n", "84BmqY0z3RQ=\n", sb), true);
            String str2 = c46562.f33685.f32710;
            synchronized (c4145) {
                hashMap = c4145.f31932;
            }
            c4145.m20681(str2, (JSONObject) hashMap.get(str2));
            AbstractC3865n.m20536(new C4261(c46562));
            ((ArrayList) c4145.m20673()).remove(c46562);
        }
    }
}
