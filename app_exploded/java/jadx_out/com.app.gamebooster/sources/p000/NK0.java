package p000;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NK0 implements InterfaceC9266Lj0 {

    /* renamed from: b */
    public final Map f10063b;

    /* renamed from: c */
    public volatile Map f10064c;

    public NK0(Map map) {
        this.f10063b = Collections.unmodifiableMap(map);
    }

    @Override // p000.InterfaceC9266Lj0
    /* renamed from: a */
    public final Map mo4473a() {
        if (this.f10064c == null) {
            synchronized (this) {
                try {
                    if (this.f10064c == null) {
                        this.f10064c = Collections.unmodifiableMap(m4931b());
                    }
                } finally {
                }
            }
        }
        return this.f10064c;
    }

    /* renamed from: b */
    public final HashMap m4931b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f10063b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = ((MK0) list.get(i)).f9288a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put((String) entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof NK0) {
            return this.f10063b.equals(((NK0) obj).f10063b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10063b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f10063b + '}';
    }
}
