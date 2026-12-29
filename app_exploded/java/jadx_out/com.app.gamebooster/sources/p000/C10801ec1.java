package p000;

import org.json.JSONArray;
import org.json.JSONException;
import p000.EnumC12653pv0;

/* renamed from: ec1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10801ec1 extends AbstractC1063Pv {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10801ec1(C12161mv0 c12161mv0, InterfaceC11817kp0 interfaceC11817kp0) {
        super(c12161mv0, interfaceC11817kp0);
        AbstractC10379bz0.m10865q(c12161mv0, "dataRepository");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "timeProvider");
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: a */
    public final void mo5756a() {
        EnumC12653pv0 enumC12653pv0 = this.f12038b;
        if (enumC12653pv0 == null) {
            enumC12653pv0 = EnumC12653pv0.UNATTRIBUTED;
        }
        C12161mv0 c12161mv0 = this.f12037a;
        c12161mv0.getClass();
        AbstractC10379bz0.m10865q(enumC12653pv0, "influenceType");
        ((C11987lr1) c12161mv0.f52822a).m32330f("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", enumC12653pv0.toString());
        ((C11987lr1) c12161mv0.f52822a).m32330f("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", this.f12040d);
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: b */
    public final int mo5757b() {
        return ((C7791oD) this.f12037a.f52823b.m32482a()).getInfluenceParams().getNotificationLimit();
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: c */
    public final EnumC11672jv0 mo5758c() {
        return EnumC11672jv0.NOTIFICATION;
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: e */
    public final String mo5760e() {
        return "notification_id";
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: f */
    public final int mo5761f() {
        return ((C7791oD) this.f12037a.f52823b.m32482a()).getInfluenceParams().getIndirectNotificationAttributionWindow();
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: g */
    public final JSONArray mo5762g() {
        String m32327c = ((C11987lr1) this.f12037a.f52822a).m32327c("OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", "[]");
        return m32327c != null ? new JSONArray(m32327c) : new JSONArray();
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: h */
    public final JSONArray mo5763h(String str) {
        try {
            return mo5762g();
        } catch (JSONException e) {
            PS0.m5635b("Generating Notification tracker getLastChannelObjects JSONObject ", e);
            return new JSONArray();
        }
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: j */
    public final void mo5765j() {
        InterfaceC8790Co0 interfaceC8790Co0 = this.f12037a.f52822a;
        String m32327c = ((C11987lr1) interfaceC8790Co0).m32327c("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", EnumC12653pv0.UNATTRIBUTED.toString());
        EnumC12653pv0.Companion.getClass();
        EnumC12653pv0 m33445a = EnumC12653pv0.C7925a.m33445a(m32327c);
        m33445a.getClass();
        if (m33445a == EnumC12653pv0.INDIRECT) {
            this.f12039c = m5764i();
        } else if (m33445a == EnumC12653pv0.DIRECT) {
            this.f12040d = ((C11987lr1) interfaceC8790Co0).m32327c("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", null);
        }
        this.f12038b = m33445a;
        PS0.m5634a("NotificationTracker.initInfluencedTypeFromCache: " + this, null);
    }

    @Override // p000.AbstractC1063Pv
    /* renamed from: l */
    public final void mo5767l(JSONArray jSONArray) {
        ((C11987lr1) this.f12037a.f52822a).m32329e(jSONArray.toString(), "OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED");
    }
}
