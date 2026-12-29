package com.ironsource.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ironsource.C3327C4;
import com.ironsource.InterfaceC3730Yc;
import com.ironsource.environment.thread.IronSourceThreadManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private ConnectivityManager f35010a;

    /* renamed from: b */
    private InterfaceC3730Yc f35011b;

    /* renamed from: c */
    private boolean f35012c = false;

    /* renamed from: com.ironsource.environment.NetworkStateReceiver$a */
    public class RunnableC4982a implements Runnable {
        public RunnableC4982a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkStateReceiver networkStateReceiver = NetworkStateReceiver.this;
            InterfaceC3730Yc interfaceC3730Yc = networkStateReceiver.f35011b;
            if (interfaceC3730Yc != null) {
                interfaceC3730Yc.mo20279a(networkStateReceiver.f35012c);
            }
        }
    }

    public NetworkStateReceiver(Context context, InterfaceC3730Yc interfaceC3730Yc) {
        this.f35011b = interfaceC3730Yc;
        if (context != null) {
            this.f35010a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        m21667a();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getExtras() == null || !m21667a()) {
            return;
        }
        m21668b();
    }

    /* renamed from: a */
    private boolean m21667a() {
        boolean z = this.f35012c;
        ConnectivityManager connectivityManager = this.f35010a;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                this.f35012c = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                this.f35012c = false;
            }
        } else {
            this.f35012c = false;
        }
        return z != this.f35012c;
    }

    /* renamed from: b */
    private void m21668b() {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new RunnableC4982a());
    }
}
