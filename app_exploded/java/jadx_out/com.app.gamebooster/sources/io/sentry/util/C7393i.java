package io.sentry.util;

import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7258o1;
import io.sentry.InterfaceC7427z0;
import io.sentry.config.AbstractC7152a;
import io.sentry.vendor.gson.stream.EnumC7412b;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: io.sentry.util.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7393i implements InterfaceC7258o1 {

    /* renamed from: a */
    public final ArrayDeque f49422a;

    public C7393i(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f49422a = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: B */
    public final Object mo30527B(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        ArrayDeque arrayDeque = this.f49422a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        if (iLogger != null) {
            return interfaceC7427z0.mo31009a(this, iLogger);
        }
        arrayDeque.removeLast();
        return value;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: K */
    public final Integer mo30528K() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return Integer.valueOf(((Number) m31296c).intValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: N */
    public final Long mo30529N() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return Long.valueOf(((Number) m31296c).longValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: O */
    public final String mo30530O() {
        return (String) m31296c();
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: P */
    public final HashMap mo30531P(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        if (peek() == EnumC7412b.NULL) {
            if (m31296c() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            beginObject();
            HashMap hashMap = new HashMap();
            if (peek() == EnumC7412b.NAME) {
                while (true) {
                    String nextName = nextName();
                    int size = this.f49422a.size();
                    try {
                        hashMap.put(nextName, interfaceC7427z0.mo31009a(this, iLogger));
                    } catch (Exception e) {
                        iLogger.mo30504f(EnumC7361t2.WARNING, "Failed to deserialize object in map.", e);
                        m31297e(size);
                    }
                    if (peek() != EnumC7412b.BEGIN_OBJECT && peek() != EnumC7412b.NAME) {
                        break;
                    }
                }
            }
            endObject();
            return hashMap;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: Z */
    public final Float mo30532Z() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return Float.valueOf(((Number) m31296c).floatValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void beginArray() {
        ArrayDeque arrayDeque = this.f49422a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, EnumC7412b.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            arrayDeque.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void beginObject() {
        ArrayDeque arrayDeque = this.f49422a;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, EnumC7412b.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            arrayDeque.addLast((Map.Entry) it.next());
        }
    }

    /* renamed from: c */
    public final Object m31296c() {
        try {
            ArrayDeque arrayDeque = this.f49422a;
            Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
            if (entry == null) {
                return null;
            }
            Object value = entry.getValue();
            arrayDeque.removeLast();
            return value;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: c0 */
    public final Object mo30534c0() {
        return m31296c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f49422a.clear();
    }

    /* renamed from: e */
    public final void m31297e(int i) {
        while (true) {
            ArrayDeque arrayDeque = this.f49422a;
            if (arrayDeque.isEmpty() || arrayDeque.size() < i) {
                return;
            } else {
                arrayDeque.removeLast();
            }
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void endArray() {
        ArrayDeque arrayDeque = this.f49422a;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void endObject() {
        ArrayDeque arrayDeque = this.f49422a;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: f0 */
    public final ArrayList mo30536f0(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        if (peek() == EnumC7412b.NULL) {
            if (m31296c() == null) {
                return null;
            }
            throw new IOException("Expected null but was " + peek());
        }
        try {
            beginArray();
            ArrayList arrayList = new ArrayList();
            while (peek() != EnumC7412b.END_ARRAY) {
                int size = this.f49422a.size();
                try {
                    arrayList.add(interfaceC7427z0.mo31009a(this, iLogger));
                } catch (Exception e) {
                    iLogger.mo30504f(EnumC7361t2.WARNING, "Failed to deserialize object in list.", e);
                    m31297e(size);
                }
            }
            endArray();
            return arrayList;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final boolean hasNext() {
        return !this.f49422a.isEmpty();
    }

    @Override // io.sentry.InterfaceC7258o1
    public final double nextDouble() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return ((Number) m31296c).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.InterfaceC7258o1
    public final float nextFloat() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return ((Number) m31296c).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.InterfaceC7258o1
    public final int nextInt() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return ((Number) m31296c).intValue();
        }
        throw new IOException("Expected int");
    }

    @Override // io.sentry.InterfaceC7258o1
    public final long nextLong() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return ((Number) m31296c).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // io.sentry.InterfaceC7258o1
    public final String nextName() {
        Map.Entry entry = (Map.Entry) this.f49422a.peekLast();
        if (entry != null && entry.getKey() != null) {
            return (String) entry.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // io.sentry.InterfaceC7258o1
    public final String nextString() {
        String str = (String) m31296c();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: o */
    public final void mo30540o(ILogger iLogger, AbstractMap abstractMap, String str) {
        int size = this.f49422a.size();
        try {
            abstractMap.put(str, m31296c());
        } catch (Exception e) {
            iLogger.mo30503d(EnumC7361t2.ERROR, e, "Error deserializing unknown key: %s", str);
            m31297e(size);
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final EnumC7412b peek() {
        Map.Entry entry;
        ArrayDeque arrayDeque = this.f49422a;
        if (!arrayDeque.isEmpty() && (entry = (Map.Entry) arrayDeque.peekLast()) != null) {
            if (entry.getKey() != null) {
                return EnumC7412b.NAME;
            }
            Object value = entry.getValue();
            return value instanceof Map ? EnumC7412b.BEGIN_OBJECT : value instanceof List ? EnumC7412b.BEGIN_ARRAY : value instanceof String ? EnumC7412b.STRING : value instanceof Number ? EnumC7412b.NUMBER : value instanceof Boolean ? EnumC7412b.BOOLEAN : value instanceof EnumC7412b ? (EnumC7412b) value : EnumC7412b.END_DOCUMENT;
        }
        return EnumC7412b.END_DOCUMENT;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: r */
    public final TimeZone mo30541r(ILogger iLogger) {
        String str = (String) m31296c();
        if (str != null) {
            return TimeZone.getTimeZone(str);
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void setLenient(boolean z) {
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void skipValue() {
        ArrayDeque arrayDeque = this.f49422a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        arrayDeque.removeLast();
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: v */
    public final Double mo30542v() {
        Object m31296c = m31296c();
        if (m31296c instanceof Number) {
            return Double.valueOf(((Number) m31296c).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: w */
    public final Date mo30543w(ILogger iLogger) {
        String str = (String) m31296c();
        if (str == null) {
            return null;
        }
        try {
            try {
                return AbstractC7152a.m31054x(str);
            } catch (Exception unused) {
                return AbstractC7152a.m31055y(str);
            }
        } catch (Exception e) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error when deserializing millis timestamp format.", e);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: y */
    public final Boolean mo30544y() {
        return (Boolean) m31296c();
    }
}
