package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6851R1;
import io.sentry.android.core.AbstractC7035z0;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.C7031x0;
import io.sentry.android.core.SentryAndroidOptions;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.react.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC7323c {

    /* renamed from: a */
    public static final C6926T f49216a = new C6926T("RNSentry.MapConverter");

    /* renamed from: a */
    public static Object m31234a(Object obj) {
        boolean z = obj instanceof List;
        C6926T c6926t = f49216a;
        if (z) {
            WritableArray createArray = Arguments.createArray();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                Object m31234a = m31234a(it.next());
                if (m31234a == null) {
                    createArray.pushNull();
                } else if (m31234a instanceof Boolean) {
                    createArray.pushBoolean(((Boolean) m31234a).booleanValue());
                } else if (m31234a instanceof Double) {
                    createArray.pushDouble(((Double) m31234a).doubleValue());
                } else if (m31234a instanceof Float) {
                    createArray.pushDouble(((Float) m31234a).doubleValue());
                } else if (m31234a instanceof Integer) {
                    createArray.pushInt(((Integer) m31234a).intValue());
                } else if (m31234a instanceof Short) {
                    createArray.pushInt(((Short) m31234a).intValue());
                } else if (m31234a instanceof Byte) {
                    createArray.pushInt(((Byte) m31234a).intValue());
                } else if (m31234a instanceof Long) {
                    createArray.pushDouble(((Long) m31234a).doubleValue());
                } else if (m31234a instanceof BigInteger) {
                    createArray.pushDouble(((BigInteger) m31234a).doubleValue());
                } else if (m31234a instanceof BigDecimal) {
                    createArray.pushDouble(((BigDecimal) m31234a).doubleValue());
                } else if (m31234a instanceof String) {
                    createArray.pushString((String) m31234a);
                } else if (m31234a instanceof ReadableMap) {
                    createArray.pushMap((ReadableMap) m31234a);
                } else if (m31234a instanceof ReadableArray) {
                    createArray.pushArray((ReadableArray) m31234a);
                } else {
                    c6926t.mo30505i(EnumC7361t2.ERROR, AbstractC8323vk.m35201l(m31234a, "Could not convert object: "), new Object[0]);
                }
            }
            return createArray;
        }
        if (!(obj instanceof Map)) {
            if (obj instanceof Byte) {
                return Integer.valueOf(((Byte) obj).byteValue());
            }
            if (obj instanceof Short) {
                return Integer.valueOf(((Short) obj).shortValue());
            }
            if (obj instanceof Float) {
                return Double.valueOf(((Float) obj).floatValue());
            }
            if (obj instanceof Long) {
                return Double.valueOf(((Long) obj).longValue());
            }
            if (obj instanceof BigInteger) {
                return Double.valueOf(((BigInteger) obj).doubleValue());
            }
            if (obj instanceof BigDecimal) {
                return Double.valueOf(((BigDecimal) obj).doubleValue());
            }
            if ((obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Boolean) || obj == null || (obj instanceof String)) {
                return obj;
            }
            c6926t.mo30505i(EnumC7361t2.ERROR, AbstractC8323vk.m35201l(obj, "Supplied serialized value could not be converted."), new Object[0]);
            return null;
        }
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                String str = (String) key;
                Object m31234a2 = m31234a(value);
                if (m31234a2 == null) {
                    createMap.putNull(str);
                } else if (m31234a2 instanceof Boolean) {
                    createMap.putBoolean(str, ((Boolean) m31234a2).booleanValue());
                } else if (m31234a2 instanceof Double) {
                    createMap.putDouble(str, ((Double) m31234a2).doubleValue());
                } else if (m31234a2 instanceof Float) {
                    createMap.putDouble(str, ((Float) m31234a2).doubleValue());
                } else if (m31234a2 instanceof Integer) {
                    createMap.putInt(str, ((Integer) m31234a2).intValue());
                } else if (m31234a2 instanceof Short) {
                    createMap.putInt(str, ((Short) m31234a2).intValue());
                } else if (m31234a2 instanceof Byte) {
                    createMap.putInt(str, ((Byte) m31234a2).intValue());
                } else if (m31234a2 instanceof Long) {
                    createMap.putDouble(str, ((Long) m31234a2).doubleValue());
                } else if (m31234a2 instanceof BigInteger) {
                    createMap.putDouble(str, ((BigInteger) m31234a2).doubleValue());
                } else if (m31234a2 instanceof BigDecimal) {
                    createMap.putDouble(str, ((BigDecimal) m31234a2).doubleValue());
                } else if (m31234a2 instanceof String) {
                    createMap.putString(str, (String) m31234a2);
                } else if (m31234a2 instanceof ReadableArray) {
                    createMap.putArray(str, (ReadableArray) m31234a2);
                } else if (m31234a2 instanceof ReadableMap) {
                    createMap.putMap(str, (ReadableMap) m31234a2);
                } else {
                    c6926t.mo30505i(EnumC7361t2.ERROR, AbstractC8323vk.m35201l(m31234a2, "Could not convert object"), new Object[0]);
                }
            } else {
                c6926t.mo30505i(EnumC7361t2.ERROR, "Only String keys are supported in Map.", key);
            }
        }
        return createMap;
    }

    /* renamed from: b */
    public static void m31235b(Context context, final ReadableMap readableMap, final Activity activity, C7031x0 c7031x0, final ILogger iLogger) {
        final String string = readableMap.hasKey("sdkVersion") ? readableMap.getString("sdkVersion") : null;
        final int i = 0;
        InterfaceC6851R1 interfaceC6851R1 = new InterfaceC6851R1() { // from class: io.sentry.react.m
            /* JADX WARN: Removed duplicated region for block: B:185:0x0541  */
            @Override // io.sentry.InterfaceC6851R1
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void mo30593a(io.sentry.android.core.SentryAndroidOptions r15) {
                /*
                    Method dump skipped, instructions count: 1522
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.C7334m.mo30593a(io.sentry.android.core.SentryAndroidOptions):void");
            }
        };
        final int i2 = 1;
        AbstractC7035z0.m30894b(context, new C7321a(new InterfaceC6851R1() { // from class: io.sentry.react.m
            @Override // io.sentry.InterfaceC6851R1
            /* renamed from: a */
            public final void mo30593a(SentryAndroidOptions sentryAndroidOptions) {
                /*
                    Method dump skipped, instructions count: 1522
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.C7334m.mo30593a(io.sentry.android.core.SentryAndroidOptions):void");
            }
        }, interfaceC6851R1, c7031x0, new C7031x0(2)), new C6926T(1));
    }

    /* renamed from: c */
    public static HashMap m31236c(ReadableMap readableMap) {
        ReadableMap map;
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (readableMap.getType(nextKey) == ReadableType.Map && (map = readableMap.getMap(nextKey)) != null) {
                hashMap.put(nextKey, m31236c(map));
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    public static ArrayList m31237d(ReadableArray readableArray) {
        String string;
        ArrayList arrayList = new ArrayList();
        if (readableArray != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                if (readableArray.getType(i) == ReadableType.String && (string = readableArray.getString(i)) != null) {
                    arrayList.add(string);
                }
            }
        }
        return arrayList;
    }
}
