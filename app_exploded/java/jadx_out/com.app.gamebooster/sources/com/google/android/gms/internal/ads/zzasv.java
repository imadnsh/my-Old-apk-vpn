package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.ironsource.C5126m4;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzasv extends zzast {
    private int zza = 0;
    private final Context zzb;
    private final String zzc;
    private zzbfk zzd;
    private ServiceConnection zze;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0025, code lost:
    
        if (p000.AbstractC7984qr.m33693a("UpsideDownCake") != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzasv(android.content.Context r3) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.zza = r0
            android.content.Context r0 = r3.getApplicationContext()
            r2.zzb = r0
            int r0 = p000.AbstractC7984qr.f55797a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L27
            r1 = 33
            if (r0 < r1) goto L4b
            java.lang.String r0 = android.os.Build.VERSION.CODENAME
            java.lang.String r1 = "CODENAME"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.String r0 = "UpsideDownCake"
            boolean r0 = p000.AbstractC7984qr.m33693a(r0)
            if (r0 == 0) goto L4b
        L27:
            int r0 = p000.AbstractC12537pA2.m33148a()
            r1 = 8
            if (r0 < r1) goto L4b
            boolean r0 = p000.C02.m982q()
            if (r0 == 0) goto L46
            java.lang.Class r0 = p000.AbstractC14050yX0.m36112A()
            java.lang.Object r3 = r3.getSystemService(r0)
            android.app.sdksandbox.sdkprovider.SdkSandboxController r3 = p000.AbstractC14050yX0.m36122j(r3)
            java.lang.String r3 = p000.AbstractC13097sg0.m34294h(r3)
            goto L4f
        L46:
            java.lang.String r3 = r3.getPackageName()
            goto L4f
        L4b:
            java.lang.String r3 = r3.getPackageName()
        L4f:
            r2.zzc = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzasv.<init>(android.content.Context):void");
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final boolean zza() {
        return (this.zza != 2 || this.zzd == null || this.zze == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final void zzb(zzasw zzaswVar) {
        ServiceInfo serviceInfo;
        if (zza()) {
            zzasy.zza("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            zzaswVar.zza(0);
            return;
        }
        int i = this.zza;
        if (i == 1) {
            zzasy.zzb("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            zzaswVar.zza(3);
            return;
        }
        if (i == 3) {
            zzasy.zzb("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            zzaswVar.zza(3);
            return;
        }
        zzasy.zza("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.zzb;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.zza = 0;
            zzasy.zza("InstallReferrerClient", "Install Referrer service unavailable on device.");
            zzaswVar.zza(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    zzasu zzasuVar = new zzasu(this, zzaswVar, null);
                    this.zze = zzasuVar;
                    try {
                        if (this.zzb.bindService(intent2, zzasuVar, 1)) {
                            zzasy.zza("InstallReferrerClient", "Service was bonded successfully.");
                            return;
                        }
                        zzasy.zzb("InstallReferrerClient", "Connection to service is blocked.");
                        this.zza = 0;
                        zzaswVar.zza(1);
                        return;
                    } catch (SecurityException unused) {
                        zzasy.zzb("InstallReferrerClient", "No permission to connect to service.");
                        this.zza = 0;
                        zzaswVar.zza(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        zzasy.zzb("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.zza = 0;
        zzaswVar.zza(2);
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final void zzc() {
        this.zza = 3;
        if (this.zze != null) {
            zzasy.zza("InstallReferrerClient", "Unbinding from service.");
            this.zzb.unbindService(this.zze);
            this.zze = null;
        }
        this.zzd = null;
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final zzasx zzd() throws RemoteException {
        if (!zza()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString(C5126m4.i.f35952Y, this.zzc);
        try {
            return new zzasx(this.zzd.zze(bundle));
        } catch (RemoteException e) {
            zzasy.zzb("InstallReferrerClient", "RemoteException getting install referrer information");
            this.zza = 0;
            throw e;
        }
    }

    public final /* synthetic */ void zze(int i) {
        this.zza = i;
    }

    public final /* synthetic */ void zzf(zzbfk zzbfkVar) {
        this.zzd = zzbfkVar;
    }
}
