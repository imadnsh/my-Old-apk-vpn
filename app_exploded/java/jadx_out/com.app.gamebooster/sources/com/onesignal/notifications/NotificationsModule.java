package com.onesignal.notifications;

import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import p000.C0854Ml;
import p000.C10003Za1;
import p000.C10305ba1;
import p000.C10308bb1;
import p000.C10471cb1;
import p000.C10491ci0;
import p000.C10638dc1;
import p000.C11127gc1;
import p000.C11535j32;
import p000.C12268nc1;
import p000.C12433oc1;
import p000.C12594pb1;
import p000.C12754qa1;
import p000.C12920rb1;
import p000.C13569va1;
import p000.C6566fT;
import p000.C8967Fv1;
import p000.C9301Ma1;
import p000.C9844Wb1;
import p000.CD1;
import p000.InterfaceC10026Zl0;
import p000.InterfaceC10839ep0;
import p000.InterfaceC11654jp0;
import p000.InterfaceC12466on0;
import p000.InterfaceC13444un0;
import p000.InterfaceC13607vn0;
import p000.InterfaceC13933xn0;
import p000.InterfaceC14095yn0;
import p000.InterfaceC8680An0;
import p000.InterfaceC8734Bn0;
import p000.InterfaceC8788Cn0;
import p000.InterfaceC8842Dn0;
import p000.InterfaceC8898Eo0;
import p000.InterfaceC8950Fn0;
import p000.InterfaceC8952Fo0;
import p000.InterfaceC9058Hn0;
import p000.InterfaceC9112In0;
import p000.InterfaceC9114Io0;
import p000.InterfaceC9166Jn0;
import p000.InterfaceC9274Ln0;
import p000.InterfaceC9328Mn0;
import p000.InterfaceC9490Pn0;
import p000.InterfaceC9544Qn0;
import p000.InterfaceC9598Rn0;
import p000.InterfaceC9600Ro0;
import p000.InterfaceC9652Sn0;
import p000.InterfaceC9654So0;
import p000.InterfaceC9756Ul0;
import p000.InterfaceC9760Un0;
import p000.K91;
import p000.L91;
import p000.M91;
import p000.SQ1;
import p000.Z91;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/onesignal/notifications/NotificationsModule;", "Lon0;", "<init>", "()V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NotificationsModule implements InterfaceC12466on0 {
    @Override // p000.InterfaceC12466on0
    /* renamed from: a */
    public final void mo24988a(SQ1 sq1) {
        sq1.m6710b(K91.class).f44974a.add(InterfaceC13607vn0.class);
        sq1.m6710b(NotificationRestoreWorkManager.class).f44974a.add(InterfaceC9598Rn0.class);
        sq1.m6710b(C12594pb1.class).f44974a.add(InterfaceC9328Mn0.class);
        sq1.m6710b(C0854Ml.class).f44974a.add(InterfaceC10026Zl0.class);
        sq1.m6710b(C12920rb1.class).f44974a.add(InterfaceC9490Pn0.class);
        sq1.m6710b(NotificationGenerationWorkManager.class).f44974a.add(InterfaceC8842Dn0.class);
        sq1.m6710b(L91.class).f44974a.add(InterfaceC13933xn0.class);
        sq1.m6710b(M91.class).f44974a.add(InterfaceC14095yn0.class);
        sq1.m6710b(C9301Ma1.class).f44974a.add(InterfaceC9058Hn0.class);
        sq1.m6710b(C10305ba1.class).f44974a.add(InterfaceC8734Bn0.class);
        sq1.m6710b(C11535j32.class).f44974a.add(InterfaceC11654jp0.class);
        sq1.m6710b(Z91.class).f44974a.add(InterfaceC8680An0.class);
        sq1.m6710b(C12754qa1.class).f44974a.add(InterfaceC8788Cn0.class);
        sq1.m6710b(C9844Wb1.class).f44974a.add(InterfaceC9544Qn0.class);
        sq1.m6710b(C10638dc1.class).f44974a.add(InterfaceC9652Sn0.class);
        sq1.m6710b(C10003Za1.class).f44974a.add(InterfaceC9112In0.class);
        sq1.m6710b(C10308bb1.class).f44974a.add(InterfaceC9166Jn0.class);
        sq1.m6710b(C10471cb1.class).f44974a.add(InterfaceC9274Ln0.class);
        LinkedHashSet linkedHashSet = sq1.m6710b(C13569va1.class).f44974a;
        linkedHashSet.add(InterfaceC8950Fn0.class);
        linkedHashSet.add(InterfaceC13444un0.class);
        sq1.m6709a(C12268nc1.f53346i).f44974a.add(InterfaceC9756Ul0.class);
        LinkedHashSet linkedHashSet2 = sq1.m6709a(C12433oc1.f54100i).f44974a;
        linkedHashSet2.add(InterfaceC8898Eo0.class);
        linkedHashSet2.add(InterfaceC8952Fo0.class);
        sq1.m6710b(C10491ci0.class).f44974a.add(C10491ci0.class);
        sq1.m6710b(C8967Fv1.class).f44974a.add(InterfaceC9114Io0.class);
        sq1.m6710b(ReceiveReceiptWorkManager.class).f44974a.add(InterfaceC9654So0.class);
        sq1.m6710b(CD1.class).f44974a.add(InterfaceC9600Ro0.class);
        sq1.m6710b(C6566fT.class).f44974a.add(InterfaceC10839ep0.class);
        sq1.m6710b(C11127gc1.class).f44974a.add(InterfaceC9760Un0.class);
    }
}
