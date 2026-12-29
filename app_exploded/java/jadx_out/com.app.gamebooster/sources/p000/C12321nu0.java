package p000;

import com.google.firebase.messaging.Constants;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: nu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12321nu0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C11995lu0 f53605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12321nu0(C11995lu0 c11995lu0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53605f = c11995lu0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12321nu0(this.f53605f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C12321nu0 c12321nu0 = (C12321nu0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c12321nu0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C11987lr1 c11987lr1;
        Set m32328d;
        C11995lu0 c11995lu0 = this.f53605f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String[] strArr = {Constants.MessagePayloadKeys.MSGID_SERVER, "click_ids"};
        String[] strArr2 = {String.valueOf((System.currentTimeMillis() / 1000) - 15552000)};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        try {
            R81.m6217O(((C0760LK) c11995lu0.f51926a).m4331a(), "in_app_message", strArr, "last_display < ?", strArr2, null, null, new C12158mu0(linkedHashSet, linkedHashSet2), 240);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        InterfaceC11808km0 interfaceC11808km0 = c11995lu0.f51926a;
        InterfaceC9218Km0 interfaceC9218Km0 = c11995lu0.f51928c;
        ((C0760LK) interfaceC11808km0).m4331a().m1925c("in_app_message", strArr2, "last_display < ?");
        InterfaceC8790Co0 interfaceC8790Co0 = ((C11832ku0) interfaceC9218Km0).f51204a;
        if (!linkedHashSet.isEmpty()) {
            C11987lr1 c11987lr12 = (C11987lr1) interfaceC8790Co0;
            Set m32328d2 = c11987lr12.m32328d("PREFS_OS_DISPLAYED_IAMS");
            Set m32328d3 = c11987lr12.m32328d("PREFS_OS_IMPRESSIONED_IAMS");
            if (m32328d2 != null && !m32328d2.isEmpty()) {
                Set m34828x1 = AbstractC8207tz.m34828x1(m32328d2);
                m34828x1.removeAll(linkedHashSet);
                c11987lr12.m32331g("PREFS_OS_DISPLAYED_IAMS", m34828x1);
            }
            if (m32328d3 != null && !m32328d3.isEmpty()) {
                Set m34828x12 = AbstractC8207tz.m34828x1(m32328d3);
                m34828x12.removeAll(linkedHashSet);
                c11987lr12.m32331g("PREFS_OS_IMPRESSIONED_IAMS", m34828x12);
            }
        }
        InterfaceC8790Co0 interfaceC8790Co02 = ((C11832ku0) interfaceC9218Km0).f51204a;
        if (!linkedHashSet2.isEmpty() && (m32328d = (c11987lr1 = (C11987lr1) interfaceC8790Co02).m32328d("PREFS_OS_CLICKED_CLICK_IDS_IAMS")) != null && !m32328d.isEmpty()) {
            Set m34828x13 = AbstractC8207tz.m34828x1(m32328d);
            m34828x13.removeAll(linkedHashSet2);
            c11987lr1.m32331g("PREFS_OS_CLICKED_CLICK_IDS_IAMS", m34828x13);
        }
        return Ti2.f14964a;
    }
}
