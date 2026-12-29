package com.speedchecker.android.sdk.Workers;

import android.content.Context;
import android.os.Bundle;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.LocationHelperType;
import com.speedchecker.android.sdk.Public.EDebug;
import p000.AP0;
import p000.AbstractC14007yB2;
import p000.C13872xP0;
import p000.C6773ig;
import p000.C7647m;
import p000.C8093sJ;
import p000.Dz2;
import p000.InterfaceC13313tx2;
import p000.Or2;
import p000.Ow2;
import p000.PH1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AkamaiWorker extends Worker {

    /* renamed from: a */
    public boolean f41305a;

    /* renamed from: b */
    public boolean f41306b;

    public AkamaiWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f41305a = false;
        this.f41306b = false;
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        EDebug.m27038l("AkamaiWorker::onStartJob()");
        C8093sJ inputData = getInputData();
        Bundle bundle = new Bundle();
        if (inputData.m34215d("protocol") != null) {
            bundle.putString("protocol", inputData.m34215d("protocol"));
        }
        if (inputData.m34215d("host") != null) {
            bundle.putString("host", inputData.m34215d("host"));
        }
        if (inputData.m34214c("sleep", -1) != -1) {
            bundle.putInt("sleep", inputData.m34214c("sleep", -1));
        }
        if (inputData.m34214c("testDuration", -1) != -1) {
            bundle.putInt("testDuration", inputData.m34214c("testDuration", -1));
        }
        if (inputData.m34214c("port", -1) != -1) {
            bundle.putInt("port", inputData.m34214c("port", -1));
        }
        bundle.putBoolean("tcpNoDelay", inputData.m34213b("tcpNoDelay", true));
        if (inputData.m34215d("city") != null) {
            bundle.putString("city", inputData.m34215d("city"));
        }
        bundle.putBoolean("routerPing", inputData.m34213b("routerPing", true));
        if (inputData.m34214c("pingCount", -1) != -1) {
            bundle.putInt("pingCount", inputData.m34214c("pingCount", -1));
        }
        if (inputData.m34214c("pingTimeout", -1) != -1) {
            bundle.putInt("pingTimeout", inputData.m34214c("pingTimeout", -1));
        }
        if (inputData.m34214c("pingDeadline", -1) != -1) {
            bundle.putInt("pingDeadline", inputData.m34214c("pingDeadline", -1));
        }
        if (inputData.m34214c("pingSleep", -1) != -1) {
            bundle.putInt("pingSleep", inputData.m34214c("pingSleep", -1));
        }
        Ow2 ow2 = new Ow2(this);
        C6773ig c6773ig = new C6773ig();
        c6773ig.f47236b = ow2;
        Context applicationContext = getApplicationContext();
        c6773ig.f47242h = bundle;
        c6773ig.f47239e = applicationContext.getApplicationContext();
        EDebug.m27038l(bundle.toString());
        String str = LocationHelperType.SC_MAIN;
        try {
            Config m1696B = Dz2.m1692h(applicationContext).m1696B();
            if (m1696B != null && m1696B.getSettings() != null && m1696B.getSettings().getLocationHelper() != null && m1696B.getSettings().getLocationHelper().getType(applicationContext) != null) {
                str = m1696B.getSettings().getLocationHelper().getType(applicationContext);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        InterfaceC13313tx2 m5409a = Or2.m5409a(applicationContext, str);
        c6773ig.f47241g = m5409a;
        m5409a.mo5076a(10000L, new PH1(false, c6773ig, applicationContext));
        long currentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - currentTimeMillis < AbstractC5606d.f39666D && !this.f41305a && !this.f41306b) {
        }
        StringBuilder sb = new StringBuilder("AkamaiWorker: FINISHED! isSuccess: ");
        sb.append(this.f41306b);
        sb.append(" | isError: ");
        sb.append(this.f41305a);
        sb.append(" | timeout: ");
        sb.append(System.currentTimeMillis() - currentTimeMillis < 300000);
        EDebug.m27038l(sb.toString());
        return this.f41306b ? AP0.m171a() : new C13872xP0();
    }

    @Override // androidx.work.Worker, p000.BP0
    public final ListenableFuture getForegroundInfoAsync() {
        return AbstractC14007yB2.m36045v(new C7647m(this, 1));
    }
}
