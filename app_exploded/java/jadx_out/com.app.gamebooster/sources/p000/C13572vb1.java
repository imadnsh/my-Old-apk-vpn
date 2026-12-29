package p000;

import android.content.ContentValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.jvm.functions.Function2;

/* renamed from: vb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13572vb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ int f59180f;

    /* renamed from: g */
    public final /* synthetic */ String f59181g;

    /* renamed from: h */
    public final /* synthetic */ C12920rb1 f59182h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13572vb1(int i, String str, C12920rb1 c12920rb1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59180f = i;
        this.f59181g = str;
        this.f59182h = c12920rb1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13572vb1(this.f59180f, this.f59181g, this.f59182h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13572vb1 c13572vb1 = (C13572vb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13572vb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        ContentValues contentValues = new ContentValues();
        contentValues.put("android_notification_id", new Integer(this.f59180f));
        contentValues.put(FirebaseAnalytics.Param.GROUP_ID, this.f59181g);
        contentValues.put("is_summary", new Integer(1));
        ((C0760LK) this.f59182h.f56228c).m4331a().m1929i(contentValues);
        return Ti2.f14964a;
    }
}
