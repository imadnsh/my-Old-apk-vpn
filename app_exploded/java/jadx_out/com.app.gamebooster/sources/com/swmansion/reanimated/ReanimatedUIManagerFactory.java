package com.swmansion.reanimated;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ReanimatedUIManager;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.reanimated.layoutReanimation.ReanimatedNativeHierarchyManager;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.util.List;
import p000.C10820ei2;
import p000.C13849xD1;
import p000.ComponentCallbacks2C10185ao2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ReanimatedUIManagerFactory {
    public static UIManagerModule create(ReactApplicationContext reactApplicationContext, List<ViewManager> list, int i) {
        ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2 = new ComponentCallbacks2C10185ao2(list);
        ReanimatedUIManager reanimatedUIManager = new ReanimatedUIManager(reactApplicationContext, list, i);
        C13849xD1 c13849xD1 = new C13849xD1(reactApplicationContext, componentCallbacks2C10185ao2, new C10820ei2(reactApplicationContext, new ReanimatedNativeHierarchyManager(componentCallbacks2C10185ao2, reactApplicationContext), i), reanimatedUIManager.getEventDispatcher());
        Class superclass = ReanimatedUIManager.class.getSuperclass();
        if (superclass == null) {
            AbstractC6925S.m30751h("reanimated", "unable to resolve super class of ReanimatedUIManager");
            return reanimatedUIManager;
        }
        try {
            Field declaredField = superclass.getDeclaredField("mUIImplementation");
            declaredField.setAccessible(true);
            try {
                Field declaredField2 = Field.class.getDeclaredField("accessFlags");
                declaredField2.setAccessible(true);
                declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            } catch (IllegalAccessException | NoSuchFieldException e) {
                e.printStackTrace();
            }
            declaredField.set(reanimatedUIManager, c13849xD1);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            e2.printStackTrace();
        }
        return reanimatedUIManager;
    }
}
