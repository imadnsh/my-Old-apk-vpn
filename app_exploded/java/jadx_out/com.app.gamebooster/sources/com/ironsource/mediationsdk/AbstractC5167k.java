package com.ironsource.mediationsdk;

import com.ironsource.C3415H2;
import com.ironsource.C3586Qb;
import com.ironsource.C5216o9;
import com.ironsource.C5263r;
import com.ironsource.C5366ua;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5167k {

    /* renamed from: a */
    private HashSet<ImpressionDataListener> f36429a;

    /* renamed from: b */
    protected C5263r f36430b;

    /* renamed from: c */
    protected C5366ua f36431c;

    /* renamed from: d */
    protected AdInfo f36432d;

    public AbstractC5167k(HashSet<ImpressionDataListener> hashSet, C5366ua c5366ua) {
        new HashSet();
        this.f36429a = hashSet;
        this.f36430b = new C5263r();
        this.f36431c = c5366ua;
    }

    /* renamed from: a */
    public void m22807a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f36429a.add(impressionDataListener);
        }
    }

    /* renamed from: b */
    public void m22812b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f36429a.remove(impressionDataListener);
        }
    }

    /* renamed from: c */
    public void m22813c() {
        this.f36432d = null;
    }

    /* renamed from: a */
    public void m22809a(C5366ua c5366ua) {
        this.f36431c = c5366ua;
    }

    /* renamed from: b */
    public void m22811b() {
        synchronized (this) {
            this.f36429a.clear();
        }
    }

    /* renamed from: a */
    public void m22808a(C5216o9 c5216o9, C3586Qb c3586Qb) {
        if (c5216o9 != null) {
            this.f36432d = new AdInfo(c5216o9, c3586Qb);
        }
    }

    /* renamed from: a */
    public void m22805a(C3415H2 c3415h2, String str) {
        HashSet hashSet;
        if (c3415h2 != null) {
            C5216o9 m18505a = c3415h2.m18505a(str);
            if (m18505a != null) {
                synchronized (this) {
                    hashSet = (HashSet) this.f36429a.clone();
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ImpressionDataListener impressionDataListener = (ImpressionDataListener) it.next();
                    IronLog.CALLBACK.info("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + m18505a);
                    impressionDataListener.onImpressionSuccess(m18505a);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
    }

    /* renamed from: a */
    public String m22804a() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* renamed from: a */
    public void m22810a(JSONObject jSONObject, IronSource.EnumC5137a enumC5137a) {
        this.f36430b.mo23497a(enumC5137a, jSONObject != null ? jSONObject.optBoolean(C5142d.f36188f, false) : false);
    }

    /* renamed from: a */
    public void m22806a(IronSource.EnumC5137a enumC5137a) {
        this.f36430b.mo23497a(enumC5137a, false);
    }
}
