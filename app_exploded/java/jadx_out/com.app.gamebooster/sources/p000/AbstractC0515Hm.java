package p000;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Hm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0515Hm implements InterfaceC12047mB1 {
    @Override // p000.InterfaceC12047mB1
    @InterfaceC7607lR
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        throw new UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
    }

    @Override // p000.InterfaceC12047mB1
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        List<ModuleSpec> viewManagers = getViewManagers(reactApplicationContext);
        List<ModuleSpec> list = viewManagers;
        if (list == null || list.isEmpty()) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ModuleSpec> it = viewManagers.iterator();
        while (it.hasNext()) {
            Object obj = it.next().provider().get();
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<*, *>");
            arrayList.add((ViewManager) obj);
        }
        return arrayList;
    }

    public abstract NativeModule getModule(String str, ReactApplicationContext reactApplicationContext);

    public final Iterable<ModuleHolder> getNativeModuleIterator$ReactAndroid_release(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return new C0378Fm(getReactModuleInfoProvider().mo1277a().entrySet().iterator(), this, reactApplicationContext);
    }

    public abstract InterfaceC14003yA1 getReactModuleInfoProvider();

    public List<ModuleSpec> getViewManagers(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return C12994s00.f56619a;
    }
}
