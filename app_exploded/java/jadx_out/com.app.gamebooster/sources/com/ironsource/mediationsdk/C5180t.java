package com.ironsource.mediationsdk;

import com.ironsource.C3526N5;
import com.ironsource.C3745Z9;
import com.ironsource.EnumC3544O5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C1082QD;
import p000.E12;

/* renamed from: com.ironsource.mediationsdk.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5180t implements AdapterNetworkData {

    /* renamed from: a */
    private final String f36610a;

    /* renamed from: b */
    private final JSONObject f36611b;

    public C5180t(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "networkName");
        AbstractC10379bz0.m10865q(jSONObject, "data");
        this.f36610a = str;
        this.f36611b = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
    }

    /* renamed from: b */
    private final void m22981b(Collection<? extends AdapterBaseWrapper> collection) {
        Collection<? extends AdapterBaseWrapper> collection2 = collection;
        AbstractC10379bz0.m10865q(collection2, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (C5141c.m22527a(this.f36610a, (AdapterBaseWrapper) next)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((AdapterBaseWrapper) it2.next()).getAdapterBaseInterface());
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (next2 instanceof AdapterNetworkDataInterface) {
                arrayList4.add(next2);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            ((AdapterNetworkDataInterface) it4.next()).setNetworkData(this);
        }
    }

    /* renamed from: a */
    public final String m22982a() {
        return this.f36610a;
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public JSONObject allData() {
        return this.f36611b;
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public <T> T dataByKeyIgnoreCase(String str, Class<T> cls) {
        Object obj;
        AbstractC10379bz0.m10865q(str, "desiredKey");
        AbstractC10379bz0.m10865q(cls, "valueType");
        Iterator<String> keys = allData().keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        Iterator it = ((C1082QD) AbstractC13386uQ1.m34889f0(keys)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (E12.m1726m0((String) obj, str, true)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 != null) {
            Object opt = allData().opt(str2);
            if (!cls.isInstance(opt)) {
                opt = null;
            }
            if (opt != null) {
                return cls.cast(opt);
            }
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.AdapterNetworkData
    public JSONObject networkDataByAdUnit(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        JSONObject optJSONObject = this.f36611b.optJSONObject(enumC5137a.toString());
        return optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject;
    }

    public String toString() {
        return "NetworkData(networkName=" + this.f36610a + ", networkData=" + this.f36611b + ")";
    }

    /* renamed from: a */
    public final void m22983a(Collection<? extends AbstractAdapter> collection, Collection<? extends AdapterBaseWrapper> collection2) {
        AbstractC10379bz0.m10865q(collection, "adapters");
        AbstractC10379bz0.m10865q(collection2, "networkAdapters");
        try {
            m22980a(collection);
            m22981b(collection2);
        } catch (Exception e) {
            IronLog.INTERNAL.error("error while setting network data: " + e.getMessage());
        }
    }

    /* renamed from: a */
    private final void m22980a(Collection<? extends AbstractAdapter> collection) {
        Collection<? extends AbstractAdapter> collection2 = collection;
        AbstractC10379bz0.m10865q(collection2, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (C5141c.m22526a(this.f36610a, (AbstractAdapter) next)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((AbstractAdapter) it2.next()).setNetworkData(this);
        }
    }

    /* renamed from: b */
    public final void m22984b() {
        Iterator<String> keys = this.f36611b.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        String m34802X0 = AbstractC8207tz.m34802X0(AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34889f0(keys)), ",", null, null, null, 62);
        C3745Z9.m20353i().mo17760a(new C3526N5(EnumC3544O5.f29417p, IronSourceUtils.m23043b(false).put(IronSourceConstants.EVENTS_EXT1, this.f36610a + " - " + m34802X0)));
    }
}
