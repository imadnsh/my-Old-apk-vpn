package com.ironsource.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;
import com.ironsource.C3327C4;
import com.ironsource.C5032h8;
import com.ironsource.mediationsdk.logger.IronLog;

/* renamed from: com.ironsource.sdk.controller.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class C5326t {

    /* renamed from: com.ironsource.sdk.controller.t$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AudioManager f37593a;

        public a(AudioManager audioManager) {
            this.f37593a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5326t.m23916a(this.f37593a);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.t$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AudioManager f37594a;

        public b(AudioManager audioManager) {
            this.f37594a = audioManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5326t.m23918b(this.f37594a);
        }
    }

    /* renamed from: a */
    public static void m23915a(Activity activity) {
        C5032h8.f35160a.m21891b(new a((AudioManager) activity.getSystemService("audio")));
    }

    /* renamed from: b */
    public static void m23917b(Activity activity) {
        C5032h8.f35160a.m21891b(new b((AudioManager) activity.getSystemService("audio")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m23916a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus(null);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m23918b(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus(null, 3, 2);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
