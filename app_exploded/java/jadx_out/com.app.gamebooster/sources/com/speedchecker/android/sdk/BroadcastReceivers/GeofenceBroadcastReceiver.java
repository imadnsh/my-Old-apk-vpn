package com.speedchecker.android.sdk.BroadcastReceivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.location.Location;
import com.speedchecker.android.sdk.Models.SimpleLocation;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Workers.ConfigWorker;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C8093sJ;
import p000.C9696Ti0;
import p000.Lz2;
import p000.Oz2;
import p000.Sw2;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class GeofenceBroadcastReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public static void m27037a(Context context, Location location, boolean z) {
        String str;
        EDebug.m27038l("GeofenceBroadcastReceiver:startTest()");
        Context applicationContext = context.getApplicationContext();
        try {
            str = new C9696Ti0().m7080j(SimpleLocation.create(location));
        } catch (Exception e) {
            EDebug.m27040l(e);
            str = null;
        }
        if (Sw2.m6819D(applicationContext, "CONFIG_COMMAND_WORKER") || Sw2.m6819D(applicationContext, "CONFIG_COMMAND_WORKER_ONE_TIME")) {
            EDebug.m27038l("! GeofenceBroadcastReceiver::startTest(): ConfigWorker SKIPPED");
            return;
        }
        boolean z2 = false;
        ConfigWorker.f41308d = 0;
        HashMap hashMap = new HashMap();
        hashMap.put("IS_FORCE_KEY", Boolean.valueOf(z));
        Oz2 m5474b = Oz2.m5474b();
        StringBuilder sb = new StringBuilder("forceStart:");
        sb.append(z);
        sb.append("|isLocation:");
        if (str != null && !str.isEmpty()) {
            z2 = true;
        }
        sb.append(z2);
        m5474b.m5478d(applicationContext, Lz2.f9088t, sb.toString());
        if (str != null && !str.isEmpty()) {
            hashMap.put("LOCATION_KEY", str);
        }
        C10647df1 c10647df1 = new C10647df1(ConfigWorker.class);
        ((LinkedHashSet) c10647df1.f16772d).add("CONFIG_COMMAND_WORKER_ONE_TIME");
        C8093sJ c8093sJ = new C8093sJ(hashMap);
        C8093sJ.m34212e(c8093sJ);
        C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) c10647df1.m7867h(c8093sJ)).m7862b();
        Zu2.m9092e(applicationContext).m9094c("CONFIG_COMMAND_WORKER_ONE_TIME");
        Zu2.m9092e(applicationContext).m10458b("CONFIG_COMMAND_WORKER_ONE_TIME", 1, c10810ef1);
        EDebug.m27038l("! GeofenceBroadcastReceiver::startTest(): ConfigWorker STARTED");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0204 A[Catch: Exception -> 0x0235, TRY_LEAVE, TryCatch #1 {Exception -> 0x0235, blocks: (B:78:0x01ef, B:80:0x0204), top: B:77:0x01ef }] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r18, android.content.Intent r19) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.speedchecker.android.sdk.BroadcastReceivers.GeofenceBroadcastReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
