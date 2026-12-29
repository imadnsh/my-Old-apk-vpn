package com.ironsource;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;

/* renamed from: com.ironsource.Dc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3353Dc implements InterfaceC3420H7 {

    /* renamed from: a */
    private String f28293a = "Dc";

    /* renamed from: b */
    private int f28294b = 23;

    /* renamed from: c */
    private final InterfaceC3438I7 f28295c;

    /* renamed from: d */
    private ConnectivityManager.NetworkCallback f28296d;

    /* renamed from: com.ironsource.Dc$a */
    public class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a */
        final /* synthetic */ Context f28297a;

        public a(Context context) {
            this.f28297a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network != null) {
                C3353Dc.this.f28295c.mo18594a(C5066j4.m22082a(network, this.f28297a), C5066j4.m22083a(this.f28297a, network));
                return;
            }
            InterfaceC3438I7 interfaceC3438I7 = C3353Dc.this.f28295c;
            String m22084b = C5066j4.m22084b(this.f28297a);
            Context context = this.f28297a;
            interfaceC3438I7.mo18594a(m22084b, C5066j4.m22083a(context, C5066j4.m22079a(context)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                C3353Dc.this.f28295c.mo18595b(C5066j4.m22082a(network, this.f28297a), C5066j4.m22083a(this.f28297a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                C3353Dc.this.f28295c.mo18595b(C5066j4.m22082a(network, this.f28297a), C5066j4.m22083a(this.f28297a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (C5066j4.m22084b(this.f28297a).equals("none")) {
                C3353Dc.this.f28295c.mo18593a();
            }
        }
    }

    public C3353Dc(InterfaceC3438I7 interfaceC3438I7) {
        this.f28295c = interfaceC3438I7;
    }

    @Override // com.ironsource.InterfaceC3420H7
    @SuppressLint({"NewApi", "MissingPermission"})
    /* renamed from: b */
    public void mo18138b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f28294b) {
            mo18137a(context);
            if (C5066j4.m22084b(context).equals("none")) {
                this.f28295c.mo18593a();
            }
            if (this.f28296d == null) {
                this.f28296d = new a(context);
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(build, this.f28296d);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                Log.e(this.f28293a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: c */
    public JSONObject mo18139c(Context context) {
        return C5066j4.m22083a(context, C5066j4.m22079a(context));
    }

    @Override // com.ironsource.InterfaceC3420H7
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo18137a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f28294b || this.f28296d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f28296d);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            Log.e(this.f28293a, "NetworkCallback for was not registered or already unregistered");
        }
    }

    @Override // com.ironsource.InterfaceC3420H7
    /* renamed from: a */
    public void mo18136a() {
        this.f28296d = null;
    }
}
