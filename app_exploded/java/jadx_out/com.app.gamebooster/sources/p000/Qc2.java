package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5126m4;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Qc2 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f12558e;

    public Qc2() {
        super("custom-event");
        this.f12558e = EnumC9156Ji0.NONE;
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
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getEventName() {
        return m5839s(C5126m4.i.f35978m0, null);
    }

    public final String getEventProperties() {
        return Q01.m5824r(this, "eventProperties");
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f12558e;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final long getTimeStamp() {
        return m5835l("timeStamp", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Qc2(String str, String str2, String str3, long j, String str4, String str5) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        AbstractC10379bz0.m10865q(str4, C5126m4.i.f35978m0);
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
        Q01.m5815D(this, "timeStamp", j);
        Q01.m5825w(this, C5126m4.i.f35978m0, str4, 12);
        Q01.m5819I(this, "eventProperties", str5, null, 12);
    }
}
