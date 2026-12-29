package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;

/* renamed from: gS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11105gS1 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final EnumC9156Ji0 f45611e;

    public C11105gS1() {
        super("set-tag");
        this.f45611e = EnumC9156Ji0.ALTER;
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
        return "";
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f45611e;
    }

    public final String getKey() {
        return m5839s("key", null);
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    public final String getValue() {
        return m5839s("value", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11105gS1(String str, String str2, String str3, String str4, String str5) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        AbstractC10379bz0.m10865q(str4, "key");
        AbstractC10379bz0.m10865q(str5, "value");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
        Q01.m5820J(this, "key", str4, 12);
        Q01.m5820J(this, "value", str5, 12);
    }
}
