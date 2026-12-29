package com.applovin.reactnative;

import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class AppLovinMAXUtils {
    public static Map<String, Object> convertReadbleArrayToHashMap(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map = readableArray.getMap(i);
            String string = map.getString("key");
            if (AppLovinSdkUtils.isValidString(string) && map.hasKey("value")) {
                Dynamic dynamic = map.getDynamic("value");
                ReadableType type = map.getType("value");
                if (type == ReadableType.String) {
                    hashMap.put(string, dynamic.asString());
                } else if (type == ReadableType.Number) {
                    hashMap.put(string, Double.valueOf(dynamic.asDouble()));
                } else if (type == ReadableType.Boolean) {
                    hashMap.put(string, Boolean.valueOf(dynamic.asBoolean()));
                } else if (type == ReadableType.Null) {
                    hashMap.put(string, null);
                }
            }
        }
        return hashMap;
    }
}
