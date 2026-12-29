package com.vungle.ads.internal.p022ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.vungle.ads.internal.C6377x0;
import com.vungle.ads.internal.presenter.C6204a;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.ui.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6299a {
    /* renamed from: a */
    public static final String m28409a(Intent intent) {
        C6377x0 c6377x0 = AbstractActivityC6310l.f42642i;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras.getString("request_eventId");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static final String m28412b(Intent intent) {
        C6377x0 c6377x0 = AbstractActivityC6310l.f42642i;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras.getString("request");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m28410a(C6204a c6204a) {
        AbstractActivityC6310l.f42643j = c6204a;
    }

    /* renamed from: a */
    public static void m28411a(C6377x0 c6377x0) {
        AbstractActivityC6310l.f42642i = c6377x0;
    }

    /* renamed from: a */
    public static Intent m28408a(Context context, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "placement");
        Intent intent = new Intent(context, (Class<?>) VungleActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        Bundle bundle = new Bundle();
        bundle.putString("request", str);
        bundle.putString("request_eventId", str2);
        intent.putExtras(bundle);
        return intent;
    }
}
