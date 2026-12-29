package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import java.util.Map;

/* renamed from: Sf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9637Sf1 extends Q01 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9637Sf1(String str) {
        super(null, null, 3, null);
        AbstractC10379bz0.m10865q(str, "name");
        Q01.m5820J(this, "name", str, 12);
    }

    /* renamed from: L */
    public final void m6770L(String str) {
        Q01.m5819I(this, "externalId", str, null, 12);
    }

    /* renamed from: N */
    public void mo6070N(Map map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
    }

    public abstract String getApplyToRecordId();

    public abstract boolean getCanStartExecute();

    public abstract String getCreateComparisonKey();

    public final String getExternalId() {
        return Q01.m5824r(this, "externalId");
    }

    public abstract EnumC9156Ji0 getGroupComparisonType();

    public abstract String getModifyComparisonKey();

    public final String getName() {
        return m5839s("name", null);
    }

    public boolean getRequiresJwt() {
        return true;
    }

    public final String toString() {
        String jSONObject = m5829K().toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }
}
