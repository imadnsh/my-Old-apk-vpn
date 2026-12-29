package p000;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class YV0 extends Q01 implements Map, BE0 {
    /* JADX WARN: Multi-variable type inference failed */
    public YV0() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // java.util.Map
    public final void clear() {
        Iterator<String> it = getData().keySet().iterator();
        while (it.hasNext()) {
            m5828E(it.next(), (r4 & 4) != 0 ? "NORMAL" : "HYDRATE", null, false);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        return getData().containsKey(str);
    }

    public boolean containsValue(Object obj) {
        return getData().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        return m5836m(str, null);
    }

    public Set<Map.Entry<String, Object>> getEntries() {
        Set<Map.Entry<String, Object>> entrySet = getData().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if ((obj instanceof Map.Entry) && (!(obj instanceof InterfaceC13687wE0) || (obj instanceof AE0))) {
                arrayList.add(obj);
            }
        }
        return AbstractC8207tz.m34828x1(arrayList);
    }

    public Set<String> getKeys() {
        return getData().keySet();
    }

    public int getSize() {
        return getData().size();
    }

    public Collection<Object> getValues() {
        Collection<Object> values = getData().values();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(values, 10));
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return AbstractC8207tz.m34826v1(arrayList);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getData().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        m5828E(str, (r4 & 4) != 0 ? "NORMAL" : "HYDRATE", obj2, false);
        return obj2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        AbstractC10379bz0.m10865q(map, Constants.MessagePayloadKeys.FROM);
        for (Map.Entry entry : map.entrySet()) {
            m5828E((String) entry.getKey(), (r4 & 4) != 0 ? "NORMAL" : "HYDRATE", entry.getValue(), false);
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "key");
        Object m5836m = m5836m(str, null);
        m5828E(str, (r4 & 4) != 0 ? "NORMAL" : "HYDRATE", null, false);
        return m5836m;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return getValues();
    }

    public /* synthetic */ YV0(Q01 q01, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : q01, (i & 2) != 0 ? null : str);
    }

    public YV0(Q01 q01, String str) {
        super(q01, str);
    }
}
