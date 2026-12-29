package p000;

import com.android.billingclient.api.BillingClient;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: oH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7795oH {

    /* renamed from: a */
    public final Map f53890a;

    /* renamed from: b */
    public final C13137st1 f53891b;

    /* renamed from: c */
    public final List f53892c;

    /* renamed from: d */
    public final C13374uK1 f53893d;

    public C7795oH(Map<String, String> map, C13137st1 c13137st1, List<A22> list, C13374uK1 c13374uK1) {
        AbstractC10379bz0.m10865q(map, "identities");
        AbstractC10379bz0.m10865q(c13137st1, "properties");
        AbstractC10379bz0.m10865q(list, BillingClient.FeatureType.SUBSCRIPTIONS);
        this.f53890a = map;
        this.f53891b = c13137st1;
        this.f53892c = list;
        this.f53893d = c13374uK1;
    }

    public /* synthetic */ C7795oH(Map map, C13137st1 c13137st1, List list, C13374uK1 c13374uK1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, c13137st1, list, (i & 8) != 0 ? null : c13374uK1);
    }
}
