package p000;

import io.sentry.C7176g;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: re0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12928re0 extends LinkedHashMap {

    /* renamed from: a */
    public final /* synthetic */ int f56290a;

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsKey(Object obj) {
        switch (this.f56290a) {
            case 1:
                if (obj instanceof C7176g) {
                    return super.containsKey((C7176g) obj);
                }
                return false;
            default:
                return super.containsKey(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public /* bridge */ boolean containsValue(Object obj) {
        switch (this.f56290a) {
            case 1:
                return false;
            default:
                return super.containsValue(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        switch (this.f56290a) {
            case 1:
                if ((obj instanceof C7176g) && super.get((C7176g) obj) != null) {
                    throw new ClassCastException();
                }
                return null;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        switch (this.f56290a) {
            case 1:
                if (obj instanceof C7176g) {
                    C7176g c7176g = (C7176g) obj;
                    if (obj2 != null) {
                        throw new ClassCastException();
                    }
                    obj2 = null;
                    if (super.getOrDefault(c7176g, null) != null) {
                        throw new ClassCastException();
                    }
                }
                return obj2;
            default:
                return super.getOrDefault(obj, obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.f56290a) {
            case 1:
                return false;
            default:
                return super.remove(obj, obj2);
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.f56290a) {
            case 0:
                if (size() > 4) {
                }
                break;
            case 1:
                if (super.size() > 32) {
                }
                break;
            default:
                if (size() > 50) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12928re0(int i, float f, boolean z, int i2) {
        super(i, f, z);
        this.f56290a = i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        switch (this.f56290a) {
            case 1:
                if ((obj instanceof C7176g) && super.remove((C7176g) obj) != null) {
                    throw new ClassCastException();
                }
                return null;
            default:
                return super.remove(obj);
        }
    }
}
