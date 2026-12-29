package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XF1 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f17539e;

    public XF1() {
        super("refresh-user");
        this.f17539e = EnumC9156Ji0.CREATE;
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
    }

    public final String getAppId() {
        return m5839s(RemoteConfigConstants.RequestFieldKey.APP_ID, null);
    }

    @Override // p000.AbstractC9637Sf1
    public String getApplyToRecordId() {
        return getOnesignalId();
    }

    @Override // p000.AbstractC9637Sf1
    public boolean getCanStartExecute() {
        C11645jm0 c11645jm0 = C11645jm0.f50358a;
        String onesignalId = getOnesignalId();
        c11645jm0.getClass();
        return !C11645jm0.m31772b(onesignalId);
    }

    @Override // p000.AbstractC9637Sf1
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Refresh";
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f17539e;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Refresh";
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XF1(String str, String str2, String str3) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
    }
}
