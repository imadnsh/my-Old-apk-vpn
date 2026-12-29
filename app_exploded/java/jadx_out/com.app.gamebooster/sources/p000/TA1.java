package p000;

import android.os.Bundle;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.AbstractC1794e;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.ironsource.C5126m4;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TA1 implements InterfaceC13044sI1, InterfaceC9126Iu0, KQ1, W01, InterfaceC0409GG, InterfaceC2003cF, InterfaceC11192gy0, InterfaceC13694wH1, InterfaceC13169t40, G50 {

    /* renamed from: b */
    public static final TA1 f14520b = new TA1(1);

    /* renamed from: c */
    public static final TA1 f14521c = new TA1(2);

    /* renamed from: d */
    public static final TA1 f14522d = new TA1(3);

    /* renamed from: e */
    public static final TA1 f14523e = new TA1(4);

    /* renamed from: f */
    public static final TA1 f14524f = new TA1(6);

    /* renamed from: g */
    public static final TA1 f14525g = new TA1(7);

    /* renamed from: h */
    public static final C12732qP1 f14526h = new C12732qP1(17);

    /* renamed from: a */
    public final /* synthetic */ int f14527a;

    public /* synthetic */ TA1(int i) {
        this.f14527a = i;
    }

    /* renamed from: d */
    public static final String m6946d(int i) {
        C13497v42 c13497v42 = C8464xs.f60699c;
        return i == Integer.MAX_VALUE ? "" : String.valueOf(i);
    }

    /* renamed from: f */
    public static String[] m6947f(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: g */
    public static C0025AN m6948g(C0025AN c0025an) {
        C0025AN m163g;
        try {
            if (C0025AN.m160C(c0025an)) {
                AbstractC10379bz0.m10862n(c0025an);
                if (c0025an.m169p() instanceof InterfaceC1654Yy) {
                    C0091BN c0091bn = (C0091BN) ((InterfaceC1654Yy) c0025an.m169p());
                    synchronized (c0091bn) {
                        m163g = C0025AN.m163g(c0091bn.f1011d);
                    }
                    c0025an.close();
                    return m163g;
                }
            }
            C0025AN.m164h(c0025an);
            return null;
        } catch (Throwable th) {
            C0025AN.m164h(c0025an);
            throw th;
        }
    }

    /* renamed from: h */
    public static KD0 m6949h(String str) {
        EnumC12215nD0 enumC12215nD0;
        AbstractC10379bz0.m10865q(str, "representation");
        char charAt = str.charAt(0);
        EnumC12215nD0[] values = EnumC12215nD0.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC12215nD0 = null;
                break;
            }
            enumC12215nD0 = values[i];
            if (enumC12215nD0.m32650c().charAt(0) == charAt) {
                break;
            }
            i++;
        }
        if (enumC12215nD0 != null) {
            return new JD0(enumC12215nD0);
        }
        if (charAt == 'V') {
            return new JD0(null);
        }
        if (charAt == '[') {
            String substring = str.substring(1);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            return new HD0(m6949h(substring));
        }
        if (charAt == 'L') {
            AbstractC13814x12.m35592D0(str, ';');
        }
        String substring2 = str.substring(1, str.length() - 1);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        return new ID0(substring2);
    }

    /* renamed from: i */
    public static ID0 m6950i(String str) {
        AbstractC10379bz0.m10865q(str, "internalName");
        return new ID0(str);
    }

    /* renamed from: j */
    public static C8464xs m6951j(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object value = C8464xs.f60699c.getValue();
            AbstractC10379bz0.m10864p(value, "getValue(...)");
            String[] split = ((Pattern) value).split(str);
            if (!(split.length == 4)) {
                throw new IllegalArgumentException();
            }
            if (!AbstractC10379bz0.m10859k(split[0], "bytes")) {
                throw new IllegalArgumentException();
            }
            String str2 = split[1];
            AbstractC10379bz0.m10864p(str2, "get(...)");
            int parseInt = Integer.parseInt(str2);
            String str3 = split[2];
            AbstractC10379bz0.m10864p(str3, "get(...)");
            int parseInt2 = Integer.parseInt(str3);
            String str4 = split[3];
            AbstractC10379bz0.m10864p(str4, "get(...)");
            int parseInt3 = Integer.parseInt(str4);
            if (!(parseInt2 > parseInt)) {
                throw new IllegalArgumentException();
            }
            if (parseInt3 > parseInt2) {
                return parseInt2 < parseInt3 - 1 ? new C8464xs(parseInt, parseInt2) : new C8464xs(parseInt, Integer.MAX_VALUE);
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1)), e);
        }
    }

    /* renamed from: k */
    public static LinkedHashSet m6952k(String str, String... strArr) {
        AbstractC10379bz0.m10865q(str, "internalName");
        AbstractC10379bz0.m10865q(strArr, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + FilenameUtils.EXTENSION_SEPARATOR + str2);
        }
        return linkedHashSet;
    }

    /* renamed from: l */
    public static LinkedHashSet m6953l(String str, String... strArr) {
        AbstractC10379bz0.m10865q(strArr, "signatures");
        return m6952k("java/lang/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: m */
    public static LinkedHashSet m6954m(String str, String... strArr) {
        return m6952k("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: n */
    public static C8568zQ m6955n(AbstractC11967lk2 abstractC11967lk2, boolean z) {
        boolean z2;
        AbstractC10379bz0.m10865q(abstractC11967lk2, "type");
        if (abstractC11967lk2 instanceof C8568zQ) {
            return (C8568zQ) abstractC11967lk2;
        }
        abstractC11967lk2.mo362r0();
        if ((abstractC11967lk2.mo362r0().mo1043c() instanceof Eg2) || (abstractC11967lk2 instanceof B81)) {
            InterfaceC8602zx mo1043c = abstractC11967lk2.mo362r0().mo1043c();
            Fg2 fg2 = mo1043c instanceof Fg2 ? (Fg2) mo1043c : null;
            z2 = true;
            if (fg2 == null || fg2.f4458m) {
                z2 = (z && (abstractC11967lk2.mo362r0().mo1043c() instanceof Eg2)) ? Ug2.m7392e(abstractC11967lk2) : true ^ AbstractC10369bv2.m10802x(C13557vU1.f59082a.m35140q0(), AbstractC14007yB2.m36010N(abstractC11967lk2), C10977fg2.f45118g);
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            return null;
        }
        if (abstractC11967lk2 instanceof W80) {
            W80 w80 = (W80) abstractC11967lk2;
            AbstractC10379bz0.m10859k(w80.f16748b.mo362r0(), w80.f16749c.mo362r0());
        }
        return new C8568zQ(AbstractC14007yB2.m36010N(abstractC11967lk2).mo365w0(false), z);
    }

    /* renamed from: p */
    public static C13273tk1 m6956p() {
        float f = S72.f13672b;
        return new C13273tk1(f, S72.f13674d, f, 0);
    }

    /* renamed from: r */
    public static String m6957r(KD0 kd0) {
        String m32650c;
        AbstractC10379bz0.m10865q(kd0, "type");
        if (kd0 instanceof HD0) {
            return C5126m4.j.f36037d + m6957r(((HD0) kd0).f5578i);
        }
        if (kd0 instanceof JD0) {
            EnumC12215nD0 enumC12215nD0 = ((JD0) kd0).f6960i;
            return (enumC12215nD0 == null || (m32650c = enumC12215nD0.m32650c()) == null) ? "V" : m32650c;
        }
        if (kd0 instanceof ID0) {
            return GD0.m2531m(new StringBuilder("L"), ((ID0) kd0).f6239i, ';');
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C1448Vr(new Z81(13), 0);
    }

    @Override // p000.InterfaceC9126Iu0
    /* renamed from: a */
    public void mo1533a(C13697wJ0 c13697wJ0) {
        c13697wJ0.m35344a();
    }

    @Override // p000.G50
    /* renamed from: b */
    public void mo2487b(Object obj) {
        ((List) obj).clear();
    }

    @Override // p000.InterfaceC2003cF
    /* renamed from: c */
    public long mo6958c(long j, long j2) {
        float max = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        int i = QL1.f12418a;
        return floatToRawIntBits;
    }

    @Override // p000.InterfaceC11192gy0
    public Object convert(Object obj) {
        EnumC8173tT enumC8173tT;
        switch (((Integer) obj).intValue()) {
            case 0:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_UNSPECIFIED;
                break;
            case 1:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CUSTOM;
                break;
            case 2:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_STATE;
                break;
            case 3:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_COMPLETE_STATE;
                break;
            case 4:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CACHE;
                break;
            case 5:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_RECOVER;
                break;
            case 6:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_IS_RETRY;
                break;
            case 7:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_SOURCE;
                break;
            case 8:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_RESUMED;
                break;
            case 9:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_OFFERWALL;
                break;
            case 10:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_SIZE_KB;
                break;
            case 11:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_HOST;
                break;
            case 12:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_FAILED;
                break;
            case 13:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_PROTOCOL;
                break;
            case 14:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_REQUEST;
                break;
            case 15:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CONNECT_TIME;
                break;
            case 16:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_SECURE_CONNECT_TIME;
                break;
            case 17:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_REQUEST_TIME;
                break;
            case 18:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_DOMAIN_LOOKUP_TIME;
                break;
            case 19:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_RESPONSE_TIME;
                break;
            case 20:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_TASK_TIME;
                break;
            case 21:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_REQUEST_SIZE;
                break;
            case 22:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_RESPONSE_SIZE;
                break;
            case 23:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_PROVIDER;
                break;
            case 24:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_VERSION;
                break;
            case 25:
                enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_ADAPTER_VERSION;
                break;
            default:
                enumC8173tT = null;
                break;
        }
        return enumC8173tT == null ? EnumC8173tT.UNRECOGNIZED : enumC8173tT;
    }

    /* renamed from: e */
    public InterfaceC11202h11 m6959e(InterfaceC7869p7 interfaceC7869p7) {
        return new C1577Xp(false, interfaceC7869p7);
    }

    @Override // p000.KQ1
    public Object getDefaultValue() {
        return new I31(true);
    }

    /* renamed from: o */
    public InterfaceC11202h11 m6960o() {
        return new C1577Xp(true, C14046yV0.f61195f);
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f14527a) {
            case 21:
                Bundle bundle = (Bundle) obj;
                if (bundle != null) {
                    return AbstractC1609YI.m8514W(bundle, X81.f17440f);
                }
                return null;
            default:
                Pair pair = (Pair) obj;
                if (pair != null) {
                    return AbstractC1609YI.m8507P(pair, X81.f17440f);
                }
                return null;
        }
    }

    @Override // p000.KQ1
    public Object readFrom(InputStream inputStream, InterfaceC8489yF interfaceC8489yF) {
        byte[] bArr;
        AbstractC10379bz0.m10865q(inputStream, "input");
        try {
            C11172gr1 m29848o = C11172gr1.m29848o(inputStream);
            I31 i31 = new I31(false);
            AbstractC10193ar1[] abstractC10193ar1Arr = (AbstractC10193ar1[]) Arrays.copyOf(new AbstractC10193ar1[0], 0);
            AbstractC10379bz0.m10865q(abstractC10193ar1Arr, "pairs");
            i31.m3411e();
            if (abstractC10193ar1Arr.length > 0) {
                AbstractC10193ar1 abstractC10193ar1 = abstractC10193ar1Arr[0];
                throw null;
            }
            Map m29849m = m29848o.m29849m();
            AbstractC10379bz0.m10864p(m29849m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m29849m.entrySet()) {
                String str = (String) entry.getKey();
                C11824kr1 c11824kr1 = (C11824kr1) entry.getValue();
                AbstractC10379bz0.m10864p(str, "name");
                AbstractC10379bz0.m10864p(c11824kr1, "value");
                int m32077C = c11824kr1.m32077C();
                switch (m32077C == 0 ? -1 : AbstractC10520cr1.f42846a[AbstractC0804Lz.m4582A(m32077C)]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        i31.m3414h(new C10037Zq1(str), Boolean.valueOf(c11824kr1.m32078t()));
                        break;
                    case 2:
                        i31.m3414h(new C10037Zq1(str), Float.valueOf(c11824kr1.m32081x()));
                        break;
                    case 3:
                        i31.m3414h(new C10037Zq1(str), Double.valueOf(c11824kr1.m32080w()));
                        break;
                    case 4:
                        i31.m3414h(new C10037Zq1(str), Integer.valueOf(c11824kr1.m32082y()));
                        break;
                    case 5:
                        i31.m3414h(new C10037Zq1(str), Long.valueOf(c11824kr1.m32083z()));
                        break;
                    case 6:
                        C10037Zq1 m29889Z = AbstractC11188gw2.m29889Z(str);
                        String m32075A = c11824kr1.m32075A();
                        AbstractC10379bz0.m10864p(m32075A, "value.string");
                        i31.m3414h(m29889Z, m32075A);
                        break;
                    case 7:
                        C10037Zq1 m29891a0 = AbstractC11188gw2.m29891a0(str);
                        InterfaceC12007ly0 m31340n = c11824kr1.m32076B().m31340n();
                        AbstractC10379bz0.m10864p(m31340n, "value.stringSet.stringsList");
                        i31.m3414h(m29891a0, AbstractC8207tz.m34829y1(m31340n));
                        break;
                    case 8:
                        C10037Zq1 c10037Zq1 = new C10037Zq1(str);
                        C8129ss m32079u = c11824kr1.m32079u();
                        int size = m32079u.size();
                        if (size == 0) {
                            bArr = AbstractC12662py0.f55238b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m32079u.mo32837f(size, bArr2);
                            bArr = bArr2;
                        }
                        AbstractC10379bz0.m10864p(bArr, "value.bytes.toByteArray()");
                        i31.m3414h(c10037Zq1, bArr);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return i31.m10745d();
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Unable to parse preferences proto.", e);
        }
    }

    public String toString() {
        switch (this.f14527a) {
            case 15:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // p000.KQ1
    public Object writeTo(Object obj, OutputStream outputStream, InterfaceC8489yF interfaceC8489yF) {
        AbstractC1794e m3862a;
        Map mo3409a = ((AbstractC10356br1) obj).mo3409a();
        C10846er1 m29847n = C11172gr1.m29847n();
        for (Map.Entry entry : mo3409a.entrySet()) {
            C10037Zq1 c10037Zq1 = (C10037Zq1) entry.getKey();
            Object value = entry.getValue();
            String str = c10037Zq1.f19626a;
            if (value instanceof Boolean) {
                C11661jr1 m32065D = C11824kr1.m32065D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                m32065D.m3864c();
                C11824kr1.m32071q((C11824kr1) m32065D.f7325b, booleanValue);
                m3862a = m32065D.m3862a();
            } else if (value instanceof Float) {
                C11661jr1 m32065D2 = C11824kr1.m32065D();
                float floatValue = ((Number) value).floatValue();
                m32065D2.m3864c();
                C11824kr1.m32072r((C11824kr1) m32065D2.f7325b, floatValue);
                m3862a = m32065D2.m3862a();
            } else if (value instanceof Double) {
                C11661jr1 m32065D3 = C11824kr1.m32065D();
                double doubleValue = ((Number) value).doubleValue();
                m32065D3.m3864c();
                C11824kr1.m32069o((C11824kr1) m32065D3.f7325b, doubleValue);
                m3862a = m32065D3.m3862a();
            } else if (value instanceof Integer) {
                C11661jr1 m32065D4 = C11824kr1.m32065D();
                int intValue = ((Number) value).intValue();
                m32065D4.m3864c();
                C11824kr1.m32073s((C11824kr1) m32065D4.f7325b, intValue);
                m3862a = m32065D4.m3862a();
            } else if (value instanceof Long) {
                C11661jr1 m32065D5 = C11824kr1.m32065D();
                long longValue = ((Number) value).longValue();
                m32065D5.m3864c();
                C11824kr1.m32066l((C11824kr1) m32065D5.f7325b, longValue);
                m3862a = m32065D5.m3862a();
            } else if (value instanceof String) {
                C11661jr1 m32065D6 = C11824kr1.m32065D();
                m32065D6.m3864c();
                C11824kr1.m32067m((C11824kr1) m32065D6.f7325b, (String) value);
                m3862a = m32065D6.m3862a();
            } else if (value instanceof Set) {
                C11661jr1 m32065D7 = C11824kr1.m32065D();
                C11335hr1 m31339o = C11498ir1.m31339o();
                AbstractC10379bz0.m10863o(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                m31339o.m3864c();
                C11498ir1.m31337l((C11498ir1) m31339o.f7325b, (Set) value);
                m32065D7.m3864c();
                C11824kr1.m32068n((C11824kr1) m32065D7.f7325b, (C11498ir1) m31339o.m3862a());
                m3862a = m32065D7.m3862a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C11661jr1 m32065D8 = C11824kr1.m32065D();
                byte[] bArr = (byte[]) value;
                C8129ss c8129ss = C8129ss.f57280c;
                C8129ss m34447d = C8129ss.m34447d(0, bArr, bArr.length);
                m32065D8.m3864c();
                C11824kr1.m32070p((C11824kr1) m32065D8.f7325b, m34447d);
                m3862a = m32065D8.m3862a();
            }
            m29847n.getClass();
            str.getClass();
            m29847n.m3864c();
            C11172gr1.m29846l((C11172gr1) m29847n.f7325b).put(str, (C11824kr1) m3862a);
        }
        C11172gr1 c11172gr1 = (C11172gr1) m29847n.m3862a();
        int mo9613a = c11172gr1.mo9613a(null);
        Logger logger = C7440iz.f49665n;
        if (mo9613a > 4096) {
            mo9613a = 4096;
        }
        C7440iz c7440iz = new C7440iz((Hi2) outputStream, mo9613a);
        c11172gr1.mo9614b(c7440iz);
        if (c7440iz.f49670l > 0) {
            c7440iz.m31363C0();
        }
        return Ti2.f14964a;
    }
}
