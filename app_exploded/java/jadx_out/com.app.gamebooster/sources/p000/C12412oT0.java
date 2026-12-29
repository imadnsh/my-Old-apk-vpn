package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: oT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12412oT0 extends AbstractC9637Sf1 {

    /* renamed from: e */
    public final String f54014e;

    /* renamed from: f */
    public final EnumC9156Ji0 f54015f;

    public C12412oT0() {
        super("login-user");
        this.f54014e = "";
        this.f54015f = EnumC9156Ji0.CREATE;
    }

    @Override // p000.AbstractC9637Sf1
    /* renamed from: N */
    public final void mo6070N(Map map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        if (map.containsKey(getExistingOnesignalId())) {
            Object obj = map.get(getExistingOnesignalId());
            AbstractC10379bz0.m10862n(obj);
            Q01.m5819I(this, "existingOnesignalId", (String) obj, null, 12);
        }
    }

    public final String getAppId() {
        return m5839s(RemoteConfigConstants.RequestFieldKey.APP_ID, null);
    }

    @Override // p000.AbstractC9637Sf1
    public String getApplyToRecordId() {
        String existingOnesignalId = getExistingOnesignalId();
        return existingOnesignalId == null ? getOnesignalId() : existingOnesignalId;
    }

    @Override // p000.AbstractC9637Sf1
    public boolean getCanStartExecute() {
        if (getExistingOnesignalId() == null) {
            return true;
        }
        C11645jm0 c11645jm0 = C11645jm0.f50358a;
        String existingOnesignalId = getExistingOnesignalId();
        AbstractC10379bz0.m10862n(existingOnesignalId);
        c11645jm0.getClass();
        return !C11645jm0.m31772b(existingOnesignalId);
    }

    @Override // p000.AbstractC9637Sf1
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getExistingOnesignalId() {
        return Q01.m5824r(this, "existingOnesignalId");
    }

    @Override // p000.AbstractC9637Sf1
    public EnumC9156Ji0 getGroupComparisonType() {
        return this.f54015f;
    }

    @Override // p000.AbstractC9637Sf1
    public String getModifyComparisonKey() {
        return this.f54014e;
    }

    public final String getOnesignalId() {
        return m5839s("onesignalId", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12412oT0(String str, String str2, String str3, String str4) {
        this();
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        AbstractC10379bz0.m10865q(str2, "onesignalId");
        Q01.m5820J(this, RemoteConfigConstants.RequestFieldKey.APP_ID, str, 12);
        Q01.m5820J(this, "onesignalId", str2, 12);
        m6770L(str3);
        Q01.m5819I(this, "existingOnesignalId", str4, null, 12);
    }

    public /* synthetic */ C12412oT0(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }
}
