package com.applovin.impl.sdk.network;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2784n;
import com.applovin.impl.sdk.C2803p;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C2799c extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2798b f25894g;

    /* renamed from: h */
    private final C2803p f25895h;

    /* renamed from: i */
    private AtomicBoolean f25896i;

    /* renamed from: j */
    private boolean f25897j;

    public C2799c(C2798b c2798b, C2782l c2782l) {
        super("PersistentPostbackQueueSaveTask", c2782l);
        this.f25896i = new AtomicBoolean();
        this.f25897j = false;
        this.f25894g = c2798b;
        this.f25895h = c2782l.m14635Q();
    }

    /* renamed from: a */
    public List m14952a(int i) {
        ArrayList arrayList = new ArrayList();
        C2784n m14624I = this.f25138a.m14624I();
        if (!m14624I.m14849b("persistent_postback_cache.json", C2782l.m14609p())) {
            C2803p.m15046h("PersistentPostbackQueueSaveTask", "Postbacks queue file does not exist.");
            return arrayList;
        }
        File m14836a = m14624I.m14836a("persistent_postback_cache.json", C2782l.m14609p());
        String m14855f = m14624I.m14855f(m14836a);
        if (TextUtils.isEmpty(m14855f)) {
            C2803p.m15046h("PersistentPostbackQueueSaveTask", "Postbacks queue file has no content.");
            return arrayList;
        }
        boolean z = false;
        try {
            JSONArray jSONArray = new JSONObject(m14855f).getJSONArray("pb");
            if (C2803p.m15039a()) {
                this.f25895h.m15050a("PersistentPostbackQueueSaveTask", "Deserializing " + jSONArray.length() + " postback(s)...");
            }
            arrayList.ensureCapacity(Math.max(1, jSONArray.length()));
            Integer num = (Integer) this.f25138a.m14652a(C2548c5.f23553Q2);
            for (int i2 = 0; i2 < jSONArray.length() && arrayList.size() < i; i2++) {
                try {
                    C2800d c2800d = new C2800d(jSONArray.getJSONObject(i2), this.f25138a);
                    if (c2800d.m14955c() < num.intValue()) {
                        arrayList.add(c2800d);
                    } else {
                        C2803p.m15046h("PersistentPostbackQueueSaveTask", "Skipping deserialization because maximum attempt count exceeded for postback: " + c2800d);
                    }
                } catch (Throwable th) {
                    C2803p.m15043c("PersistentPostbackQueueSaveTask", "Unable to deserialize postback from json", th);
                    this.f25138a.m14617E().m14049a("PersistentPostbackQueueSaveTask", "deserializePostback", th);
                }
            }
            if (C2803p.m15039a()) {
                this.f25895h.m15050a("PersistentPostbackQueueSaveTask", "Successfully loaded postback queue with " + arrayList.size() + " postback(s).");
            }
        } catch (Throwable th2) {
            try {
                C2803p.m15043c("PersistentPostbackQueueSaveTask", "Failed to load postback queue", th2);
                try {
                    this.f25138a.m14617E().m14049a("PersistentPostbackQueueSaveTask", "deserializePostbackQueue", th2);
                    if (((Boolean) this.f25138a.m14652a(C2548c5.f23535O0)).booleanValue()) {
                        m14624I.m14843a(m14836a, "removeAfterDeserializationFail");
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    if (z && ((Boolean) this.f25138a.m14652a(C2548c5.f23535O0)).booleanValue()) {
                        m14624I.m14843a(m14836a, "removeAfterDeserializationFail");
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        this.f25897j = arrayList.isEmpty();
        return arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        m14951a(this.f25894g.m14949d());
    }

    /* renamed from: a */
    private void m14951a(List list) {
        if (!(this.f25897j && list.isEmpty()) && this.f25896i.compareAndSet(false, true)) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2800d c2800d = (C2800d) it.next();
                try {
                    jSONArray.put(c2800d.m14969q());
                } catch (Throwable th) {
                    C2803p.m15043c("PersistentPostbackQueueSaveTask", "Unable to serialize postback to JSON: " + c2800d, th);
                    this.f25138a.m14617E().m14049a("PersistentPostbackQueueSaveTask", "serializePostback", th);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pb", jSONArray);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(jSONObject.toString().getBytes(Constants.ENCODING));
                C2784n m14624I = this.f25138a.m14624I();
                if (m14624I.m14846a((InputStream) byteArrayInputStream, m14624I.m14836a("persistent_postback_cache.json", C2782l.m14609p()), true)) {
                    if (C2803p.m15039a()) {
                        this.f25895h.m15050a("PersistentPostbackQueueSaveTask", "Exported postback queue to disk.");
                    }
                } else if (C2803p.m15039a()) {
                    this.f25895h.m15053b("PersistentPostbackQueueSaveTask", "Unable to export postback queue to disk.");
                }
            } catch (Throwable th2) {
                C2803p.m15043c("PersistentPostbackQueueSaveTask", "Unable to export postbacks to disk: " + jSONArray, th2);
                this.f25138a.m14617E().m14049a("PersistentPostbackQueueSaveTask", "serializePostbackQueue", th2);
            }
            this.f25896i.set(false);
        }
    }
}
