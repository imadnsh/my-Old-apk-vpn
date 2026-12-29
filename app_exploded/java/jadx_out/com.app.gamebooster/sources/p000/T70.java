package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T70 implements ReadableMap {

    /* renamed from: a */
    public final ReadableMap f14439a;

    /* renamed from: b */
    public final ArrayList f14440b;

    /* renamed from: c */
    public final R70 f14441c;

    public T70(ReadableMap readableMap, ArrayList arrayList) {
        this.f14439a = readableMap;
        this.f14440b = arrayList;
        this.f14441c = new R70(readableMap.getEntryIterator(), new S70(this, 1));
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableArray getArray(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getArray(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean getBoolean(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getBoolean(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final double getDouble(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getDouble(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final Dynamic getDynamic(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getDynamic(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final Iterator getEntryIterator() {
        return this.f14441c;
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final int getInt(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getInt(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final long getLong(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getLong(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableMap getMap(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getMap(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final String getString(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getString(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableType getType(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.getType(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean hasKey(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.hasKey(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final boolean isNull(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return this.f14439a.isNull(str);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final ReadableMapKeySetIterator keySetIterator() {
        return new C7473jU(this.f14439a.keySetIterator(), new S70(this, 0));
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public final HashMap toHashMap() {
        return this.f14439a.toHashMap();
    }
}
