package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC0804Lz;
import p000.AbstractC1003P1;
import p000.AbstractC10499ck2;
import p000.AbstractC10989fk2;
import p000.AbstractC6401cz;
import p000.AbstractC8323vk;
import p000.C10045Zu1;
import p000.C10234b50;
import p000.C10532cv1;
import p000.C11098gP0;
import p000.C13893xZ1;
import p000.C8129ss;
import p000.Cu2;
import p000.F81;
import p000.Fu2;
import p000.GD0;
import p000.InterfaceC12007ly0;
import p000.InterfaceC12563pM1;
import p000.LV0;
import p000.RV0;
import p000.UV0;
import p000.Y40;
import sun.misc.Unsafe;

/* renamed from: androidx.datastore.preferences.protobuf.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1796g implements InterfaceC12563pM1 {

    /* renamed from: n */
    public static final int[] f20904n = new int[0];

    /* renamed from: o */
    public static final Unsafe f20905o = AbstractC10989fk2.m29612i();

    /* renamed from: a */
    public final int[] f20906a;

    /* renamed from: b */
    public final Object[] f20907b;

    /* renamed from: c */
    public final int f20908c;

    /* renamed from: d */
    public final int f20909d;

    /* renamed from: e */
    public final AbstractC1790a f20910e;

    /* renamed from: f */
    public final boolean f20911f;

    /* renamed from: g */
    public final int[] f20912g;

    /* renamed from: h */
    public final int f20913h;

    /* renamed from: i */
    public final int f20914i;

    /* renamed from: j */
    public final F81 f20915j;

    /* renamed from: k */
    public final C11098gP0 f20916k;

    /* renamed from: l */
    public final AbstractC1799j f20917l;

    /* renamed from: m */
    public final UV0 f20918m;

    public C1796g(int[] iArr, Object[] objArr, int i, int i2, AbstractC1790a abstractC1790a, int[] iArr2, int i3, int i4, F81 f81, C11098gP0 c11098gP0, AbstractC1799j abstractC1799j, C10234b50 c10234b50, UV0 uv0) {
        this.f20906a = iArr;
        this.f20907b = objArr;
        this.f20908c = i;
        this.f20909d = i2;
        this.f20911f = abstractC1790a instanceof AbstractC1794e;
        this.f20912g = iArr2;
        this.f20913h = i3;
        this.f20914i = i4;
        this.f20915j = f81;
        this.f20916k = c11098gP0;
        this.f20917l = abstractC1799j;
        this.f20910e = abstractC1790a;
        this.f20918m = uv0;
    }

    /* renamed from: F */
    public static Field m9696F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Field ", str, " for ");
            m4597n.append(cls.getName());
            m4597n.append(" not found. Known fields are ");
            m4597n.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m4597n.toString());
        }
    }

    /* renamed from: K */
    public static int m9697K(int i) {
        return (i & 267386880) >>> 20;
    }

    /* renamed from: p */
    public static boolean m9698p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1794e) {
            return ((AbstractC1794e) obj).m9689g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.C1796g m9699w(p000.C11845ky1 r36, p000.F81 r37, p000.C11098gP0 r38, androidx.datastore.preferences.protobuf.AbstractC1799j r39, p000.C10234b50 r40, p000.UV0 r41) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.m9699w(ky1, F81, gP0, androidx.datastore.preferences.protobuf.j, b50, UV0):androidx.datastore.preferences.protobuf.g");
    }

    /* renamed from: x */
    public static long m9700x(int i) {
        return i & 1048575;
    }

    /* renamed from: y */
    public static int m9701y(long j, Object obj) {
        return ((Integer) AbstractC10989fk2.f45173c.m11141h(j, obj)).intValue();
    }

    /* renamed from: z */
    public static long m9702z(long j, Object obj) {
        return ((Long) AbstractC10989fk2.f45173c.m11141h(j, obj)).longValue();
    }

    /* renamed from: A */
    public final int m9703A(int i) {
        if (i >= this.f20908c && i <= this.f20909d) {
            int[] iArr = this.f20906a;
            int length = (iArr.length / 3) - 1;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = (length + i2) >>> 1;
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                if (i == i5) {
                    return i4;
                }
                if (i < i5) {
                    length = i3 - 1;
                } else {
                    i2 = i3 + 1;
                }
            }
        }
        return -1;
    }

    /* renamed from: B */
    public final void m9704B(Object obj, long j, C1793d c1793d, InterfaceC12563pM1 interfaceC12563pM1, Y40 y40) {
        int mo9642v;
        this.f20916k.getClass();
        InterfaceC12007ly0 m29768a = C11098gP0.m29768a(j, obj);
        AbstractC6401cz abstractC6401cz = c1793d.f20899a;
        int i = c1793d.f20900b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            AbstractC1794e mo9714a = interfaceC12563pM1.mo9714a();
            c1793d.m9661b(mo9714a, interfaceC12563pM1, y40);
            interfaceC12563pM1.mo9716c(mo9714a);
            m29768a.add(mo9714a);
            if (abstractC6401cz.mo9624c() || c1793d.f20902d != 0) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == i);
        c1793d.f20902d = mo9642v;
    }

    /* renamed from: C */
    public final void m9705C(Object obj, int i, C1793d c1793d, InterfaceC12563pM1 interfaceC12563pM1, Y40 y40) {
        int mo9642v;
        this.f20916k.getClass();
        InterfaceC12007ly0 m29768a = C11098gP0.m29768a(i & 1048575, obj);
        AbstractC6401cz abstractC6401cz = c1793d.f20899a;
        int i2 = c1793d.f20900b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.m9609b();
        }
        do {
            AbstractC1794e mo9714a = interfaceC12563pM1.mo9714a();
            c1793d.m9662c(mo9714a, interfaceC12563pM1, y40);
            interfaceC12563pM1.mo9716c(mo9714a);
            m29768a.add(mo9714a);
            if (abstractC6401cz.mo9624c() || c1793d.f20902d != 0) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == i2);
        c1793d.f20902d = mo9642v;
    }

    /* renamed from: D */
    public final void m9706D(int i, C1793d c1793d, Object obj) {
        if ((536870912 & i) != 0) {
            c1793d.m9682w(2);
            AbstractC10989fk2.m29618o(obj, i & 1048575, c1793d.f20899a.mo9641u());
        } else if (!this.f20911f) {
            AbstractC10989fk2.m29618o(obj, i & 1048575, c1793d.m9664e());
        } else {
            c1793d.m9682w(2);
            AbstractC10989fk2.m29618o(obj, i & 1048575, c1793d.f20899a.mo9640t());
        }
    }

    /* renamed from: E */
    public final void m9707E(int i, C1793d c1793d, Object obj) {
        int i2 = 536870912 & i;
        C11098gP0 c11098gP0 = this.f20916k;
        if (i2 != 0) {
            c11098gP0.getClass();
            c1793d.m9678s(C11098gP0.m29768a(i & 1048575, obj), true);
        } else {
            c11098gP0.getClass();
            c1793d.m9678s(C11098gP0.m29768a(i & 1048575, obj), false);
        }
    }

    /* renamed from: G */
    public final void m9708G(int i, Object obj) {
        int i2 = this.f20906a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        AbstractC10989fk2.m29616m((1 << (i2 >>> 20)) | AbstractC10989fk2.f45173c.m11139f(j, obj), j, obj);
    }

    /* renamed from: H */
    public final void m9709H(int i, int i2, Object obj) {
        AbstractC10989fk2.m29616m(i, this.f20906a[i2 + 2] & 1048575, obj);
    }

    /* renamed from: I */
    public final void m9710I(Object obj, int i, AbstractC1790a abstractC1790a) {
        f20905o.putObject(obj, m9712L(i) & 1048575, abstractC1790a);
        m9708G(i, obj);
    }

    /* renamed from: J */
    public final void m9711J(Object obj, int i, int i2, AbstractC1790a abstractC1790a) {
        f20905o.putObject(obj, m9712L(i2) & 1048575, abstractC1790a);
        m9709H(i, i2, obj);
    }

    /* renamed from: L */
    public final int m9712L(int i) {
        return this.f20906a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x033c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0365  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9713M(java.lang.Object r34, p000.C13893xZ1 r35) {
        /*
            Method dump skipped, instructions count: 2528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.m9713M(java.lang.Object, xZ1):void");
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: a */
    public final AbstractC1794e mo9714a() {
        this.f20915j.getClass();
        return ((AbstractC1794e) this.f20910e).m9691i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.InterfaceC12563pM1
    /* renamed from: b */
    public final void mo9715b(Object obj, Object obj2) {
        Object obj3;
        if (!m9698p(obj)) {
            throw new IllegalArgumentException(AbstractC8323vk.m35201l(obj, "Mutating immutable message: "));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f20906a;
            if (i >= iArr.length) {
                AbstractC1798i.m9745k(this.f20917l, obj, obj2);
                return;
            }
            int m9712L = m9712L(i);
            long j = 1048575 & m9712L;
            int i2 = iArr[i];
            switch (m9697K(m9712L)) {
                case 0:
                    if (m9727n(i, obj2)) {
                        AbstractC10499ck2 abstractC10499ck2 = AbstractC10989fk2.f45173c;
                        obj3 = obj;
                        abstractC10499ck2.mo8245l(obj3, j, abstractC10499ck2.mo8241d(j, obj2));
                        m9708G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m9727n(i, obj2)) {
                        AbstractC10499ck2 abstractC10499ck22 = AbstractC10989fk2.f45173c;
                        abstractC10499ck22.mo8246m(obj, j, abstractC10499ck22.mo8242e(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29617n(obj, j, AbstractC10989fk2.f45173c.m11140g(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29617n(obj, j, AbstractC10989fk2.f45173c.m11140g(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29617n(obj, j, AbstractC10989fk2.f45173c.m11140g(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m9727n(i, obj2)) {
                        AbstractC10499ck2 abstractC10499ck23 = AbstractC10989fk2.f45173c;
                        abstractC10499ck23.mo8243j(obj, j, abstractC10499ck23.mo8240c(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29618o(obj, j, AbstractC10989fk2.f45173c.m11141h(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m9731s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29618o(obj, j, AbstractC10989fk2.f45173c.m11141h(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29617n(obj, j, AbstractC10989fk2.f45173c.m11140g(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29616m(AbstractC10989fk2.f45173c.m11139f(j, obj2), j, obj);
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m9727n(i, obj2)) {
                        AbstractC10989fk2.m29617n(obj, j, AbstractC10989fk2.f45173c.m11140g(j, obj2));
                        m9708G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m9731s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case 42:
                case 43:
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                case SDK_INIT_API_VALUE:
                case AD_START_EVENT_VALUE:
                case AD_CLICK_EVENT_VALUE:
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    this.f20916k.getClass();
                    AbstractC10499ck2 abstractC10499ck24 = AbstractC10989fk2.f45173c;
                    InterfaceC12007ly0 interfaceC12007ly0 = (InterfaceC12007ly0) abstractC10499ck24.m11141h(j, obj);
                    InterfaceC12007ly0 interfaceC12007ly02 = (InterfaceC12007ly0) abstractC10499ck24.m11141h(j, obj2);
                    int size = interfaceC12007ly0.size();
                    int size2 = interfaceC12007ly02.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC1003P1) interfaceC12007ly0).f11308a) {
                            interfaceC12007ly0 = ((C10532cv1) interfaceC12007ly0).m28623d(size2 + size);
                        }
                        interfaceC12007ly0.addAll(interfaceC12007ly02);
                    }
                    if (size > 0) {
                        interfaceC12007ly02 = interfaceC12007ly0;
                    }
                    AbstractC10989fk2.m29618o(obj, j, interfaceC12007ly02);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = AbstractC1798i.f20922a;
                    AbstractC10499ck2 abstractC10499ck25 = AbstractC10989fk2.f45173c;
                    Object m11141h = abstractC10499ck25.m11141h(j, obj);
                    Object m11141h2 = abstractC10499ck25.m11141h(j, obj2);
                    this.f20918m.getClass();
                    AbstractC10989fk2.m29618o(obj, j, UV0.m7319a(m11141h, m11141h2));
                    obj3 = obj;
                    break;
                case AD_REWARD_USER_VALUE:
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                case AD_VISIBILITY_VALUE:
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (m9729q(i2, i, obj2)) {
                        AbstractC10989fk2.m29618o(obj, j, AbstractC10989fk2.f45173c.m11141h(j, obj2));
                        m9709H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    m9732t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m9729q(i2, i, obj2)) {
                        AbstractC10989fk2.m29618o(obj, j, AbstractC10989fk2.f45173c.m11141h(j, obj2));
                        m9709H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    m9732t(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: c */
    public final void mo9716c(Object obj) {
        if (m9698p(obj)) {
            if (obj instanceof AbstractC1794e) {
                AbstractC1794e abstractC1794e = (AbstractC1794e) obj;
                abstractC1794e.m9692k(Integer.MAX_VALUE);
                abstractC1794e.memoizedHashCode = 0;
                abstractC1794e.m9690h();
            }
            int[] iArr = this.f20906a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int m9712L = m9712L(i);
                long j = 1048575 & m9712L;
                int m9697K = m9697K(m9712L);
                if (m9697K != 9) {
                    if (m9697K != 60 && m9697K != 68) {
                        switch (m9697K) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                            case 42:
                            case 43:
                            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                            case SDK_INIT_API_VALUE:
                            case AD_START_EVENT_VALUE:
                            case AD_CLICK_EVENT_VALUE:
                            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                                this.f20916k.getClass();
                                AbstractC1003P1 abstractC1003P1 = (AbstractC1003P1) ((InterfaceC12007ly0) AbstractC10989fk2.f45173c.m11141h(j, obj));
                                if (abstractC1003P1.f11308a) {
                                    abstractC1003P1.f11308a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = f20905o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f20918m.getClass();
                                    ((RV0) object).f13160a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m9729q(iArr[i], i, obj)) {
                        m9726m(i).mo9716c(f20905o.getObject(obj, j));
                    }
                }
                if (m9727n(i, obj)) {
                    m9726m(i).mo9716c(f20905o.getObject(obj, j));
                }
            }
            ((C1801l) this.f20917l).getClass();
            C1800k c1800k = ((AbstractC1794e) obj).unknownFields;
            if (c1800k.f20930e) {
                c1800k.f20930e = false;
            }
        }
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: d */
    public final boolean mo9717d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.f20913h) {
            int i7 = this.f20912g[i6];
            int[] iArr = this.f20906a;
            int i8 = iArr[i7];
            int m9712L = m9712L(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = f20905o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & m9712L) == 0 || m9728o(obj, i2, i, i3, i11)) {
                int m9697K = m9697K(m9712L);
                if (m9697K == 9 || m9697K == 17) {
                    if (m9728o(obj, i2, i, i3, i11)) {
                        if (!m9726m(i2).mo9717d(AbstractC10989fk2.f45173c.m11141h(m9712L & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (m9697K != 27) {
                        if (m9697K == 60 || m9697K == 68) {
                            if (m9729q(i8, i2, obj)) {
                                if (!m9726m(i2).mo9717d(AbstractC10989fk2.f45173c.m11141h(m9712L & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (m9697K != 49) {
                            if (m9697K != 50) {
                                continue;
                            } else {
                                Object m11141h = AbstractC10989fk2.f45173c.m11141h(m9712L & 1048575, obj);
                                this.f20918m.getClass();
                                RV0 rv0 = (RV0) m11141h;
                                if (rv0.isEmpty()) {
                                    continue;
                                } else {
                                    if (((Cu2) ((LV0) this.f20907b[(i2 / 3) * 2]).f8714a.f50021c).f2293a != Fu2.MESSAGE) {
                                        continue;
                                    } else {
                                        InterfaceC12563pM1 interfaceC12563pM1 = null;
                                        for (Object obj2 : rv0.values()) {
                                            if (interfaceC12563pM1 == null) {
                                                interfaceC12563pM1 = C10045Zu1.f19683c.m9091a(obj2.getClass());
                                            }
                                            if (!interfaceC12563pM1.mo9717d(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) AbstractC10989fk2.f45173c.m11141h(m9712L & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC12563pM1 m9726m = m9726m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m9726m.mo9717d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // p000.InterfaceC12563pM1
    /* renamed from: e */
    public final void mo9718e(java.lang.Object r19, androidx.datastore.preferences.protobuf.C1793d r20, p000.Y40 r21) {
        /*
            Method dump skipped, instructions count: 1874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.mo9718e(java.lang.Object, androidx.datastore.preferences.protobuf.d, Y40):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0323 A[SYNTHETIC] */
    @Override // p000.InterfaceC12563pM1
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo9719f(androidx.datastore.preferences.protobuf.AbstractC1794e r30) {
        /*
            Method dump skipped, instructions count: 2638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.mo9719f(androidx.datastore.preferences.protobuf.e):int");
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: g */
    public final void mo9720g(Object obj, C13893xZ1 c13893xZ1) {
        c13893xZ1.getClass();
        m9713M(obj, c13893xZ1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    @Override // p000.InterfaceC12563pM1
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo9721h(androidx.datastore.preferences.protobuf.AbstractC1794e r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.mo9721h(androidx.datastore.preferences.protobuf.e):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC1798i.m9746l(r5.m11141h(r7, r12), r5.m11141h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.m11140g(r7, r12) == r5.m11140g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.m11140g(r7, r12) == r5.m11140g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC1798i.m9746l(r5.m11141h(r7, r12), r5.m11141h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC1798i.m9746l(r5.m11141h(r7, r12), r5.m11141h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC1798i.m9746l(r5.m11141h(r7, r12), r5.m11141h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.mo8240c(r7, r12) == r5.mo8240c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.m11140g(r7, r12) == r5.m11140g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.m11139f(r7, r12) == r5.m11139f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.m11140g(r7, r12) == r5.m11140g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.m11140g(r7, r12) == r5.m11140g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo8242e(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo8242e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo8241d(r7, r12)) == java.lang.Double.doubleToLongBits(r5.mo8241d(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.AbstractC1798i.m9746l(r9.m11141h(r7, r12), r9.m11141h(r7, r13)) != false) goto L105;
     */
    @Override // p000.InterfaceC12563pM1
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo9722i(androidx.datastore.preferences.protobuf.AbstractC1794e r12, androidx.datastore.preferences.protobuf.AbstractC1794e r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.mo9722i(androidx.datastore.preferences.protobuf.e, androidx.datastore.preferences.protobuf.e):boolean");
    }

    /* renamed from: j */
    public final boolean m9723j(AbstractC1794e abstractC1794e, AbstractC1794e abstractC1794e2, int i) {
        return m9727n(i, abstractC1794e) == m9727n(i, abstractC1794e2);
    }

    /* renamed from: k */
    public final void m9724k(int i, Object obj, Object obj2) {
        int i2 = this.f20906a[i];
        if (AbstractC10989fk2.f45173c.m11141h(m9712L(i) & 1048575, obj) == null) {
            return;
        }
        m9725l(i);
    }

    /* renamed from: l */
    public final void m9725l(int i) {
        if (this.f20907b[GD0.m2520b(i, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: m */
    public final InterfaceC12563pM1 m9726m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f20907b;
        InterfaceC12563pM1 interfaceC12563pM1 = (InterfaceC12563pM1) objArr[i2];
        if (interfaceC12563pM1 != null) {
            return interfaceC12563pM1;
        }
        InterfaceC12563pM1 m9091a = C10045Zu1.f19683c.m9091a((Class) objArr[i2 + 1]);
        objArr[i2] = m9091a;
        return m9091a;
    }

    /* renamed from: n */
    public final boolean m9727n(int i, Object obj) {
        int i2 = this.f20906a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int m9712L = m9712L(i);
            long j2 = m9712L & 1048575;
            switch (m9697K(m9712L)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC10989fk2.f45173c.mo8241d(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC10989fk2.f45173c.mo8242e(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC10989fk2.f45173c.m11140g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC10989fk2.f45173c.m11140g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC10989fk2.f45173c.m11140g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC10989fk2.f45173c.mo8240c(j2, obj);
                case 8:
                    Object m11141h = AbstractC10989fk2.f45173c.m11141h(j2, obj);
                    if (m11141h instanceof String) {
                        return !((String) m11141h).isEmpty();
                    }
                    if (m11141h instanceof C8129ss) {
                        return !C8129ss.f57280c.equals(m11141h);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC10989fk2.f45173c.m11141h(j2, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C8129ss.f57280c.equals(AbstractC10989fk2.f45173c.m11141h(j2, obj));
                case 11:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC10989fk2.f45173c.m11140g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC10989fk2.f45173c.m11139f(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC10989fk2.f45173c.m11140g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC10989fk2.f45173c.m11141h(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & AbstractC10989fk2.f45173c.m11139f(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: o */
    public final boolean m9728o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? m9727n(i, obj) : (i3 & i4) != 0;
    }

    /* renamed from: q */
    public final boolean m9729q(int i, int i2, Object obj) {
        return AbstractC10989fk2.f45173c.m11139f((long) (this.f20906a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r0.mo9625d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9730r(java.lang.Object r9, int r10, java.lang.Object r11, p000.Y40 r12, androidx.datastore.preferences.protobuf.C1793d r13) {
        /*
            r8 = this;
            int r10 = r8.m9712L(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            ck2 r10 = p000.AbstractC10989fk2.f45173c
            java.lang.Object r10 = r10.m11141h(r0, r9)
            UV0 r2 = r8.f20918m
            if (r10 != 0) goto L20
            r2.getClass()
            RV0 r10 = p000.RV0.f13159b
            RV0 r10 = r10.m6399b()
            p000.AbstractC10989fk2.m29618o(r9, r0, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            RV0 r3 = (p000.RV0) r3
            boolean r3 = r3.f13160a
            if (r3 != 0) goto L37
            RV0 r3 = p000.RV0.f13159b
            RV0 r3 = r3.m6399b()
            p000.UV0.m7319a(r3, r10)
            p000.AbstractC10989fk2.m29618o(r9, r0, r3)
            r10 = r3
        L37:
            r2.getClass()
            RV0 r10 = (p000.RV0) r10
            LV0 r11 = (p000.LV0) r11
            jU r9 = r11.f8714a
            r11 = 2
            r13.m9682w(r11)
            cz r0 = r13.f20899a
            int r1 = r0.mo9643w()
            int r1 = r0.mo9626e(r1)
            java.lang.Object r2 = r9.f50022d
            java.lang.String r3 = ""
            r4 = r2
        L53:
            int r5 = r13.m9660a()     // Catch: java.lang.Throwable -> L77
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9d
            boolean r6 = r0.mo9624c()     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L63
            goto L9d
        L63:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L79
            boolean r5 = r13.m9683x()     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            if (r5 == 0) goto L71
            goto L53
        L71:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r5 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            throw r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
        L77:
            r9 = move-exception
            goto La4
        L79:
            java.lang.Object r5 = r9.f50021c     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            Cu2 r5 = (p000.Cu2) r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            java.lang.Object r4 = r13.m9668i(r5, r6, r12)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L53
        L86:
            java.lang.Object r5 = r9.f50020b     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            Cu2 r5 = (p000.Cu2) r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            r6 = 0
            java.lang.Object r3 = r13.m9668i(r5, r6, r6)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L53
        L90:
            boolean r5 = r13.m9683x()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L97
            goto L53
        L97:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r9 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L77
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L77
            throw r9     // Catch: java.lang.Throwable -> L77
        L9d:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.mo9625d(r1)
            return
        La4:
            r0.mo9625d(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C1796g.m9730r(java.lang.Object, int, java.lang.Object, Y40, androidx.datastore.preferences.protobuf.d):void");
    }

    /* renamed from: s */
    public final void m9731s(int i, Object obj, Object obj2) {
        if (m9727n(i, obj2)) {
            long m9712L = m9712L(i) & 1048575;
            Unsafe unsafe = f20905o;
            Object object = unsafe.getObject(obj2, m9712L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f20906a[i] + " is present but null: " + obj2);
            }
            InterfaceC12563pM1 m9726m = m9726m(i);
            if (!m9727n(i, obj)) {
                if (m9698p(object)) {
                    AbstractC1794e mo9714a = m9726m.mo9714a();
                    m9726m.mo9715b(mo9714a, object);
                    unsafe.putObject(obj, m9712L, mo9714a);
                } else {
                    unsafe.putObject(obj, m9712L, object);
                }
                m9708G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m9712L);
            if (!m9698p(object2)) {
                AbstractC1794e mo9714a2 = m9726m.mo9714a();
                m9726m.mo9715b(mo9714a2, object2);
                unsafe.putObject(obj, m9712L, mo9714a2);
                object2 = mo9714a2;
            }
            m9726m.mo9715b(object2, object);
        }
    }

    /* renamed from: t */
    public final void m9732t(int i, Object obj, Object obj2) {
        int[] iArr = this.f20906a;
        int i2 = iArr[i];
        if (m9729q(i2, i, obj2)) {
            long m9712L = m9712L(i) & 1048575;
            Unsafe unsafe = f20905o;
            Object object = unsafe.getObject(obj2, m9712L);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            InterfaceC12563pM1 m9726m = m9726m(i);
            if (!m9729q(i2, i, obj)) {
                if (m9698p(object)) {
                    AbstractC1794e mo9714a = m9726m.mo9714a();
                    m9726m.mo9715b(mo9714a, object);
                    unsafe.putObject(obj, m9712L, mo9714a);
                } else {
                    unsafe.putObject(obj, m9712L, object);
                }
                m9709H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m9712L);
            if (!m9698p(object2)) {
                AbstractC1794e mo9714a2 = m9726m.mo9714a();
                m9726m.mo9715b(mo9714a2, object2);
                unsafe.putObject(obj, m9712L, mo9714a2);
                object2 = mo9714a2;
            }
            m9726m.mo9715b(object2, object);
        }
    }

    /* renamed from: u */
    public final Object m9733u(int i, Object obj) {
        InterfaceC12563pM1 m9726m = m9726m(i);
        long m9712L = m9712L(i) & 1048575;
        if (!m9727n(i, obj)) {
            return m9726m.mo9714a();
        }
        Object object = f20905o.getObject(obj, m9712L);
        if (m9698p(object)) {
            return object;
        }
        AbstractC1794e mo9714a = m9726m.mo9714a();
        if (object != null) {
            m9726m.mo9715b(mo9714a, object);
        }
        return mo9714a;
    }

    /* renamed from: v */
    public final Object m9734v(int i, int i2, Object obj) {
        InterfaceC12563pM1 m9726m = m9726m(i2);
        if (!m9729q(i, i2, obj)) {
            return m9726m.mo9714a();
        }
        Object object = f20905o.getObject(obj, m9712L(i2) & 1048575);
        if (m9698p(object)) {
            return object;
        }
        AbstractC1794e mo9714a = m9726m.mo9714a();
        if (object != null) {
            m9726m.mo9715b(mo9714a, object);
        }
        return mo9714a;
    }
}
