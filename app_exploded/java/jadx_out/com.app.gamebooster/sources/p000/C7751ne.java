package p000;

import com.margelo.nitro.core.AnyMap;
import com.margelo.nitro.core.AnyValue;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: ne */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7751ne {
    /* renamed from: a */
    public static AnyValue m32776a(Object obj) {
        if (obj == null) {
            return new AnyValue();
        }
        if (obj instanceof Double) {
            return new AnyValue(((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return new AnyValue(((Number) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return new AnyValue(((Number) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return new AnyValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Long) {
            return new AnyValue(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return new AnyValue((String) obj);
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                AnyValue.Companion.getClass();
                arrayList.add(m32776a(obj2));
            }
            return new AnyValue((AnyValue[]) arrayList.toArray(new AnyValue[0]));
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
            for (Object obj3 : iterable) {
                AnyValue.Companion.getClass();
                arrayList2.add(m32776a(obj3));
            }
            return new AnyValue((AnyValue[]) arrayList2.toArray(new AnyValue[0]));
        }
        if (!(obj instanceof Map)) {
            if ((obj instanceof AnyValue) || (obj instanceof AnyMap)) {
                throw new Error(AbstractC9327Mm1.m4810q(obj, "Cannot box AnyValue (", ") twice!"));
            }
            throw new Error(AbstractC9327Mm1.m4810q(obj, "Value \"", "\" cannot be represented as AnyValue!"));
        }
        Map map = (Map) obj;
        ArrayList arrayList3 = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String valueOf = String.valueOf(key);
            AnyValue.Companion.getClass();
            arrayList3.add(new Pair(valueOf, m32776a(value)));
        }
        return new AnyValue((Map<String, AnyValue>) AbstractC10949fW0.m29447t0(arrayList3));
    }
}
