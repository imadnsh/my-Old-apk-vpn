package com.lugg.RNCConfig;

import android.content.res.Resources;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000.C11024fw1;
import p000.Uv2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RNCConfigModule extends NativeConfigModuleSpec {
    private final C11024fw1 implementation;

    public RNCConfigModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        C11024fw1 c11024fw1 = new C11024fw1();
        c11024fw1.f45314a = reactApplicationContext;
        this.implementation = c11024fw1;
    }

    @Override // com.lugg.RNCConfig.NativeConfigModuleSpec
    public WritableMap getConfig() {
        Class<?> cls;
        C11024fw1 c11024fw1 = this.implementation;
        c11024fw1.getClass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ReactApplicationContext reactApplicationContext = c11024fw1.f45314a;
        int identifier = reactApplicationContext.getResources().getIdentifier("build_config_package", "string", reactApplicationContext.getPackageName());
        if (identifier != 0) {
            try {
                linkedHashSet.add(reactApplicationContext.getString(identifier));
            } catch (Resources.NotFoundException unused) {
            }
        }
        Package r4 = reactApplicationContext.getApplicationContext().getClass().getPackage();
        if (r4 != null) {
            linkedHashSet.add(r4.getName());
        }
        linkedHashSet.add(reactApplicationContext.getApplicationContext().getPackageName());
        ArrayList arrayList = new ArrayList(linkedHashSet);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                cls = null;
                break;
            }
            try {
                cls = Class.forName(((String) it.next()) + ".BuildConfig");
                break;
            } catch (ClassNotFoundException unused2) {
            }
        }
        if (cls == null) {
            AbstractC6925S.m30769z("ReactNative", "ReactConfig: Could not find BuildConfig class. Tried: " + arrayList + ". If BuildConfig is generated somewhere else, point the library at it with `resValue \"string\", \"build_config_package\", \"<your namespace>\"` in android/app/build.gradle.");
        } else {
            for (Field field : cls.getDeclaredFields()) {
                try {
                    hashMap2.put(field.getName(), field.get(null));
                } catch (IllegalAccessException unused3) {
                    Log.d("ReactNative", "ReactConfig: Could not access BuildConfig field " + field.getName());
                }
            }
        }
        hashMap.put("config", hashMap2);
        return Uv2.m7533w(hashMap);
    }

    @Override // com.lugg.RNCConfig.NativeConfigModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeConfigModuleSpec.NAME;
    }
}
