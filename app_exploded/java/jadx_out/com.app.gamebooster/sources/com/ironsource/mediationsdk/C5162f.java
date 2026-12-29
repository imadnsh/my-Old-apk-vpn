package com.ironsource.mediationsdk;

import android.content.Context;
import com.ironsource.C3325C2;
import com.ironsource.C3451J2;
import com.ironsource.InterfaceC5083k2;
import com.ironsource.mediationsdk.C5161e;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5162f implements InterfaceC5163g {

    /* renamed from: a */
    private final C3451J2 f36388a;

    /* renamed from: b */
    private final String f36389b;

    public C5162f(C3451J2 c3451j2, String str) {
        AbstractC10379bz0.m10865q(c3451j2, "settings");
        AbstractC10379bz0.m10865q(str, "sessionId");
        this.f36388a = c3451j2;
        this.f36389b = str;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC5163g
    /* renamed from: a */
    public C5161e.a mo22725a(Context context, C5164h c5164h, InterfaceC5083k2 interfaceC5083k2) throws JSONException {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5164h, "auctionRequestParams");
        AbstractC10379bz0.m10865q(interfaceC5083k2, "auctionListener");
        JSONObject m22724a = m22724a(context, c5164h);
        String m18666a = this.f36388a.m18666a(c5164h.m22772v());
        return c5164h.m22772v() ? new C3325C2(interfaceC5083k2, new URL(m18666a), m22724a, c5164h.m22773w(), this.f36388a) : new C5161e.a(interfaceC5083k2, new URL(m18666a), m22724a, c5164h.m22773w(), this.f36388a);
    }

    @Override // com.ironsource.mediationsdk.InterfaceC5163g
    /* renamed from: b */
    public boolean mo22727b() {
        return this.f36388a.m18673g() > 0;
    }

    @Override // com.ironsource.mediationsdk.InterfaceC5163g
    /* renamed from: a */
    public boolean mo22726a() {
        return this.f36388a.m18680n();
    }

    /* renamed from: a */
    private final JSONObject m22724a(Context context, C5164h c5164h) throws JSONException {
        JSONObject m22573a = C5142d.m22568b().m22573a(c5164h);
        AbstractC10379bz0.m10864p(m22573a, "enrichTokenOneFlow(...)");
        return m22573a;
    }
}
