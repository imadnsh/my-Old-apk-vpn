package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Signer implements ISigner {
    public static final C2460t2 Companion = new C2460t2();
    public static final String EXCEPTION_MSG_SDK4 = "This version of Adjust Signature is not compatible with Adjust SDK v4. Please upgrade to SDK v5.";

    /* renamed from: c */
    public static boolean f22951c;

    /* renamed from: a */
    public final NativeLibHelper f22952a = new NativeLibHelper();

    /* renamed from: b */
    public final C2459t1 f22953b = new C2459t1();

    @Override // com.adjust.sdk.sig.ISigner
    public synchronized void onResume() {
        try {
            if (f22951c) {
                throw new IllegalStateException("sign: Library received error, it has locked down");
            }
            this.f22952a.m11383a();
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "sign: Incorrect library state";
            }
            Log.e("Signer", message);
        } catch (Exception e2) {
            Log.e("Signer", "sign: Unhandled exception: " + e2.getMessage());
        }
    }

    @Override // com.adjust.sdk.sig.ISigner
    public void sign(Context context, Map<String, String> map, String str, String str2) {
        Log.e("Signer", EXCEPTION_MSG_SDK4);
        throw new UnsupportedOperationException(EXCEPTION_MSG_SDK4);
    }

    @Override // com.adjust.sdk.sig.ISigner
    public synchronized void sign(Context context, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        try {
            try {
                try {
                    try {
                        if (f22951c) {
                            throw new IllegalStateException("sign: Library received error, it has locked down");
                        }
                        if (context != null) {
                            C2459t1 c2459t1 = this.f22953b;
                            NativeLibHelper nativeLibHelper = this.f22952a;
                            if (map == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            if (map2 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            if (map3 != null) {
                                new C2464u2(context, c2459t1, nativeLibHelper, map, map2, AbstractC2418k3.m11407a(map3)).m11426a();
                                return;
                            }
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    } catch (Exception e) {
                        Log.e("Signer", "sign: Unhandled exception: " + e.getMessage());
                    }
                } catch (C2372b2 e2) {
                    f22951c = true;
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "sign: Library received error, it has locked down";
                    }
                    Log.e("Signer", message);
                }
            } catch (IllegalStateException e3) {
                String message2 = e3.getMessage();
                if (message2 == null) {
                    message2 = "sign: Incorrect library state";
                }
                Log.e("Signer", message2);
            }
        } catch (IllegalArgumentException e4) {
            String message3 = e4.getMessage();
            if (message3 == null) {
                message3 = "sign: Required parameter is null";
            }
            Log.e("Signer", message3);
        }
    }
}
