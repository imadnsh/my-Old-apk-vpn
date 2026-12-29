package com.safedk.android.internal.partials;

import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* compiled from: OkHttpSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class OkHttpNetworkBridge {
    public static BufferedSource retrofitExceptionCatchingRequestBody_source(ResponseBody targetInstance) {
        Logger.m26786d("OkHttpNetwork|SafeDK: Partial-Network> Lcom/safedk/android/internal/partials/OkHttpNetworkBridge;->retrofitExceptionCatchingRequestBody_source(Lokhttp3/ResponseBody;)Lokio/BufferedSource;");
        BufferedSource bodySource = targetInstance.getBodySource();
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p()) {
            try {
                int identityHashCode = System.identityHashCode(targetInstance);
                Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source bodyId ", Integer.valueOf(identityHashCode), " retroReq ", NetworkBridge.f41091d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                NetworkBridge.RequestInfo requestInfo = NetworkBridge.f41091d.get(Integer.valueOf(identityHashCode));
                if (requestInfo != null) {
                    BufferedSource m25872a = CreativeInfoManager.m25872a(requestInfo.m26774a(), requestInfo.m26777b(), bodySource, identityHashCode);
                    try {
                        Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source found responseBodyId:", Integer.valueOf(identityHashCode), ", RequestInfo:", requestInfo, ", returning Source: ", m25872a);
                        return m25872a;
                    } catch (Throwable th) {
                        th = th;
                        bodySource = m25872a;
                        Logger.m26788d("SafeDKNetwork", "retrofit|retrofitExceptionCatchingRequestBody_source error ", th.getMessage());
                        return bodySource;
                    }
                }
                return bodySource;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return bodySource;
        }
    }
}
