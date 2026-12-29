package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2739r2;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class FullscreenAdService extends Service {
    public static final String DATA_KEY_RAW_FULL_AD_RESPONSE = "raw_full_ad_response";
    private static final String TAG = "FullscreenAdService";

    /* renamed from: com.applovin.impl.adview.activity.FullscreenAdService$b */
    public static class HandlerC2510b extends Handler {
        private HandlerC2510b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                C2739r2 c2739r2 = AppLovinFullscreenActivity.parentInterstitialWrapper;
                if (c2739r2 == null) {
                    if (!AbstractC2817t7.m15182a(1.0d)) {
                        super.handleMessage(message);
                        return;
                    } else {
                        throw new RuntimeException("parentWrapper is null for " + message.what);
                    }
                }
                AbstractC2770b m13973f = c2739r2.m13973f();
                int i = message.what;
                EnumC2511c enumC2511c = EnumC2511c.AD;
                if (i == enumC2511c.m11715b()) {
                    Bundle bundle = new Bundle();
                    bundle.putString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE, m13973f.getRawFullResponse());
                    Message obtain = Message.obtain((Handler) null, enumC2511c.m11715b());
                    obtain.setData(bundle);
                    try {
                        message.replyTo.send(obtain);
                        return;
                    } catch (RemoteException e) {
                        C2803p.m15043c(FullscreenAdService.TAG, "Failed to respond to Fullscreen Activity in another process with ad", e);
                        return;
                    }
                }
                if (message.what == EnumC2511c.AD_DISPLAYED.m11715b()) {
                    AbstractC2850x2.m15559a(c2739r2.m13971c(), m13973f);
                    return;
                }
                if (message.what == EnumC2511c.AD_CLICKED.m11715b()) {
                    AbstractC2850x2.m15558a(c2739r2.m13970b(), m13973f);
                    return;
                }
                if (message.what == EnumC2511c.AD_VIDEO_STARTED.m11715b()) {
                    AbstractC2850x2.m15563a(c2739r2.m13972d(), m13973f);
                    return;
                }
                if (message.what == EnumC2511c.AD_VIDEO_ENDED.m11715b()) {
                    Bundle data = message.getData();
                    AbstractC2850x2.m15564a(c2739r2.m13972d(), m13973f, data.getDouble("percent_viewed"), data.getBoolean("fully_watched"));
                    return;
                }
                if (message.what == EnumC2511c.AD_HIDDEN.m11715b()) {
                    AbstractC2850x2.m15590b(c2739r2.m13971c(), m13973f);
                } else {
                    super.handleMessage(message);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.FullscreenAdService$c */
    public enum EnumC2511c {
        AD(0),
        AD_DISPLAYED(1),
        AD_CLICKED(2),
        AD_VIDEO_STARTED(3),
        AD_VIDEO_ENDED(4),
        AD_HIDDEN(5);


        /* renamed from: a */
        private final int f23257a;

        EnumC2511c(int i) {
            this.f23257a = i;
        }

        /* renamed from: b */
        public int m11715b() {
            return this.f23257a;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new Messenger(new HandlerC2510b()).getBinder();
    }
}
