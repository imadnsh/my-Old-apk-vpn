package com.vungle.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6366y extends BroadcastReceiver {

    /* renamed from: a */
    public InterfaceC6365x f42792a;

    /* renamed from: a */
    public final void m28592a(InterfaceC6365x interfaceC6365x) {
        this.f42792a = interfaceC6365x;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        InterfaceC6365x interfaceC6365x;
        if (intent != null) {
            try {
                action = intent.getAction();
            } catch (Exception e) {
                String localizedMessage = e.getLocalizedMessage();
                if (localizedMessage != null) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("RingerModeReceiver", localizedMessage);
                    return;
                }
                return;
            }
        } else {
            action = null;
        }
        if (AbstractC10379bz0.m10859k(action, "android.media.RINGER_MODE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("RingerModeReceiver", "receive ringermode: " + intExtra);
            if (intExtra == 0) {
                InterfaceC6365x interfaceC6365x2 = this.f42792a;
                if (interfaceC6365x2 != null) {
                    interfaceC6365x2.mo28465a(true);
                    return;
                }
                return;
            }
            if (intExtra != 1) {
                if (intExtra == 2 && (interfaceC6365x = this.f42792a) != null) {
                    interfaceC6365x.mo28465a(false);
                    return;
                }
                return;
            }
            InterfaceC6365x interfaceC6365x3 = this.f42792a;
            if (interfaceC6365x3 != null) {
                interfaceC6365x3.mo28465a(true);
            }
        }
    }
}
