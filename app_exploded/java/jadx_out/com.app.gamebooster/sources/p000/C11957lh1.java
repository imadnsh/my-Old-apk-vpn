package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: lh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11957lh1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ List f51735f;

    /* renamed from: g */
    public final /* synthetic */ String f51736g;

    /* renamed from: h */
    public final /* synthetic */ C12448oh1 f51737h;

    /* renamed from: i */
    public final /* synthetic */ List f51738i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11957lh1(List<C11509iv0> list, String str, C12448oh1 c12448oh1, List<C11509iv0> list2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51735f = list;
        this.f51736g = str;
        this.f51737h = c12448oh1;
        this.f51738i = list2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11957lh1(this.f51735f, this.f51736g, this.f51737h, this.f51738i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C11957lh1 c11957lh1 = (C11957lh1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c11957lh1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            for (C11509iv0 c11509iv0 : this.f51735f) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = c11509iv0.f49636c;
                EnumC11672jv0 enumC11672jv0 = c11509iv0.f49635b;
                if (jSONArray2 != null) {
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray2.getString(i);
                        R81.m6217O(((C0760LK) this.f51737h.f54210a).m4331a(), "cached_unique_outcome", new String[0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[]{string, enumC11672jv0.toString(), this.f51736g}, null, "1", new C11794kh1(jSONArray, string), 112);
                    }
                    if (jSONArray.length() > 0) {
                        C11509iv0 c11509iv02 = new C11509iv0(enumC11672jv0, c11509iv0.f49634a, c11509iv0.f49636c);
                        c11509iv02.f49636c = jSONArray;
                        this.f51738i.add(c11509iv02);
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return Ti2.f14964a;
    }
}
