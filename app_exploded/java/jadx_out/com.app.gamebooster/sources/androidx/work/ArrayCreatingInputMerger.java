package androidx.work;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8968Fw0;
import p000.C0688KJ;
import p000.C8093sJ;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Landroidx/work/ArrayCreatingInputMerger;", "LFw0;", "<init>", "()V", "work-runtime_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ArrayCreatingInputMerger extends AbstractC8968Fw0 {
    @Override // p000.AbstractC8968Fw0
    /* renamed from: a */
    public final C8093sJ mo2465a(ArrayList arrayList) {
        Object newInstance;
        C0688KJ c0688kj = new C0688KJ(1);
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map unmodifiableMap = Collections.unmodifiableMap(((C8093sJ) it.next()).f56879a);
            AbstractC10379bz0.m10864p(unmodifiableMap, "input.keyValueMap");
            for (Map.Entry entry : unmodifiableMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Class cls = value != null ? value.getClass() : String.class;
                Object obj = hashMap.get(str);
                AbstractC10379bz0.m10864p(str, "key");
                if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    if (cls2.equals(cls)) {
                        AbstractC10379bz0.m10864p(value, "value");
                        int length = Array.getLength(obj);
                        int length2 = Array.getLength(value);
                        Class<?> componentType = obj.getClass().getComponentType();
                        AbstractC10379bz0.m10862n(componentType);
                        Object newInstance2 = Array.newInstance(componentType, length + length2);
                        System.arraycopy(obj, 0, newInstance2, 0, length);
                        System.arraycopy(value, 0, newInstance2, length, length2);
                        AbstractC10379bz0.m10864p(newInstance2, "newArray");
                        value = newInstance2;
                        AbstractC10379bz0.m10864p(value, "if (existingValue == nul…      }\n                }");
                        hashMap.put(str, value);
                    } else {
                        if (!AbstractC10379bz0.m10859k(cls2.getComponentType(), cls)) {
                            throw new IllegalArgumentException();
                        }
                        int length3 = Array.getLength(obj);
                        newInstance = Array.newInstance(cls, length3 + 1);
                        System.arraycopy(obj, 0, newInstance, 0, length3);
                        Array.set(newInstance, length3, value);
                        AbstractC10379bz0.m10864p(newInstance, "newArray");
                        value = newInstance;
                        AbstractC10379bz0.m10864p(value, "if (existingValue == nul…      }\n                }");
                        hashMap.put(str, value);
                    }
                } else if (cls.isArray()) {
                    AbstractC10379bz0.m10864p(value, "if (existingValue == nul…      }\n                }");
                    hashMap.put(str, value);
                } else {
                    newInstance = Array.newInstance(cls, 1);
                    Array.set(newInstance, 0, value);
                    AbstractC10379bz0.m10864p(newInstance, "newArray");
                    value = newInstance;
                    AbstractC10379bz0.m10864p(value, "if (existingValue == nul…      }\n                }");
                    hashMap.put(str, value);
                }
            }
        }
        c0688kj.m4101c(hashMap);
        return c0688kj.m4099a();
    }
}
