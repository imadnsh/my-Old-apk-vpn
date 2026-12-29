package p000;

import android.graphics.Bitmap;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.View;
import androidx.media3.common.util.ParsableByteArray;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.safedk.android.internal.C5651d;
import com.speedchecker.android.sdk.Public.EDebug;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7388d;
import io.sentry.vendor.gson.stream.C7413c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.apache.commons.p027io.IOUtils;

/* renamed from: dm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6454dm implements ZH1, InterfaceC8000r3, InterfaceC10914fE1, InterfaceC8528yo, YX0, InterfaceC11067gA2 {

    /* renamed from: a */
    public final /* synthetic */ int f43600a;

    /* renamed from: b */
    public int f43601b;

    /* renamed from: c */
    public Object f43602c;

    public /* synthetic */ C6454dm(int i, int i2) {
        this.f43600a = i2;
        this.f43601b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m28886a(p000.C6454dm r10, p000.C1024PM r11, p000.AbstractC7556km r12) {
        /*
            java.lang.Object r0 = r10.f43602c
            c1 r0 = (p000.AbstractC1989c1) r0
            boolean r1 = r12 instanceof p000.BC0
            if (r1 == 0) goto L17
            r1 = r12
            BC0 r1 = (p000.BC0) r1
            int r2 = r1.f911l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f911l = r2
            goto L1c
        L17:
            BC0 r1 = new BC0
            r1.<init>(r10, r12)
        L1c:
            java.lang.Object r12 = r1.f909j
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f911l
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 7
            r8 = 4
            r9 = 1
            if (r3 == 0) goto L60
            if (r3 != r9) goto L58
            java.lang.String r10 = r1.f908i
            java.util.LinkedHashMap r11 = r1.f907h
            dm r0 = r1.f906g
            PM r3 = r1.f905f
            p000.AbstractC13426uh0.m34954S(r12)
            OB0 r12 = (p000.OB0) r12
            r11.put(r10, r12)
            java.lang.Object r10 = r0.f43602c
            c1 r10 = (p000.AbstractC1989c1) r10
            byte r10 = r10.mo10908f()
            if (r10 == r8) goto L53
            if (r10 != r7) goto L49
            goto L97
        L49:
            java.lang.Object r10 = r0.f43602c
            c1 r10 = (p000.AbstractC1989c1) r10
            java.lang.String r11 = "Expected end of the object or comma"
            p000.AbstractC1989c1.m10894q(r10, r11, r4, r5, r6)
            throw r5
        L53:
            r12 = r10
            r10 = r0
            r0 = r11
            r11 = r3
            goto L72
        L58:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L60:
            p000.AbstractC13426uh0.m34954S(r12)
            byte r12 = r0.m10909g(r6)
            byte r3 = r0.m10924y()
            if (r3 == r8) goto Laf
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L72:
            java.lang.Object r3 = r10.f43602c
            c1 r3 = (p000.AbstractC1989c1) r3
            boolean r4 = r3.mo10905c()
            if (r4 == 0) goto L94
            java.lang.String r12 = r3.m10912j()
            r4 = 5
            r3.m10909g(r4)
            r1.f905f = r11
            r1.f906g = r10
            r1.f907h = r0
            r1.f908i = r12
            r1.f911l = r9
            r11.getClass()
            r11.f11520b = r1
            return r2
        L94:
            r11 = r0
            r0 = r10
            r10 = r12
        L97:
            java.lang.Object r12 = r0.f43602c
            c1 r12 = (p000.AbstractC1989c1) r12
            if (r10 != r6) goto La1
            r12.m10909g(r7)
            goto La3
        La1:
            if (r10 == r8) goto La9
        La3:
            fC0 r10 = new fC0
            r10.<init>(r11)
            return r10
        La9:
            java.lang.String r10 = "object"
            p000.C10987fk0.m29545S(r12, r10)
            throw r5
        Laf:
            java.lang.String r10 = "Unexpected leading comma"
            p000.AbstractC1989c1.m10894q(r0, r10, r4, r5, r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6454dm.m28886a(dm, PM, km):java.lang.Object");
    }

    /* renamed from: A */
    public long m28887A(C6756iO c6756iO) {
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f43602c;
        int i = 0;
        c6756iO.mo5271a(parsableByteArray.getData(), 0, 1, false);
        int i2 = parsableByteArray.getData()[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        c6756iO.mo5271a(parsableByteArray.getData(), 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (parsableByteArray.getData()[i] & 255) + (i5 << 8);
        }
        this.f43601b = i4 + 1 + this.f43601b;
        return i5;
    }

    /* renamed from: B */
    public AbstractC11723kC0 m28888B(boolean z) {
        AbstractC1989c1 abstractC1989c1 = (AbstractC1989c1) this.f43602c;
        String m10914l = !z ? abstractC1989c1.m10914l() : abstractC1989c1.m10912j();
        return (z || !AbstractC10379bz0.m10859k(m10914l, "null")) ? new YB0(m10914l, z, null) : C10255bC0.INSTANCE;
    }

    /* renamed from: C */
    public synchronized boolean m28889C(String str) {
        for (String str2 : (String[]) this.f43602c) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        m28892F(sb);
        AbstractC6925S.m30769z("SoLoader", sb.toString());
        String[] strArr = (String[]) this.f43602c;
        int i = this.f43601b;
        strArr[i % strArr.length] = str;
        this.f43601b = i + 1;
        return true;
    }

    /* renamed from: D */
    public void m28890D(C6581fi c6581fi) {
        int i = this.f43601b;
        Object[] objArr = (Object[]) this.f43602c;
        if (i < objArr.length) {
            objArr[i] = c6581fi;
            this.f43601b = i + 1;
        }
    }

    /* renamed from: E */
    public void m28891E(long j) {
        int i = this.f43601b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.f43602c)[i2]) {
                int i3 = this.f43601b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.f43602c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.f43601b--;
                return;
            }
            i2++;
        }
    }

    /* renamed from: F */
    public synchronized void m28892F(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.f43601b);
            sb.append(" base apk paths.");
            if (this.f43601b > 0) {
                sb.append(" Most recent ones:");
            }
            int i = 0;
            while (true) {
                String[] strArr = (String[]) this.f43602c;
                if (i < strArr.length) {
                    int i2 = (this.f43601b - i) - 1;
                    if (i2 >= 0) {
                        String str = strArr[i2 % strArr.length];
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* renamed from: G */
    public Object m28893G(ILogger iLogger, Object obj) {
        Object m28897K;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        if (obj instanceof AtomicIntegerArray) {
            return AbstractC7388d.m31287a((AtomicIntegerArray) obj);
        }
        if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        }
        if (!(obj instanceof URI) && !(obj instanceof InetAddress) && !(obj instanceof UUID) && !(obj instanceof Currency)) {
            if (obj instanceof Calendar) {
                return AbstractC7388d.m31290d((Calendar) obj);
            }
            if (obj.getClass().isEnum()) {
                return obj.toString();
            }
            if (((HashSet) this.f43602c) == null) {
                this.f43602c = new HashSet();
            }
            HashSet hashSet = (HashSet) this.f43602c;
            if (hashSet.contains(obj)) {
                iLogger.mo30505i(EnumC7361t2.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            hashSet.add(obj);
            try {
                if (hashSet.size() > this.f43601b) {
                    hashSet.remove(obj);
                    iLogger.mo30505i(EnumC7361t2.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                    return obj.toString();
                }
                try {
                    if (obj.getClass().isArray()) {
                        m28897K = new ArrayList();
                        for (Object obj2 : (Object[]) obj) {
                            m28897K.add(m28893G(iLogger, obj2));
                        }
                    } else if (obj instanceof Collection) {
                        m28897K = new ArrayList();
                        Iterator it = ((Collection) obj).iterator();
                        while (it.hasNext()) {
                            m28897K.add(m28893G(iLogger, it.next()));
                        }
                    } else if (obj instanceof Map) {
                        m28897K = m28906x(iLogger, (Map) obj);
                    } else {
                        m28897K = m28897K(iLogger, obj);
                        if (m28897K.isEmpty()) {
                            m28897K = obj.toString();
                        }
                    }
                    hashSet.remove(obj);
                    return m28897K;
                } catch (Exception e) {
                    iLogger.mo30504f(EnumC7361t2.INFO, "Not serializing object due to throwing sub-path.", e);
                    hashSet.remove(obj);
                    return null;
                }
            } catch (Throwable th) {
                hashSet.remove(obj);
                throw th;
            }
        }
        return obj.toString();
    }

    /* renamed from: H */
    public void m28894H(C7213c c7213c, ILogger iLogger, Object obj) {
        if (obj == null) {
            c7213c.m31143z();
            return;
        }
        if (obj instanceof Character) {
            c7213c.mo30640n(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            c7213c.mo30640n((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            c7213c.mo30634e(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            c7213c.mo30645s((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                c7213c.mo30640n(AbstractC7152a.m31018E(((Date) obj).getTime()));
                return;
            } catch (Exception e) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error when serializing Date", e);
                c7213c.m31143z();
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                c7213c.mo30640n(((TimeZone) obj).getID());
                return;
            } catch (Exception e2) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error when serializing TimeZone", e2);
                c7213c.m31143z();
                return;
            }
        }
        if (obj instanceof InterfaceC6831M0) {
            ((InterfaceC6831M0) obj).serialize(c7213c, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            m28895I(c7213c, iLogger, (Collection) obj);
            return;
        }
        int i = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i < length) {
                arrayList.add(Boolean.valueOf(zArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i < length2) {
                arrayList2.add(Byte.valueOf(bArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList2);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList3 = new ArrayList(sArr.length);
            int length3 = sArr.length;
            while (i < length3) {
                arrayList3.add(Short.valueOf(sArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList3);
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList4 = new ArrayList(cArr.length);
            int length4 = cArr.length;
            while (i < length4) {
                arrayList4.add(Character.valueOf(cArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList4);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            int length5 = iArr.length;
            while (i < length5) {
                arrayList5.add(Integer.valueOf(iArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList5);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            int length6 = jArr.length;
            while (i < length6) {
                arrayList6.add(Long.valueOf(jArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList6);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            int length7 = fArr.length;
            while (i < length7) {
                arrayList7.add(Float.valueOf(fArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList7);
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            int length8 = dArr.length;
            while (i < length8) {
                arrayList8.add(Double.valueOf(dArr[i]));
                i++;
            }
            m28895I(c7213c, iLogger, arrayList8);
            return;
        }
        if (obj.getClass().isArray()) {
            m28895I(c7213c, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            m28896J(c7213c, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            m28895I(c7213c, iLogger, AbstractC7388d.m31287a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            c7213c.mo30634e(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            m28896J(c7213c, iLogger, AbstractC7388d.m31290d((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            c7213c.mo30640n(obj.toString());
            return;
        }
        try {
            if (((C6454dm) this.f43602c) == null) {
                this.f43602c = new C6454dm(this.f43601b, 21);
            }
            m28894H(c7213c, iLogger, ((C6454dm) this.f43602c).m28893G(iLogger, obj));
        } catch (Exception e3) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Failed serializing unknown object.", e3);
            c7213c.mo30640n("[OBJECT]");
        }
    }

    /* renamed from: I */
    public void m28895I(C7213c c7213c, ILogger iLogger, Collection collection) {
        C7413c c7413c = (C7413c) c7213c.f48805b;
        c7413c.m31325A();
        c7413c.m31326c();
        int i = c7413c.f49471c;
        int[] iArr = c7413c.f49470b;
        if (i == iArr.length) {
            c7413c.f49470b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = c7413c.f49470b;
        int i2 = c7413c.f49471c;
        c7413c.f49471c = i2 + 1;
        iArr2[i2] = 1;
        c7413c.f49469a.write(91);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m28894H(c7213c, iLogger, it.next());
        }
        c7413c.m31327e(1, 2, ']');
    }

    /* renamed from: J */
    public void m28896J(C7213c c7213c, ILogger iLogger, Map map) {
        c7213c.beginObject();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                c7213c.mo30639l((String) obj);
                m28894H(c7213c, iLogger, map.get(obj));
            }
        }
        c7213c.endObject();
    }

    /* renamed from: K */
    public HashMap m28897K(ILogger iLogger, Object obj) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap hashMap = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    hashMap.put(name, m28893G(iLogger, field.get(obj)));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.mo30505i(EnumC7361t2.INFO, AbstractC8323vk.m35203n("Cannot access field ", name, "."), new Object[0]);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: L */
    public void m28898L(String str) {
        AbstractC10379bz0.m10865q(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        m28904v(this.f43601b, length);
        str.getChars(0, str.length(), (char[]) this.f43602c, this.f43601b);
        this.f43601b += length;
    }

    /* renamed from: b */
    public void m28899b(long j) {
        if (m28902t(j)) {
            return;
        }
        int i = this.f43601b;
        long[] jArr = (long[]) this.f43602c;
        if (i >= jArr.length) {
            jArr = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
            AbstractC10379bz0.m10864p(jArr, "copyOf(...)");
            this.f43602c = jArr;
        }
        jArr[i] = j;
        if (i >= this.f43601b) {
            this.f43601b = i + 1;
        }
    }

    @Override // p000.YX0
    /* renamed from: c */
    public MediaCodecInfo mo8138c(int i) {
        if (((MediaCodecInfo[]) this.f43602c) == null) {
            this.f43602c = new MediaCodecList(this.f43601b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f43602c)[i];
    }

    @Override // p000.InterfaceC8528yo
    public synchronized void clear() {
        m28901s();
    }

    @Override // p000.InterfaceC11067gA2
    /* renamed from: d */
    public void mo11151d(int i, Object obj) {
        RunnableC13153sy2 runnableC13153sy2 = (RunnableC13153sy2) this.f43602c;
        StringBuilder sb = new StringBuilder("getUPnPStats:: index:");
        int i2 = this.f43601b;
        AbstractC0804Lz.m4601r(i2, i, " | key:", " | value: ", sb);
        sb.append(obj);
        EDebug.m27038l(sb.toString());
        if ((i2 == 0 || i2 == 1) && i == 100) {
            runnableC13153sy2.f57419Q[i2] = Long.valueOf(obj.toString()).longValue();
            return;
        }
        if ((i2 == 2 || i2 == 3) && i == 200) {
            runnableC13153sy2.f57419Q[i2] = Long.valueOf(obj.toString()).longValue();
        } else if (i == 300) {
            runnableC13153sy2.f57420R += obj;
        }
    }

    @Override // p000.YX0
    /* renamed from: e */
    public boolean mo8140e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // p000.YX0
    /* renamed from: f */
    public boolean mo8141f(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // p000.YX0
    /* renamed from: g */
    public int mo8142g() {
        if (((MediaCodecInfo[]) this.f43602c) == null) {
            this.f43602c = new MediaCodecList(this.f43601b).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f43602c).length;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: h */
    public synchronized boolean mo8822h(int i) {
        boolean z;
        if (i == this.f43601b) {
            z = C0025AN.m160C((C0025AN) this.f43602c);
        }
        return z;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: i */
    public void mo8823i(int i, C0025AN c0025an) {
        AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: j */
    public synchronized C0025AN mo8824j() {
        return C0025AN.m163g((C0025AN) this.f43602c);
    }

    @Override // p000.ZH1
    /* renamed from: k */
    public JH1 mo3984k(JH1 jh1, C8721Bg1 c8721Bg1) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) jh1.get()).compress((Bitmap.CompressFormat) this.f43602c, this.f43601b, byteArrayOutputStream);
        jh1.recycle();
        return new C8581zc(byteArrayOutputStream.toByteArray());
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: l */
    public synchronized C0025AN mo8825l() {
        try {
        } finally {
            m28901s();
        }
        return C0025AN.m163g((C0025AN) this.f43602c);
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: m */
    public synchronized void mo8826m(int i, C0025AN c0025an) {
        try {
            AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
            if (((C0025AN) this.f43602c) != null) {
                Object m169p = c0025an.m169p();
                C0025AN c0025an2 = (C0025AN) this.f43602c;
                if (m169p.equals(c0025an2 != null ? (Bitmap) c0025an2.m169p() : null)) {
                    return;
                }
            }
            C0025AN.m164h((C0025AN) this.f43602c);
            this.f43602c = c0025an.m168e();
            this.f43601b = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        ((BottomSheetBehavior) this.f43602c).m16390J(this.f43601b);
        return true;
    }

    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        int i;
        InterfaceC10914fE1[] interfaceC10914fE1Arr;
        do {
            i = this.f43601b;
            interfaceC10914fE1Arr = (InterfaceC10914fE1[]) this.f43602c;
            if (i >= 8) {
                return false;
            }
            this.f43601b = i + 1;
        } while (!interfaceC10914fE1Arr[i].mo3364o(unsatisfiedLinkError, abstractC13237tX1Arr));
        return true;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: p */
    public synchronized C0025AN mo8827p(int i) {
        return this.f43601b == i ? C0025AN.m163g((C0025AN) this.f43602c) : null;
    }

    /* renamed from: q */
    public VG0 m28900q(Float f, int i) {
        VG0 vg0 = new VG0(f, AbstractC1037PY.f11648b);
        ((C12515p31) this.f43602c).m33137i(i, vg0);
        return vg0;
    }

    @Override // p000.YX0
    /* renamed from: r */
    public boolean mo8143r() {
        return true;
    }

    /* renamed from: s */
    public synchronized void m28901s() {
        C0025AN.m164h((C0025AN) this.f43602c);
        this.f43602c = null;
        this.f43601b = -1;
    }

    /* renamed from: t */
    public boolean m28902t(long j) {
        int i = this.f43601b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.f43602c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f43600a) {
            case 6:
                return new String((char[]) this.f43602c, 0, this.f43601b);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m28903u(InputStream inputStream, OutputStream outputStream) {
        C9960Yf0 c9960Yf0 = (C9960Yf0) this.f43602c;
        int i = this.f43601b;
        byte[] bArr = (byte[]) c9960Yf0.get(i);
        while (true) {
            try {
                int read = inputStream.read(bArr, 0, i);
                if (read == -1) {
                    return;
                } else {
                    outputStream.write(bArr, 0, read);
                }
            } finally {
                c9960Yf0.mo836a(bArr);
            }
        }
    }

    /* renamed from: v */
    public void m28904v(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.f43602c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            char[] copyOf = Arrays.copyOf(cArr, i3);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f43602c = copyOf;
        }
    }

    /* renamed from: w */
    public boolean m28905w() {
        return ((C0500HX) this.f43602c) != null;
    }

    /* renamed from: x */
    public HashMap m28906x(ILogger iLogger, Map map) {
        HashMap hashMap = new HashMap();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                hashMap.put(obj.toString(), m28893G(iLogger, obj2));
            } else {
                hashMap.put(obj.toString(), null);
            }
        }
        return hashMap;
    }

    /* renamed from: y */
    public OB0 m28907y() {
        OB0 c10908fC0;
        Object obj;
        AbstractC1989c1 abstractC1989c1 = (AbstractC1989c1) this.f43602c;
        byte m10924y = abstractC1989c1.m10924y();
        if (m10924y == 1) {
            return m28888B(true);
        }
        if (m10924y == 0) {
            return m28888B(false);
        }
        if (m10924y != 6) {
            if (m10924y == 8) {
                return m28908z();
            }
            AbstractC1989c1.m10894q(abstractC1989c1, "Cannot read Json element because of unexpected ".concat(Cg2.m1343q0(m10924y)), 0, null, 6);
            throw null;
        }
        int i = this.f43601b + 1;
        this.f43601b = i;
        if (i == 200) {
            AC0 ac0 = new AC0(this, null);
            EnumC1281TG enumC1281TG = AbstractC0958OM.f10860a;
            C1024PM c1024pm = new C1024PM();
            c1024pm.f11519a = ac0;
            c1024pm.f11520b = c1024pm;
            EnumC1281TG enumC1281TG2 = AbstractC0958OM.f10860a;
            c1024pm.f11521c = enumC1281TG2;
            while (true) {
                obj = c1024pm.f11521c;
                InterfaceC8489yF interfaceC8489yF = c1024pm.f11520b;
                if (interfaceC8489yF == null) {
                    break;
                }
                if (AbstractC10379bz0.m10859k(enumC1281TG2, obj)) {
                    try {
                        AC0 ac02 = c1024pm.f11519a;
                        Cg2.m1340p(3, ac02);
                        AC0 ac03 = new AC0(ac02.f109h, interfaceC8489yF);
                        ac03.f108g = c1024pm;
                        Object invokeSuspend = ac03.invokeSuspend(Ti2.f14964a);
                        if (invokeSuspend != EnumC1281TG.f14601a) {
                            interfaceC8489yF.resumeWith(invokeSuspend);
                        }
                    } catch (Throwable th) {
                        interfaceC8489yF.resumeWith(AbstractC13426uh0.m34972o(th));
                    }
                } else {
                    c1024pm.f11521c = enumC1281TG2;
                    interfaceC8489yF.resumeWith(obj);
                }
            }
            AbstractC13426uh0.m34954S(obj);
            c10908fC0 = (OB0) obj;
        } else {
            byte m10909g = abstractC1989c1.m10909g((byte) 6);
            if (abstractC1989c1.m10924y() == 4) {
                AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!abstractC1989c1.mo10905c()) {
                    break;
                }
                String m10912j = abstractC1989c1.m10912j();
                abstractC1989c1.m10909g((byte) 5);
                linkedHashMap.put(m10912j, m28907y());
                m10909g = abstractC1989c1.mo10908f();
                if (m10909g != 4) {
                    if (m10909g != 7) {
                        AbstractC1989c1.m10894q(abstractC1989c1, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (m10909g == 6) {
                abstractC1989c1.m10909g((byte) 7);
            } else if (m10909g == 4) {
                C10987fk0.m29545S(abstractC1989c1, "object");
                throw null;
            }
            c10908fC0 = new C10908fC0(linkedHashMap);
        }
        this.f43601b--;
        return c10908fC0;
    }

    /* renamed from: z */
    public C14005yB0 m28908z() {
        AbstractC1989c1 abstractC1989c1 = (AbstractC1989c1) this.f43602c;
        byte mo10908f = abstractC1989c1.mo10908f();
        if (abstractC1989c1.m10924y() == 4) {
            AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC1989c1.mo10905c()) {
            arrayList.add(m28907y());
            mo10908f = abstractC1989c1.mo10908f();
            if (mo10908f != 4) {
                boolean z = mo10908f == 9;
                int i = abstractC1989c1.f22216b;
                if (!z) {
                    AbstractC1989c1.m10894q(abstractC1989c1, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (mo10908f == 8) {
            abstractC1989c1.m10909g((byte) 9);
        } else if (mo10908f == 4) {
            C10987fk0.m29545S(abstractC1989c1, "array");
            throw null;
        }
        return new C14005yB0(arrayList);
    }

    public /* synthetic */ C6454dm(int i, boolean z) {
        this.f43600a = i;
    }

    public /* synthetic */ C6454dm(Object obj, int i, int i2) {
        this.f43600a = i2;
        this.f43602c = obj;
        this.f43601b = i;
    }

    public C6454dm(EB0 eb0, AbstractC1989c1 abstractC1989c1) {
        this.f43600a = 7;
        this.f43602c = abstractC1989c1;
    }

    public C6454dm(InterfaceC10914fE1[] interfaceC10914fE1Arr) {
        this.f43600a = 3;
        this.f43602c = interfaceC10914fE1Arr;
        this.f43601b = 0;
    }

    public C6454dm(int i) {
        this.f43600a = i;
        switch (i) {
            case 1:
                this.f43602c = Bitmap.CompressFormat.JPEG;
                this.f43601b = 100;
                break;
            case 9:
                this.f43601b = C5651d.f40912a;
                C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
                this.f43602c = new C12515p31();
                break;
            case 13:
                this.f43601b = 255;
                this.f43602c = null;
                break;
            case 16:
                this.f43602c = new Object[256];
                break;
            case 17:
                this.f43602c = new ParsableByteArray(8);
                break;
            default:
                this.f43602c = new String[5];
                this.f43601b = 0;
                break;
        }
    }

    public C6454dm(C9960Yf0 c9960Yf0) {
        this.f43600a = 15;
        AbstractC8978Ga2.m2702k(true);
        this.f43601b = 16384;
        this.f43602c = c9960Yf0;
    }

    public C6454dm(boolean z, boolean z2) {
        this.f43600a = 11;
        this.f43601b = (z || z2) ? 1 : 0;
    }
}
