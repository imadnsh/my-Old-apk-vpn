package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zc2 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f19436e;

    public Zc2() {
        super("track-purchase");
        this.f19436e = EnumC9156Ji0.ALTER;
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

    @Override // p000.Q01
    /* renamed from: a */
    public final List mo5830a(String str, JSONArray jSONArray) {
        AbstractC10379bz0.m10865q(jSONArray, "jsonArray");
        if (!str.equals("purchases")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            C11673jv1 c11673jv1 = new C11673jv1();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            AbstractC10379bz0.m10864p(jSONObject, "getJSONObject(...)");
            c11673jv1.m5840t(jSONObject);
            arrayList.add(c11673jv1);
        }
        return arrayList;
    }

    public final BigDecimal getAmountSpent() {
        return Q01.m5821e(this, "amountSpent");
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
        return "";
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f19436e;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final List<C11673jv1> getPurchases() {
        List<C11673jv1> list = (List) m5836m("purchases", null);
        AbstractC10379bz0.m10863o(list, "null cannot be cast to non-null type kotlin.collections.List<T of com.onesignal.common.modeling.Model.getListProperty>");
        return list;
    }

    public final boolean getTreatNewAsExisting() {
        return m5833f("treatNewAsExisting", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Zc2(String str, String str2, String str3, boolean z, BigDecimal bigDecimal, List<C11673jv1> list) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        AbstractC10379bz0.m10865q(bigDecimal, "amountSpent");
        AbstractC10379bz0.m10865q(list, "purchases");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
        Q01.m5827y(this, "treatNewAsExisting", z, 12);
        Q01.m5826x(this, "amountSpent", bigDecimal);
        Q01.m5814C(this, "purchases", list, 12);
    }
}
