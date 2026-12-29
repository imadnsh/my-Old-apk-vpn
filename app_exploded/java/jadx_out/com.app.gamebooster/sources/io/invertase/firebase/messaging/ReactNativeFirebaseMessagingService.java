package io.invertase.firebase.messaging;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import p000.CT1;
import p000.NA1;
import p000.PA1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ReactNativeFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onDeletedMessages() {
        PA1.f11386m.m5551g(new NA1("messaging_message_deleted", Arguments.createMap()));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageSent(String str) {
        PA1 pa1 = PA1.f11386m;
        WritableMap createMap = Arguments.createMap();
        createMap.putString("messageId", str);
        pa1.m5551g(new NA1("messaging_message_sent", createMap));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        PA1 pa1 = PA1.f11386m;
        WritableMap createMap = Arguments.createMap();
        createMap.putString("token", str);
        pa1.m5551g(new NA1("messaging_token_refresh", createMap));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onSendError(String str, Exception exc) {
        PA1 pa1 = PA1.f11386m;
        WritableMap createMap = Arguments.createMap();
        createMap.putString("messageId", str);
        createMap.putMap("error", CT1.m1192a(exc));
        pa1.m5551g(new NA1("messaging_message_send_error", createMap));
    }
}
