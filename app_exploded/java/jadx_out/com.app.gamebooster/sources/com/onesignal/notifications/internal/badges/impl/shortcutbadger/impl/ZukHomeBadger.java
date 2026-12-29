package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p000.InterfaceC1186Rl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ZukHomeBadger implements InterfaceC1186Rl {

    /* renamed from: a */
    public final Uri f38483a = Uri.parse("content://com.android.badge/badge");

    @Override // p000.InterfaceC1186Rl
    /* renamed from: a */
    public final List mo6474a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // p000.InterfaceC1186Rl
    /* renamed from: b */
    public final void mo6475b(Context context, ComponentName componentName, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        context.getContentResolver().call(this.f38483a, "setAppBadgeCount", (String) null, bundle);
    }
}
