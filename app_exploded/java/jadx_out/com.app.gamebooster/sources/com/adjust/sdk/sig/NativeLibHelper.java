package com.adjust.sdk.sig;

import android.content.Context;
import android.util.Log;
import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NativeLibHelper {
    static {
        try {
            System.loadLibrary("signer");
        } catch (UnsatisfiedLinkError e) {
            Log.e("NativeLibHelper", "Signer Library could not be loaded: " + e.getMessage());
        }
    }

    private final native void nOnResume();

    private final native byte[] nSign(Context context, Object obj, byte[] bArr, int i);

    /* renamed from: a */
    public final byte[] m11384a(Context context, LinkedHashMap linkedHashMap, byte[] bArr, int i) {
        return nSign(context, linkedHashMap, bArr, i);
    }

    /* renamed from: a */
    public final void m11383a() {
        nOnResume();
    }
}
