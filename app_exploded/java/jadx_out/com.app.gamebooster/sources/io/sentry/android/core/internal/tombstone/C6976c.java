package io.sentry.android.core.internal.tombstone;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.ironsource.C5126m4;
import io.sentry.C6819J0;
import io.sentry.C6871W1;
import io.sentry.C7230k2;
import io.sentry.EnumC7361t2;
import io.sentry.protocol.C7271A;
import io.sentry.protocol.C7273C;
import io.sentry.protocol.C7275E;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7306v;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.EnumC7272B;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p000.AbstractC0804Lz;
import p000.AbstractC12602pe0;
import p000.AbstractC8432xM;
import p000.C0577Il;
import p000.C0941O5;
import p000.C10755eG1;
import p000.C11444iZ0;
import p000.C11943lc2;
import p000.C1774aj;
import p000.C9695Th1;
import p000.MA2;
import p000.Sl2;
import p000.TA1;
import p000.U81;
import p000.X81;

/* renamed from: io.sentry.android.core.internal.tombstone.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6976c implements Closeable {

    /* renamed from: a */
    public final InputStream f48048a;

    /* renamed from: b */
    public final List f48049b;

    /* renamed from: c */
    public final List f48050c;

    /* renamed from: d */
    public final String f48051d;

    /* renamed from: e */
    public final HashMap f48052e;

    public C6976c(InputStream inputStream, List list, List list2, String str) {
        HashMap hashMap = new HashMap();
        this.f48052e = hashMap;
        this.f48048a = inputStream;
        this.f48049b = list;
        this.f48050c = list2;
        this.f48051d = str;
        hashMap.put("SIGILL", "IllegalInstruction");
        hashMap.put("SIGTRAP", "Trap");
        hashMap.put("SIGABRT", "Abort");
        hashMap.put("SIGBUS", "BusError");
        hashMap.put("SIGFPE", "FloatingPointException");
        hashMap.put("SIGSEGV", "Segfault");
    }

    /* renamed from: c */
    public final C7230k2 m30827c() {
        C6976c c6976c;
        DebugImage m30826a;
        Map map;
        int i;
        DebugImage m30826a2;
        Sl2 sl2;
        ArrayList arrayList;
        Sl2 sl22;
        Sl2 sl23;
        ArrayList arrayList2;
        Sl2 sl24;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Sl2 sl25;
        Sl2 sl26;
        Sl2 sl27;
        InputStream inputStream = this.f48048a;
        if (inputStream == null) {
            throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        Sl2 sl28 = new Sl2(byteArrayOutputStream.toByteArray());
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        String str = "";
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        String str2 = "";
        C1774aj c1774aj = null;
        while (true) {
            int m6783g = sl28.m6783g();
            if (m6783g == 0) {
                String str3 = str;
                int i5 = i4;
                List unmodifiableList = Collections.unmodifiableList(arrayList5);
                Collections.unmodifiableList(arrayList6);
                Collections.unmodifiableList(arrayList7);
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Collections.unmodifiableMap(hashMap2);
                List unmodifiableList2 = Collections.unmodifiableList(arrayList8);
                Collections.unmodifiableList(arrayList9);
                Collections.unmodifiableList(arrayList10);
                C7230k2 c7230k2 = new C7230k2();
                c7230k2.f48849u = EnumC7361t2.FATAL;
                c7230k2.f47590h = "native";
                C7297p c7297p = new C7297p();
                String join = String.join(" ", unmodifiableList);
                if (c1774aj != null) {
                    Locale locale = Locale.ROOT;
                    String concat = !str2.isEmpty() ? str2.concat(": ") : str3;
                    String str4 = (String) c1774aj.f20285d;
                    int i6 = c1774aj.f20283b;
                    String str5 = (String) c1774aj.f20286e;
                    int i7 = c1774aj.f20284c;
                    StringBuilder sb = new StringBuilder();
                    sb.append(concat);
                    sb.append("Fatal signal ");
                    sb.append(str4);
                    sb.append(" (");
                    sb.append(i6);
                    AbstractC8432xM.m35733s(i7, "), ", str5, " (", sb);
                    MA2.m4664m(i3, "), pid = ", " (", join, sb);
                    sb.append(")");
                    c7297p.f49101a = sb.toString();
                } else {
                    Locale locale2 = Locale.ROOT;
                    c7297p.f49101a = "Fatal exit pid = " + i3 + " (" + join + ")";
                }
                c7230k2.f48845q = c7297p;
                ArrayList arrayList11 = new ArrayList();
                Iterator it = unmodifiableList2.iterator();
                C6975b c6975b = null;
                while (it.hasNext()) {
                    C11444iZ0 c11444iZ0 = (C11444iZ0) it.next();
                    boolean z = c11444iZ0.f47178d;
                    long j = c11444iZ0.f47176b;
                    long j2 = c11444iZ0.f47175a;
                    Map map2 = unmodifiableMap;
                    Iterator it2 = it;
                    long j3 = c11444iZ0.f47177c;
                    String str6 = c11444iZ0.f47180f;
                    String str7 = c11444iZ0.f47179e;
                    if (z && !str7.isEmpty()) {
                        map = map2;
                        if (!str7.startsWith("/dev/")) {
                            if (str6.isEmpty()) {
                                if (c6975b != null) {
                                    long j4 = i2;
                                    i = i3;
                                    if (c6975b.f48041a.equals(str7)) {
                                        long j5 = c6975b.f48046f;
                                        if (j2 >= j5) {
                                            long j6 = c6975b.f48047g;
                                            if (j3 >= j6) {
                                                long j7 = (j2 - j5) - (j3 - (j6 + (j5 - c6975b.f48045e)));
                                                if (j4 <= 0) {
                                                    j4 = 4096;
                                                }
                                                long max = Math.max(j4, 16384L);
                                                if (j7 >= (-max) && j7 <= max) {
                                                    c6975b.f48044d = Math.max(c6975b.f48044d, j);
                                                    c6975b.f48045e = j2;
                                                    c6975b.f48046f = j;
                                                    c6975b.f48047g = j3;
                                                }
                                            }
                                        }
                                    }
                                    it = it2;
                                    unmodifiableMap = map;
                                    i3 = i;
                                }
                            } else if (c6975b != null && c6975b.f48041a.equals(str7) && c6975b.f48042b.equals(str6)) {
                                c6975b.f48044d = Math.max(c6975b.f48044d, j);
                                c6975b.f48045e = j2;
                                c6975b.f48046f = j;
                                c6975b.f48047g = j3;
                            } else {
                                if (c6975b != null && (m30826a2 = c6975b.m30826a()) != null) {
                                    arrayList11.add(m30826a2);
                                }
                                c6975b = new C6975b();
                                c6975b.f48041a = str7;
                                c6975b.f48042b = str6;
                                c6975b.f48043c = j2;
                                c6975b.f48044d = j;
                                c6975b.f48045e = j2;
                                c6975b.f48046f = j;
                                c6975b.f48047g = j3;
                            }
                        }
                    } else {
                        map = map2;
                    }
                    i = i3;
                    it = it2;
                    unmodifiableMap = map;
                    i3 = i;
                }
                Map map3 = unmodifiableMap;
                int i8 = i3;
                if (c6975b != null && (m30826a = c6975b.m30826a()) != null) {
                    arrayList11.add(m30826a);
                }
                C7287f c7287f = new C7287f();
                c7287f.m31219b(arrayList11);
                c7230k2.f47596n = c7287f;
                C7306v c7306v = new C7306v();
                if (c1774aj != null) {
                    String str8 = (String) c1774aj.f20285d;
                    c7306v.f49152a = str8;
                    c6976c = this;
                    c7306v.f49153b = (String) c6976c.f48052e.get(str8);
                    C7296o c7296o = new C7296o();
                    c7296o.f49090a = EnumC6974a.TOMBSTONE.getValue();
                    c7296o.f49093d = Boolean.FALSE;
                    c7296o.f49096g = Boolean.TRUE;
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("number", Integer.valueOf(c1774aj.f20283b));
                    hashMap3.put("name", (String) c1774aj.f20285d);
                    hashMap3.put(BackendInternalErrorDeserializer.CODE, Integer.valueOf(c1774aj.f20284c));
                    hashMap3.put("code_name", (String) c1774aj.f20286e);
                    c7296o.f49094e = new HashMap(hashMap3);
                    c7306v.f49157f = c7296o;
                } else {
                    c6976c = this;
                }
                c7306v.f49155d = Long.valueOf(i5);
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(c7306v);
                c7230k2.f48848t = new C6819J0(arrayList12);
                ArrayList m31151d = c7230k2.m31151d();
                Objects.requireNonNull(m31151d);
                C7306v c7306v2 = (C7306v) m31151d.get(0);
                ArrayList arrayList13 = new ArrayList();
                Iterator it3 = map3.entrySet().iterator();
                while (it3.hasNext()) {
                    C11943lc2 c11943lc2 = (C11943lc2) ((Map.Entry) it3.next()).getValue();
                    C7275E c7275e = new C7275E();
                    c7275e.f48948a = Long.valueOf(((Integer) r5.getKey()).intValue());
                    c7275e.f48950c = c11943lc2.f51669b;
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it4 = c11943lc2.f51673f.iterator();
                    while (it4.hasNext()) {
                        C0577Il c0577Il = (C0577Il) it4.next();
                        String str9 = c0577Il.f6576d;
                        long j8 = c0577Il.f6574b;
                        String str10 = c0577Il.f6575c;
                        Iterator it5 = it3;
                        if (str9.endsWith("libart.so") || (str9.startsWith("<anonymous") && str10.isEmpty())) {
                            it3 = it5;
                        } else {
                            C7271A c7271a = new C7271A();
                            c7271a.f48931l = str9;
                            c7271a.f48924e = str10;
                            Iterator it6 = it4;
                            c7271a.f48936q = String.format("0x%x", Long.valueOf(j8));
                            if (!c0577Il.f6577e.isEmpty()) {
                                long j9 = c0577Il.f6573a;
                                if (j8 >= j9) {
                                    c7271a.f48934o = String.format("0x%x", Long.valueOf(j8 - j9));
                                }
                            }
                            Boolean m30628j = str10.isEmpty() ? Boolean.FALSE : C6871W1.m30628j(str10, c6976c.f48049b, c6976c.f48050c);
                            String str11 = c6976c.f48051d;
                            c7271a.f48930k = Boolean.valueOf((m30628j != null && m30628j.booleanValue()) || (str11 != null && str9.startsWith(str11)));
                            arrayList14.add(0, c7271a);
                            it3 = it5;
                            it4 = it6;
                        }
                    }
                    Iterator it7 = it3;
                    C7273C c7273c = new C7273C();
                    c7273c.f48942a = arrayList14;
                    c7273c.f48945d = EnumC7272B.NONE;
                    HashMap hashMap4 = new HashMap();
                    for (C10755eG1 c10755eG1 : c11943lc2.f51670c) {
                        hashMap4.put(c10755eG1.f43997a, String.format("0x%x", Long.valueOf(c10755eG1.f43998b)));
                    }
                    c7273c.f48943b = hashMap4;
                    c7275e.f48956i = c7273c;
                    int i9 = c11943lc2.f51668a;
                    if (i5 == i9) {
                        c7275e.f48952e = Boolean.TRUE;
                        c7306v2.f49156e = c7273c;
                    }
                    int i10 = i8;
                    if (i10 == i9) {
                        c7275e.f48950c = C5126m4.i.f35958c0;
                        c7275e.f48955h = Boolean.TRUE;
                    }
                    arrayList13.add(c7275e);
                    i8 = i10;
                    it3 = it7;
                }
                c7230k2.f48847s = new C6819J0(arrayList13);
                return c7230k2;
            }
            int i11 = m6783g >>> 3;
            String str12 = str;
            int i12 = m6783g & 7;
            int i13 = i4;
            switch (i11) {
                case 1:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 0, i12);
                    int m6785i = (int) sl2.m6785i();
                    int[] m4583B = AbstractC0804Lz.m4583B(6);
                    int length = m4583B.length;
                    for (int i14 = 0; i14 < length && AbstractC0804Lz.m4582A(m4583B[i14]) != m6785i; i14++) {
                    }
                    i4 = i13;
                    break;
                case 2:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    sl2.m6782f();
                    i4 = i13;
                    break;
                case 3:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    sl2.m6782f();
                    i4 = i13;
                    break;
                case 4:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    sl2.m6782f();
                    i4 = i13;
                    break;
                case 5:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 0, i12);
                    i3 = (int) sl2.m6785i();
                    i4 = i13;
                    break;
                case 6:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 0, i12);
                    i4 = (int) sl2.m6785i();
                    break;
                case 7:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 0, i12);
                    sl2.m6785i();
                    i4 = i13;
                    break;
                case 8:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    sl2.m6782f();
                    i4 = i13;
                    break;
                case 9:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    arrayList5.add(sl2.m6782f());
                    i4 = i13;
                    break;
                case 10:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e = sl2.m6781e();
                    String str13 = str12;
                    String str14 = str13;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        int m6783g2 = m6781e.m6783g();
                        if (m6783g2 == 0) {
                            c1774aj = new C1774aj(i15, str13, i16, str14);
                            i4 = i13;
                            break;
                        } else {
                            int i17 = m6783g2 >>> 3;
                            int i18 = m6783g2 & 7;
                            switch (i17) {
                                case 1:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    i15 = (int) sl22.m6785i();
                                    break;
                                case 2:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 2, i18);
                                    str13 = sl22.m6782f();
                                    break;
                                case 3:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    i16 = (int) sl22.m6785i();
                                    break;
                                case 4:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 2, i18);
                                    str14 = sl22.m6782f();
                                    break;
                                case 5:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    sl22.m6779c();
                                    break;
                                case 6:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    sl22.m6785i();
                                    break;
                                case 7:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    sl22.m6785i();
                                    break;
                                case 8:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    sl22.m6779c();
                                    break;
                                case 9:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 0, i18);
                                    sl22.m6785i();
                                    break;
                                case 10:
                                    sl22 = m6781e;
                                    Sl2.m6778b(i17, 2, i18);
                                    AbstractC12602pe0.m33378q(sl22.m6781e());
                                    break;
                                default:
                                    m6781e.m6786j(i18);
                                    sl22 = m6781e;
                                    break;
                            }
                            m6781e = sl22;
                        }
                    }
                case 11:
                case 12:
                case 13:
                default:
                    sl28.m6786j(i12);
                    sl2 = sl28;
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 14:
                    sl2 = sl28;
                    arrayList = arrayList6;
                    Sl2.m6778b(i11, 2, i12);
                    str2 = sl2.m6782f();
                    i4 = i13;
                    break;
                case 15:
                    sl2 = sl28;
                    int i19 = 2;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e2 = sl2.m6781e();
                    while (true) {
                        int m6783g3 = m6781e2.m6783g();
                        if (m6783g3 == 0) {
                            arrayList = arrayList6;
                            arrayList7.add(new U81(15));
                            i4 = i13;
                            break;
                        } else {
                            int i20 = m6783g3 >>> 3;
                            int i21 = m6783g3 & 7;
                            if (i20 != 1) {
                                if (i20 != i19) {
                                    m6781e2.m6786j(i21);
                                } else {
                                    Sl2.m6778b(i20, i19, i21);
                                    Sl2 m6781e3 = m6781e2.m6781e();
                                    while (true) {
                                        int m6783g4 = m6781e3.m6783g();
                                        if (m6783g4 != 0) {
                                            int i22 = m6783g4 >>> 3;
                                            int i23 = m6783g4 & 7;
                                            Sl2 sl29 = m6781e2;
                                            if (i22 == 1) {
                                                sl24 = m6781e3;
                                                arrayList3 = arrayList6;
                                                Sl2.m6778b(i22, 0, i23);
                                                int m6785i2 = (int) sl24.m6785i();
                                                int[] m4583B2 = AbstractC0804Lz.m4583B(2);
                                                int length2 = m4583B2.length;
                                                for (int i24 = 0; i24 < length2 && AbstractC0804Lz.m4582A(m4583B2[i24]) != m6785i2; i24++) {
                                                }
                                            } else if (i22 == i19) {
                                                sl24 = m6781e3;
                                                arrayList3 = arrayList6;
                                                Sl2.m6778b(i22, 0, i23);
                                                int m6785i3 = (int) sl24.m6785i();
                                                int[] m4583B3 = AbstractC0804Lz.m4583B(6);
                                                int length3 = m4583B3.length;
                                                for (int i25 = 0; i25 < length3 && AbstractC0804Lz.m4582A(m4583B3[i25]) != m6785i3; i25++) {
                                                }
                                            } else if (i22 != 3) {
                                                m6781e3.m6786j(i23);
                                                sl24 = m6781e3;
                                                arrayList3 = arrayList6;
                                            } else {
                                                Sl2.m6778b(i22, i19, i23);
                                                Sl2 m6781e4 = m6781e3.m6781e();
                                                ArrayList arrayList15 = new ArrayList();
                                                ArrayList arrayList16 = new ArrayList();
                                                while (true) {
                                                    int m6783g5 = m6781e4.m6783g();
                                                    if (m6783g5 != 0) {
                                                        int i26 = m6783g5 >>> 3;
                                                        Sl2 sl210 = m6781e3;
                                                        int i27 = m6783g5 & 7;
                                                        switch (i26) {
                                                            case 1:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 0, i27);
                                                                m6781e4.m6785i();
                                                                break;
                                                            case 2:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 0, i27);
                                                                m6781e4.m6785i();
                                                                break;
                                                            case 3:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 0, i27);
                                                                m6781e4.m6785i();
                                                                break;
                                                            case 4:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 2, i27);
                                                                arrayList15.add(AbstractC12602pe0.m33377p(m6781e4.m6781e()));
                                                                break;
                                                            case 5:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 0, i27);
                                                                m6781e4.m6785i();
                                                                break;
                                                            case 6:
                                                                arrayList4 = arrayList6;
                                                                Sl2.m6778b(i26, 2, i27);
                                                                arrayList16.add(AbstractC12602pe0.m33377p(m6781e4.m6781e()));
                                                                break;
                                                            default:
                                                                m6781e4.m6786j(i27);
                                                                arrayList4 = arrayList6;
                                                                break;
                                                        }
                                                        m6781e3 = sl210;
                                                        arrayList6 = arrayList4;
                                                    } else {
                                                        sl24 = m6781e3;
                                                        arrayList3 = arrayList6;
                                                        Collections.unmodifiableList(arrayList15);
                                                        Collections.unmodifiableList(arrayList16);
                                                    }
                                                }
                                            }
                                            m6781e2 = sl29;
                                            m6781e3 = sl24;
                                            arrayList6 = arrayList3;
                                            i19 = 2;
                                        }
                                    }
                                }
                                sl23 = m6781e2;
                                arrayList2 = arrayList6;
                            } else {
                                sl23 = m6781e2;
                                arrayList2 = arrayList6;
                                Sl2.m6778b(i20, i19, i21);
                                sl23.m6782f();
                            }
                            m6781e2 = sl23;
                            arrayList6 = arrayList2;
                        }
                    }
                case 16:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 2, i12);
                    AbstractC12602pe0.m33379r(sl2.m6781e(), hashMap);
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 17:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e5 = sl2.m6781e();
                    long j10 = 0;
                    long j11 = 0;
                    long j12 = 0;
                    String str15 = str12;
                    String str16 = str15;
                    boolean z2 = false;
                    while (true) {
                        int m6783g6 = m6781e5.m6783g();
                        if (m6783g6 != 0) {
                            int i28 = m6783g6 >>> 3;
                            int i29 = m6783g6 & 7;
                            switch (i28) {
                                case 1:
                                    Sl2.m6778b(i28, 0, i29);
                                    j10 = m6781e5.m6785i();
                                    break;
                                case 2:
                                    Sl2.m6778b(i28, 0, i29);
                                    j11 = m6781e5.m6785i();
                                    break;
                                case 3:
                                    Sl2.m6778b(i28, 0, i29);
                                    j12 = m6781e5.m6785i();
                                    break;
                                case 4:
                                    Sl2.m6778b(i28, 0, i29);
                                    z2 = m6781e5.m6779c();
                                    break;
                                case 5:
                                    Sl2.m6778b(i28, 0, i29);
                                    m6781e5.m6779c();
                                    break;
                                case 6:
                                    Sl2.m6778b(i28, 0, i29);
                                    m6781e5.m6779c();
                                    break;
                                case 7:
                                    Sl2.m6778b(i28, 2, i29);
                                    str15 = m6781e5.m6782f();
                                    break;
                                case 8:
                                    Sl2.m6778b(i28, 2, i29);
                                    str16 = m6781e5.m6782f();
                                    break;
                                case 9:
                                    Sl2.m6778b(i28, 0, i29);
                                    m6781e5.m6785i();
                                    break;
                                default:
                                    m6781e5.m6786j(i29);
                                    break;
                            }
                        } else {
                            arrayList8.add(new C11444iZ0(str15, str16, j10, z2, j11, j12));
                            arrayList = arrayList6;
                            i4 = i13;
                            break;
                        }
                    }
                case 18:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e6 = sl2.m6781e();
                    ArrayList arrayList17 = new ArrayList();
                    while (true) {
                        int m6783g7 = m6781e6.m6783g();
                        if (m6783g7 == 0) {
                            arrayList9.add(new C0941O5(arrayList17));
                            arrayList = arrayList6;
                            i4 = i13;
                            break;
                        } else {
                            int i30 = m6783g7 >>> 3;
                            int i31 = m6783g7 & 7;
                            if (i30 == 1) {
                                sl25 = m6781e6;
                                Sl2.m6778b(i30, 2, i31);
                                sl25.m6782f();
                            } else if (i30 != 2) {
                                m6781e6.m6786j(i31);
                                sl25 = m6781e6;
                            } else {
                                Sl2.m6778b(i30, 2, i31);
                                Sl2 m6781e7 = m6781e6.m6781e();
                                while (true) {
                                    int m6783g8 = m6781e7.m6783g();
                                    if (m6783g8 != 0) {
                                        int i32 = m6783g8 >>> 3;
                                        int i33 = m6783g8 & 7;
                                        switch (i32) {
                                            case 1:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 2, i33);
                                                m6781e7.m6782f();
                                                break;
                                            case 2:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 0, i33);
                                                m6781e7.m6785i();
                                                break;
                                            case 3:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 0, i33);
                                                m6781e7.m6785i();
                                                break;
                                            case 4:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 0, i33);
                                                m6781e7.m6785i();
                                                break;
                                            case 5:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 2, i33);
                                                m6781e7.m6782f();
                                                break;
                                            case 6:
                                                sl26 = m6781e6;
                                                Sl2.m6778b(i32, 2, i33);
                                                m6781e7.m6782f();
                                                break;
                                            default:
                                                m6781e7.m6786j(i33);
                                                sl26 = m6781e6;
                                                break;
                                        }
                                        m6781e6 = sl26;
                                    } else {
                                        sl25 = m6781e6;
                                        arrayList17.add(new TA1(27));
                                    }
                                }
                            }
                            m6781e6 = sl25;
                        }
                    }
                case 19:
                    sl2 = sl28;
                    int i34 = 2;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e8 = sl2.m6781e();
                    while (true) {
                        int m6783g9 = m6781e8.m6783g();
                        if (m6783g9 == 0) {
                            arrayList10.add(new X81(23));
                            arrayList = arrayList6;
                            i4 = i13;
                            break;
                        } else {
                            int i35 = m6783g9 >>> 3;
                            int i36 = m6783g9 & 7;
                            if (i35 == 1) {
                                Sl2.m6778b(i35, 0, i36);
                                m6781e8.m6785i();
                            } else if (i35 == i34) {
                                Sl2.m6778b(i35, i34, i36);
                                m6781e8.m6782f();
                            } else if (i35 == 3) {
                                Sl2.m6778b(i35, i34, i36);
                                m6781e8.m6782f();
                            } else if (i35 != 4) {
                                m6781e8.m6786j(i36);
                            } else {
                                Sl2.m6778b(i35, 0, i36);
                                m6781e8.m6785i();
                            }
                            i34 = 2;
                        }
                    }
                case 20:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 0, i12);
                    sl2.m6785i();
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 21:
                    sl2 = sl28;
                    int i37 = 2;
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e9 = sl2.m6781e();
                    while (true) {
                        int m6783g10 = m6781e9.m6783g();
                        if (m6783g10 == 0) {
                            arrayList6.add(new X81(17));
                            arrayList = arrayList6;
                            i4 = i13;
                            break;
                        } else {
                            int i38 = m6783g10 >>> 3;
                            int i39 = m6783g10 & 7;
                            if (i38 == 1) {
                                Sl2.m6778b(i38, i37, i39);
                                m6781e9.m6780d();
                            } else if (i38 != i37) {
                                m6781e9.m6786j(i39);
                            } else {
                                Sl2.m6778b(i38, i37, i39);
                                m6781e9.m6780d();
                            }
                            i37 = 2;
                        }
                    }
                case 22:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 0, i12);
                    i2 = (int) sl2.m6785i();
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 23:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 0, i12);
                    sl2.m6779c();
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 24:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 0, i12);
                    int m6785i4 = (int) sl2.m6785i();
                    int[] m4583B4 = AbstractC0804Lz.m4583B(6);
                    int length4 = m4583B4.length;
                    for (int i40 = 0; i40 < length4 && AbstractC0804Lz.m4582A(m4583B4[i40]) != m6785i4; i40++) {
                    }
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 25:
                    sl2 = sl28;
                    Sl2.m6778b(i11, 2, i12);
                    AbstractC12602pe0.m33379r(sl2.m6781e(), hashMap2);
                    arrayList = arrayList6;
                    i4 = i13;
                    break;
                case 26:
                    Sl2.m6778b(i11, 2, i12);
                    Sl2 m6781e10 = sl28.m6781e();
                    ArrayList arrayList18 = new ArrayList();
                    while (true) {
                        int m6783g11 = m6781e10.m6783g();
                        if (m6783g11 == 0) {
                            sl2 = sl28;
                            Collections.unmodifiableList(arrayList18);
                            arrayList = arrayList6;
                            i4 = i13;
                            break;
                        } else {
                            Sl2 sl211 = sl28;
                            int i41 = m6783g11 >>> 3;
                            int i42 = m6783g11 & 7;
                            if (i41 == 1) {
                                sl27 = m6781e10;
                                Sl2.m6778b(i41, 0, i42);
                                sl27.m6785i();
                            } else if (i41 != 2) {
                                m6781e10.m6786j(i42);
                                sl27 = m6781e10;
                            } else {
                                Sl2.m6778b(i41, 2, i42);
                                Sl2 m6781e11 = m6781e10.m6781e();
                                while (true) {
                                    int m6783g12 = m6781e11.m6783g();
                                    if (m6783g12 != 0) {
                                        int i43 = m6783g12 >>> 3;
                                        int i44 = m6783g12 & 7;
                                        Sl2 sl212 = m6781e10;
                                        if (i43 == 1) {
                                            Sl2.m6778b(i43, 2, i44);
                                            AbstractC12602pe0.m33377p(m6781e11.m6781e());
                                        } else if (i43 == 2) {
                                            Sl2.m6778b(i43, 0, i44);
                                            m6781e11.m6785i();
                                        } else if (i43 != 3) {
                                            m6781e11.m6786j(i44);
                                        } else {
                                            Sl2.m6778b(i43, 0, i44);
                                            m6781e11.m6785i();
                                        }
                                        m6781e10 = sl212;
                                    } else {
                                        sl27 = m6781e10;
                                        arrayList18.add(new C9695Th1());
                                    }
                                }
                            }
                            m6781e10 = sl27;
                            sl28 = sl211;
                        }
                    }
            }
            str = str12;
            sl28 = sl2;
            arrayList6 = arrayList;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f48048a;
        if (inputStream != null) {
            inputStream.close();
        }
    }
}
