package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;

/* renamed from: wd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13742wd2 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f59835e;

    public C13742wd2() {
        super("transfer-subscription");
        this.f59835e = EnumC9156Ji0.NONE;
    }

    @Override // p000.AbstractC9637Sf1
    /* renamed from: N */
    public final void mo6070N(Map map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        if (map.containsKey(getSubscriptionId())) {
            Object obj = map.get(getSubscriptionId());
            AbstractC10379bz0.m10862n(obj);
            Q01.m5820J(this, "subscriptionId", (String) obj, 12);
        }
        if (map.containsKey(getOnesignalId())) {
            Object obj2 = map.get(getOnesignalId());
            AbstractC10379bz0.m10862n(obj2);
            Q01.m5820J(this, "onesignalId", (String) obj2, 12);
        }
    }

    public final String getAppId() {
        return m5839s(RemoteConfigConstants.RequestFieldKey.APP_ID, null);
    }

    @Override // p000.AbstractC9637Sf1
    public String getApplyToRecordId() {
        return getSubscriptionId();
    }

    @Override // p000.AbstractC9637Sf1
    public boolean getCanStartExecute() {
        C11645jm0 c11645jm0 = C11645jm0.f50358a;
        String onesignalId = getOnesignalId();
        c11645jm0.getClass();
        return (C11645jm0.m31772b(onesignalId) || C11645jm0.m31772b(getSubscriptionId())) ? false : true;
    }

    @Override // p000.AbstractC9637Sf1
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f59835e;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".Subscription." + getSubscriptionId() + ".Transfer";
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final String getSubscriptionId() {
        return m5839s("subscriptionId", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C13742wd2(String str, String str2, String str3, String str4) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "subscriptionId");
        AbstractC10379bz0.m10865q(str3, "onesignalId");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "subscriptionId", str2, 12);
        Q01.m5820J(this, "onesignalId", str3, 12);
        m6770L(str4);
    }
}
