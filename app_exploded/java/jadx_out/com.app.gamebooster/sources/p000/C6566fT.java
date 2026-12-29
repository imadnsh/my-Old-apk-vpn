package p000;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C4933c7;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: fT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6566fT implements InterfaceC10839ep0, InterfaceC10676dp0, InterfaceC10836eo0, InterfaceC11328hp0 {

    /* renamed from: a */
    public final C7875pD f44981a;

    /* renamed from: b */
    public final InterfaceC14095yn0 f44982b;

    /* renamed from: c */
    public final InterfaceC9114Io0 f44983c;

    /* renamed from: d */
    public final InterfaceC9760Un0 f44984d;

    /* renamed from: e */
    public final InterfaceC11491ip0 f44985e;

    public C6566fT(C7875pD c7875pD, InterfaceC14095yn0 interfaceC14095yn0, InterfaceC9114Io0 interfaceC9114Io0, InterfaceC9760Un0 interfaceC9760Un0, InterfaceC11491ip0 interfaceC11491ip0) {
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC14095yn0, "_channelManager");
        AbstractC10379bz0.m10865q(interfaceC9114Io0, "_pushTokenManager");
        AbstractC10379bz0.m10865q(interfaceC9760Un0, "_notificationsManager");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        this.f44981a = c7875pD;
        this.f44982b = interfaceC14095yn0;
        this.f44983c = interfaceC9114Io0;
        this.f44984d = interfaceC9760Un0;
        this.f44985e = interfaceC11491ip0;
    }

    /* renamed from: a */
    public final void m29430a() {
        ((C13654w22) this.f44985e).f59488e.m33467a();
        LV1.m4384h0(new C6498eT(this, null), true);
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        C7791oD c7791oD = (C7791oD) q01;
        AbstractC10379bz0.m10865q(c7791oD, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        if (str.equals("HYDRATE")) {
            JSONArray notificationChannels = c7791oD.getNotificationChannels();
            M91 m91 = (M91) this.f44982b;
            InterfaceC9864Wl0 interfaceC9864Wl0 = m91.f9199a;
            if (notificationChannels != null && notificationChannels.length() != 0) {
                C13243ta1 c13243ta1 = C13243ta1.f57823a;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
                AbstractC10379bz0.m10862n(context);
                c13243ta1.getClass();
                NotificationManager m34658e = C13243ta1.m34658e(context);
                HashSet hashSet = new HashSet();
                int length = notificationChannels.length();
                for (int i = 0; i < length; i++) {
                    try {
                        Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
                        AbstractC10379bz0.m10862n(context2);
                        JSONObject jSONObject = notificationChannels.getJSONObject(i);
                        AbstractC10379bz0.m10864p(jSONObject, "getJSONObject(...)");
                        hashSet.add(m91.m4646a(context2, m34658e, jSONObject));
                    } catch (JSONException e) {
                        PS0.m5635b("Could not create notification channel due to JSON payload error!", e);
                    }
                }
                if (!hashSet.isEmpty()) {
                    List<NotificationChannel> arrayList = new ArrayList<>();
                    try {
                        List<NotificationChannel> notificationChannels2 = m34658e.getNotificationChannels();
                        AbstractC10379bz0.m10864p(notificationChannels2, "getNotificationChannels(...)");
                        arrayList = notificationChannels2;
                    } catch (NullPointerException e2) {
                        PS0.m5640g("Error when trying to delete notification channel: " + e2.getMessage(), null);
                    }
                    Iterator<NotificationChannel> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String id = it.next().getId();
                        AbstractC10379bz0.m10862n(id);
                        if (E12.m1735v0(id, "OS_", false) && !hashSet.contains(id)) {
                            m34658e.deleteNotificationChannel(id);
                        }
                    }
                }
            }
            m29430a();
        }
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: l */
    public final void mo5742l(InterfaceC11002fp0 interfaceC11002fp0, T01 t01) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
        AbstractC10379bz0.m10865q(t01, "args");
        if (t01.f14306b.equals("optedIn") && AbstractC10379bz0.m10859k(t01.f14309e, Boolean.TRUE) && !this.f44984d.mo961j()) {
            LV1.m4384h0(new C6434dT(this, null), true);
        }
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: n */
    public final void mo5743n(InterfaceC11002fp0 interfaceC11002fp0) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
    }

    @Override // p000.InterfaceC11328hp0
    /* renamed from: o */
    public final void mo5744o(InterfaceC11002fp0 interfaceC11002fp0) {
        AbstractC10379bz0.m10865q(interfaceC11002fp0, FirebaseAnalytics.Param.SUBSCRIPTION);
    }

    @Override // p000.InterfaceC10836eo0
    public final void onNotificationPermissionChange(boolean z) {
        m29430a();
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        this.f44981a.m32484e(this);
        InterfaceC9760Un0 interfaceC9760Un0 = this.f44984d;
        interfaceC9760Un0.mo959h(this);
        C13654w22 c13654w22 = (C13654w22) this.f44985e;
        c13654w22.mo2069i(this);
        if (interfaceC9760Un0.mo961j()) {
            InterfaceC9006Go0 m33467a = c13654w22.f59488e.m33467a();
            AbstractC10379bz0.m10863o(m33467a, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            C13817x22 c13817x22 = ((C8697Av1) m33467a).f46786a;
            if (c13817x22.getId().length() != 0 && c13817x22.getStatus() == K22.SUBSCRIBED) {
                return;
            }
            m29430a();
        }
    }
}
