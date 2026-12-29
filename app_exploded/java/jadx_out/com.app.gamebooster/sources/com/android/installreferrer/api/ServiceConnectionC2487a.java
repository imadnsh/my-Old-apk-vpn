package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.android.installreferrer.commons.InstallReferrerCommons;
import p000.AbstractBinderC13767wm0;
import p000.C13604vm0;
import p000.InterfaceC13930xm0;

/* renamed from: com.android.installreferrer.api.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ServiceConnectionC2487a implements ServiceConnection {

    /* renamed from: a */
    public final InstallReferrerStateListener f23070a;

    /* renamed from: b */
    public final /* synthetic */ C2488b f23071b;

    public ServiceConnectionC2487a(C2488b c2488b, InstallReferrerStateListener installReferrerStateListener) {
        this.f23071b = c2488b;
        if (installReferrerStateListener == null) {
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }
        this.f23070a = installReferrerStateListener;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC13930xm0 c13604vm0;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
        int i = AbstractBinderC13767wm0.f59953a;
        if (iBinder == null) {
            c13604vm0 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            c13604vm0 = queryLocalInterface instanceof InterfaceC13930xm0 ? (InterfaceC13930xm0) queryLocalInterface : new C13604vm0(iBinder);
        }
        C2488b c2488b = this.f23071b;
        c2488b.f23074c = c13604vm0;
        c2488b.f23072a = 2;
        this.f23070a.onInstallReferrerSetupFinished(0);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
        C2488b c2488b = this.f23071b;
        c2488b.f23074c = null;
        c2488b.f23072a = 0;
        this.f23070a.onInstallReferrerServiceDisconnected();
    }
}
