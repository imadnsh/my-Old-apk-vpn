package com.applovin.impl.sdk.network;

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2854x6;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p000.RunnableC12808qs1;
import p000.Zn2;

/* renamed from: com.applovin.impl.sdk.network.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C2798b implements AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final C2782l f25883a;

    /* renamed from: b */
    private final C2803p f25884b;

    /* renamed from: c */
    private final int f25885c;

    /* renamed from: d */
    private final C2799c f25886d;

    /* renamed from: e */
    private final Object f25887e = new Object();

    /* renamed from: f */
    private final List f25888f;

    /* renamed from: g */
    private final Set f25889g;

    /* renamed from: h */
    private final List f25890h;

    /* renamed from: com.applovin.impl.sdk.network.b$a */
    public class a implements AppLovinPostbackListener {

        /* renamed from: a */
        final /* synthetic */ C2800d f25891a;

        /* renamed from: b */
        final /* synthetic */ AppLovinPostbackListener f25892b;

        public a(C2800d c2800d, AppLovinPostbackListener appLovinPostbackListener) {
            this.f25891a = c2800d;
            this.f25892b = appLovinPostbackListener;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i) {
            C2803p unused = C2798b.this.f25884b;
            if (C2803p.m15039a()) {
                C2798b.this.f25884b.m15054d("PersistentPostbackManager", "Failed to submit postback: " + this.f25891a + " with error code: " + i + "; will retry later...");
            }
            C2798b.this.m14942d(this.f25891a);
            AbstractC2850x2.m15567a(this.f25892b, str, i);
            if (this.f25891a.m14955c() == 1) {
                C2798b.this.f25883a.m14617E().m14051a("dispatchPostback", str, i, (String) null);
            }
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            C2798b.this.m14931a(this.f25891a);
            C2803p unused = C2798b.this.f25884b;
            if (C2803p.m15039a()) {
                C2798b.this.f25884b.m15050a("PersistentPostbackManager", "Successfully submit postback: " + this.f25891a);
            }
            C2798b.this.m14939c();
            AbstractC2850x2.m15566a(this.f25892b, str);
        }
    }

    public C2798b(C2782l c2782l) {
        ArrayList arrayList = new ArrayList();
        this.f25888f = arrayList;
        this.f25889g = new HashSet();
        this.f25890h = new ArrayList();
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f25883a = c2782l;
        this.f25884b = c2782l.m14635Q();
        int intValue = ((Integer) c2782l.m14652a(C2548c5.f23561R2)).intValue();
        this.f25885c = intValue;
        if (!((Boolean) c2782l.m14652a(C2548c5.f23585U2)).booleanValue()) {
            this.f25886d = null;
            return;
        }
        C2799c c2799c = new C2799c(this, c2782l);
        this.f25886d = c2799c;
        arrayList.addAll(c2799c.m14952a(intValue));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        this.f25883a.m14706s0().m12642a((AbstractRunnableC2695n5) this.f25886d, C2609i6.b.OTHER);
    }

    /* renamed from: c */
    private void m14940c(C2800d c2800d) {
        synchronized (this.f25887e) {
            while (this.f25888f.size() > this.f25885c) {
                try {
                    this.f25888f.remove(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f25888f.add(c2800d);
        }
        if (C2803p.m15039a()) {
            this.f25884b.m15050a("PersistentPostbackManager", "Enqueued postback: " + c2800d);
        }
    }

    /* renamed from: d */
    public List m14949d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25887e) {
            try {
                if (((Boolean) this.f25883a.m14652a(C2548c5.f23577T2)).booleanValue()) {
                    arrayList.ensureCapacity(this.f25890h.size());
                    arrayList.addAll(this.f25890h);
                } else {
                    arrayList.ensureCapacity(this.f25888f.size());
                    arrayList.addAll(this.f25888f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public void m14950e(C2800d c2800d) {
        m14946a(c2800d, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14937b(C2800d c2800d, AppLovinPostbackListener appLovinPostbackListener) {
        synchronized (this.f25887e) {
            m14940c(c2800d);
            m14932a(c2800d, appLovinPostbackListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m14943e() {
        synchronized (this.f25887e) {
            try {
                Iterator it = new ArrayList(this.f25888f).iterator();
                while (it.hasNext()) {
                    m14936b((C2800d) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14946a(C2800d c2800d, boolean z) {
        m14947a(c2800d, z, (AppLovinPostbackListener) null);
    }

    /* renamed from: a */
    public void m14947a(C2800d c2800d, boolean z, AppLovinPostbackListener appLovinPostbackListener) {
        if (TextUtils.isEmpty(c2800d.m14963k())) {
            if (C2803p.m15039a()) {
                this.f25884b.m15053b("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
            }
        } else {
            if (z) {
                c2800d.m14954a();
            }
            m14933a(new RunnableC12808qs1(this, c2800d, appLovinPostbackListener, 14), AbstractC2817t7.m15235i(), c2800d.m14965m());
        }
    }

    /* renamed from: b */
    public void m14948b() {
        m14933a((Runnable) new Zn2(this, 12), true, false);
    }

    /* renamed from: b */
    private void m14936b(C2800d c2800d) {
        m14932a(c2800d, (AppLovinPostbackListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14939c() {
        synchronized (this.f25887e) {
            try {
                Iterator it = this.f25890h.iterator();
                while (it.hasNext()) {
                    m14936b((C2800d) it.next());
                }
                this.f25890h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m14945a() {
        synchronized (this.f25887e) {
            this.f25888f.clear();
            this.f25890h.clear();
        }
        this.f25883a.m14706s0().m12642a((AbstractRunnableC2695n5) this.f25886d, C2609i6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m14942d(C2800d c2800d) {
        synchronized (this.f25887e) {
            this.f25889g.remove(c2800d);
            this.f25890h.add(c2800d);
        }
    }

    /* renamed from: a */
    private void m14932a(C2800d c2800d, AppLovinPostbackListener appLovinPostbackListener) {
        if (C2803p.m15039a()) {
            this.f25884b.m15050a("PersistentPostbackManager", "Preparing to submit postback: " + c2800d);
        }
        if (this.f25883a.m14622G0() && !c2800d.m14965m()) {
            if (C2803p.m15039a()) {
                this.f25884b.m15050a("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(c2800d.m14963k())) {
            if (C2803p.m15039a()) {
                this.f25884b.m15053b("PersistentPostbackManager", "Skipping empty postback dispatch...");
                return;
            }
            return;
        }
        synchronized (this.f25887e) {
            try {
                if (this.f25889g.contains(c2800d)) {
                    if (C2803p.m15039a()) {
                        this.f25884b.m15050a("PersistentPostbackManager", "Skipping in progress postback: " + c2800d.m14963k());
                    }
                    return;
                }
                c2800d.m14964l();
                Integer num = (Integer) this.f25883a.m14652a(C2548c5.f23553Q2);
                if (c2800d.m14955c() > num.intValue()) {
                    if (C2803p.m15039a()) {
                        this.f25884b.m15057k("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + num + ". Dequeuing postback: " + c2800d);
                    }
                    m14931a(c2800d);
                    return;
                }
                synchronized (this.f25887e) {
                    this.f25889g.add(c2800d);
                }
                C2801e mo14918a = C2801e.m14995b(this.f25883a).mo14920b(c2800d.m14963k()).mo14914a(c2800d.m14956d()).mo14921b(c2800d.m14961i()).mo14924c(c2800d.m14960h()).mo14915a(c2800d.m14959g()).mo14916a(c2800d.m14962j() != null ? new JSONObject(c2800d.m14962j()) : null).mo14922b(c2800d.m14967o()).mo14917a(c2800d.m14966n()).mo14912a(c2800d.m14958f()).m15015h(c2800d.m14968p()).m15010e(c2800d.m14957e()).mo14918a();
                if (C2803p.m15039a()) {
                    this.f25884b.m15050a("PersistentPostbackManager", "Submitting postback: " + c2800d);
                }
                this.f25883a.m14688i0().dispatchPostbackRequest(mo14918a, new a(c2800d, appLovinPostbackListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14931a(C2800d c2800d) {
        synchronized (this.f25887e) {
            this.f25889g.remove(c2800d);
            this.f25888f.remove(c2800d);
        }
        if (C2803p.m15039a()) {
            this.f25884b.m15050a("PersistentPostbackManager", "Dequeued postback: " + c2800d);
        }
    }

    /* renamed from: a */
    private void m14933a(Runnable runnable, boolean z, boolean z2) {
        if (z) {
            this.f25883a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25883a, z2, "runPostbackTask", runnable), C2609i6.b.OTHER);
        } else {
            runnable.run();
        }
    }
}
