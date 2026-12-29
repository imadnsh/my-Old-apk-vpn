package com.speedchecker.android.sdk.Workers;

import android.content.Context;
import android.os.Bundle;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.DebugCounters;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AP0;
import p000.AbstractC10684dr2;
import p000.AbstractC13968xy2;
import p000.AbstractC14007yB2;
import p000.C6773ig;
import p000.C7647m;
import p000.Dz2;
import p000.Gw2;
import p000.Lz2;
import p000.Oz2;
import p000.RunnableC12987rx2;
import p000.RunnableC13153sy2;
import p000.Sw2;
import p000.Xx2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class BackupWorker extends Worker {

    /* renamed from: a */
    public final int f41307a;

    public BackupWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f41307a = 100;
        EDebug.initWritableLogs(context);
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        ArrayList<Gw2> m8350d;
        try {
            EDebug.m27038l("BackupWorker - STARTED");
            Oz2.m5474b().m5478d(getApplicationContext(), Lz2.f9075g, null);
            int i = 0;
            if (!getInputData().m34213b("IS_FORCE_KEY", false) && !AbstractC10684dr2.m28923a(getApplicationContext()).f60829j && !Sw2.m6824I(getApplicationContext())) {
                EDebug.m27038l("! BackupWorker: isConnectedWifi == false");
                return AP0.m171a();
            }
            Xx2 mo27047c = AppDatabase.m27046d(getApplicationContext()).mo27047c();
            try {
                m8350d = mo27047c.m8350d();
            } catch (OutOfMemoryError unused) {
                mo27047c.m8353l(System.currentTimeMillis() - 604800000);
                try {
                    m8350d = mo27047c.m8350d();
                } catch (OutOfMemoryError unused2) {
                    mo27047c.m8353l(System.currentTimeMillis() - 259200000);
                    m8350d = mo27047c.m8350d();
                }
            }
            ArrayList arrayList = new ArrayList();
            EDebug.m27038l("===== DATA FROM DB ======");
            for (Gw2 gw2 : m8350d) {
                EDebug.m27038l(gw2.f5374b + C5626m.f40461ad + gw2.f5375c);
                if (System.currentTimeMillis() - gw2.f5374b > 604800000) {
                    EDebug.m27038l("Removing sample...");
                    String str = gw2.f5375c;
                    DebugCounters.Counter counter = str.contentEquals("logC") ? DebugCounters.Counter.DB_CLEAR_LOG_C : str.contentEquals("logS") ? DebugCounters.Counter.DB_CLEAR_LOG_S : str.contentEquals("logPassive") ? DebugCounters.Counter.DB_CLEAR_LOG_PM : null;
                    if (counter != null) {
                        Oz2.m5474b().m5477c(getApplicationContext(), counter);
                    }
                    mo27047c.m8325B(gw2);
                } else if (gw2.f5375c.contentEquals("logA")) {
                    if (C6773ig.m30353d(getApplicationContext(), gw2.f5376d)) {
                        mo27047c.m8325B(gw2);
                    }
                } else if (gw2.f5375c.contentEquals("logConnectionIssue")) {
                    if (new Dz2(getApplicationContext(), 4).m1703m(gw2.f5376d, 0)) {
                        mo27047c.m8325B(gw2);
                    }
                } else if (gw2.f5375c.contentEquals("logC")) {
                    if (AbstractC13968xy2.m35956e(getApplicationContext(), gw2.f5376d)) {
                        mo27047c.m8325B(gw2);
                    }
                } else if (gw2.f5375c.contentEquals("logS")) {
                    if (RunnableC13153sy2.m34509g(getApplicationContext(), gw2.f5376d)) {
                        mo27047c.m8325B(gw2);
                    }
                } else if (gw2.f5375c.contentEquals("logW")) {
                    if (RunnableC12987rx2.m34030f(getApplicationContext(), gw2.f5376d)) {
                        mo27047c.m8325B(gw2);
                    }
                } else if (gw2.f5375c.contentEquals("logPassive")) {
                    arrayList.add(gw2);
                } else if (gw2.f5375c.contentEquals("logSdkDebug")) {
                    if (System.currentTimeMillis() - gw2.f5374b > 604800000) {
                        mo27047c.m8325B(gw2);
                    } else if (Oz2.m5475e(gw2.f5376d)) {
                        mo27047c.m8325B(gw2);
                    }
                }
            }
            EDebug.m27038l("BackupWorker: passiveLogList size -> " + arrayList.size());
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = new ArrayList();
                while (i < arrayList.size()) {
                    try {
                        jSONArray.put(new JSONObject(((Gw2) arrayList.get(i)).f5376d));
                        arrayList2.add((Gw2) arrayList.get(i));
                    } catch (JSONException e) {
                        EDebug.m27040l(e);
                    }
                    int i2 = i + 1;
                    if (i2 % this.f41307a == 0 || i == arrayList.size() - 1) {
                        EDebug.m27038l("BackupWorker:SENDING: i = " + i);
                        if (PassiveWorker.m27069a(getApplicationContext(), jSONArray.toString())) {
                            mo27047c.m8325B((Gw2[]) arrayList2.toArray(new Gw2[arrayList2.size()]));
                            EDebug.m27038l("BackupWorker:SENT");
                            Bundle bundle = new Bundle();
                            bundle.putString("state", "BW_SENT_PM");
                            Sw2.m6850o(getApplicationContext(), bundle);
                        } else {
                            EDebug.m27038l("@ BackupWorker: SENDING - FAILED!");
                        }
                        arrayList2.clear();
                        jSONArray = new JSONArray();
                    }
                    i = i2;
                }
            }
            Dz2 m1692h = Dz2.m1692h(getApplicationContext());
            long currentTimeMillis = System.currentTimeMillis();
            m1692h.getClass();
            EDebug.m27039l("PREF:setLatestBackupWorkerTimestamp: %d", Long.valueOf(currentTimeMillis));
            m1692h.m1706p("LATEST_BACKUP_WORK_TIMESTAMP", currentTimeMillis);
            EDebug.m27038l("BackupWorker - FINISHED");
        } catch (Throwable th) {
            EDebug.m27040l(th);
        }
        return AP0.m171a();
    }

    @Override // androidx.work.Worker, p000.BP0
    public final ListenableFuture getForegroundInfoAsync() {
        return AbstractC14007yB2.m36045v(new C7647m(this, 5));
    }
}
