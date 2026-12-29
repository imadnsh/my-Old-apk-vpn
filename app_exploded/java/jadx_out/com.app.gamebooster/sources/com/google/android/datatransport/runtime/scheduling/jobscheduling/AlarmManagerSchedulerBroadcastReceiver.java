package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import p000.AbstractC10686ds1;
import p000.C0495HS;
import p000.C13908xe2;
import p000.C14250zk2;
import p000.C1572Xk;
import p000.RunnableC0399G6;
import p000.RunnableC6535f;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final /* synthetic */ int f26906a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int intValue = Integer.valueOf(intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        C13908xe2.m35816b(context);
        C0495HS m8248a = C1572Xk.m8248a();
        m8248a.m3168R(queryParameter);
        m8248a.f5795c = AbstractC10686ds1.m28931b(intValue);
        if (queryParameter2 != null) {
            m8248a.f5794b = Base64.decode(queryParameter2, 0);
        }
        C14250zk2 c14250zk2 = C13908xe2.m35815a().f60502d;
        c14250zk2.f62003e.execute(new RunnableC6535f(i, 3, c14250zk2, m8248a.m3183l(), new RunnableC0399G6(0)));
    }
}
