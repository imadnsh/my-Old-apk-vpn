package com.ironsource;

import com.ironsource.mediationsdk.C5161e;
import java.net.URL;
import org.json.JSONObject;

/* renamed from: com.ironsource.C2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3325C2 extends C5161e.a {
    public C3325C2(InterfaceC5083k2 interfaceC5083k2, URL url, JSONObject jSONObject, boolean z, C3451J2 c3451j2) {
        super(interfaceC5083k2, url, jSONObject, z, c3451j2);
    }

    @Override // com.ironsource.mediationsdk.C5161e.a
    /* renamed from: a */
    public void mo17876a(boolean z, InterfaceC5083k2 interfaceC5083k2, long j) {
        try {
            if (z) {
                ((InterfaceC5377v2) interfaceC5083k2).mo22617a(this.f36371b, this.f36375f + 1, j, this.f36379j, this.f36378i);
            } else {
                interfaceC5083k2.mo19014a(this.f36372c, this.f36373d, this.f36375f + 1, this.f36376g, j);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            interfaceC5083k2.mo19014a(1009, e.getMessage(), this.f36375f + 1, this.f36376g, j);
        }
    }
}
