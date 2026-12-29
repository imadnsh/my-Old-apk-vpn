package p000;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* renamed from: nh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12283nh1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9531Qg1 f53386f;

    /* renamed from: g */
    public final /* synthetic */ C12448oh1 f53387g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12283nh1(C9531Qg1 c9531Qg1, C12448oh1 c12448oh1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53386f = c9531Qg1;
        this.f53387g = c12448oh1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12283nh1(this.f53386f, this.f53387g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12283nh1 c12283nh1 = (C12283nh1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c12283nh1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9531Qg1 c9531Qg1 = this.f53386f;
        String str = c9531Qg1.f12588a;
        ArrayList arrayList = new ArrayList();
        C12612ph1 c12612ph1 = c9531Qg1.f12589b;
        C12775qh1 c12775qh1 = c12612ph1 != null ? c12612ph1.f54978a : null;
        C12775qh1 c12775qh12 = c12612ph1 != null ? c12612ph1.f54979b : null;
        C12448oh1 c12448oh1 = this.f53387g;
        c12448oh1.getClass();
        if (c12775qh1 != null) {
            JSONArray jSONArray = c12775qh1.f55713b;
            JSONArray jSONArray2 = c12775qh1.f55712a;
            C12448oh1.m33059b(arrayList, jSONArray, EnumC11672jv0.IAM);
            C12448oh1.m33059b(arrayList, jSONArray2, EnumC11672jv0.NOTIFICATION);
        }
        if (c12775qh12 != null) {
            JSONArray jSONArray3 = c12775qh12.f55713b;
            JSONArray jSONArray4 = c12775qh12.f55712a;
            C12448oh1.m33059b(arrayList, jSONArray3, EnumC11672jv0.IAM);
            C12448oh1.m33059b(arrayList, jSONArray4, EnumC11672jv0.NOTIFICATION);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1580Xs c1580Xs = (C1580Xs) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("channel_influence_id", c1580Xs.f18040a);
            contentValues.put("channel_type", c1580Xs.f18041b.toString());
            contentValues.put("name", str);
            ((C0760LK) c12448oh1.f54210a).m4331a().m1928h("cached_unique_outcome", contentValues);
        }
        return Ti2.f14964a;
    }
}
