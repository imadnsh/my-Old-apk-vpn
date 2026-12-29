package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4535 extends BroadcastReceiver {

    /* renamed from: ﻛ */
    public static final String f33281 = StringFog.decrypt("pKHmVAV9QaCepeZGOGpJloOy91E=\n", "6sSSI2oPKvM=\n");

    /* renamed from: ﾒ */
    public final Context f33284;

    /* renamed from: ﾇ */
    public boolean f33283 = false;

    /* renamed from: ｋ */
    public final HashSet f33282 = new HashSet();

    public C4535(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f33284 = applicationContext;
        AbstractC4050.m20619(f33281, StringFog.decrypt("ckIBmL0E/09UV1WOpgX5C0JGBpj0GP0MRE4DiaZE\n", "ISd17NRqmG8=\n"));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(StringFog.decrypt("c7GkLdIy9gB8urRx3jT8QDycjxHzHtF6W4mJC+QE0WZTkYca\n", "Et/AX71bki4=\n"));
        applicationContext.registerReceiver(this, intentFilter);
    }

    /* renamed from: ﾒ */
    public static void m20880(C4535 c4535, boolean z) {
        synchronized (c4535) {
            c4535.f33283 = z;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        AbstractC3865n.m20536(new C4543(this, intent, context));
    }

    /* renamed from: ﾇ */
    public final void m20882() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f33282);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC4151) it.next()).getClass();
        }
    }

    /* renamed from: ﾒ */
    public static boolean m20881(C4535 c4535, Context context) {
        c4535.getClass();
        NetworkInfo activeNetworkInfo = context != null ? ((ConnectivityManager) context.getSystemService(StringFog.decrypt("SkjUyJrm4epfTs7f\n", "KSe6pv+FlYM=\n"))).getActiveNetworkInfo() : null;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        AbstractC4050.m20625(f33281, StringFog.decrypt("rgl3xR5nzaY=\n", "4GwDsnEVpoY=\n") + activeNetworkInfo.getTypeName() + StringFog.decrypt("pLtHKyxCFILhvAY=\n", "hNgoRUInd/Y=\n"));
        return true;
    }

    /* renamed from: ﾒ */
    public final synchronized boolean m20883() {
        return this.f33283;
    }
}
