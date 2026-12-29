package com.applovin.impl;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000.RunnableC10508cn2;

/* renamed from: com.applovin.impl.n5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractRunnableC2695n5 implements Runnable {

    /* renamed from: a */
    protected final C2782l f25138a;

    /* renamed from: b */
    protected final String f25139b;

    /* renamed from: c */
    protected final C2803p f25140c;

    /* renamed from: d */
    private final Context f25141d;

    /* renamed from: e */
    private String f25142e;

    /* renamed from: f */
    private boolean f25143f;

    public AbstractRunnableC2695n5(String str, C2782l c2782l) {
        this(str, c2782l, false, null);
    }

    /* renamed from: b */
    public C2782l m13518b() {
        return this.f25138a;
    }

    /* renamed from: c */
    public String m13520c() {
        return this.f25139b;
    }

    /* renamed from: d */
    public boolean m13521d() {
        return this.f25143f;
    }

    public AbstractRunnableC2695n5(String str, C2782l c2782l, boolean z) {
        this(str, c2782l, z, null);
    }

    /* renamed from: a */
    public Context m13514a() {
        return this.f25141d;
    }

    /* renamed from: b */
    public ScheduledFuture m13519b(Thread thread, long j) {
        if (j <= 0) {
            return null;
        }
        return this.f25138a.m14706s0().m12648b(new C2854x6(this.f25138a, "timeout:" + this.f25139b, new RunnableC10508cn2(this, thread, j, 5)), C2609i6.b.TIMEOUT, j);
    }

    public AbstractRunnableC2695n5(String str, C2782l c2782l, String str2) {
        this(str, c2782l, false, str2);
    }

    /* renamed from: a */
    public void m13515a(String str) {
        this.f25142e = str;
    }

    public AbstractRunnableC2695n5(String str, C2782l c2782l, boolean z, String str2) {
        this.f25139b = str;
        this.f25138a = c2782l;
        this.f25140c = c2782l.m14635Q();
        this.f25141d = C2782l.m14609p();
        this.f25143f = z;
        this.f25142e = str2;
    }

    /* renamed from: a */
    public void m13517a(boolean z) {
        this.f25143f = z;
    }

    /* renamed from: a */
    public void m13516a(Throwable th) {
        Map map = CollectionUtils.map("source", this.f25139b);
        map.put("top_main_method", th.toString());
        map.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, StringUtils.emptyIfNull(this.f25142e));
        this.f25138a.m14617E().m12568d(C2595h2.f24313j1, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13513a(Thread thread, long j) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.f25142e)) {
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, this.f25142e);
        }
        this.f25138a.m14617E().m12564a(C2595h2.f24316k1, this.f25139b, hashMap);
        if (C2803p.m15039a()) {
            this.f25140c.m15057k(this.f25139b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds");
        }
    }
}
