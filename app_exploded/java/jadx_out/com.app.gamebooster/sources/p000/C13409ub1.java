package p000;

import android.content.ContentValues;
import com.facebook.react.modules.dialog.DialogModule;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: ub1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13409ub1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ String f58542f;

    /* renamed from: g */
    public final /* synthetic */ boolean f58543g;

    /* renamed from: h */
    public final /* synthetic */ int f58544h;

    /* renamed from: i */
    public final /* synthetic */ C12920rb1 f58545i;

    /* renamed from: j */
    public final /* synthetic */ String f58546j;

    /* renamed from: k */
    public final /* synthetic */ String f58547k;

    /* renamed from: l */
    public final /* synthetic */ boolean f58548l;

    /* renamed from: m */
    public final /* synthetic */ String f58549m;

    /* renamed from: n */
    public final /* synthetic */ String f58550n;

    /* renamed from: o */
    public final /* synthetic */ long f58551o;

    /* renamed from: p */
    public final /* synthetic */ String f58552p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13409ub1(String str, boolean z, int i, C12920rb1 c12920rb1, String str2, String str3, boolean z2, String str4, String str5, long j, String str6, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58542f = str;
        this.f58543g = z;
        this.f58544h = i;
        this.f58545i = c12920rb1;
        this.f58546j = str2;
        this.f58547k = str3;
        this.f58548l = z2;
        this.f58549m = str4;
        this.f58550n = str5;
        this.f58551o = j;
        this.f58552p = str6;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13409ub1(this.f58542f, this.f58543g, this.f58544h, this.f58545i, this.f58546j, this.f58547k, this.f58548l, this.f58549m, this.f58550n, this.f58551o, this.f58552p, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13409ub1 c13409ub1 = (C13409ub1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13409ub1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f58548l;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        StringBuilder sb = new StringBuilder("Saving Notification id=");
        String str = this.f58542f;
        sb.append(str);
        PS0.m5634a(sb.toString(), null);
        try {
            boolean z2 = this.f58543g;
            int i = this.f58544h;
            C12920rb1 c12920rb1 = this.f58545i;
            if (z2) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DialogModule.ACTION_DISMISSED, new Integer(1));
                ((C0760LK) c12920rb1.f56228c).m4331a().m1923C("notification", contentValues, "android_notification_id = " + i, null);
                ((C0854Ml) c12920rb1.f56230e).m4776b();
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("notification_id", str);
            String str2 = this.f58546j;
            if (str2 != null) {
                contentValues2.put(FirebaseAnalytics.Param.GROUP_ID, str2);
            }
            String str3 = this.f58547k;
            if (str3 != null) {
                contentValues2.put("collapse_id", str3);
            }
            contentValues2.put("opened", new Integer(z ? 1 : 0));
            if (!z) {
                contentValues2.put("android_notification_id", new Integer(i));
            }
            String str4 = this.f58549m;
            if (str4 != null) {
                contentValues2.put(C5126m4.i.f35925G0, str4);
            }
            String str5 = this.f58550n;
            if (str5 != null) {
                contentValues2.put("message", str5);
            }
            contentValues2.put("expire_time", new Long(this.f58551o));
            contentValues2.put("full_data", this.f58552p);
            ((C0760LK) c12920rb1.f56228c).m4331a().m1929i(contentValues2);
            PS0.m5634a("Notification saved values: " + contentValues2, null);
            if (!z) {
                ((C0854Ml) c12920rb1.f56230e).m4776b();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return Ti2.f14964a;
    }
}
