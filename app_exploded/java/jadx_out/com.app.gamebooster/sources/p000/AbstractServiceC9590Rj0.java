package p000;

import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import com.app.gamebooster.MainApplication;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.firebase.messaging.RemoteMessage;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: Rj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractServiceC9590Rj0 extends Service implements InterfaceC9482Pj0 {

    /* renamed from: b */
    public static PowerManager.WakeLock f13305b;

    /* renamed from: a */
    public final CopyOnWriteArraySet f13306a = new CopyOnWriteArraySet();

    @Override // p000.InterfaceC9482Pj0
    /* renamed from: a */
    public final void mo5680a() {
    }

    @Override // p000.InterfaceC9482Pj0
    /* renamed from: b */
    public final void mo5681b(int i) {
        Integer valueOf = Integer.valueOf(i);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f13306a;
        copyOnWriteArraySet.remove(valueOf);
        if (copyOnWriteArraySet.isEmpty()) {
            stopSelf();
        }
    }

    /* renamed from: c */
    public final ReactContext m6468c() {
        if (AbstractC1676ZI.m8939r()) {
            ComponentCallbacks2 application = getApplication();
            AbstractC10379bz0.m10863o(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
            return ((MainApplication) ((InterfaceC9675Sy1) application)).m16020a().m16219b();
        }
        ComponentCallbacks2 application2 = getApplication();
        AbstractC10379bz0.m10863o(application2, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        C12207nA1 m7287a = ((MainApplication) ((InterfaceC9675Sy1) application2)).f26607d.m7287a();
        AbstractC10379bz0.m10864p(m7287a, "getReactInstanceManager(...)");
        return m7287a.m32602e();
    }

    /* renamed from: d */
    public final void m6469d(ReactContext reactContext, C9320Mj0 c9320Mj0) {
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        C9428Oj0 m10519o = AbstractC10216az0.m10519o(reactContext);
        m10519o.m5318a(this);
        UiThreadUtil.runOnUiThread(new RunnableC0400G7(m10519o, c9320Mj0, this, 17));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ReactContext m6468c = m6468c();
        if (m6468c != null) {
            WeakHashMap weakHashMap = C9428Oj0.f11073g;
            AbstractC10216az0.m10519o(m6468c).f11075b.remove(this);
        }
        PowerManager.WakeLock wakeLock = f13305b;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        C9320Mj0 c9320Mj0;
        if (intent.getExtras() == null) {
            c9320Mj0 = null;
        } else {
            WritableMap m6259a = RA1.m6259a((RemoteMessage) intent.getParcelableExtra("message"));
            JSONObject jSONObject = QA1.f12283b.f12284a;
            c9320Mj0 = new C9320Mj0(m6259a, jSONObject != null ? jSONObject.optLong("messaging_android_headless_task_timeout", 60000L) : 60000L, C6505eZ.f44223g);
        }
        if (c9320Mj0 == null) {
            return 2;
        }
        UiThreadUtil.assertOnUiThread();
        AbstractC10379bz0.m10857i(this);
        ReactContext m6468c = m6468c();
        if (m6468c != null) {
            m6469d(m6468c, c9320Mj0);
            return 3;
        }
        int i3 = 1;
        if (AbstractC1676ZI.m8939r()) {
            ComponentCallbacks2 application = getApplication();
            AbstractC10379bz0.m10863o(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
            ReactHostImpl m16020a = ((MainApplication) ((InterfaceC9675Sy1) application)).m16020a();
            m16020a.f26823u.add(new C9536Qj0(this, c9320Mj0, m16020a, 0));
            C12851r62 c12851r62 = C12851r62.f55951g;
            C10084a91.m9220g(new CallableC9083Hz1(m16020a, i3), m16020a.f26806d);
            return 3;
        }
        ComponentCallbacks2 application2 = getApplication();
        AbstractC10379bz0.m10863o(application2, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        C12207nA1 m7287a = ((MainApplication) ((InterfaceC9675Sy1) application2)).f26607d.m7287a();
        AbstractC10379bz0.m10864p(m7287a, "getReactInstanceManager(...)");
        m7287a.f52988r.add(new C9536Qj0(this, c9320Mj0, m7287a, i3));
        AbstractC13498v50.m35056b(C12207nA1.f52970A, "ReactInstanceManager.createReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        if (m7287a.f52989s) {
            return 3;
        }
        m7287a.f52989s = true;
        m7287a.m32607k();
        return 3;
    }
}
