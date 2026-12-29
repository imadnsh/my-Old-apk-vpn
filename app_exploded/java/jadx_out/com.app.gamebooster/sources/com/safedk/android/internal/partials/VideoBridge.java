package com.safedk.android.internal.partials;

import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class VideoBridge {

    /* renamed from: a */
    private static final String f41101a = "VideoBridge";

    /* renamed from: b */
    private static final String f41102b = "";

    /* renamed from: com.safedk.android.internal.partials.VideoBridge$1 */
    static class RunnableC56571 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ VideoContentListener f41103a;

        RunnableC56571(VideoContentListener videoContentListener) {
            this.f41103a = videoContentListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoBridge.m26781b(this.f41103a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26781b(VideoContentListener videoContentListener) {
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d(f41101a, "fyberOnVideoCompleted triggered ", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25899a("", (String) null, true, "api-event");
            } catch (Throwable th) {
                Logger.m26790e(f41101a, "Exception in fyberOnVideoCompleted", th);
            }
        }
    }
}
