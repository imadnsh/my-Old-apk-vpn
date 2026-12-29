package p000;

import android.content.Context;
import android.location.Location;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.functions.Function2;
import p000.C9532Qh0;

/* renamed from: Vh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9802Vh0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ YE1 f16440f;

    /* renamed from: g */
    public final /* synthetic */ C9532Qh0 f16441g;

    /* renamed from: h */
    public final /* synthetic */ TE1 f16442h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9802Vh0(YE1 ye1, C9532Qh0 c9532Qh0, TE1 te1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16440f = ye1;
        this.f16441g = c9532Qh0;
        this.f16442h = te1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9802Vh0(this.f16440f, this.f16441g, this.f16442h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9802Vh0 c9802Vh0 = (C9802Vh0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9802Vh0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ConnectionResult connectionResult;
        Location m32502b;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        YE1 ye1 = this.f16440f;
        C9532Qh0.C1116b c1116b = new C9532Qh0.C1116b((C9532Qh0) ye1.f18428a);
        C9532Qh0 c9532Qh0 = this.f16441g;
        InterfaceC9864Wl0 interfaceC9864Wl0 = c9532Qh0.f12601a;
        InterfaceC13441um0 interfaceC13441um0 = c9532Qh0.f12602b;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
        AbstractC10379bz0.m10862n(context);
        GoogleApiClient build = new GoogleApiClient.Builder(context).addApi(LocationServices.API).addConnectionCallbacks(c1116b).addOnConnectionFailedListener(c1116b).setHandler(c9532Qh0.f12603c.f12610a).build();
        AbstractC10379bz0.m10862n(build);
        C9964Yh0 c9964Yh0 = new C9964Yh0(build);
        GoogleApiClient googleApiClient = c9964Yh0.f18771a;
        try {
            Object invoke = c9964Yh0.f18772b.getMethod("blockingConnect", null).invoke(googleApiClient, null);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type com.google.android.gms.common.ConnectionResult");
            connectionResult = (ConnectionResult) invoke;
        } catch (Throwable th) {
            th.printStackTrace();
            connectionResult = null;
        }
        if (connectionResult == null || !connectionResult.isSuccess()) {
            StringBuilder sb = new StringBuilder("GMSLocationController connection to GoogleApiService failed: (");
            sb.append(connectionResult != null ? new Integer(connectionResult.getErrorCode()) : null);
            sb.append(") ");
            sb.append(connectionResult != null ? connectionResult.getErrorMessage() : null);
            PS0.m5634a(sb.toString(), null);
        } else {
            if (c9532Qh0.f12608h == null && (m32502b = ((C12113mf0) interfaceC13441um0).m32502b(build)) != null) {
                C9532Qh0.m6084a(c9532Qh0, m32502b);
            }
            C9532Qh0 c9532Qh02 = (C9532Qh0) ye1.f18428a;
            c9532Qh02.f12607g = new C9532Qh0.C1118d(c9532Qh0.f12601a, c9532Qh02, googleApiClient, interfaceC13441um0);
            ((C9532Qh0) ye1.f18428a).f12606f = c9964Yh0;
            this.f16442h.f14597a = true;
        }
        return Ti2.f14964a;
    }
}
