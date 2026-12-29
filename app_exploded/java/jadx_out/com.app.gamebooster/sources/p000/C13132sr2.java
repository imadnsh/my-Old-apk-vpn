package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.recyclerview.widget.AbstractC1900l;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adjust.sdk.AdjustPurchaseVerificationResult;
import com.adjust.sdk.GooglePlayInstallReferrerDetails;
import com.adjust.sdk.InstallReferrerReadListener;
import com.adjust.sdk.OnGooglePlayInstallReferrerReadListener;
import com.adjust.sdk.OnPurchaseVerificationFinishedListener;
import com.adjust.sdk.ReferrerDetails;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.google.gson.JsonIOException;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import expo.modules.kotlin.jni.JNIFunctionBody;
import io.sentry.android.core.AbstractC6925S;
import java.io.EOFException;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Provider;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* renamed from: sr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13132sr2 implements WebMessageListenerBoundaryInterface, OnPurchaseVerificationFinishedListener, InstallReferrerReadListener, HZ0, InterfaceC9469Pc1, C50, InterfaceC13578vd1, InterfaceC0288EO, InterfaceC1920ax, InterfaceC9796Ve0, InterfaceC0268E4, InterfaceC10955fZ0, JNIFunctionBody, Nw2, InterfaceC0030AS, InterfaceC11899lI0, InterfaceC11650jn2, W01 {

    /* renamed from: c */
    public static final C13132sr2 f57277c = new C13132sr2(1);

    /* renamed from: a */
    public final /* synthetic */ int f57278a;

    /* renamed from: b */
    public Object f57279b;

    public /* synthetic */ C13132sr2(Object obj, int i) {
        this.f57278a = i;
        this.f57279b = obj;
    }

    /* renamed from: Q */
    public static C13132sr2 m34438Q(int i, int i2, int i3) {
        return new C13132sr2(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, false, i3), 2);
    }

    /* renamed from: W */
    public static RL0 m34439W(C13132sr2 c13132sr2, int i) {
        C13866xM0 c13866xM0 = (C13866xM0) c13132sr2.f57279b;
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            C12398oM0 c12398oM0 = (C12398oM0) c13866xM0.f60305f.getValue();
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            return c13866xM0.f60315p.m6678a(i, c12398oM0.f53940j, c13866xM0.f60303d, new SB0(i, c12398oM0));
        } catch (Throwable th) {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            throw th;
        }
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: A */
    public int mo237A(int i) {
        C1350UL c1350ul = (C1350UL) this.f57279b;
        if (i <= c1350ul.f15339a - 1) {
            return i;
        }
        if (i <= c1350ul.f15340b - 1) {
            return i - 1;
        }
        int i2 = c1350ul.f15341c;
        return i <= i2 + 1 ? i - 2 : i2;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: B */
    public void mo5091B(C12352o41 c12352o41, Object obj) {
        C11075gD1 c11075gD1 = (C11075gD1) this.f57279b;
        String m32911b = c12352o41.m32911b();
        if ("version".equals(m32911b)) {
            if (obj instanceof int[]) {
                c11075gD1.f45439a = (int[]) obj;
            }
        } else if ("multifileClassName".equals(m32911b)) {
            c11075gD1.f45440b = obj instanceof String ? (String) obj : null;
        }
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: C */
    public void mo5148C(Object obj) {
        ((X81) this.f57279b).getClass();
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: D */
    public InterfaceC9796Ve0 mo7693D() {
        return this;
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: E */
    public void mo5149E(Object obj) {
        ((X81) this.f57279b).getClass();
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: F */
    public InterfaceC9796Ve0 mo7694F(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        return this;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi((Resources) this.f57279b, c1320Ts.m7115Q(Uri.class, AssetFileDescriptor.class));
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: H */
    public int mo31773H() {
        AbstractC1900l abstractC1900l = (AbstractC1900l) this.f57279b;
        return abstractC1900l.f21458o - abstractC1900l.m10411D();
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: I */
    public short mo1876I() {
        int read = ((InputStream) this.f57279b).read();
        if (read != -1) {
            return (short) read;
        }
        throw new DefaultImageHeaderParser$Reader$EndOfFileException();
    }

    @Override // p000.InterfaceC1920ax
    /* renamed from: J */
    public C1718Zw mo3343J(C7576kx c7576kx) {
        C1718Zw mo3343J;
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        Iterator it = Cg2.m1323g0((InterfaceC9915Xj1) this.f57279b, c7576kx.f51275a).iterator();
        while (it.hasNext()) {
            InterfaceC9753Uj1 interfaceC9753Uj1 = (InterfaceC9753Uj1) it.next();
            if ((interfaceC9753Uj1 instanceof C8596zr) && (mo3343J = ((C8596zr) interfaceC9753Uj1).f62061j.mo3343J(c7576kx)) != null) {
                return mo3343J;
            }
        }
        return null;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: K */
    public InterfaceC9796Ve0 mo7695K(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return this;
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: L */
    public View mo31774L(int i) {
        return ((AbstractC1900l) this.f57279b).m10427u(i);
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: M */
    public int mo31775M(View view) {
        return view.getBottom() + ((AE1) view.getLayoutParams()).f123b.bottom + ((ViewGroup.MarginLayoutParams) ((AE1) view.getLayoutParams())).bottomMargin;
    }

    @Override // p000.InterfaceC13578vd1
    /* renamed from: N */
    public int mo238N(int i) {
        C1350UL c1350ul = (C1350UL) this.f57279b;
        if (i < c1350ul.f15339a) {
            return i;
        }
        if (i < c1350ul.f15340b) {
            return i + 1;
        }
        int i2 = c1350ul.f15341c;
        return i <= i2 ? i + 2 : i2 + 2;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: O */
    public InterfaceC9796Ve0 mo7696O() {
        return this;
    }

    /* renamed from: P */
    public SharedPreferences m34440P() {
        if (((SharedPreferences) this.f57279b) == null) {
            this.f57279b = AbstractC10075a61.f19816h.getSharedPreferences("io.invertase.firebase", 0);
        }
        return (SharedPreferences) this.f57279b;
    }

    /* renamed from: R */
    public void m34441R(Bitmap bitmap) {
    }

    /* renamed from: S */
    public Metadata m34442S(InterfaceC12520p50 interfaceC12520p50, InterfaceC14266zq0 interfaceC14266zq0) {
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f57279b;
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 10);
                parsableByteArray.setPosition(0);
                if (parsableByteArray.readUnsignedInt24() != 4801587) {
                    break;
                }
                parsableByteArray.skipBytes(3);
                int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
                int i2 = readSynchSafeInt + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(parsableByteArray.getData(), 0, bArr, 0, 10);
                    interfaceC12520p50.mo5274d(10, bArr, readSynchSafeInt);
                    metadata = new C8740Bq0(interfaceC14266zq0).m879c(i2, bArr);
                } else {
                    interfaceC12520p50.mo5276f(readSynchSafeInt);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        interfaceC12520p50.mo5272b();
        interfaceC12520p50.mo5276f(i);
        return metadata;
    }

    /* renamed from: T */
    public C11437iV1 m34443T(C9076Hw0 c9076Hw0, AndroidComposeView androidComposeView) {
        int i;
        long m9526E;
        long j;
        boolean z;
        ST0 st0 = (ST0) this.f57279b;
        List list = (List) c9076Hw0.f6090b;
        ST0 st02 = new ST0(list.size());
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            C9873Wp1 c9873Wp1 = (C9873Wp1) list.get(i2);
            long j2 = c9873Wp1.f17200a;
            C9819Vp1 c9819Vp1 = (C9819Vp1) st0.m6720b(j2);
            if (c9819Vp1 == null) {
                i = i2;
                j = c9873Wp1.f17201b;
                m9526E = c9873Wp1.f17203d;
                z = false;
            } else {
                long j3 = c9819Vp1.f16495a;
                boolean z2 = c9819Vp1.f16497c;
                i = i2;
                m9526E = androidComposeView.m9526E(c9819Vp1.f16496b);
                j = j3;
                z = z2;
            }
            long j4 = c9873Wp1.f17200a;
            List list2 = list;
            int i3 = size;
            st02.m6723e(j4, new C9765Up1(j4, c9873Wp1.f17201b, c9873Wp1.f17203d, c9873Wp1.f17204e, c9873Wp1.f17205f, j, m9526E, z, c9873Wp1.f17206g, c9873Wp1.f17208i, c9873Wp1.f17209j, c9873Wp1.f17210k));
            boolean z3 = c9873Wp1.f17204e;
            if (z3) {
                st0.m6723e(j2, new C9819Vp1(c9873Wp1.f17201b, c9873Wp1.f17202c, z3));
            } else {
                st0.m6724f(j2);
            }
            i2 = i + 1;
            list = list2;
            size = i3;
        }
        return new C11437iV1(st02, c9076Hw0);
    }

    /* renamed from: U */
    public OB0 m34444U(String str, AbstractC11723kC0 abstractC11723kC0) {
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(abstractC11723kC0, "element");
        return (OB0) ((LinkedHashMap) this.f57279b).put(str, abstractC11723kC0);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.RectF m34445V(int r18, android.content.Context r19) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13132sr2.m34445V(int, android.content.Context):android.graphics.RectF");
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: a */
    public void mo5092a() {
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: b */
    public InterfaceC9796Ve0 mo7697b(List list) {
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    public InterfaceC9850We0 build() {
        return (H10) this.f57279b;
    }

    @Override // p000.HZ0
    /* renamed from: c */
    public void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        C7752nf c7752nf;
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) this.f57279b;
        MenuC12588pZ0 mo6900k = menuC12588pZ0.mo6900k();
        int i = 0;
        boolean z2 = mo6900k != menuC12588pZ0;
        if (z2) {
            menuC12588pZ0 = mo6900k;
        }
        C7752nf[] c7752nfArr = layoutInflaterFactory2C7823of.f54141M;
        int length = c7752nfArr != null ? c7752nfArr.length : 0;
        while (true) {
            if (i < length) {
                c7752nf = c7752nfArr[i];
                if (c7752nf != null && c7752nf.f53364h == menuC12588pZ0) {
                    break;
                } else {
                    i++;
                }
            } else {
                c7752nf = null;
                break;
            }
        }
        if (c7752nf != null) {
            if (!z2) {
                layoutInflaterFactory2C7823of.m33046t(c7752nf, z);
            } else {
                layoutInflaterFactory2C7823of.m33044r(c7752nf.f53357a, c7752nf, mo6900k);
                layoutInflaterFactory2C7823of.m33046t(c7752nf, true);
            }
        }
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: d */
    public InterfaceC9796Ve0 mo7698d(int i) {
        AbstractC8432xM.m35732r(i, "kind");
        return this;
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: e */
    public void mo5153e(Object obj) {
        ((X81) this.f57279b).getClass();
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: f */
    public InterfaceC9796Ve0 mo7699f() {
        return this;
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: g */
    public int mo31776g(View view) {
        return (view.getTop() - ((AE1) view.getLayoutParams()).f123b.top) - ((ViewGroup.MarginLayoutParams) ((AE1) view.getLayoutParams())).topMargin;
    }

    @Override // javax.inject.Provider
    public Object get() {
        switch (this.f57278a) {
            case 11:
                return new C7948qH((Context) ((C0332F4) this.f57279b).f3952a, new C9695Th1(), new C9523Qc1(9));
            default:
                return new C12889rM1((Context) ((Provider) this.f57279b).get(), "com.google.android.datatransport.events", Integer.valueOf(C12889rM1.f56090d).intValue());
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: h */
    public InterfaceC9796Ve0 mo7700h(InterfaceC1368Ud interfaceC1368Ud) {
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "additionalAnnotations");
        return this;
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: i */
    public int mo1877i() {
        return (mo1876I() << 8) | mo1876I();
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "it");
        return ((C13650w11) this.f57279b).f59470b.f55264a;
    }

    @Override // p000.InterfaceC11650jn2
    /* renamed from: j */
    public int mo31777j() {
        return ((AbstractC1900l) this.f57279b).m10414G();
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: k */
    public InterfaceC9796Ve0 mo7701k(C0621JR c0621jr) {
        AbstractC10379bz0.m10865q(c0621jr, "visibility");
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: l */
    public InterfaceC9796Ve0 mo7702l() {
        return this;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: m */
    public void mo5102m(C12352o41 c12352o41, C7773nx c7773nx) {
    }

    @Override // p000.Nw2
    /* renamed from: n */
    public void mo1250n(Location location) {
        PassiveMeasurementsService passiveMeasurementsService = (PassiveMeasurementsService) this.f57279b;
        if (location == null) {
            if (PassiveMeasurementsService.f41276D) {
                HandlerThreadC13476ux2 handlerThreadC13476ux2 = passiveMeasurementsService.f41294e;
                handlerThreadC13476ux2.getClass();
                Message message = new Message();
                message.what = 1;
                message.arg1 = 1;
                handlerThreadC13476ux2.f58735a.sendMessage(message);
                return;
            }
            return;
        }
        EDebug.m27038l("@ PassiveMeasurementsService: Passive location received with accuracy: " + location.getAccuracy());
        Location location2 = passiveMeasurementsService.f41300k;
        if (location2 != null && PassiveMeasurementsService.f41286w != null && PassiveMeasurementsService.f41287x != null) {
            float distanceTo = location2.distanceTo(location);
            EDebug.m27038l("@ PassiveMeasurementsService: Distance: " + distanceTo);
            if (distanceTo < PassiveMeasurementsService.f41286w.intValue() && System.currentTimeMillis() - passiveMeasurementsService.f41301l.longValue() < PassiveMeasurementsService.f41287x.intValue()) {
                EDebug.m27038l("@ PassiveMeasurementsService: Skip test on same location by interval");
                return;
            }
        }
        passiveMeasurementsService.f41300k = location;
        passiveMeasurementsService.f41301l = Long.valueOf(System.currentTimeMillis());
        Sw2.m6850o(passiveMeasurementsService.getApplicationContext(), MA2.m4658g("state", "PMS_NL"));
        int m6835T = PassiveMeasurementsService.f41278F - Sw2.m6835T(passiveMeasurementsService.getApplicationContext());
        if (m6835T > 0) {
            PassiveMeasurementsService.f41282s = Double.valueOf(m6835T / ((System.currentTimeMillis() - passiveMeasurementsService.f41304o) / 3600000.0d));
        }
        HandlerThreadC13476ux2 handlerThreadC13476ux22 = passiveMeasurementsService.f41294e;
        handlerThreadC13476ux22.f58739e = location;
        handlerThreadC13476ux22.f58740f = Sx2.m6879a(location);
        HandlerThreadC13476ux2 handlerThreadC13476ux23 = passiveMeasurementsService.f41294e;
        handlerThreadC13476ux23.getClass();
        Message message2 = new Message();
        message2.what = 1;
        message2.arg1 = 2;
        handlerThreadC13476ux23.f58735a.sendMessage(message2);
        passiveMeasurementsService.f41294e.f58735a.sendEmptyMessage(0);
        Thread thread = passiveMeasurementsService.f41293d;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = new Thread(new RunnableC10668dm1(passiveMeasurementsService, 2));
        passiveMeasurementsService.f41293d = thread2;
        try {
            thread2.start();
        } catch (Exception e) {
            EDebug.m27040l(e);
            Thread thread3 = passiveMeasurementsService.f41293d;
            if (thread3 != null) {
                thread3.interrupt();
                passiveMeasurementsService.f41293d = null;
            }
        }
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: o */
    public InterfaceC12062mI0 mo5103o(C12352o41 c12352o41) {
        String m32911b = c12352o41.m32911b();
        if ("data".equals(m32911b) || "filePartClassNames".equals(m32911b)) {
            return new C10912fD1(this, 0);
        }
        if ("strings".equals(m32911b)) {
            return new C10912fD1(this, 1);
        }
        return null;
    }

    @Override // p000.InterfaceC0268E4
    public void onActivityResult(Object obj) {
        C0204D4 c0204d4 = (C0204D4) obj;
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f57279b;
        C11618jd0 c11618jd0 = (C11618jd0) abstractC1831x.f21033F.pollFirst();
        if (c11618jd0 == null) {
            AbstractC6925S.m30769z("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = c11618jd0.f50155a;
        int i = c11618jd0.f50156b;
        AbstractComponentCallbacksC1822o m9784c = abstractC1831x.f21046c.m9784c(str);
        if (m9784c != null) {
            m9784c.onActivityResult(i, c0204d4.f2411a, c0204d4.f2412b);
            return;
        }
        AbstractC6925S.m30769z("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public void onFail(String str) {
        ((OnGooglePlayInstallReferrerReadListener) this.f57279b).onFail(str);
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public void onInstallReferrerRead(ReferrerDetails referrerDetails, String str) {
        ((OnGooglePlayInstallReferrerReadListener) this.f57279b).onInstallReferrerRead(new GooglePlayInstallReferrerDetails(referrerDetails));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        /*
            r7 = this;
            java.lang.Class<org.chromium.support_lib_boundary.WebMessageBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessageBoundaryInterface.class
            java.lang.Object r9 = p000.LV1.m4389k(r0, r9)
            org.chromium.support_lib_boundary.WebMessageBoundaryInterface r9 = (org.chromium.support_lib_boundary.WebMessageBoundaryInterface) r9
            java.lang.reflect.InvocationHandler[] r0 = r9.getPorts()
            int r1 = r0.length
            QU1[] r1 = new p000.QU1[r1]
            r2 = 0
        L10:
            int r3 = r0.length
            if (r2 >= r3) goto L29
            QU1 r3 = new QU1
            r4 = r0[r2]
            r3.<init>()
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface> r5 = org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface.class
            java.lang.Object r4 = p000.LV1.m4389k(r5, r4)
            org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface r4 = (org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface) r4
            r3.f12499a = r4
            r1[r2] = r3
            int r2 = r2 + 1
            goto L10
        L29:
            Ee r0 = p000.Rr2.f13401d
            boolean r0 = r0.mo2325b()
            if (r0 == 0) goto L5e
            java.lang.Class<org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface> r0 = org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface.class
            java.lang.reflect.InvocationHandler r9 = r9.getMessagePayload()
            java.lang.Object r9 = p000.LV1.m4389k(r0, r9)
            org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface r9 = (org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface) r9
            int r0 = r9.getType()
            if (r0 == 0) goto L54
            r1 = 1
            if (r0 == r1) goto L49
            r9 = 0
            r3 = r9
            goto L68
        L49:
            rr2 r0 = new rr2
            byte[] r9 = r9.getAsArrayBuffer()
            r0.<init>(r9)
        L52:
            r3 = r0
            goto L68
        L54:
            rr2 r0 = new rr2
            java.lang.String r9 = r9.getAsString()
            r0.<init>(r9)
            goto L52
        L5e:
            rr2 r0 = new rr2
            java.lang.String r9 = r9.getData()
            r0.<init>(r9)
            goto L52
        L68:
            if (r3 == 0) goto L8a
            java.lang.Class<org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface> r9 = org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface.class
            java.lang.Object r9 = p000.LV1.m4389k(r9, r12)
            org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface r9 = (org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface) r9
            nr r12 = new nr
            r0 = 4
            r12.<init>(r9, r0)
            java.lang.Object r9 = r9.getOrCreatePeer(r12)
            r6 = r9
            zA0 r6 = (p000.C14164zA0) r6
            java.lang.Object r9 = r7.f57279b
            r1 = r9
            Lr2 r1 = (p000.Lr2) r1
            r2 = r8
            r4 = r10
            r5 = r11
            r1.onPostMessage(r2, r3, r4, r5, r6)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13132sr2.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override // p000.InterfaceC0030AS
    public void onResume() {
        UiThreadUtil.assertOnUiThread();
        ReactHostInspectorTarget reactHostInspectorTarget = ((ReactHostImpl) this.f57279b).f26825w;
        if (reactHostInspectorTarget != null) {
            reactHostInspectorTarget.sendDebuggerResumeCommand();
        }
    }

    @Override // com.adjust.sdk.OnPurchaseVerificationFinishedListener
    public void onVerificationFinished(AdjustPurchaseVerificationResult adjustPurchaseVerificationResult) {
        Callback callback = (Callback) this.f57279b;
        if (callback != null) {
            WritableMap createMap = Arguments.createMap();
            if (adjustPurchaseVerificationResult == null) {
                callback.invoke(createMap);
                return;
            }
            createMap.putString("verificationStatus", adjustPurchaseVerificationResult.getVerificationStatus() != null ? adjustPurchaseVerificationResult.getVerificationStatus() : "");
            createMap.putString(BackendInternalErrorDeserializer.CODE, String.valueOf(adjustPurchaseVerificationResult.getCode()));
            createMap.putString("message", adjustPurchaseVerificationResult.getMessage() != null ? adjustPurchaseVerificationResult.getMessage() : "");
            callback.invoke(createMap);
        }
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: p */
    public InterfaceC9796Ve0 mo7703p(N01 n01) {
        return this;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: q */
    public void mo5104q(C12352o41 c12352o41, C7576kx c7576kx, C12352o41 c12352o412) {
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: r */
    public InterfaceC9796Ve0 mo7704r() {
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: s */
    public InterfaceC9796Ve0 mo7705s() {
        return this;
    }

    @Override // p000.InterfaceC0288EO
    public long skip(long j) {
        InputStream inputStream = (InputStream) this.f57279b;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long skip = inputStream.skip(j2);
            if (skip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                skip = 1;
            }
            j2 -= skip;
        }
        return j - j2;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: t */
    public InterfaceC9796Ve0 mo7706t(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "owner");
        return this;
    }

    @Override // p000.InterfaceC11899lI0
    /* renamed from: u */
    public InterfaceC11899lI0 mo5105u(C7576kx c7576kx, C12352o41 c12352o41) {
        return null;
    }

    @Override // p000.InterfaceC0288EO
    /* renamed from: v */
    public int mo1878v(int i, byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.f57279b).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new DefaultImageHeaderParser$Reader$EndOfFileException();
        }
        return i2;
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        Type type = (Type) this.f57279b;
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumMap type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        throw new JsonIOException("Invalid EnumMap type: " + type.toString());
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        Window.Callback callback;
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) this.f57279b;
        if (menuC12588pZ0 != menuC12588pZ0.mo6900k() || !layoutInflaterFactory2C7823of.f54135G || (callback = layoutInflaterFactory2C7823of.f54165l.getCallback()) == null || layoutInflaterFactory2C7823of.f54146R) {
            return true;
        }
        callback.onMenuOpened(108, menuC12588pZ0);
        return true;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: y */
    public InterfaceC9796Ve0 mo7707y(C11251hK0 c11251hK0) {
        return this;
    }

    @Override // p000.InterfaceC9796Ve0
    /* renamed from: z */
    public InterfaceC9796Ve0 mo7708z() {
        return this;
    }

    public C13132sr2(int i) {
        this.f57278a = i;
        switch (i) {
            case 8:
                this.f57279b = new Float[EnumC10453cT0.values().length];
                break;
            case 17:
                this.f57279b = new ParsableByteArray(10);
                break;
            case 19:
                this.f57279b = new LinkedHashMap();
                break;
            case 24:
                this.f57279b = new ST0((Object) null);
                break;
        }
    }

    @Override // p000.Nw2
    /* renamed from: a */
    public void mo1236a(String str) {
        EDebug.m27038l("@ PassiveMeasurementsService::startPassiveLocationUpdates():onFailed: " + str);
    }
}
