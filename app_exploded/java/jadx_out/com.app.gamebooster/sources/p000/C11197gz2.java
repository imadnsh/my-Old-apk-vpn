package p000;

import android.content.Context;
import android.database.Cursor;
import android.media.MediaCodec;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.work.impl.WorkDatabase_Impl;
import com.adjust.sdk.OnSdkVersionReadListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.internal.C5651d;
import com.speedchecker.android.sdk.Room.AppDatabase_Impl;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.AbstractC6855S1;
import io.sentry.InterfaceC7262p0;
import java.io.DataInputStream;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.IOUtils;

/* renamed from: gz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11197gz2 implements OnSdkVersionReadListener, InterfaceC1177Re, IX0, InterfaceC14090yl1, InterfaceC6694hR, InterfaceC0048Ai, InterfaceC10629dZ0, InterfaceC10227b22, C50, InterfaceC13738wc1 {

    /* renamed from: d */
    public static final C9259Lf1 f45976d = new C9259Lf1();

    /* renamed from: e */
    public static final C9205Kf1 f45977e = new C9205Kf1();

    /* renamed from: a */
    public final /* synthetic */ int f45978a;

    /* renamed from: b */
    public Object f45979b;

    /* renamed from: c */
    public Object f45980c;

    public /* synthetic */ C11197gz2(int i, char c) {
        this.f45978a = i;
    }

    /* renamed from: t */
    public static C11197gz2 m29958t(InputStream inputStream) {
        String str;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte readByte = dataInputStream.readByte();
        if (readByte == 1) {
            str = "arm64-v8a";
        } else if (readByte == 2) {
            str = "armeabi-v7a";
        } else if (readByte == 3) {
            str = "x86_64";
        } else {
            if (readByte != 4) {
                throw new RuntimeException(AbstractC9327Mm1.m4805l(readByte, "Unrecognized arch id: "));
            }
            str = "x86";
        }
        int readShort = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readShort; i++) {
            byte[] bArr = new byte[dataInputStream.readShort() & 65535];
            dataInputStream.readFully(bArr);
            arrayList.add(new String(bArr, StandardCharsets.UTF_8));
        }
        return new C11197gz2(str, arrayList);
    }

    /* renamed from: v */
    public static C9913Xi1 m29959v(C9913Xi1 c9913Xi1, EnumC9766Uq0 enumC9766Uq0) {
        float f;
        int ordinal = enumC9766Uq0.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            f = 0.8f;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = 1.0f;
        }
        return C9913Xi1.m8237a(c9913Xi1, null, enumC9766Uq0, false, false, 0, 0, f, 0, 0, null, null, null, false, null, false, 65469);
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: a */
    public int mo8973a(InterfaceC9605Rq1 interfaceC9605Rq1) {
        return ((InterfaceC10629dZ0) this.f45979b).mo8973a(interfaceC9605Rq1);
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: b */
    public boolean mo8974b(C7647m c7647m) {
        return ((InterfaceC10629dZ0) this.f45979b).mo8974b(c7647m);
    }

    @Override // p000.InterfaceC14090yl1
    /* renamed from: c */
    public Object mo6137c(XD0 xd0, ArrayList arrayList) {
        Object obj;
        Object m34972o;
        obj = ((C8205tx) this.f45980c).get(AbstractC13019s81.m34065H(xd0));
        AbstractC10379bz0.m10864p(obj, "get(...)");
        U31 u31 = (U31) obj;
        Object obj2 = u31.f15158a.get();
        if (obj2 == null) {
            synchronized (u31) {
                obj2 = u31.f15158a.get();
                if (obj2 == null) {
                    obj2 = new C13928xl1();
                    u31.f15158a = new SoftReference(obj2);
                }
            }
        }
        C13928xl1 c13928xl1 = (C13928xl1) obj2;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new HF0((InterfaceC14176zF0) it.next()));
        }
        ConcurrentHashMap concurrentHashMap = c13928xl1.f60583a;
        Object obj3 = concurrentHashMap.get(arrayList2);
        if (obj3 == null) {
            try {
                m34972o = (InterfaceC14014yF0) ((Function2) this.f45979b).invoke(xd0, arrayList);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            C11574jI1 c11574jI1 = new C11574jI1(m34972o);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(arrayList2, c11574jI1);
            obj3 = putIfAbsent == null ? c11574jI1 : putIfAbsent;
        }
        return ((C11574jI1) obj3).f49919a;
    }

    @Override // p000.InterfaceC0048Ai
    public ListenableFuture call() {
        R20 r20 = (R20) this.f45979b;
        int i = R20.f12865e;
        if (r20.compareAndSet(Q20.f12160a, Q20.f12162c)) {
            return ((InterfaceC0048Ai) this.f45980c).call();
        }
        C10195as0 c10195as0 = C10195as0.f21550a;
        return c10195as0 != null ? c10195as0 : new C10195as0();
    }

    @Override // p000.InterfaceC1177Re
    /* renamed from: e */
    public void mo6138e(C1333U4 c1333u4) {
        ((CopyOnWriteArrayList) this.f45979b).remove(c1333u4);
    }

    @Override // p000.InterfaceC10227b22
    /* renamed from: f */
    public void mo10537f(C10064a22 c10064a22) {
        A31 a31 = (A31) this.f45980c;
        a31.m68a();
        F31 f31 = (F31) c10064a22.f19781b;
        Object[] objArr = f31.f3935b;
        long[] jArr = f31.f3936c;
        int i = f31.f3938e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object m1494b = ((DL0) this.f45979b).m1494b(obj);
            int m71d = a31.m71d(m1494b);
            int i3 = m71d >= 0 ? a31.f39c[m71d] : 0;
            if (i3 == 7) {
                c10064a22.remove(obj);
            } else {
                a31.m74g(i3 + 1, m1494b);
            }
            i = i2;
        }
    }

    @Override // p000.InterfaceC10227b22
    /* renamed from: g */
    public boolean mo10538g(Object obj, Object obj2) {
        DL0 dl0 = (DL0) this.f45979b;
        return AbstractC10379bz0.m10859k(dl0.m1494b(obj), dl0.m1494b(obj2));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new C10547d01((Context) ((C0332F4) this.f45979b).f3952a, (C7948qH) ((C13132sr2) this.f45980c).get());
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: h */
    public C0025AN mo8980h(Object obj, C0025AN c0025an) {
        ((InterfaceC10955fZ0) this.f45980c).mo5149E(obj);
        return ((InterfaceC10629dZ0) this.f45979b).mo8980h(obj, c0025an);
    }

    /* renamed from: i */
    public Dy2 m29960i(String str) {
        AppDatabase_Impl appDatabase_Impl = (AppDatabase_Impl) this.f45979b;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT * FROM mlsdata WHERE `key`=?");
        m35348e.mo30084J(1, str);
        appDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(appDatabase_Impl, m35348e, false);
        try {
            int m34329E = AbstractC13100sh0.m34329E(m34696Q, "key");
            int m34329E2 = AbstractC13100sh0.m34329E(m34696Q, "loc");
            Dy2 dy2 = null;
            if (m34696Q.moveToFirst()) {
                Dy2 dy22 = new Dy2();
                if (m34696Q.isNull(m34329E)) {
                    dy22.f3044a = null;
                } else {
                    dy22.f3044a = m34696Q.getString(m34329E);
                }
                if (m34696Q.isNull(m34329E2)) {
                    dy22.f3045b = null;
                } else {
                    dy22.f3045b = m34696Q.getString(m34329E2);
                }
                dy2 = dy22;
            }
            m34696Q.close();
            m35348e.release();
            return dy2;
        } catch (Throwable th) {
            m34696Q.close();
            m35348e.release();
            throw th;
        }
    }

    /* renamed from: j */
    public B82 m29961j(List list) {
        InterfaceC6572fZ interfaceC6572fZ;
        InterfaceC6572fZ interfaceC6572fZ2 = null;
        try {
            int size = list.size();
            int i = 0;
            InterfaceC6572fZ interfaceC6572fZ3 = null;
            while (i < size) {
                try {
                    interfaceC6572fZ = (InterfaceC6572fZ) list.get(i);
                } catch (Exception e) {
                    e = e;
                    interfaceC6572fZ2 = interfaceC6572fZ3;
                }
                try {
                    interfaceC6572fZ.mo458a((C1970bj) this.f45980c);
                    i++;
                    interfaceC6572fZ3 = interfaceC6572fZ;
                } catch (Exception e2) {
                    e = e2;
                    interfaceC6572fZ2 = interfaceC6572fZ;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((C1774aj) ((C1970bj) this.f45980c).f21967f).m9337n());
                    sb2.append(", composition=");
                    sb2.append(((C1970bj) this.f45980c).m10704c());
                    sb2.append(", selection=");
                    C1970bj c1970bj = (C1970bj) this.f45980c;
                    sb2.append((Object) C13512v92.m35093h(AbstractC10369bv2.m10785g(c1970bj.f21963b, c1970bj.f21964c)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    AbstractC8207tz.m34801W0(list, sb, IOUtils.LINE_SEPARATOR_UNIX, null, null, new C7507k0(interfaceC6572fZ2, this), 60);
                    String sb3 = sb.toString();
                    AbstractC10379bz0.m10864p(sb3, "toString(...)");
                    throw new RuntimeException(sb3, e);
                }
            }
            C1970bj c1970bj2 = (C1970bj) this.f45980c;
            c1970bj2.getClass();
            C8380wd c8380wd = new C8380wd(((C1774aj) c1970bj2.f21967f).toString());
            C1970bj c1970bj3 = (C1970bj) this.f45980c;
            long m10785g = AbstractC10369bv2.m10785g(c1970bj3.f21963b, c1970bj3.f21964c);
            C13512v92 c13512v92 = C13512v92.m35092g(((B82) this.f45979b).f883b) ? null : new C13512v92(m10785g);
            B82 b82 = new B82(c8380wd, c13512v92 != null ? c13512v92.f58877a : AbstractC10369bv2.m10785g(C13512v92.m35090e(m10785g), C13512v92.m35091f(m10785g)), ((C1970bj) this.f45980c).m10704c());
            this.f45979b = b82;
            return b82;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: k */
    public void m29962k() {
        this.f45979b = null;
        this.f45980c = null;
    }

    @Override // p000.IX0
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1119Qi mo3600d(HX0 hx0) {
        MediaCodec mediaCodec;
        MX0 cy1;
        int i;
        C1119Qi c1119Qi;
        String str = hx0.f5836a.f10236a;
        C1119Qi c1119Qi2 = null;
        try {
            TraceUtil.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                Format format = hx0.f5838c;
                int i2 = Util.SDK_INT;
                try {
                    if (i2 >= 34) {
                        if (i2 < 35) {
                            if (MimeTypes.isVideo(format.sampleMimeType)) {
                            }
                        }
                        cy1 = new CY1(mediaCodec);
                        i = 4;
                        c1119Qi = new C1119Qi(mediaCodec, (HandlerThread) ((C1048Pi) this.f45979b).get(), cy1);
                        TraceUtil.endSection();
                        C1119Qi.m6090n(c1119Qi, hx0.f5837b, hx0.f5839d, hx0.f5840e, i);
                        return c1119Qi;
                    }
                    TraceUtil.endSection();
                    C1119Qi.m6090n(c1119Qi, hx0.f5837b, hx0.f5839d, hx0.f5840e, i);
                    return c1119Qi;
                } catch (Exception e) {
                    e = e;
                    c1119Qi2 = c1119Qi;
                    if (c1119Qi2 != null) {
                        c1119Qi2.release();
                    } else if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
                cy1 = new C1246Si(mediaCodec, (HandlerThread) ((C1048Pi) this.f45980c).get());
                i = 0;
                c1119Qi = new C1119Qi(mediaCodec, (HandlerThread) ((C1048Pi) this.f45979b).get(), cy1);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodec = null;
        }
    }

    /* renamed from: m */
    public void m29964m(InterfaceC9589Ri1 interfaceC9589Ri1) {
        Object value;
        C9913Xi1 c9913Xi1;
        EnumC9766Uq0 enumC9766Uq0;
        EnumC9766Uq0 enumC9766Uq02;
        AbstractC10379bz0.m10865q(interfaceC9589Ri1, "intent");
        C11037g02 c11037g02 = (C11037g02) this.f45979b;
        do {
            value = c11037g02.getValue();
            c9913Xi1 = (C9913Xi1) value;
            if (interfaceC9589Ri1.equals(C8887Ei1.f3604a)) {
                c9913Xi1 = m29959v(c9913Xi1, EnumC9766Uq0.f15765c);
            } else if (interfaceC9589Ri1.equals(C14243zi1.f61972a)) {
                int ordinal = c9913Xi1.f17919b.ordinal();
                if (ordinal == 0) {
                    enumC9766Uq02 = EnumC9766Uq0.f15765c;
                } else if (ordinal == 1) {
                    enumC9766Uq02 = EnumC9766Uq0.f15765c;
                } else {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    enumC9766Uq02 = EnumC9766Uq0.f15764b;
                }
                c9913Xi1 = m29959v(c9913Xi1, enumC9766Uq02);
            } else if (interfaceC9589Ri1 instanceof C13919xi1) {
                int ordinal2 = c9913Xi1.f17919b.ordinal();
                if (ordinal2 == 0) {
                    enumC9766Uq0 = EnumC9766Uq0.f15763a;
                } else if (ordinal2 == 1) {
                    enumC9766Uq0 = ((C13919xi1) interfaceC9589Ri1).f60547a ? EnumC9766Uq0.f15763a : EnumC9766Uq0.f15764b;
                } else {
                    if (ordinal2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    enumC9766Uq0 = EnumC9766Uq0.f15764b;
                }
                c9913Xi1 = m29959v(c9913Xi1, enumC9766Uq0);
            } else if (interfaceC9589Ri1.equals(C8671Ai1.f469a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, EnumC9967Yi1.f18788a, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65534);
            } else if (interfaceC9589Ri1.equals(C8779Ci1.f2170a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, EnumC9967Yi1.f18790c, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65534);
            } else if (interfaceC9589Ri1.equals(C8833Di1.f2859a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, EnumC9967Yi1.f18789b, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65534);
            } else if (interfaceC9589Ri1.equals(C8725Bi1.f1248a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, true, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65531);
            } else if (interfaceC9589Ri1.equals(C14081yi1.f61344a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65531);
            } else if (interfaceC9589Ri1.equals(C9535Qi1.f12626a)) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, !c9913Xi1.f17921d, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65527);
            } else if (interfaceC9589Ri1 instanceof C9373Ni1) {
                c9913Xi1 = m29959v(c9913Xi1, ((C9373Ni1) interfaceC9589Ri1).f10394a);
            } else if (interfaceC9589Ri1 instanceof C9265Li1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, C10987fk0.m29587r(((C9265Li1) interfaceC9589Ri1).f8831a, 0, 100), 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65519);
            } else if (interfaceC9589Ri1 instanceof C9481Pi1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, C10987fk0.m29587r(((C9481Pi1) interfaceC9589Ri1).f11804a, 80, 200), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 65503);
            } else if (interfaceC9589Ri1 instanceof C9427Oi1) {
                C9427Oi1 c9427Oi1 = (C9427Oi1) interfaceC9589Ri1;
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9427Oi1.f11067a, c9427Oi1.f11068b, null, null, null, false, null, false, 65151);
            } else if (interfaceC9589Ri1 instanceof C13756wi1) {
                if (!c9913Xi1.f17921d) {
                    C13756wi1 c13756wi1 = (C13756wi1) interfaceC9589Ri1;
                    c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9913Xi1.f17925h + c13756wi1.f59898a, c9913Xi1.f17926i + c13756wi1.f59899b, null, null, null, false, null, false, 65151);
                }
            } else if (interfaceC9589Ri1 instanceof C9157Ji1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, ((C9157Ji1) interfaceC9589Ri1).f7360a, null, null, false, null, false, 65023);
            } else if (interfaceC9589Ri1 instanceof C8995Gi1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, ((C8995Gi1) interfaceC9589Ri1).f5195a, null, false, null, false, 64511);
            } else if (interfaceC9589Ri1 instanceof C9103Ii1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, ((C9103Ii1) interfaceC9589Ri1).f6547a, false, null, false, 63487);
            } else if (interfaceC9589Ri1 instanceof C9211Ki1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, false, 61439);
            } else if (interfaceC9589Ri1 instanceof C8941Fi1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, ((C8941Fi1) interfaceC9589Ri1).f4490a, null, false, 57343);
            } else if (interfaceC9589Ri1 instanceof C9319Mi1) {
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, ((C9319Mi1) interfaceC9589Ri1).f9571a, false, 49151);
            } else {
                if (!(interfaceC9589Ri1 instanceof C9049Hi1)) {
                    throw new NoWhenBranchMatchedException();
                }
                c9913Xi1 = C9913Xi1.m8237a(c9913Xi1, null, null, false, false, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, null, null, null, false, null, ((C9049Hi1) interfaceC9589Ri1).f5943a, 32767);
            }
        } while (!c11037g02.m29680i(value, c9913Xi1));
    }

    /* renamed from: n */
    public Object m29965n(InterfaceC12639pq1 interfaceC12639pq1) {
        HashMap hashMap = (HashMap) this.f45980c;
        C9426Oi0 c9426Oi0 = (C9426Oi0) hashMap.get(interfaceC12639pq1);
        if (c9426Oi0 == null) {
            c9426Oi0 = new C9426Oi0(interfaceC12639pq1);
            hashMap.put(interfaceC12639pq1, c9426Oi0);
        } else {
            interfaceC12639pq1.mo7005a();
        }
        C9426Oi0 c9426Oi02 = c9426Oi0.f11066d;
        c9426Oi02.f11065c = c9426Oi0.f11065c;
        c9426Oi0.f11065c.f11066d = c9426Oi02;
        C9426Oi0 c9426Oi03 = (C9426Oi0) this.f45979b;
        c9426Oi0.f11066d = c9426Oi03;
        C9426Oi0 c9426Oi04 = c9426Oi03.f11065c;
        c9426Oi0.f11065c = c9426Oi04;
        c9426Oi04.f11066d = c9426Oi0;
        c9426Oi0.f11066d.f11065c = c9426Oi0;
        ArrayList arrayList = c9426Oi0.f11064b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return c9426Oi0.f11064b.remove(size - 1);
        }
        return null;
    }

    /* renamed from: o */
    public ArrayList m29966o(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f45979b;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.DependencyDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            ArrayList arrayList = new ArrayList(m34696Q.getCount());
            while (m34696Q.moveToNext()) {
                arrayList.add(m34696Q.isNull(0) ? null : m34696Q.getString(0));
            }
            return arrayList;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    @Override // com.adjust.sdk.OnSdkVersionReadListener
    public void onSdkVersionRead(String str) {
        Callback callback = (Callback) this.f45979b;
        if (callback != null) {
            if (str == null) {
                callback.invoke(null);
            } else {
                callback.invoke(GD0.m2530l((String) this.f45980c, "@", new StringBuilder(), str));
            }
        }
    }

    /* renamed from: p */
    public boolean m29967p(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f45979b;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.DependencyDao") : null;
        C13698wJ1 m35348e = C13698wJ1.m35348e(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            m35348e.mo30087a0(1);
        } else {
            m35348e.mo30084J(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor m34696Q = AbstractC13263th0.m34696Q(workDatabase_Impl, m35348e, false);
        try {
            if (m34696Q.moveToFirst()) {
                z = m34696Q.getInt(0) != 0;
            }
            return z;
        } finally {
            m34696Q.close();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            m35348e.release();
        }
    }

    /* renamed from: q */
    public void m29968q(AbstractC9313Mf1 abstractC9313Mf1) {
        C12246nS1 c12246nS1 = (C12246nS1) this.f45980c;
        ((C13330u31) this.f45979b).m34838j(abstractC9313Mf1);
        if (abstractC9313Mf1 instanceof C9259Lf1) {
            c12246nS1.m32702h((C9259Lf1) abstractC9313Mf1);
        } else if (abstractC9313Mf1 instanceof C9151Jf1) {
            c12246nS1.m32703i(((C9151Jf1) abstractC9313Mf1).f7326a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022f, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0200 A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TryCatch #2 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:19:0x0062, B:27:0x022f, B:28:0x0074, B:29:0x0082, B:38:0x00bf, B:44:0x0086, B:47:0x0096, B:50:0x00a0, B:53:0x00aa, B:56:0x00cd, B:57:0x00d5, B:63:0x014a, B:66:0x0151, B:67:0x0169, B:69:0x016c, B:72:0x0177, B:73:0x018f, B:75:0x0192, B:78:0x019d, B:79:0x01b5, B:81:0x01b8, B:84:0x01c2, B:85:0x01da, B:87:0x01dd, B:90:0x01e7, B:91:0x01ff, B:92:0x0200, B:94:0x020d, B:96:0x021a, B:98:0x0223, B:101:0x00da, B:104:0x00e5, B:107:0x00f0, B:110:0x00f9, B:113:0x0104, B:116:0x010e, B:119:0x0118, B:122:0x0122, B:125:0x012c, B:128:0x0136, B:131:0x022c), top: B:18:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020d A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TryCatch #2 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:19:0x0062, B:27:0x022f, B:28:0x0074, B:29:0x0082, B:38:0x00bf, B:44:0x0086, B:47:0x0096, B:50:0x00a0, B:53:0x00aa, B:56:0x00cd, B:57:0x00d5, B:63:0x014a, B:66:0x0151, B:67:0x0169, B:69:0x016c, B:72:0x0177, B:73:0x018f, B:75:0x0192, B:78:0x019d, B:79:0x01b5, B:81:0x01b8, B:84:0x01c2, B:85:0x01da, B:87:0x01dd, B:90:0x01e7, B:91:0x01ff, B:92:0x0200, B:94:0x020d, B:96:0x021a, B:98:0x0223, B:101:0x00da, B:104:0x00e5, B:107:0x00f0, B:110:0x00f9, B:113:0x0104, B:116:0x010e, B:119:0x0118, B:122:0x0122, B:125:0x012c, B:128:0x0136, B:131:0x022c), top: B:18:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021a A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TryCatch #2 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:19:0x0062, B:27:0x022f, B:28:0x0074, B:29:0x0082, B:38:0x00bf, B:44:0x0086, B:47:0x0096, B:50:0x00a0, B:53:0x00aa, B:56:0x00cd, B:57:0x00d5, B:63:0x014a, B:66:0x0151, B:67:0x0169, B:69:0x016c, B:72:0x0177, B:73:0x018f, B:75:0x0192, B:78:0x019d, B:79:0x01b5, B:81:0x01b8, B:84:0x01c2, B:85:0x01da, B:87:0x01dd, B:90:0x01e7, B:91:0x01ff, B:92:0x0200, B:94:0x020d, B:96:0x021a, B:98:0x0223, B:101:0x00da, B:104:0x00e5, B:107:0x00f0, B:110:0x00f9, B:113:0x0104, B:116:0x010e, B:119:0x0118, B:122:0x0122, B:125:0x012c, B:128:0x0136, B:131:0x022c), top: B:18:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0223 A[Catch: IOException -> 0x0090, XmlPullParserException -> 0x0093, TryCatch #2 {IOException -> 0x0090, XmlPullParserException -> 0x0093, blocks: (B:19:0x0062, B:27:0x022f, B:28:0x0074, B:29:0x0082, B:38:0x00bf, B:44:0x0086, B:47:0x0096, B:50:0x00a0, B:53:0x00aa, B:56:0x00cd, B:57:0x00d5, B:63:0x014a, B:66:0x0151, B:67:0x0169, B:69:0x016c, B:72:0x0177, B:73:0x018f, B:75:0x0192, B:78:0x019d, B:79:0x01b5, B:81:0x01b8, B:84:0x01c2, B:85:0x01da, B:87:0x01dd, B:90:0x01e7, B:91:0x01ff, B:92:0x0200, B:94:0x020d, B:96:0x021a, B:98:0x0223, B:101:0x00da, B:104:0x00e5, B:107:0x00f0, B:110:0x00f9, B:113:0x0104, B:116:0x010e, B:119:0x0118, B:122:0x0122, B:125:0x012c, B:128:0x0136, B:131:0x022c), top: B:18:0x0062 }] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m29969r(android.content.Context r14, android.content.res.XmlResourceParser r15) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11197gz2.m29969r(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    /* renamed from: s */
    public void m29970s(InterfaceC12639pq1 interfaceC12639pq1, Object obj) {
        HashMap hashMap = (HashMap) this.f45980c;
        C9426Oi0 c9426Oi0 = (C9426Oi0) hashMap.get(interfaceC12639pq1);
        if (c9426Oi0 == null) {
            c9426Oi0 = new C9426Oi0(interfaceC12639pq1);
            c9426Oi0.f11066d = c9426Oi0;
            C9426Oi0 c9426Oi02 = (C9426Oi0) this.f45979b;
            c9426Oi0.f11066d = c9426Oi02.f11066d;
            c9426Oi0.f11065c = c9426Oi02;
            c9426Oi02.f11066d = c9426Oi0;
            c9426Oi0.f11066d.f11065c = c9426Oi0;
            hashMap.put(interfaceC12639pq1, c9426Oi0);
        } else {
            interfaceC12639pq1.mo7005a();
        }
        if (c9426Oi0.f11064b == null) {
            c9426Oi0.f11064b = new ArrayList();
        }
        c9426Oi0.f11064b.add(obj);
    }

    public String toString() {
        switch (this.f45978a) {
            case 10:
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.f45979b);
                sb.append("(");
                return AbstractC0804Lz.m4595l((String) this.f45980c, ")", sb);
            case 13:
                return ((InterfaceC0048Ai) this.f45980c).toString();
            case 16:
                StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
                C9426Oi0 c9426Oi0 = (C9426Oi0) this.f45979b;
                C9426Oi0 c9426Oi02 = c9426Oi0.f11065c;
                boolean z = false;
                while (!c9426Oi02.equals(c9426Oi0)) {
                    sb2.append('{');
                    sb2.append(c9426Oi02.f11063a);
                    sb2.append(':');
                    ArrayList arrayList = c9426Oi02.f11064b;
                    sb2.append(arrayList != null ? arrayList.size() : 0);
                    sb2.append("}, ");
                    c9426Oi02 = c9426Oi02.f11065c;
                    z = true;
                }
                if (z) {
                    sb2.delete(sb2.length() - 2, sb2.length());
                }
                sb2.append(" )");
                return sb2.toString();
            case 28:
                String str = "[ ";
                if (((CX1) this.f45979b) != null) {
                    for (int i = 0; i < 9; i++) {
                        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
                        m35205p.append(((CX1) this.f45979b).f1991h[i]);
                        m35205p.append(" ");
                        str = m35205p.toString();
                    }
                }
                StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "] ");
                m4816w.append((CX1) this.f45979b);
                return m4816w.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public Object m29971u() {
        C9426Oi0 c9426Oi0 = (C9426Oi0) this.f45979b;
        C9426Oi0 c9426Oi02 = c9426Oi0.f11066d;
        while (true) {
            boolean equals = c9426Oi02.equals(c9426Oi0);
            Object obj = c9426Oi02.f11063a;
            if (equals) {
                return null;
            }
            ArrayList arrayList = c9426Oi02.f11064b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object remove = size > 0 ? c9426Oi02.f11064b.remove(size - 1) : null;
            if (remove != null) {
                return remove;
            }
            C9426Oi0 c9426Oi03 = c9426Oi02.f11066d;
            c9426Oi03.f11065c = c9426Oi02.f11065c;
            c9426Oi02.f11065c.f11066d = c9426Oi03;
            ((HashMap) this.f45980c).remove(obj);
            ((InterfaceC12639pq1) obj).mo7005a();
            c9426Oi02 = c9426Oi02.f11066d;
        }
    }

    /* renamed from: w */
    public void m29972w(int i, C1774aj c1774aj) {
        Iterator it = (Iterator) this.f45979b;
        while (true) {
            Map.Entry entry = (Map.Entry) this.f45980c;
            if (entry == null || ((C9474Pf0) entry.getKey()).f11739a >= i) {
                return;
            }
            C9474Pf0 c9474Pf0 = (C9474Pf0) ((Map.Entry) this.f45980c).getKey();
            Object value = ((Map.Entry) this.f45980c).getValue();
            K60 k60 = K60.f7656c;
            Bu2 bu2 = c9474Pf0.f11740b;
            int i2 = c9474Pf0.f11739a;
            if (c9474Pf0.f11741c) {
                for (Object obj : (List) value) {
                    if (bu2 == Bu2.f1406e) {
                        c1774aj.m9334L(i2, 3);
                        ((AbstractC0200D1) obj).mo372d(c1774aj);
                        c1774aj.m9334L(i2, 4);
                    } else {
                        c1774aj.m9334L(i2, bu2.f1411b);
                        K60.m3969k(c1774aj, bu2, obj);
                    }
                }
            } else if (bu2 == Bu2.f1406e) {
                c1774aj.m9334L(i2, 3);
                ((AbstractC0200D1) value).mo372d(c1774aj);
                c1774aj.m9334L(i2, 4);
            } else {
                c1774aj.m9334L(i2, bu2.f1411b);
                K60.m3969k(c1774aj, bu2, value);
            }
            if (it.hasNext()) {
                this.f45980c = (Map.Entry) it.next();
            } else {
                this.f45980c = null;
            }
        }
    }

    public /* synthetic */ C11197gz2(int i, Object obj, Object obj2) {
        this.f45978a = i;
        this.f45979b = obj;
        this.f45980c = obj2;
    }

    public C11197gz2(WorkDatabase_Impl workDatabase_Impl) {
        this.f45978a = 11;
        this.f45979b = workDatabase_Impl;
        this.f45980c = new C6759iR(workDatabase_Impl, false, 0);
    }

    @Override // p000.InterfaceC10629dZ0
    public C0025AN get(Object obj) {
        InterfaceC10955fZ0 interfaceC10955fZ0 = (InterfaceC10955fZ0) this.f45980c;
        C0025AN c0025an = ((InterfaceC10629dZ0) this.f45979b).get(obj);
        if (c0025an == null) {
            interfaceC10955fZ0.mo5148C(obj);
            return c0025an;
        }
        interfaceC10955fZ0.mo5153e(obj);
        return c0025an;
    }

    public C11197gz2(AppDatabase_Impl appDatabase_Impl) {
        this.f45978a = 0;
        this.f45979b = appDatabase_Impl;
        this.f45980c = new C6759iR(appDatabase_Impl, false, 8);
        new C12981rv2(appDatabase_Impl, 2);
    }

    public C11197gz2(String str, ArrayList arrayList) {
        this.f45978a = 22;
        this.f45979b = str;
        this.f45980c = Collections.unmodifiableList(arrayList);
    }

    public C11197gz2(L31 l31, C8343w2 c8343w2) {
        this.f45978a = 6;
        this.f45979b = l31;
        this.f45980c = c8343w2;
        if (c8343w2.f59474b != 1 || c8343w2.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
    }

    public C11197gz2(int i, byte b) {
        this.f45978a = i;
        switch (i) {
            case 3:
                this.f45979b = Choreographer.getInstance();
                this.f45980c = Looper.myLooper();
                break;
            case 4:
                this.f45979b = new CopyOnWriteArrayList();
                this.f45980c = new WeakReference(null);
                break;
            case 16:
                this.f45979b = new C9426Oi0(null);
                this.f45980c = new HashMap();
                break;
            case 24:
                this.f45979b = new C13769wm2(0);
                this.f45980c = new C13769wm2(0);
                break;
            case 27:
                EnumC9967Yi1 enumC9967Yi1 = EnumC9967Yi1.f18788a;
                EnumC9766Uq0 enumC9766Uq0 = EnumC9766Uq0.f15764b;
                EnumC9153Jg1 enumC9153Jg1 = EnumC9153Jg1.f7333c;
                C12994s00 c12994s00 = C12994s00.f56619a;
                C11037g02 m2690d = AbstractC8978Ga2.m2690d(new C9913Xi1(enumC9967Yi1, enumC9766Uq0, false, false, 25, 100, 0.8f, 100, C5651d.f40912a, c12994s00, c12994s00, "", true, true, enumC9153Jg1, true));
                this.f45979b = m2690d;
                this.f45980c = new C13360uD1(m2690d);
                break;
            default:
                this.f45979b = new C13330u31();
                this.f45980c = new C12246nS1();
                m29968q(f45977e);
                break;
        }
    }

    public C11197gz2(C10523cs1 c10523cs1) {
        this.f45978a = 28;
        this.f45980c = c10523cs1;
    }

    public C11197gz2(int i) {
        this.f45978a = 5;
        C1048Pi c1048Pi = new C1048Pi(i, 0);
        C1048Pi c1048Pi2 = new C1048Pi(i, 1);
        this.f45979b = c1048Pi;
        this.f45980c = c1048Pi2;
    }

    public C11197gz2(Map map) {
        this.f45978a = 26;
        this.f45979b = map;
        this.f45980c = new C14038yR0("Java nullability annotation states").m36094c(new C0463H(this, 23));
    }

    public C11197gz2(Function2 function2) {
        this.f45978a = 8;
        this.f45979b = function2;
        this.f45980c = new C8205tx();
    }

    public C11197gz2(DL0 dl0) {
        this.f45978a = 20;
        this.f45979b = dl0;
        A31 a31 = AbstractC9631Sc1.f14005a;
        this.f45980c = new A31();
    }

    public C11197gz2(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        this.f45978a = 29;
        R81.m6236m(javaScriptExecutorFactory);
        this.f45979b = javaScriptExecutorFactory;
        R81.m6236m(jSBundleLoader);
        this.f45980c = jSBundleLoader;
    }

    public C11197gz2(AbstractC9420Of0 abstractC9420Of0) {
        this.f45978a = 15;
        Iterator it = ((C1438Vh) abstractC9420Of0.f11040a.f7657a.entrySet()).iterator();
        this.f45979b = it;
        if (it.hasNext()) {
            this.f45980c = (Map.Entry) it.next();
        }
    }
}
