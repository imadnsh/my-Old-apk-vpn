package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.vendor.gson.stream.C7411a;
import io.sentry.vendor.gson.stream.EnumC7412b;
import java.io.Reader;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import p000.C8585zg;

/* renamed from: io.sentry.L0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6827L0 implements InterfaceC7258o1 {

    /* renamed from: a */
    public final C7411a f47471a;

    /* renamed from: b */
    public final ArrayDeque f47472b = new ArrayDeque();

    /* renamed from: c */
    public int f47473c = 0;

    public C6827L0(Reader reader) {
        this.f47471a = new C7411a(reader);
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: B */
    public final Object mo30527B(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return interfaceC7427z0.mo31009a(this, iLogger);
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: K */
    public final Integer mo30528K() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return Integer.valueOf(nextInt());
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: N */
    public final Long mo30529N() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return Long.valueOf(nextLong());
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: O */
    public final String mo30530O() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return nextString();
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: P */
    public final HashMap mo30531P(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        boolean z;
        C7411a c7411a = this.f47471a;
        if (c7411a.peek() == EnumC7412b.NULL) {
            m30538h();
            return null;
        }
        beginObject();
        HashMap hashMap = new HashMap();
        if (c7411a.hasNext()) {
            while (true) {
                String nextName = c7411a.nextName();
                C6823K0 c6823k0 = new C6823K0(this.f47473c, c7411a.peek());
                this.f47472b.addLast(c6823k0);
                try {
                    try {
                        hashMap.put(nextName, interfaceC7427z0.mo31009a(this, iLogger));
                    } catch (Exception e) {
                        iLogger.mo30504f(EnumC7361t2.WARNING, "Failed to deserialize object in map.", e);
                        try {
                            m30539i(c6823k0);
                            z = true;
                        } catch (Exception e2) {
                            iLogger.mo30504f(EnumC7361t2.ERROR, "Stream unrecoverable, aborting map deserialization.", e2);
                            z = false;
                        }
                        if (!z) {
                            m30533c(c6823k0);
                            break;
                        }
                    }
                    m30533c(c6823k0);
                    if (c7411a.peek() != EnumC7412b.BEGIN_OBJECT && c7411a.peek() != EnumC7412b.NAME) {
                        break;
                    }
                } catch (Throwable th) {
                    m30533c(c6823k0);
                    throw th;
                }
            }
        }
        endObject();
        return hashMap;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: Z */
    public final Float mo30532Z() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return Float.valueOf(nextFloat());
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void beginArray() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i != 3) {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + c7411a.peek() + c7411a.m31323i());
        }
        c7411a.m31314D(1);
        c7411a.f49467o[c7411a.f49465m - 1] = 0;
        c7411a.f49460h = 0;
        m30535e();
        this.f47473c++;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void beginObject() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i != 1) {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + c7411a.peek() + c7411a.m31323i());
        }
        c7411a.m31314D(3);
        c7411a.f49460h = 0;
        m30535e();
        this.f47473c++;
    }

    /* renamed from: c */
    public final void m30533c(C6823K0 c6823k0) {
        if (c6823k0 == null) {
            return;
        }
        ArrayDeque arrayDeque = this.f47472b;
        if (arrayDeque.isEmpty() || arrayDeque.peekLast() != c6823k0) {
            arrayDeque.remove(c6823k0);
        } else {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: c0 */
    public final Object mo30534c0() {
        C6819J0 c6819j0 = new C6819J0();
        boolean z = false;
        while (!z) {
            int[] iArr = AbstractC6791C0.f47357a;
            C7411a c7411a = this.f47471a;
            int i = iArr[c7411a.peek().ordinal()];
            ArrayList arrayList = c6819j0.f47451a;
            switch (i) {
                case 1:
                    beginArray();
                    arrayList.add(new C6803F0());
                    break;
                case 2:
                    endArray();
                    z = c6819j0.m30508b();
                    break;
                case 3:
                    beginObject();
                    arrayList.add(new C6807G0());
                    break;
                case 4:
                    endObject();
                    z = c6819j0.m30508b();
                    break;
                case 5:
                    arrayList.add(new C6811H0(c7411a.nextName()));
                    break;
                case 6:
                    final int i2 = 0;
                    z = c6819j0.m30509c(new InterfaceC6795D0(this) { // from class: io.sentry.A0

                        /* renamed from: b */
                        public final /* synthetic */ C6827L0 f47337b;

                        {
                            this.f47337b = this;
                        }

                        @Override // io.sentry.InterfaceC6795D0
                        /* renamed from: g */
                        public final Object mo30427g() {
                            switch (i2) {
                                case 0:
                                    return this.f47337b.nextString();
                                default:
                                    return Boolean.valueOf(this.f47337b.m30537g());
                            }
                        }
                    });
                    break;
                case 7:
                    z = c6819j0.m30509c(new C8585zg(27, c6819j0, this));
                    break;
                case 8:
                    final int i3 = 1;
                    z = c6819j0.m30509c(new InterfaceC6795D0(this) { // from class: io.sentry.A0

                        /* renamed from: b */
                        public final /* synthetic */ C6827L0 f47337b;

                        {
                            this.f47337b = this;
                        }

                        @Override // io.sentry.InterfaceC6795D0
                        /* renamed from: g */
                        public final Object mo30427g() {
                            switch (i3) {
                                case 0:
                                    return this.f47337b.nextString();
                                default:
                                    return Boolean.valueOf(this.f47337b.m30537g());
                            }
                        }
                    });
                    break;
                case 9:
                    m30538h();
                    z = c6819j0.m30509c(new C6787B0(0));
                    break;
                case 10:
                    z = true;
                    break;
            }
        }
        InterfaceC6799E0 m30507a = c6819j0.m30507a();
        if (m30507a != null) {
            return m30507a.getValue();
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47471a.close();
    }

    /* renamed from: e */
    public final void m30535e() {
        C6823K0 c6823k0 = (C6823K0) this.f47472b.peekLast();
        if (c6823k0 != null) {
            c6823k0.f47456c = true;
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void endArray() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + c7411a.peek() + c7411a.m31323i());
        }
        int i2 = c7411a.f49465m;
        c7411a.f49465m = i2 - 1;
        int[] iArr = c7411a.f49467o;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        c7411a.f49460h = 0;
        this.f47473c--;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void endObject() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + c7411a.peek() + c7411a.m31323i());
        }
        int i2 = c7411a.f49465m;
        int i3 = i2 - 1;
        c7411a.f49465m = i3;
        c7411a.f49466n[i3] = null;
        int[] iArr = c7411a.f49467o;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        c7411a.f49460h = 0;
        this.f47473c--;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: f0 */
    public final ArrayList mo30536f0(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0) {
        boolean z;
        C7411a c7411a = this.f47471a;
        if (c7411a.peek() == EnumC7412b.NULL) {
            m30538h();
            return null;
        }
        beginArray();
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!c7411a.hasNext()) {
                break;
            }
            C6823K0 c6823k0 = new C6823K0(this.f47473c, c7411a.peek());
            this.f47472b.addLast(c6823k0);
            try {
                try {
                    arrayList.add(interfaceC7427z0.mo31009a(this, iLogger));
                } catch (Exception e) {
                    iLogger.mo30504f(EnumC7361t2.WARNING, "Failed to deserialize object in list.", e);
                    try {
                        m30539i(c6823k0);
                        z = true;
                    } catch (Exception e2) {
                        iLogger.mo30504f(EnumC7361t2.ERROR, "Stream unrecoverable, aborting list deserialization.", e2);
                        z = false;
                    }
                    if (!z) {
                        m30533c(c6823k0);
                        break;
                    }
                }
                m30533c(c6823k0);
            } catch (Throwable th) {
                m30533c(c6823k0);
                throw th;
            }
        }
        endArray();
        return arrayList;
    }

    /* renamed from: g */
    public final boolean m30537g() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        boolean z = false;
        if (i == 5) {
            c7411a.f49460h = 0;
            int[] iArr = c7411a.f49467o;
            int i2 = c7411a.f49465m - 1;
            iArr[i2] = iArr[i2] + 1;
            z = true;
        } else {
            if (i != 6) {
                throw new IllegalStateException("Expected a boolean but was " + c7411a.peek() + c7411a.m31323i());
            }
            c7411a.f49460h = 0;
            int[] iArr2 = c7411a.f49467o;
            int i3 = c7411a.f49465m - 1;
            iArr2[i3] = iArr2[i3] + 1;
        }
        m30535e();
        return z;
    }

    /* renamed from: h */
    public final void m30538h() {
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i != 7) {
            throw new IllegalStateException("Expected null but was " + c7411a.peek() + c7411a.m31323i());
        }
        c7411a.f49460h = 0;
        int[] iArr = c7411a.f49467o;
        int i2 = c7411a.f49465m - 1;
        iArr[i2] = iArr[i2] + 1;
        m30535e();
    }

    @Override // io.sentry.InterfaceC7258o1
    public final boolean hasNext() {
        return this.f47471a.hasNext();
    }

    /* renamed from: i */
    public final void m30539i(C6823K0 c6823k0) {
        C7411a c7411a;
        while (true) {
            int i = this.f47473c;
            int i2 = c6823k0.f47454a;
            c7411a = this.f47471a;
            if (i <= i2) {
                break;
            }
            EnumC7412b peek = c7411a.peek();
            if (peek == EnumC7412b.END_OBJECT) {
                endObject();
            } else if (peek == EnumC7412b.END_ARRAY) {
                endArray();
            } else {
                skipValue();
            }
        }
        if (c6823k0.f47456c || c7411a.peek() != c6823k0.f47455b) {
            return;
        }
        skipValue();
    }

    @Override // io.sentry.InterfaceC7258o1
    public final double nextDouble() {
        double nextDouble = this.f47471a.nextDouble();
        m30535e();
        return nextDouble;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final float nextFloat() {
        double nextDouble = this.f47471a.nextDouble();
        m30535e();
        return (float) nextDouble;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final int nextInt() {
        int parseInt;
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i == 15) {
            long j = c7411a.f49461i;
            parseInt = (int) j;
            if (j != parseInt) {
                throw new NumberFormatException("Expected an int but was " + c7411a.f49461i + c7411a.m31323i());
            }
            c7411a.f49460h = 0;
            int[] iArr = c7411a.f49467o;
            int i2 = c7411a.f49465m - 1;
            iArr[i2] = iArr[i2] + 1;
        } else {
            if (i == 16) {
                c7411a.f49463k = new String(c7411a.f49455c, c7411a.f49456d, c7411a.f49462j);
                c7411a.f49456d += c7411a.f49462j;
            } else {
                if (i != 8 && i != 9 && i != 10) {
                    throw new IllegalStateException("Expected an int but was " + c7411a.peek() + c7411a.m31323i());
                }
                if (i == 10) {
                    c7411a.f49463k = c7411a.m31313C();
                } else {
                    c7411a.f49463k = c7411a.m31312A(i == 8 ? '\'' : '\"');
                }
                try {
                    parseInt = Integer.parseInt(c7411a.f49463k);
                    c7411a.f49460h = 0;
                    int[] iArr2 = c7411a.f49467o;
                    int i3 = c7411a.f49465m - 1;
                    iArr2[i3] = iArr2[i3] + 1;
                } catch (NumberFormatException unused) {
                }
            }
            c7411a.f49460h = 11;
            double parseDouble = Double.parseDouble(c7411a.f49463k);
            parseInt = (int) parseDouble;
            if (parseInt != parseDouble) {
                throw new NumberFormatException("Expected an int but was " + c7411a.f49463k + c7411a.m31323i());
            }
            c7411a.f49463k = null;
            c7411a.f49460h = 0;
            int[] iArr3 = c7411a.f49467o;
            int i4 = c7411a.f49465m - 1;
            iArr3[i4] = iArr3[i4] + 1;
        }
        m30535e();
        return parseInt;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final long nextLong() {
        long j;
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i == 15) {
            c7411a.f49460h = 0;
            int[] iArr = c7411a.f49467o;
            int i2 = c7411a.f49465m - 1;
            iArr[i2] = iArr[i2] + 1;
            j = c7411a.f49461i;
        } else {
            if (i == 16) {
                c7411a.f49463k = new String(c7411a.f49455c, c7411a.f49456d, c7411a.f49462j);
                c7411a.f49456d += c7411a.f49462j;
            } else {
                if (i != 8 && i != 9 && i != 10) {
                    throw new IllegalStateException("Expected a long but was " + c7411a.peek() + c7411a.m31323i());
                }
                if (i == 10) {
                    c7411a.f49463k = c7411a.m31313C();
                } else {
                    c7411a.f49463k = c7411a.m31312A(i == 8 ? '\'' : '\"');
                }
                try {
                    long parseLong = Long.parseLong(c7411a.f49463k);
                    c7411a.f49460h = 0;
                    int[] iArr2 = c7411a.f49467o;
                    int i3 = c7411a.f49465m - 1;
                    iArr2[i3] = iArr2[i3] + 1;
                    j = parseLong;
                } catch (NumberFormatException unused) {
                }
            }
            c7411a.f49460h = 11;
            double parseDouble = Double.parseDouble(c7411a.f49463k);
            long j2 = (long) parseDouble;
            if (j2 != parseDouble) {
                throw new NumberFormatException("Expected a long but was " + c7411a.f49463k + c7411a.m31323i());
            }
            c7411a.f49463k = null;
            c7411a.f49460h = 0;
            int[] iArr3 = c7411a.f49467o;
            int i4 = c7411a.f49465m - 1;
            iArr3[i4] = iArr3[i4] + 1;
            j = j2;
        }
        m30535e();
        return j;
    }

    @Override // io.sentry.InterfaceC7258o1
    public final String nextName() {
        return this.f47471a.nextName();
    }

    @Override // io.sentry.InterfaceC7258o1
    public final String nextString() {
        String str;
        C7411a c7411a = this.f47471a;
        int i = c7411a.f49460h;
        if (i == 0) {
            i = c7411a.m31320e();
        }
        if (i == 10) {
            str = c7411a.m31313C();
        } else if (i == 8) {
            str = c7411a.m31312A('\'');
        } else if (i == 9) {
            str = c7411a.m31312A('\"');
        } else if (i == 11) {
            str = c7411a.f49463k;
            c7411a.f49463k = null;
        } else if (i == 15) {
            str = Long.toString(c7411a.f49461i);
        } else {
            if (i != 16) {
                throw new IllegalStateException("Expected a string but was " + c7411a.peek() + c7411a.m31323i());
            }
            str = new String(c7411a.f49455c, c7411a.f49456d, c7411a.f49462j);
            c7411a.f49456d += c7411a.f49462j;
        }
        c7411a.f49460h = 0;
        int[] iArr = c7411a.f49467o;
        int i2 = c7411a.f49465m - 1;
        iArr[i2] = iArr[i2] + 1;
        m30535e();
        return str;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: o */
    public final void mo30540o(ILogger iLogger, AbstractMap abstractMap, String str) {
        C6823K0 c6823k0;
        C6823K0 c6823k02 = null;
        try {
            try {
                c6823k0 = new C6823K0(this.f47473c, this.f47471a.peek());
                this.f47472b.addLast(c6823k0);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            abstractMap.put(str, mo30534c0());
            m30533c(c6823k0);
        } catch (Exception e2) {
            e = e2;
            c6823k02 = c6823k0;
            iLogger.mo30503d(EnumC7361t2.ERROR, e, "Error deserializing unknown key: %s", str);
            if (c6823k02 != null) {
                try {
                    m30539i(c6823k02);
                } catch (Exception e3) {
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Stream unrecoverable after unknown key deserialization failure.", e3);
                }
            }
            m30533c(c6823k02);
        } catch (Throwable th2) {
            th = th2;
            c6823k02 = c6823k0;
            m30533c(c6823k02);
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final EnumC7412b peek() {
        return this.f47471a.peek();
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: r */
    public final TimeZone mo30541r(ILogger iLogger) {
        if (this.f47471a.peek() == EnumC7412b.NULL) {
            m30538h();
            return null;
        }
        try {
            return TimeZone.getTimeZone(nextString());
        } catch (Exception e) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error when deserializing TimeZone", e);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    public final void setLenient(boolean z) {
        this.f47471a.f49454b = z;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x009d. Please report as an issue. */
    @Override // io.sentry.InterfaceC7258o1
    public final void skipValue() {
        C7411a c7411a;
        int i = 0;
        do {
            c7411a = this.f47471a;
            int i2 = c7411a.f49460h;
            if (i2 == 0) {
                i2 = c7411a.m31320e();
            }
            if (i2 == 3) {
                c7411a.m31314D(1);
            } else if (i2 == 1) {
                c7411a.m31314D(3);
            } else {
                if (i2 == 4) {
                    c7411a.f49465m--;
                } else if (i2 == 2) {
                    c7411a.f49465m--;
                } else {
                    if (i2 == 14 || i2 == 10) {
                        do {
                            int i3 = 0;
                            while (true) {
                                int i4 = c7411a.f49456d + i3;
                                if (i4 < c7411a.f49457e) {
                                    char c = c7411a.f49455c[i4];
                                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                        if (c != '#') {
                                            if (c != ',') {
                                                if (c != '/' && c != '=') {
                                                    if (c != '{' && c != '}' && c != ':') {
                                                        if (c != ';') {
                                                            switch (c) {
                                                                case AD_UNPLAYED_AT_CLEANUP_VALUE:
                                                                case ']':
                                                                    break;
                                                                case NATIVE_AD_CREATIVE_SIZE_VALUE:
                                                                    break;
                                                                default:
                                                                    i3++;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c7411a.f49456d = i4;
                                }
                            }
                            c7411a.m31319c();
                            c7411a.f49456d += i3;
                        } while (c7411a.m31321g(1));
                    } else if (i2 == 8 || i2 == 12) {
                        c7411a.m31316H('\'');
                    } else if (i2 == 9 || i2 == 13) {
                        c7411a.m31316H('\"');
                    } else if (i2 == 16) {
                        c7411a.f49456d += c7411a.f49462j;
                    }
                    c7411a.f49460h = 0;
                }
                i--;
                c7411a.f49460h = 0;
            }
            i++;
            c7411a.f49460h = 0;
        } while (i != 0);
        int[] iArr = c7411a.f49467o;
        int i5 = c7411a.f49465m - 1;
        iArr[i5] = iArr[i5] + 1;
        c7411a.f49466n[i5] = "null";
        m30535e();
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: v */
    public final Double mo30542v() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return Double.valueOf(nextDouble());
        }
        m30538h();
        return null;
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: w */
    public final Date mo30543w(ILogger iLogger) {
        if (this.f47471a.peek() == EnumC7412b.NULL) {
            m30538h();
            return null;
        }
        String nextString = nextString();
        if (nextString == null) {
            return null;
        }
        try {
            try {
                return AbstractC7152a.m31054x(nextString);
            } catch (Exception e) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error when deserializing millis timestamp format.", e);
                return null;
            }
        } catch (Exception unused) {
            return AbstractC7152a.m31055y(nextString);
        }
    }

    @Override // io.sentry.InterfaceC7258o1
    /* renamed from: y */
    public final Boolean mo30544y() {
        if (this.f47471a.peek() != EnumC7412b.NULL) {
            return Boolean.valueOf(m30537g());
        }
        m30538h();
        return null;
    }
}
