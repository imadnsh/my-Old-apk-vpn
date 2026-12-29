package p000;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.media3.common.util.BundleCollectionUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3335Cc;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z81 implements InterfaceC12476oq1, EventDispatcher, InterfaceC6424dJ, InterfaceC13323u10, InterfaceC12421oX1, An2, InterfaceC1382Ur, InterfaceC7918ps, InterfaceC9469Pc1, InterfaceC13169t40, E50, InterfaceC13657w32, InterfaceC8528yo {

    /* renamed from: b */
    public static Z81 f19033b;

    /* renamed from: g */
    public static C10251bA2 f19038g;

    /* renamed from: a */
    public final /* synthetic */ int f19048a;

    /* renamed from: c */
    public static final Z81 f19034c = new Z81(1);

    /* renamed from: d */
    public static final Z81 f19035d = new Z81(2);

    /* renamed from: e */
    public static final C11403iE1 f19036e = new C11403iE1(Float.NaN, Float.NaN, Float.NaN, Float.NaN);

    /* renamed from: f */
    public static final Z81 f19037f = new Z81(4);

    /* renamed from: h */
    public static final Z81 f19039h = new Z81(5);

    /* renamed from: i */
    public static final Z81 f19040i = new Z81(6);

    /* renamed from: j */
    public static final /* synthetic */ Z81 f19041j = new Z81(7);

    /* renamed from: k */
    public static final C12732qP1 f19042k = new C12732qP1(0);

    /* renamed from: l */
    public static final C12732qP1 f19043l = new C12732qP1(1);

    /* renamed from: m */
    public static final C12732qP1 f19044m = new C12732qP1(2);

    /* renamed from: n */
    public static final C12732qP1 f19045n = new C12732qP1(3);

    /* renamed from: o */
    public static final Z81 f19046o = new Z81(9);

    /* renamed from: p */
    public static final Z81 f19047p = new Z81(10);

    public /* synthetic */ Z81(int i) {
        this.f19048a = i;
    }

    /* renamed from: s */
    public static final EnumC1554XS m8817s(ReactApplicationContext reactApplicationContext) {
        double d;
        double d2;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        if (reactApplicationContext.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
            return EnumC1554XS.f17679e;
        }
        UiModeManager uiModeManager = (UiModeManager) reactApplicationContext.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return EnumC1554XS.f17679e;
        }
        int i = reactApplicationContext.getResources().getConfiguration().smallestScreenWidthDp;
        EnumC1554XS enumC1554XS = i == 0 ? EnumC1554XS.f17676b : i >= 600 ? EnumC1554XS.f17678d : EnumC1554XS.f17677c;
        EnumC1554XS enumC1554XS2 = EnumC1554XS.f17676b;
        if (enumC1554XS != enumC1554XS2) {
            return enumC1554XS;
        }
        WindowManager windowManager = (WindowManager) reactApplicationContext.getSystemService("window");
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                bounds = currentWindowMetrics.getBounds();
                AbstractC10379bz0.m10864p(bounds, "getBounds(...)");
                double d3 = reactApplicationContext.getResources().getConfiguration().densityDpi;
                d = bounds.width() / d3;
                d2 = bounds.height() / d3;
            } else {
                windowManager.getDefaultDisplay().getRealMetrics(new DisplayMetrics());
                d = r8.widthPixels / r8.xdpi;
                d2 = r8.heightPixels / r8.ydpi;
            }
            double sqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
            if (3.0d <= sqrt && sqrt <= 6.9d) {
                return EnumC1554XS.f17677c;
            }
            if (sqrt > 6.9d && sqrt <= 18.0d) {
                return EnumC1554XS.f17678d;
            }
        }
        return enumC1554XS2;
    }

    /* renamed from: t */
    public static final boolean m8818t() {
        String str = Build.FINGERPRINT;
        AbstractC10379bz0.m10864p(str, "FINGERPRINT");
        if (E12.m1735v0(str, "generic", false) || E12.m1735v0(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        AbstractC10379bz0.m10864p(str2, "MODEL");
        if (AbstractC13814x12.m35631y0(str2, "google_sdk", false)) {
            return true;
        }
        Locale locale = Locale.ROOT;
        if (AbstractC13814x12.m35631y0(AbstractC8432xM.m35723i(locale, "ROOT", str2, locale, "toLowerCase(...)"), "droid4x", false) || AbstractC13814x12.m35631y0(str2, "Emulator", false) || AbstractC13814x12.m35631y0(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str3, "MANUFACTURER");
        if (AbstractC13814x12.m35631y0(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.HARDWARE;
        AbstractC10379bz0.m10864p(str4, "HARDWARE");
        if (AbstractC13814x12.m35631y0(str4, "goldfish", false) || AbstractC13814x12.m35631y0(str4, "ranchu", false) || AbstractC13814x12.m35631y0(str4, "vbox86", false)) {
            return true;
        }
        String str5 = Build.PRODUCT;
        AbstractC10379bz0.m10864p(str5, "PRODUCT");
        if (AbstractC13814x12.m35631y0(str5, "sdk", false) || AbstractC13814x12.m35631y0(str5, "google_sdk", false) || AbstractC13814x12.m35631y0(str5, "sdk_google", false) || AbstractC13814x12.m35631y0(str5, "sdk_x86", false) || AbstractC13814x12.m35631y0(str5, "vbox86p", false) || AbstractC13814x12.m35631y0(str5, "emulator", false) || AbstractC13814x12.m35631y0(str5, "simulator", false)) {
            return true;
        }
        String str6 = Build.BOARD;
        AbstractC10379bz0.m10864p(str6, "BOARD");
        String lowerCase = str6.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        if (AbstractC13814x12.m35631y0(lowerCase, "nox", false)) {
            return true;
        }
        String str7 = Build.BOOTLOADER;
        AbstractC10379bz0.m10864p(str7, "BOOTLOADER");
        String lowerCase2 = str7.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase2, "toLowerCase(...)");
        if (AbstractC13814x12.m35631y0(lowerCase2, "nox", false)) {
            return true;
        }
        String lowerCase3 = str4.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase3, "toLowerCase(...)");
        if (AbstractC13814x12.m35631y0(lowerCase3, "nox", false)) {
            return true;
        }
        String lowerCase4 = str5.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase4, "toLowerCase(...)");
        if (AbstractC13814x12.m35631y0(lowerCase4, "nox", false)) {
            return true;
        }
        String str8 = Build.BRAND;
        AbstractC10379bz0.m10864p(str8, "BRAND");
        if (E12.m1735v0(str8, "generic", false)) {
            String str9 = Build.DEVICE;
            AbstractC10379bz0.m10864p(str9, "DEVICE");
            if (E12.m1735v0(str9, "generic", false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public static byte[] m8819v(AbstractC12315ns0 abstractC12315ns0, long j) {
        ArrayList<Bundle> bundleArrayList = BundleCollectionUtil.toBundleArrayList(abstractC12315ns0, new C0658Jr(1));
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", bundleArrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* renamed from: x */
    public static C1615YO m8820x(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(C3335Cc.f28222a);
        httpURLConnection.connect();
        return new C1615YO(httpURLConnection);
    }

    /* renamed from: y */
    public static synchronized Z81 m8821y() {
        Z81 z81;
        synchronized (Z81.class) {
            try {
                if (f19033b == null) {
                    f19033b = new Z81(0);
                }
                z81 = f19033b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z81;
    }

    @Override // p000.InterfaceC1382Ur
    /* renamed from: a */
    public Class mo7430a() {
        return ByteBuffer.class;
    }

    @Override // p000.InterfaceC7918ps
    /* renamed from: b */
    public byte[] mo7860b(int i, byte[] bArr, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: c */
    public void mo83c(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // p000.InterfaceC8528yo
    public void clear() {
    }

    @Override // p000.E50
    public Object create() {
        switch (this.f19048a) {
            case 23:
                return new ArrayList();
            default:
                return new DR0();
        }
    }

    @Override // p000.An2
    /* renamed from: d */
    public InterfaceC13254te0 mo313d(AbstractC7777o0 abstractC7777o0) {
        ViewOnAttachStateChangeListenerC14097yn2 viewOnAttachStateChangeListenerC14097yn2 = new ViewOnAttachStateChangeListenerC14097yn2(abstractC7777o0, 0);
        abstractC7777o0.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC14097yn2);
        return new C6539f3(14, abstractC7777o0, viewOnAttachStateChangeListenerC14097yn2);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: e */
    public void mo84e() {
    }

    @Override // p000.InterfaceC13657w32
    /* renamed from: f */
    public InterfaceC13820x32 mo495f(ZT1 zt1) {
        return new C11132ge0((Context) zt1.f19286c, (String) zt1.f19287d, (CK0) zt1.f19288e, zt1.f19284a, zt1.f19285b);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: g */
    public void mo85g(AbstractC10552d20 abstractC10552d20) {
        AbstractC13498v50.m35056b("BlackHoleEventDispatcher", "Trying to emit event to JS, but the React instance isn't ready. Event: " + abstractC10552d20.getEventName());
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: h */
    public boolean mo8822h(int i) {
        return false;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: i */
    public void mo8823i(int i, C0025AN c0025an) {
        AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: j */
    public C0025AN mo8824j() {
        return null;
    }

    @Override // p000.InterfaceC1382Ur
    /* renamed from: k */
    public Object mo7431k(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: l */
    public C0025AN mo8825l() {
        return null;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: m */
    public void mo8826m(int i, C0025AN c0025an) {
        AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    /* renamed from: n */
    public void mo86n(InterfaceC11041g20 interfaceC11041g20) {
        AbstractC10379bz0.m10865q(interfaceC11041g20, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // p000.InterfaceC6424dJ
    /* renamed from: o */
    public Iterable mo5464o(Object obj) {
        int i = AbstractC0557IR.f6359a;
        Collection mo913g = ((Ml2) obj).mo913g();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo913g, 10));
        Iterator it = ((ArrayList) mo913g).iterator();
        while (it.hasNext()) {
            arrayList.add(((Ml2) it.next()).mo191a());
        }
        return arrayList;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: p */
    public C0025AN mo8827p(int i) {
        return null;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f19048a) {
            case 21:
                boolean[] zArr = (boolean[]) obj;
                if (zArr != null) {
                    return AbstractC1609YI.m8512U(zArr, X81.f17440f);
                }
                return null;
            default:
                Map map = (Map) obj;
                if (map != null) {
                    return AbstractC1609YI.m8519a0(map);
                }
                return null;
        }
    }

    @Override // p000.InterfaceC13323u10
    /* renamed from: r */
    public Boolean mo7582r() {
        return Boolean.TRUE;
    }

    public String toString() {
        switch (this.f19048a) {
            case 15:
                return "Empty";
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public void m8828u(String str) {
        AbstractC10379bz0.m10865q(str, "msg");
        m8829z(EnumC11909lN0.f51524a, str);
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new RO0(true);
    }

    /* renamed from: z */
    public void m8829z(EnumC11909lN0 enumC11909lN0, String str) {
        AbstractC10379bz0.m10865q(str, "msg");
        EnumC11909lN0.f51528e.compareTo(enumC11909lN0);
    }
}
