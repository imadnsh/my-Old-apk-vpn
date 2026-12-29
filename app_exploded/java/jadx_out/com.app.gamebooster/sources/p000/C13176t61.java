package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.safedk.android.analytics.events.RedirectEvent;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: t61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13176t61 implements ConfigUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ String f57546a;

    public C13176t61(String str) {
        this.f57546a = str;
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onError(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        PA1 pa1 = PA1.f11386m;
        WritableMap createMap = Arguments.createMap();
        createMap.putString("resultType", "error");
        createMap.putString("appName", this.f57546a);
        int i = AbstractC13339u61.f58201a[firebaseRemoteConfigException.getCode().ordinal()];
        if (i == 1) {
            createMap.putString(BackendInternalErrorDeserializer.CODE, "config_update_stream_error");
        } else if (i == 2) {
            createMap.putString(BackendInternalErrorDeserializer.CODE, "config_update_message_invalid");
        } else if (i == 3) {
            createMap.putString(BackendInternalErrorDeserializer.CODE, "config_update_not_fetched");
        } else if (i == 4) {
            createMap.putString(BackendInternalErrorDeserializer.CODE, "config_update_unavailable");
        } else if (i != 5) {
            createMap.putString(BackendInternalErrorDeserializer.CODE, RedirectEvent.f40731i);
        } else {
            createMap.putString(BackendInternalErrorDeserializer.CODE, "unknown");
        }
        createMap.putString("message", firebaseRemoteConfigException.getMessage());
        createMap.putString("nativeErrorMessage", firebaseRemoteConfigException.getMessage());
        pa1.m5551g(new NA1(createMap));
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onUpdate(ConfigUpdate configUpdate) {
        PA1 pa1 = PA1.f11386m;
        ArrayList arrayList = new ArrayList(configUpdate.getUpdatedKeys());
        HashMap hashMap = new HashMap();
        hashMap.put("appName", this.f57546a);
        hashMap.put("resultType", "success");
        hashMap.put("updatedKeys", arrayList);
        pa1.m5551g(new NA1(Arguments.makeNativeMap(hashMap)));
    }
}
