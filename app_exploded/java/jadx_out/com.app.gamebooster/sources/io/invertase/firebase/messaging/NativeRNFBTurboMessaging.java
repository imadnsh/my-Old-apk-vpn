package io.invertase.firebase.messaging;

import android.app.Activity;
import android.content.Intent;
import com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import io.sentry.android.core.AbstractC6925S;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.C13992y62;
import p000.C1930b6;
import p000.C9568Qz0;
import p000.C9571Ra1;
import p000.C9701Tk1;
import p000.CallableC13502v61;
import p000.CallableC13665w61;
import p000.CallableC7767nr;
import p000.CallableC7919pt;
import p000.K71;
import p000.NA1;
import p000.PA1;
import p000.Q71;
import p000.RA1;
import p000.T41;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class NativeRNFBTurboMessaging extends NativeRNFBTurboMessagingSpec implements ActivityEventListener {
    private static final String TAG = "Messaging";
    private final C13992y62 executorService;
    ReadableMap initialNotification;
    private final HashMap<String, Boolean> initialNotificationMap;

    public NativeRNFBTurboMessaging(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.initialNotification = null;
        this.initialNotificationMap = new HashMap<>();
        this.executorService = new C13992y62(NativeRNFBTurboMessagingSpec.NAME);
        reactApplicationContext.addActivityEventListener(this);
    }

    private ExecutorService getExecutor() {
        return this.executorService.m35983a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$deleteToken$8(FirebaseMessaging firebaseMessaging) throws Exception {
        Tasks.await(firebaseMessaging.deleteToken());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$deleteToken$9(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getToken$6(FirebaseMessaging firebaseMessaging) throws Exception {
        return (String) Tasks.await(firebaseMessaging.getToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getToken$7(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$hasPermission$10() throws Exception {
        return Boolean.valueOf(new C9571Ra1(getReactApplicationContext()).f13220b.areNotificationsEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hasPermission$11(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Integer.valueOf(((Boolean) task.getResult()).booleanValue() ? 1 : 0));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isNotificationDelegationEnabled$2() throws Exception {
        return Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$isNotificationDelegationEnabled$3(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$sendMessage$12(ReadableMap readableMap) throws Exception {
        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
        RemoteMessage.Builder builder = new RemoteMessage.Builder(readableMap.getString("to"));
        if (readableMap.hasKey("ttl")) {
            builder.setTtl(readableMap.getInt("ttl"));
        }
        if (readableMap.hasKey("messageId")) {
            builder.setMessageId(readableMap.getString("messageId"));
        }
        if (readableMap.hasKey("messageType")) {
            builder.setMessageType(readableMap.getString("messageType"));
        }
        if (readableMap.hasKey("collapseKey")) {
            builder.setCollapseKey(readableMap.getString("collapseKey"));
        }
        if (readableMap.hasKey("data")) {
            ReadableMap map = readableMap.getMap("data");
            ReadableMapKeySetIterator keySetIterator = map.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                builder.addData(nextKey, map.getString(nextKey));
            }
        }
        firebaseMessaging.send(builder.build());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendMessage$13(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$setAutoInitEnabled$0(boolean z) throws Exception {
        FirebaseMessaging.getInstance().setAutoInitEnabled(z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAutoInitEnabled$1(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().isAutoInitEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$setDeliveryMetricsExportToBigQuery$16(boolean z) throws Exception {
        FirebaseMessaging.getInstance().setDeliveryMetricsExportToBigQuery(z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDeliveryMetricsExportToBigQuery$17(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().deliveryMetricsExportToBigQueryEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$setNotificationDelegationEnabled$4(boolean z) throws Exception {
        FirebaseMessaging.getInstance().setNotificationDelegationEnabled(z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setNotificationDelegationEnabled$5(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$subscribeToTopic$14(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$unsubscribeFromTopic$15(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    private WritableMap popRemoteMessageMapFromMessagingStore(String str) {
        if (K71.f7668d == null) {
            K71 k71 = new K71(25, false);
            k71.f7670b = new C9701Tk1(2);
            K71.f7668d = k71;
        }
        C9701Tk1 c9701Tk1 = (C9701Tk1) K71.f7668d.f7670b;
        c9701Tk1.getClass();
        WritableMap writableMap = null;
        String string = T41.f14373c.m6924q().getString(str, null);
        if (string != null) {
            try {
                writableMap = AbstractC10379bz0.m10833P(new JSONObject(string));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        c9701Tk1.m7091b(str);
        return writableMap;
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void completeNotificationProcessing() {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void deleteToken(String str, String str2, Promise promise) {
        Tasks.call(getExecutor(), new CallableC13502v61((FirebaseMessaging) FirebaseApp.getInstance(str).get(FirebaseMessaging.class), 0)).addOnCompleteListener(new C1930b6(14, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getAPNSToken(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getDidOpenSettingsForNotification(Promise promise) {
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getInitialNotification(Promise promise) {
        ReadableMap readableMap = this.initialNotification;
        if (readableMap != null) {
            promise.resolve(readableMap);
            this.initialNotification = null;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent != null && intent.getExtras() != null) {
                String string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID);
                if (string == null) {
                    string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID_SERVER);
                }
                if (string != null && this.initialNotificationMap.get(string) == null) {
                    RemoteMessage remoteMessage = (RemoteMessage) ((C9568Qz0) ReactNativeFirebaseMessagingReceiver.f47335a.f12243a).m6143m(string);
                    WritableMap popRemoteMessageMapFromMessagingStore = remoteMessage == null ? popRemoteMessageMapFromMessagingStore(string) : RA1.m6259a(remoteMessage);
                    if (popRemoteMessageMapFromMessagingStore != null) {
                        promise.resolve(popRemoteMessageMapFromMessagingStore);
                        this.initialNotificationMap.put(string, Boolean.TRUE);
                        return;
                    }
                }
            }
        } else {
            AbstractC6925S.m30769z(TAG, "Attempt to call getInitialNotification failed. The current activity is not ready, try calling the method later in the React lifecycle.");
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getIsHeadless(Promise promise) {
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getToken(String str, String str2, Promise promise) {
        Tasks.call(getExecutor(), new CallableC13502v61((FirebaseMessaging) FirebaseApp.getInstance(str).get(FirebaseMessaging.class), 1)).addOnCompleteListener(new C1930b6(17, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("isAutoInitEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().isAutoInitEnabled()));
        hashMap.put("isDeliveryMetricsExportToBigQueryEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().deliveryMetricsExportToBigQueryEnabled()));
        hashMap.put("isNotificationDelegationEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled()));
        return hashMap;
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void hasPermission(Promise promise) {
        Tasks.call(getExecutor(), new CallableC7767nr(this, 6)).addOnCompleteListener(new C1930b6(21, promise));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        this.executorService.m35987f();
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void isNotificationDelegationEnabled(Promise promise) {
        Tasks.call(getExecutor(), new CallableC7919pt(1)).addOnCompleteListener(new C1930b6(19, promise));
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID);
        if (string == null) {
            string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID_SERVER);
        }
        if (string != null) {
            Q71 q71 = ReactNativeFirebaseMessagingReceiver.f47335a;
            RemoteMessage remoteMessage = (RemoteMessage) ((C9568Qz0) q71.f12243a).m6143m(string);
            WritableMap popRemoteMessageMapFromMessagingStore = remoteMessage == null ? popRemoteMessageMapFromMessagingStore(string) : RA1.m6259a(remoteMessage);
            if (popRemoteMessageMapFromMessagingStore != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.merge(popRemoteMessageMapFromMessagingStore);
                this.initialNotification = writableNativeMap;
                C9568Qz0 c9568Qz0 = (C9568Qz0) q71.f12243a;
                synchronized (c9568Qz0.f12837a) {
                    ((HashMap) c9568Qz0.f12838b).remove(string);
                }
                PA1.f11386m.m5551g(new NA1("messaging_notification_opened", popRemoteMessageMapFromMessagingStore));
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void registerForRemoteNotifications(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void requestPermission(ReadableMap readableMap, Promise promise) {
        promise.resolve(1);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void sendMessage(ReadableMap readableMap, Promise promise) {
        Tasks.call(getExecutor(), new CallableC7767nr(readableMap, 5)).addOnCompleteListener(new C1930b6(18, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setAPNSToken(String str, String str2, Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setAutoInitEnabled(boolean z, Promise promise) {
        Tasks.call(getExecutor(), new CallableC13665w61(z, 1)).addOnCompleteListener(new C1930b6(16, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setDeliveryMetricsExportToBigQuery(boolean z, Promise promise) {
        Tasks.call(getExecutor(), new CallableC13665w61(z, 0)).addOnCompleteListener(new C1930b6(15, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setNotificationDelegationEnabled(boolean z, Promise promise) {
        Tasks.call(getExecutor(), new CallableC13665w61(z, 2)).addOnCompleteListener(new C1930b6(20, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void signalBackgroundMessageHandlerSet() {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void subscribeToTopic(String str, Promise promise) {
        FirebaseMessaging.getInstance().subscribeToTopic(str).addOnCompleteListener(new C1930b6(22, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void unregisterForRemoteNotifications(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void unsubscribeFromTopic(String str, Promise promise) {
        FirebaseMessaging.getInstance().unsubscribeFromTopic(str).addOnCompleteListener(new C1930b6(13, promise));
    }
}
