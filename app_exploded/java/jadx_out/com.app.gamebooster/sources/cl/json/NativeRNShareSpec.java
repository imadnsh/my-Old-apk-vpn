package cl.json;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NativeRNShareSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNShare";

    public NativeRNShareSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @InterfaceC7539kV
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public abstract Map<String, Object> getTypedExportedConstants();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isBase64File(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isPackageInstalled(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void open(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void shareSingle(ReadableMap readableMap, Promise promise);
}
