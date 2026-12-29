package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.util.Map;

/* renamed from: ok2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12458ok2 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f54251e;

    public C12458ok2() {
        super("update-subscription");
        this.f54251e = EnumC9156Ji0.ALTER;
    }

    @Override // p000.AbstractC9637Sf1
    /* renamed from: N */
    public final void mo6070N(Map map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            AbstractC10379bz0.m10862n(obj);
            Q01.m5820J(this, "onesignalId", (String) obj, 12);
        }
        if (map.containsKey(getSubscriptionId())) {
            Object obj2 = map.get(getSubscriptionId());
            AbstractC10379bz0.m10862n(obj2);
            Q01.m5820J(this, "subscriptionId", (String) obj2, 12);
        }
    }

    public final String getAddress() {
        return m5839s(SafeDKWebAppInterface.f40850j, null);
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

    public final boolean getEnabled() {
        return m5833f("enabled", null);
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f54251e;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Subscription." + getSubscriptionId();
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final K22 getStatus() {
        Enum r1 = null;
        Object m5836m = m5836m("status", null);
        if (m5836m != null) {
            if (m5836m instanceof K22) {
                r1 = (Enum) m5836m;
            } else if (m5836m instanceof String) {
                Enum[] values = K22.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Enum r5 = values[i];
                    if (AbstractC10379bz0.m10859k(r5.name(), m5836m)) {
                        r1 = r5;
                        break;
                    }
                    i++;
                }
            } else {
                r1 = (K22) m5836m;
            }
        }
        K22 k22 = (K22) r1;
        return k22 == null ? K22.SUBSCRIBED : k22;
    }

    public final String getSubscriptionId() {
        return m5839s("subscriptionId", null);
    }

    public final L22 getType() {
        Enum r1 = null;
        Object m5836m = m5836m("type", null);
        if (m5836m != null) {
            if (m5836m instanceof L22) {
                r1 = (Enum) m5836m;
            } else if (m5836m instanceof String) {
                Enum[] values = L22.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Enum r5 = values[i];
                    if (AbstractC10379bz0.m10859k(r5.name(), m5836m)) {
                        r1 = r5;
                        break;
                    }
                    i++;
                }
            } else {
                r1 = (L22) m5836m;
            }
        }
        if (r1 != null) {
            return (L22) r1;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12458ok2(String str, String str2, String str3, String str4, L22 l22, boolean z, String str5, K22 k22) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        AbstractC10379bz0.m10865q(str4, "subscriptionId");
        AbstractC10379bz0.m10865q(l22, "type");
        AbstractC10379bz0.m10865q(str5, SafeDKWebAppInterface.f40850j);
        AbstractC10379bz0.m10865q(k22, "status");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
        Q01.m5820J(this, "subscriptionId", str4, 12);
        m5828E("type", "NORMAL", l22.toString(), false);
        Q01.m5827y(this, "enabled", z, 12);
        Q01.m5820J(this, SafeDKWebAppInterface.f40850j, str5, 12);
        m5828E("status", "NORMAL", k22.toString(), false);
    }
}
