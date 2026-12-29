package p000;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QO0 implements Map.Entry {

    /* renamed from: a */
    public QO0 f12437a;

    /* renamed from: b */
    public QO0 f12438b;

    /* renamed from: c */
    public QO0 f12439c;

    /* renamed from: d */
    public QO0 f12440d;

    /* renamed from: e */
    public QO0 f12441e;

    /* renamed from: f */
    public final Object f12442f;

    /* renamed from: g */
    public final boolean f12443g;

    /* renamed from: h */
    public Object f12444h;

    /* renamed from: i */
    public int f12445i;

    public QO0(boolean z) {
        this.f12442f = null;
        this.f12443g = z;
        this.f12441e = this;
        this.f12440d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f12442f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f12444h;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12442f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12444h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f12442f;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f12444h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f12443g) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f12444h;
        this.f12444h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f12442f + "=" + this.f12444h;
    }

    public QO0(boolean z, QO0 qo0, Object obj, QO0 qo02, QO0 qo03) {
        this.f12437a = qo0;
        this.f12442f = obj;
        this.f12443g = z;
        this.f12445i = 1;
        this.f12440d = qo02;
        this.f12441e = qo03;
        qo03.f12440d = this;
        qo02.f12441e = this;
    }
}
