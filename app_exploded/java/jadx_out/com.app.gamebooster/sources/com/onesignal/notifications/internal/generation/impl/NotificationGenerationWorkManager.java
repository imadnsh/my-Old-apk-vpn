package com.onesignal.notifications.internal.generation.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.onesignal.common.AndroidUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C10468ca1;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C8093sJ;
import p000.C9307Mc1;
import p000.EnumC9952Yb1;
import p000.InterfaceC8842Dn0;
import p000.PS0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NotificationGenerationWorkManager implements InterfaceC8842Dn0 {

    /* renamed from: a */
    public static final C5478a f38484a = new C5478a(null);

    /* renamed from: b */
    public static final ConcurrentHashMap f38485b = new ConcurrentHashMap();

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager$NotificationGenerationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NotificationGenerationWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationGenerationWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(workerParameters, "workerParams");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0051  */
        @Override // androidx.work.CoroutineWorker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object doWork(p000.InterfaceC8489yF r19) {
            /*
                Method dump skipped, instructions count: 324
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager.NotificationGenerationWorker.doWork(yF):java.lang.Object");
        }
    }

    /* renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager$a */
    public static final class C5478a {
        public /* synthetic */ C5478a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static EnumC9952Yb1 m25004a(C8093sJ c8093sJ) {
            EnumC9952Yb1 enumC9952Yb1;
            String m34215d = c8093sJ.m34215d("restore_reason");
            int i = 0;
            if (m34215d == null) {
                if (c8093sJ.m34213b("is_restoring", false)) {
                    return EnumC9952Yb1.SHADE_RESTORE;
                }
                return null;
            }
            EnumC9952Yb1[] values = EnumC9952Yb1.values();
            int length = values.length;
            while (true) {
                if (i >= length) {
                    enumC9952Yb1 = null;
                    break;
                }
                enumC9952Yb1 = values[i];
                if (AbstractC10379bz0.m10859k(enumC9952Yb1.name(), m34215d)) {
                    break;
                }
                i++;
            }
            if (enumC9952Yb1 == null) {
                PS0.m5640g("Unknown restore_reason \"" + m34215d + "\", treating it as SHADE_RESTORE", null);
            }
            return enumC9952Yb1 == null ? EnumC9952Yb1.SHADE_RESTORE : enumC9952Yb1;
        }

        /* renamed from: b */
        public static void m25005b(String str) {
            AndroidUtils.f38450a.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            NotificationGenerationWorkManager.f38485b.remove(str);
        }

        private C5478a() {
        }
    }

    /* renamed from: a */
    public final boolean m25003a(Context context, String str, int i, JSONObject jSONObject, long j, EnumC9952Yb1 enumC9952Yb1) {
        AbstractC10379bz0.m10865q(context, "context");
        C10468ca1.f22613a.getClass();
        String m11063a = C10468ca1.m11063a(jSONObject.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, null));
        if (m11063a == null) {
            PS0.m5634a("Notification beginEnqueueingWork with id null", null);
            return false;
        }
        f38484a.getClass();
        AndroidUtils.f38450a.getClass();
        if (!TextUtils.isEmpty(m11063a)) {
            ConcurrentHashMap concurrentHashMap = f38485b;
            if (concurrentHashMap.contains(m11063a)) {
                PS0.m5634a("OSNotificationWorkManager notification with notificationId: " + m11063a + " already queued", null);
                PS0.m5634a("Notification beginEnqueueingWork with id duplicated", null);
                return true;
            }
            concurrentHashMap.put(m11063a, Boolean.TRUE);
        }
        HashMap m34594l = AbstractC13186t92.m34594l("os_notif_id", m11063a);
        m34594l.put("android_notif_id", Integer.valueOf(i));
        m34594l.put("json_payload", String.valueOf(jSONObject));
        m34594l.put("timestamp", Long.valueOf(j));
        m34594l.put("restore_reason", enumC9952Yb1 != null ? enumC9952Yb1.name() : null);
        C8093sJ c8093sJ = new C8093sJ(m34594l);
        C8093sJ.m34212e(c8093sJ);
        C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) new C10647df1(NotificationGenerationWorker.class).m7867h(c8093sJ)).m7862b();
        PS0.m5634a("NotificationWorkManager enqueueing notification work with notificationId: " + str + " and jsonPayload: " + jSONObject, null);
        C9307Mc1.f9437a.m4756a(context).m10458b(str, 2, c10810ef1);
        return true;
    }
}
