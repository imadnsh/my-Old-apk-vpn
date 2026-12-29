package p000;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Oc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9415Oc1 extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f10994e;

    /* renamed from: f */
    public final JavaOnlyMap f10995f;

    public C9415Oc1(ReadableMap readableMap, L41 l41) {
        this.f10994e = l41;
        this.f10995f = JavaOnlyMap.INSTANCE.deepClone(readableMap);
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        return "ObjectAnimatedNode[" + this.f2785d + "]: mConfig: " + this.f10995f;
    }

    /* renamed from: e */
    public final void m5283e(String str, JavaOnlyMap javaOnlyMap) {
        AbstractC10379bz0.m10865q(str, "propKey");
        AbstractC10379bz0.m10865q(javaOnlyMap, "propsMap");
        JavaOnlyMap javaOnlyMap2 = this.f10995f;
        ReadableType type = javaOnlyMap2.getType("value");
        if (type == ReadableType.Map) {
            javaOnlyMap.putMap(str, m5285g(javaOnlyMap2.getMap("value")));
        } else {
            if (type != ReadableType.Array) {
                throw new IllegalArgumentException("Invalid value type for ObjectAnimatedNode");
            }
            javaOnlyMap.putArray(str, m5284f(javaOnlyMap2.getArray("value")));
        }
    }

    /* renamed from: f */
    public final JavaOnlyArray m5284f(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            switch (AbstractC9361Nc1.f10301a[readableArray.getType(i).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i));
                    break;
                case 4:
                    javaOnlyArray.pushString(readableArray.getString(i));
                    break;
                case 5:
                    ReadableMap map = readableArray.getMap(i);
                    if (map == null || !map.hasKey("nodeTag") || map.getType("nodeTag") != ReadableType.Number) {
                        javaOnlyArray.pushMap(m5285g(readableArray.getMap(i)));
                        break;
                    } else {
                        AbstractC0239Dc m4250i = this.f10994e.m4250i(map.getInt("nodeTag"));
                        if (m4250i == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (m4250i instanceof C13766wl2) {
                            C13766wl2 c13766wl2 = (C13766wl2) m4250i;
                            Object mo1429e = c13766wl2.mo1429e();
                            if (mo1429e instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) mo1429e).intValue());
                                break;
                            } else if (mo1429e instanceof String) {
                                javaOnlyArray.pushString((String) mo1429e);
                                break;
                            } else {
                                javaOnlyArray.pushDouble(c13766wl2.m35503f());
                                break;
                            }
                        } else if (m4250i instanceof C0065Az) {
                            javaOnlyArray.pushInt(((C0065Az) m4250i).m402e());
                            break;
                        } else {
                            break;
                        }
                    }
                    break;
                case 6:
                    javaOnlyArray.pushArray(m5284f(readableArray.getArray(i)));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return javaOnlyArray;
    }

    /* renamed from: g */
    public final JavaOnlyMap m5285g(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            switch (AbstractC9361Nc1.f10301a[readableMap.getType(nextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(nextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(nextKey, readableMap.getBoolean(nextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(nextKey, readableMap.getDouble(nextKey));
                    break;
                case 4:
                    javaOnlyMap.putString(nextKey, readableMap.getString(nextKey));
                    break;
                case 5:
                    ReadableMap map = readableMap.getMap(nextKey);
                    if (map == null || !map.hasKey("nodeTag") || map.getType("nodeTag") != ReadableType.Number) {
                        javaOnlyMap.putMap(nextKey, m5285g(map));
                        break;
                    } else {
                        AbstractC0239Dc m4250i = this.f10994e.m4250i(map.getInt("nodeTag"));
                        if (m4250i == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (!(m4250i instanceof C13766wl2)) {
                            if (!(m4250i instanceof C0065Az)) {
                                break;
                            } else {
                                javaOnlyMap.putInt(nextKey, ((C0065Az) m4250i).m402e());
                                break;
                            }
                        } else {
                            C13766wl2 c13766wl2 = (C13766wl2) m4250i;
                            Object mo1429e = c13766wl2.mo1429e();
                            if (!(mo1429e instanceof Integer)) {
                                if (!(mo1429e instanceof String)) {
                                    javaOnlyMap.putDouble(nextKey, c13766wl2.m35503f());
                                    break;
                                } else {
                                    javaOnlyMap.putString(nextKey, (String) mo1429e);
                                    break;
                                }
                            } else {
                                javaOnlyMap.putInt(nextKey, ((Number) mo1429e).intValue());
                                break;
                            }
                        }
                    }
                case 6:
                    javaOnlyMap.putArray(nextKey, m5284f(readableMap.getArray(nextKey)));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return javaOnlyMap;
    }
}
