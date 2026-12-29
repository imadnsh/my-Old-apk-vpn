package p000;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: EN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0287EN implements InterfaceC1540XE {

    /* renamed from: c */
    public static final C0287EN f3316c = new C0287EN(Collections.EMPTY_MAP);

    /* renamed from: a */
    public int f3317a;

    /* renamed from: b */
    public final Map f3318b;

    public C0287EN(Map map) {
        this.f3318b = Collections.unmodifiableMap(map);
    }

    /* renamed from: c */
    public static boolean m1872c(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final C0287EN m1873b(C10251bA2 c10251bA2) {
        byte[] bArr;
        Map map = this.f3318b;
        HashMap hashMap = new HashMap(map);
        List unmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) c10251bA2.f21692b));
        for (int i = 0; i < unmodifiableList.size(); i++) {
            hashMap.remove(unmodifiableList.get(i));
        }
        HashMap hashMap2 = new HashMap((HashMap) c10251bA2.f21691a);
        for (Map.Entry entry : hashMap2.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr2 = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr2, bArr2.length));
            }
        }
        for (Map.Entry entry2 : Collections.unmodifiableMap(hashMap2).entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 instanceof Long) {
                bArr = ByteBuffer.allocate(8).putLong(((Long) value2).longValue()).array();
            } else if (value2 instanceof String) {
                bArr = ((String) value2).getBytes(AbstractC6661gw.f45932c);
            } else {
                if (!(value2 instanceof byte[])) {
                    throw new IllegalArgumentException();
                }
                bArr = (byte[]) value2;
            }
            hashMap.put(str, bArr);
        }
        return m1872c(map, hashMap) ? this : new C0287EN(hashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0287EN.class != obj.getClass()) {
            return false;
        }
        return m1872c(this.f3318b, ((C0287EN) obj).f3318b);
    }

    public final int hashCode() {
        if (this.f3317a == 0) {
            int i = 0;
            for (Map.Entry entry : this.f3318b.entrySet()) {
                i += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.f3317a = i;
        }
        return this.f3317a;
    }
}
