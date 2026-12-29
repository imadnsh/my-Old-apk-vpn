package p000;

import android.content.Context;
import android.os.Process;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.DebugCounters;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Oz2 {

    /* renamed from: d */
    public static Oz2 f11300d;

    /* renamed from: a */
    public AppDatabase f11301a;

    /* renamed from: b */
    public Config f11302b;

    /* renamed from: c */
    public C9696Ti0 f11303c;

    /* renamed from: b */
    public static Oz2 m5474b() {
        if (f11300d == null) {
            synchronized (Oz2.class) {
                try {
                    if (f11300d == null) {
                        f11300d = new Oz2();
                    }
                } finally {
                }
            }
        }
        return f11300d;
    }

    /* renamed from: e */
    public static boolean m5475e(String str) {
        C0473H9 c0473h9;
        EDebug.m27038l("RDebug::sendBackupToLogDebug: RESULT -> " + str);
        if (Ow2.f11274b == null) {
            synchronized (Ow2.class) {
                try {
                    if (Ow2.f11274b == null) {
                        Ow2 ow2 = new Ow2();
                        Ox2 ox2 = new Ox2();
                        if (ox2.f11282a == null) {
                            OkHttpClient.Builder builder = new OkHttpClient.Builder();
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            ox2.f11282a = builder.callTimeout(60L, timeUnit).connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(30L, timeUnit).build();
                        }
                        ow2.f11278a = ox2;
                        Ow2.f11274b = ow2;
                    }
                } finally {
                }
            }
        }
        Ox2 ox22 = (Ox2) Ow2.f11274b.f11278a;
        ox22.getClass();
        Request build = new Request.Builder().url("https://probeapilogger.speedcheckerapi.com/logDbg").post(RequestBody.create(Ox2.f11281b, str)).build();
        EDebug.m27038l("NetHelper::POST URL: https://probeapilogger.speedcheckerapi.com/logDbg");
        EDebug.m27038l("NetHelper::POST BODY: " + str);
        try {
            Response execute = ox22.f11282a.newCall(build).execute();
            String string = execute.body().string();
            int code = execute.code();
            c0473h9 = new C0473H9(18);
            c0473h9.f5504c = string;
            c0473h9.f5503b = code;
        } catch (Exception e) {
            EDebug.m27040l(e);
            String message = e.getMessage();
            c0473h9 = new C0473H9(18);
            c0473h9.f5505d = message;
        }
        StringBuilder sb = new StringBuilder("RDebug::sendBackupToLogDebug: STATUS -> ");
        sb.append(c0473h9.f5503b == 200);
        EDebug.m27038l(sb.toString());
        return c0473h9.f5503b == 200;
    }

    /* renamed from: a */
    public final synchronized DebugCounters m5476a(Context context) {
        DebugCounters debugCounters;
        try {
            if (this.f11303c == null) {
                this.f11303c = new C9696Ti0();
            }
            if (this.f11301a == null) {
                this.f11301a = AppDatabase.m27046d(context);
            }
            Gw2 m8328E = this.f11301a.mo27047c().m8328E();
            debugCounters = new DebugCounters();
            if (m8328E != null) {
                debugCounters = (DebugCounters) this.f11303c.m7074d(m8328E.f5376d, DebugCounters.class);
                EDebug.m27038l("#DEBUG#:getDebugCountersObj: JSON -> " + m8328E.f5373a + " | " + m8328E.f5375c + " | " + m8328E.f5374b + " | " + m8328E.f5376d);
            } else {
                EDebug.m27038l("#DEBUG#:getDebugCountersObj: backupData == null");
            }
        } catch (Throwable th) {
            throw th;
        }
        return debugCounters;
    }

    /* renamed from: c */
    public final synchronized void m5477c(Context context, DebugCounters.Counter counter) {
        m5479f(context, counter);
    }

    /* renamed from: d */
    public final void m5478d(Context context, Lz2 lz2, String str) {
        if (context == null) {
            return;
        }
        new Thread(new RunnableC8876Ed0(this, context, Process.myTid(), lz2, str)).start();
    }

    /* renamed from: f */
    public final synchronized void m5479f(Context context, DebugCounters.Counter counter) {
        try {
            try {
                if (this.f11303c == null) {
                    this.f11303c = new C9696Ti0();
                }
                if (this.f11301a == null) {
                    this.f11301a = AppDatabase.m27046d(context);
                }
                EDebug.m27038l("RDebug:: increaseDebugCounter(): " + counter + " | +1");
                Gw2 m8328E = this.f11301a.mo27047c().m8328E();
                DebugCounters debugCounters = new DebugCounters();
                if (m8328E != null) {
                    debugCounters = (DebugCounters) this.f11303c.m7074d(m8328E.f5376d, DebugCounters.class);
                }
                switch (Jz2.f7547a[counter.ordinal()]) {
                    case 1:
                        debugCounters.setDbLogS(debugCounters.getDbLogS() + 1);
                        break;
                    case 2:
                        debugCounters.setDbLogPM(debugCounters.getDbLogPM() + 1);
                        break;
                    case 3:
                        debugCounters.setDbLogC(debugCounters.getDbLogC() + 1);
                        break;
                    case 4:
                        debugCounters.setSentLogS(debugCounters.getSentLogS() + 1);
                        break;
                    case 5:
                        debugCounters.setSentLogPM(debugCounters.getSentLogPM() + 1);
                        break;
                    case 6:
                        debugCounters.setSentLogC(debugCounters.getSentLogC() + 1);
                        break;
                    case 7:
                        debugCounters.setDbClearLogS(debugCounters.getDbClearLogS() + 1);
                        break;
                    case 8:
                        debugCounters.setDbClearLogC(debugCounters.getDbClearLogC() + 1);
                        break;
                    case 9:
                        debugCounters.setDbClearLogPM(debugCounters.getDbClearLogPM() + 1);
                        break;
                }
                Gw2 gw2 = new Gw2();
                gw2.f5374b = System.currentTimeMillis();
                gw2.f5375c = "debugCounters";
                gw2.f5376d = this.f11303c.m7080j(debugCounters);
                this.f11301a.mo27047c().m8356z();
                this.f11301a.mo27047c().m8354n(gw2);
                EDebug.m27038l("#DEBUG#:incrementDebugCounter: " + counter + " :: JSON -> " + gw2.f5373a + " | " + gw2.f5375c + " | " + gw2.f5374b + " | " + gw2.f5376d);
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
