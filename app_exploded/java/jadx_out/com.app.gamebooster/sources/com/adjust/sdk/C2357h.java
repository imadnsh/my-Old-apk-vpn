package com.adjust.sdk;

import java.util.ArrayList;
import p000.AbstractC8323vk;

/* renamed from: com.adjust.sdk.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2357h {

    /* renamed from: a */
    public final ActivityHandler f22936a;

    /* renamed from: b */
    public final ArrayList f22937b = new ArrayList();

    /* renamed from: c */
    public int f22938c = 0;

    public C2357h(ActivityHandler activityHandler) {
        this.f22936a = activityHandler;
    }

    /* renamed from: a */
    public final void m11370a(Runnable runnable, String str) {
        if (this.f22938c != 3) {
            runnable.run();
        } else {
            this.f22936a.getAdjustConfig().getLogger().debug(AbstractC8323vk.m35203n("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            this.f22937b.add(runnable);
        }
    }

    /* renamed from: b */
    public final void m11371b(String str, IRunActivityHandler iRunActivityHandler) {
        int i = this.f22938c;
        ActivityHandler activityHandler = this.f22936a;
        if (i != 3) {
            iRunActivityHandler.run(activityHandler);
        } else {
            activityHandler.getAdjustConfig().getLogger().debug(AbstractC8323vk.m35203n("Enqueuing \"", str, "\" action to be executed after first session delay ends"), new Object[0]);
            activityHandler.getAdjustConfig().preLaunchActions.preLaunchActionsArray.add(iRunActivityHandler);
        }
    }
}
