package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2644m1;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2819u;
import com.applovin.impl.C2854x6;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2774d;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.C0281EH;
import p000.C10502cl2;
import p000.Iy2;

/* renamed from: com.applovin.impl.sdk.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2775e implements AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final C2782l f25635a;

    /* renamed from: b */
    private final C2774d f25636b;

    /* renamed from: c */
    private final List f25637c = Collections.synchronizedList(new ArrayList());

    /* renamed from: com.applovin.impl.sdk.e$a */
    public interface a {
        /* renamed from: a */
        void mo14480a(AbstractC2770b abstractC2770b);
    }

    public C2775e(C2782l c2782l) {
        this.f25635a = c2782l;
        this.f25636b = new C2774d(c2782l);
    }

    /* renamed from: e */
    private void m14472e() {
        String str = (String) this.f25635a.m14704r0().m12276a(C2568e5.f23991E);
        if (str == null) {
            return;
        }
        JSONArray jsonArray = JsonUtils.toJsonArray(str, new JSONArray());
        for (int length = jsonArray.length() - 1; length >= 0; length--) {
            try {
                C2774d.a m14449a = C2774d.a.m14449a(JsonUtils.getJSONObject(jsonArray, length, new JSONObject()), this.f25635a);
                if (m14449a != null) {
                    if (m14463a(m14449a)) {
                        long m14452c = m14449a.m14452c() - SystemClock.elapsedRealtime();
                        this.f25635a.m14683g().m12568d(C2595h2.f24294d0, CollectionUtils.map(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "ttl = " + m14452c + "ms"));
                    } else {
                        this.f25637c.add(0, m14449a);
                    }
                }
            } catch (Throwable th) {
                this.f25635a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25635a.m14635Q().m15051a("AdPersistenceManager", "Failed to deserialize persisted ad file path", th);
                }
                this.f25635a.m14617E().m14049a("AdPersistenceManager", "deserializePersistedAdFilePath", th);
            }
        }
    }

    /* renamed from: f */
    private void m14473f() {
        this.f25635a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25635a, "loadPersistedAdFilesQueueAndCleanupAsync", new Iy2(this, 1)), C2609i6.b.OTHER);
    }

    /* renamed from: h */
    private void m14474h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25637c) {
            try {
                Iterator it = this.f25637c.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(((C2774d.a) it.next()).mo11577a());
                    } catch (Throwable th) {
                        this.f25635a.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25635a.m14635Q().m15051a("AdPersistenceManager", "Failed to serialize persisted ad file path", th);
                        }
                        this.f25635a.m14617E().m14049a("AdPersistenceManager", "serializePersistedAdFilePath", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f25635a.m14704r0().m12283b(C2568e5.f23991E, new JSONArray((Collection) arrayList).toString());
    }

    /* renamed from: g */
    public void m14479g() {
        this.f25635a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25635a, "resetManagerState", new Iy2(this, 0)), C2609i6.b.OTHER);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        m14474h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m14467c(C2774d.a aVar) {
        if (aVar == null) {
            this.f25635a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25635a.m14635Q().m15050a("AdPersistenceManager", "Ad failed to persist");
                return;
            }
            return;
        }
        this.f25637c.add(aVar);
        if (((Boolean) this.f25635a.m14652a(C2548c5.f23657d1)).booleanValue()) {
            m14474h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m14469d() {
        this.f25635a.m14704r0().m12282b(C2568e5.f23991E);
        this.f25636b.m14442a();
    }

    /* renamed from: a */
    public void m14476a(C2819u c2819u, a aVar) {
        if (aVar == null) {
            this.f25635a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25635a.m14635Q().m15053b("AdPersistenceManager", "Persisted ad could not be retrieved: listener is null");
            }
            AbstractC2644m1.m12970a("Persisted ad could not be retrieved: listener is null", new Object[0]);
            return;
        }
        if (c2819u == null) {
            m14461a(aVar, null, null, "Persisted ad could not be retrieved: adZone is null");
            return;
        }
        this.f25635a.m14683g().m12184a(C2595h2.f24286a0, c2819u, (AppLovinError) null);
        C2774d.a m14457a = m14457a(c2819u.m15268g());
        this.f25636b.m14443a(m14457a, new C0281EH(this, aVar, m14457a, c2819u, 4));
    }

    /* renamed from: b */
    public void m14477b() {
        m14473f();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    /* renamed from: d */
    private void m14470d(C2774d.a aVar) {
        if (aVar != null && this.f25637c.remove(aVar)) {
            this.f25636b.m14446b(aVar);
        }
    }

    /* renamed from: b */
    public void m14478b(AbstractC2770b abstractC2770b) {
        if (abstractC2770b == null) {
            return;
        }
        this.f25635a.m14683g().m12182a(C2595h2.f24280X, abstractC2770b);
        this.f25636b.m14445b(abstractC2770b, new C10502cl2(this, 10));
    }

    /* renamed from: b */
    private boolean m14465b(C2774d.a aVar) {
        long m14451b = aVar.m14451b();
        return (m14451b == 0 || m14451b == C2782l.m14608o()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m14466c() {
        m14472e();
        m14458a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14460a(a aVar, C2774d.a aVar2, C2819u c2819u, AbstractC2770b abstractC2770b, String str) {
        if (abstractC2770b != null && !StringUtils.isValidString(str)) {
            m14459a(aVar, abstractC2770b, aVar2);
        } else {
            m14461a(aVar, aVar2, c2819u, str);
        }
    }

    /* renamed from: a */
    public void m14475a(AbstractC2770b abstractC2770b) {
        if (abstractC2770b == null) {
            return;
        }
        m14470d(C2774d.a.m14447a(abstractC2770b));
    }

    /* renamed from: a */
    private C2774d.a m14457a(AppLovinAdType appLovinAdType) {
        C2774d.a aVar;
        synchronized (this.f25637c) {
            try {
                Iterator it = this.f25637c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (C2774d.a) it.next();
                    if (aVar.m14455f().equals(appLovinAdType) && !m14463a(aVar) && m14465b(aVar)) {
                        break;
                    }
                }
                this.f25637c.remove(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private void m14461a(a aVar, C2774d.a aVar2, C2819u c2819u, String str) {
        if (aVar == null) {
            return;
        }
        this.f25635a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25635a.m14635Q().m15050a("AdPersistenceManager", str);
        }
        aVar.mo14480a(null);
        this.f25636b.m14446b(aVar2);
        this.f25635a.m14683g().m12184a(C2595h2.f24291c0, c2819u, new AppLovinError(-1, str));
    }

    /* renamed from: a */
    private void m14459a(a aVar, AbstractC2770b abstractC2770b, C2774d.a aVar2) {
        if (aVar == null) {
            return;
        }
        this.f25635a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25635a.m14635Q().m15050a("AdPersistenceManager", "Loading persisted ad");
        }
        aVar.mo14480a(abstractC2770b);
        this.f25636b.m14446b(aVar2);
        this.f25635a.m14683g().m12182a(C2595h2.f24288b0, abstractC2770b);
    }

    /* renamed from: a */
    private boolean m14463a(C2774d.a aVar) {
        return ((Long) this.f25635a.m14652a(C2548c5.f23675f1)).longValue() + SystemClock.elapsedRealtime() >= aVar.m14452c();
    }

    /* renamed from: a */
    private void m14458a() {
        synchronized (this.f25637c) {
            this.f25636b.m14444a(new ArrayList(this.f25637c));
        }
    }
}
