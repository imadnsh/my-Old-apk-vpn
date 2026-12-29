package p000;

import kotlin.jvm.functions.Function1;
import org.json.JSONArray;

/* renamed from: kh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11794kh1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ JSONArray f51070i;

    /* renamed from: j */
    public final /* synthetic */ String f51071j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11794kh1(JSONArray jSONArray, String str) {
        super(1);
        this.f51070i = jSONArray;
        this.f51071j = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0689KK c0689kk = (C0689KK) obj;
        AbstractC10379bz0.m10865q(c0689kk, "it");
        if (c0689kk.f7861a.getCount() == 0) {
            this.f51070i.put(this.f51071j);
        }
        return Ti2.f14964a;
    }
}
