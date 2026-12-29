package p000;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.app.gamebooster.BridgeModule;
import com.app.gamebooster.SoftrouterService;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;

/* renamed from: k62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11707k62 extends BroadcastReceiver {

    /* renamed from: b */
    public static final Object f50604b = new Object();

    /* renamed from: c */
    public static String f50605c;

    /* renamed from: d */
    public static C11707k62 f50606d;

    /* renamed from: e */
    public static Promise f50607e;

    /* renamed from: a */
    public final /* synthetic */ int f50608a;

    public /* synthetic */ C11707k62(int i) {
        this.f50608a = i;
    }

    /* renamed from: a */
    public static void m31843a(String str) {
        Promise promise = f50607e;
        if (promise != null) {
            promise.reject(str);
        }
        f50607e = null;
    }

    /* renamed from: b */
    public static void m31844b(WritableMap writableMap) {
        Promise promise = f50607e;
        if (promise != null) {
            promise.resolve(writableMap);
        }
        f50607e = null;
    }

    /* renamed from: c */
    public static IntentSender m31845c(ReactContext reactContext) {
        synchronized (f50604b) {
            try {
                if (f50605c == null) {
                    f50605c = reactContext.getPackageName() + "/" + C11707k62.class.getName() + "_ACTION";
                }
                Context applicationContext = reactContext.getApplicationContext();
                C11707k62 c11707k62 = f50606d;
                if (c11707k62 != null) {
                    applicationContext.unregisterReceiver(c11707k62);
                }
                f50606d = new C11707k62(0);
                if (Build.VERSION.SDK_INT < 34 || applicationContext.getApplicationInfo().targetSdkVersion < 34) {
                    applicationContext.registerReceiver(f50606d, new IntentFilter(f50605c));
                } else {
                    applicationContext.registerReceiver(f50606d, new IntentFilter(f50605c), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Intent intent = new Intent(f50605c);
        intent.setPackage(reactContext.getPackageName());
        intent.setClass(reactContext.getApplicationContext(), C11707k62.class);
        intent.putExtra("receiver_token", f50606d.hashCode());
        return PendingIntent.getBroadcast(reactContext, 0, intent, 1409286144).getIntentSender();
    }

    /* renamed from: d */
    private final void m31846d(Context context, Intent intent) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String schemeSpecificPart;
        String action;
        switch (this.f50608a) {
            case 0:
                synchronized (f50604b) {
                    try {
                        if (f50606d != this) {
                            return;
                        }
                        context.getApplicationContext().unregisterReceiver(f50606d);
                        f50606d = null;
                        if (intent.hasExtra("receiver_token") && intent.getIntExtra("receiver_token", 0) == hashCode()) {
                            ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                            WritableMap createMap = Arguments.createMap();
                            createMap.putBoolean("success", true);
                            if (componentName != null) {
                                createMap.putString("message", componentName.flattenToString());
                            } else {
                                createMap.putString("message", "OK");
                            }
                            m31844b(createMap);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 1:
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(intent, "intent");
                Log.i("ActivityUtils", "In OnReceive appMessageReceiver");
                String action2 = intent.getAction();
                if (action2 != null) {
                    int hashCode = action2.hashCode();
                    if (hashCode == -1538406691) {
                        if (action2.equals("android.intent.action.BATTERY_CHANGED")) {
                            AbstractC1676ZI.f19139d = new C8195tn(intent.getIntExtra("level", -1), intent.getIntExtra("scale", -1), intent.getIntExtra("temperature", -1) / 10.0f);
                            return;
                        }
                        return;
                    } else {
                        if (hashCode == -575187831 && action2.equals("com.app.gamebooster.app_VPN_DISCONNECT")) {
                            int i = SoftrouterService.f26608j;
                            AbstractC13100sh0.m34346X(context);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(intent, "intent");
                Log.i("ActivityUtils", "In OnReceive packageMessageReceiver");
                Uri data = intent.getData();
                if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null || (action = intent.getAction()) == null) {
                    return;
                }
                int hashCode2 = action.hashCode();
                if (hashCode2 == -810471698) {
                    if (action.equals("android.intent.action.PACKAGE_REPLACED")) {
                        Log.d("ActivityUtils", "Package replaced");
                        WritableMap m3125g = AbstractC0492HP.m3125g(context, schemeSpecificPart);
                        if (m3125g == null) {
                            return;
                        }
                        BridgeModule.sendEvent(AbstractC1676ZI.f19137b, "onReplacePackage", m3125g);
                        return;
                    }
                    return;
                }
                if (hashCode2 == 525384130) {
                    if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                        Log.d("ActivityUtils", "Package removed");
                        WritableMap createMap2 = Arguments.createMap();
                        createMap2.putString("package", schemeSpecificPart);
                        createMap2.putBoolean("isReplacing", intent.getBooleanExtra("android.intent.extra.REPLACING", false));
                        BridgeModule.sendEvent(AbstractC1676ZI.f19137b, "onRemovePackage", createMap2);
                        return;
                    }
                    return;
                }
                if (hashCode2 == 1544582882 && action.equals("android.intent.action.PACKAGE_ADDED")) {
                    Log.d("ActivityUtils", "Package added " + intent.getDataString());
                    WritableMap m3125g2 = AbstractC0492HP.m3125g(context, schemeSpecificPart);
                    if (m3125g2 == null) {
                        return;
                    }
                    BridgeModule.sendEvent(AbstractC1676ZI.f19137b, "onAddPackage", m3125g2);
                    return;
                }
                return;
            case 3:
                if (intent != null) {
                    try {
                        if (intent.getExtras() != null && intent.getExtras().getString("state", null) != null) {
                            String string = intent.getExtras().getString("state", "");
                            if (string.contentEquals("WST_STARTED")) {
                                PassiveMeasurementsService.f41289z = true;
                            } else if (string.contentEquals("WST_FINISHED")) {
                                PassiveMeasurementsService.f41289z = false;
                            }
                        }
                        return;
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                        return;
                    }
                }
                return;
            case 4:
                if (!Sw2.m6824I(context)) {
                    EDebug.m27038l("!!! connectivityBroadcastReceiver::onReceive: No Wifi connection");
                    return;
                } else {
                    EDebug.m27038l("!!! connectivityBroadcastReceiver::onReceive: Wifi connected");
                    Fw2.m2467b(context);
                    return;
                }
            case 5:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        Ks2.f8247a = 1;
                        return;
                    } else {
                        if (intExtra == 1) {
                            Ks2.f8247a = 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra2 == 0) {
                        Is2.f6669a = 1;
                        return;
                    } else {
                        if (intExtra2 == 1) {
                            Is2.f6669a = 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                return;
            default:
                C10578dA2 c10578dA2 = C10578dA2.f43205d;
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    c10578dA2.m28789a(true, c10578dA2.f43208c);
                    c10578dA2.f43207b = true;
                    return;
                } else {
                    if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                        c10578dA2.m28789a(false, c10578dA2.f43208c);
                        c10578dA2.f43207b = false;
                        return;
                    }
                    return;
                }
        }
    }
}
