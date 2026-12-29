package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p000.InterfaceC1186Rl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class OPPOHomeBader implements InterfaceC1186Rl {

    /* renamed from: a */
    public int f38477a = -1;

    @Override // p000.InterfaceC1186Rl
    /* renamed from: a */
    public final List mo6474a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // p000.InterfaceC1186Rl
    /* renamed from: b */
    public final void mo6475b(Context context, ComponentName componentName, int i) {
        if (this.f38477a == i) {
            return;
        }
        this.f38477a = i;
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        context.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
    }
}
