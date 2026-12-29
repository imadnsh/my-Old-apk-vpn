package p000;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.invertase.firebase.app.NativeRNFBTurboApp;
import java.util.HashMap;

/* renamed from: dw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10698dw1 {
    /* renamed from: a */
    public static HashMap m28949a(FirebaseApp firebaseApp) {
        String name = firebaseApp.getName();
        FirebaseOptions options = firebaseApp.getOptions();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap m34594l = AbstractC13186t92.m34594l("name", name);
        m34594l.put("automaticDataCollectionEnabled", Boolean.valueOf(firebaseApp.isDataCollectionDefaultEnabled()));
        hashMap2.put("apiKey", options.getApiKey());
        hashMap2.put(RemoteConfigConstants.RequestFieldKey.APP_ID, options.getApplicationId());
        hashMap2.put("projectId", options.getProjectId());
        hashMap2.put("databaseURL", options.getDatabaseUrl());
        hashMap2.put("measurementId", options.getGaTrackingId());
        hashMap2.put("messagingSenderId", options.getGcmSenderId());
        hashMap2.put("storageBucket", options.getStorageBucket());
        String str = NativeRNFBTurboApp.authDomains.get(name);
        if (str != null) {
            hashMap2.put("authDomain", str);
        }
        hashMap.put("options", hashMap2);
        hashMap.put("appConfig", m34594l);
        return hashMap;
    }
}
