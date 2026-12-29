package p000;

import android.content.ContentValues;
import java.util.Locale;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* renamed from: mh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12120mh1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9531Qg1 f52627f;

    /* renamed from: g */
    public final /* synthetic */ C12448oh1 f52628g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12120mh1(C9531Qg1 c9531Qg1, C12448oh1 c12448oh1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f52627f = c9531Qg1;
        this.f52628g = c12448oh1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12120mh1(this.f52627f, this.f52628g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12120mh1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC12653pv0 enumC12653pv0;
        C12775qh1 c12775qh1;
        C12775qh1 c12775qh12;
        EnumC12653pv0 enumC12653pv02;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        EnumC12653pv0 enumC12653pv03 = EnumC12653pv0.UNATTRIBUTED;
        C9531Qg1 c9531Qg1 = this.f52627f;
        C12612ph1 c12612ph1 = c9531Qg1.f12589b;
        if (c12612ph1 == null || (c12775qh12 = c12612ph1.f54978a) == null) {
            enumC12653pv0 = enumC12653pv03;
        } else {
            JSONArray jSONArray3 = c12775qh12.f55712a;
            if (jSONArray3 == null || jSONArray3.length() <= 0) {
                enumC12653pv02 = enumC12653pv03;
            } else {
                enumC12653pv02 = EnumC12653pv0.DIRECT;
                jSONArray = jSONArray3;
            }
            JSONArray jSONArray4 = c12775qh12.f55713b;
            if (jSONArray4 != null && jSONArray4.length() > 0) {
                enumC12653pv03 = EnumC12653pv0.DIRECT;
                jSONArray2 = jSONArray4;
            }
            enumC12653pv0 = enumC12653pv03;
            enumC12653pv03 = enumC12653pv02;
        }
        C12612ph1 c12612ph12 = c9531Qg1.f12589b;
        if (c12612ph12 != null && (c12775qh1 = c12612ph12.f54979b) != null) {
            JSONArray jSONArray5 = c12775qh1.f55712a;
            if (jSONArray5 != null && jSONArray5.length() > 0) {
                enumC12653pv03 = EnumC12653pv0.INDIRECT;
                jSONArray = jSONArray5;
            }
            JSONArray jSONArray6 = c12775qh1.f55713b;
            if (jSONArray6 != null && jSONArray6.length() > 0) {
                enumC12653pv0 = EnumC12653pv0.INDIRECT;
                jSONArray2 = jSONArray6;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("notification_ids", jSONArray.toString());
        contentValues.put("iam_ids", jSONArray2.toString());
        String obj2 = enumC12653pv03.toString();
        Locale locale = Locale.ROOT;
        contentValues.put("notification_influence_type", AbstractC8432xM.m35723i(locale, "ROOT", obj2, locale, "toLowerCase(...)"));
        String lowerCase = enumC12653pv0.toString().toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        contentValues.put("iam_influence_type", lowerCase);
        contentValues.put("name", c9531Qg1.f12588a);
        contentValues.put("weight", new Float(c9531Qg1.f12590c));
        contentValues.put("timestamp", new Long(c9531Qg1.f12592e));
        contentValues.put("session_time", new Long(c9531Qg1.f12591d));
        ((C0760LK) this.f52628g.f54210a).m4331a().m1928h("outcome", contentValues);
        return contentValues;
    }
}
