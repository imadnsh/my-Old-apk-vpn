package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.sdk.service.Connectivity.BroadcastReceiverStrategy;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONObject;

/* renamed from: com.ironsource.g4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5009g4 implements InterfaceC3438I7 {

    /* renamed from: a */
    private InterfaceC3420H7 f35102a;

    public AbstractC5009g4(JSONObject jSONObject, Context context) {
        InterfaceC3420H7 m21786a = m21786a(jSONObject, context);
        this.f35102a = m21786a;
        Logger.m24169i("g4", "created ConnectivityAdapter with strategy ".concat(m21786a.getClass().getSimpleName()));
    }

    @Override // com.ironsource.InterfaceC3438I7
    /* renamed from: a */
    public void mo18593a() {
    }

    @Override // com.ironsource.InterfaceC3438I7
    /* renamed from: b */
    public void mo18595b(String str, JSONObject jSONObject) {
    }

    /* renamed from: c */
    public void m21790c(Context context) {
        this.f35102a.mo18137a(context);
    }

    @Override // com.ironsource.InterfaceC3438I7
    /* renamed from: a */
    public void mo18594a(String str, JSONObject jSONObject) {
    }

    /* renamed from: b */
    public void m21789b(Context context) {
        this.f35102a.mo18138b(context);
    }

    /* renamed from: a */
    public JSONObject m21787a(Context context) {
        return this.f35102a.mo18139c(context);
    }

    /* renamed from: b */
    public void m21788b() {
        this.f35102a.mo18136a();
    }

    /* renamed from: a */
    private InterfaceC3420H7 m21786a(JSONObject jSONObject, Context context) {
        if (jSONObject.optInt(C5126m4.j.f36044g0) == 1) {
            return new BroadcastReceiverStrategy(this);
        }
        if (!C3647U1.m19834c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return new BroadcastReceiverStrategy(this);
        }
        return new C3353Dc(this);
    }
}
