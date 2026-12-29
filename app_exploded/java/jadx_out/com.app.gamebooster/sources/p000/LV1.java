package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import kotlinx.serialization.SerializationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LV1 implements MV1 {

    /* renamed from: b */
    public static final int[] f8716b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: c */
    public static final int[] f8717c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: d */
    public static final String[] f8718d = {"best fit", "lookup"};

    /* renamed from: e */
    public static final String[] f8719e = {"base", "accent", "case", "variant"};

    /* renamed from: f */
    public static final String[] f8720f = {"upper", "lower", "false"};

    /* renamed from: g */
    public static final String[] f8721g = {"sort", "search"};

    /* renamed from: h */
    public static final C8364wN f8722h = new C8364wN(19);

    /* renamed from: i */
    public static final byte[] f8723i = {112, 114, 111, 0};

    /* renamed from: j */
    public static final byte[] f8724j = {112, 114, 109, 0};

    /* renamed from: k */
    public static C9714Tr0 f8725k;

    /* renamed from: a */
    public final /* synthetic */ int f8726a;

    public /* synthetic */ LV1(int i) {
        this.f8726a = i;
    }

    /* renamed from: A */
    public static final int m4345A(AQ1 aq1, AbstractC13190tB0 abstractC13190tB0, String str) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(str, "name");
        m4358N(abstractC13190tB0, aq1);
        int mo108d = aq1.mo108d(str);
        if (mo108d != -3 || !abstractC13190tB0.f57601a.f3198h) {
            return mo108d;
        }
        C13893xZ1 c13893xZ1 = abstractC13190tB0.f57603c;
        C1401V9 c1401v9 = new C1401V9(15, aq1, abstractC13190tB0);
        c13893xZ1.getClass();
        C8364wN c8364wN = f8722h;
        Object m35802S = c13893xZ1.m35802S(aq1, c8364wN);
        if (m35802S == null) {
            m35802S = c1401v9.invoke();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c13893xZ1.f60442b;
            Object obj = concurrentHashMap.get(aq1);
            if (obj == null) {
                obj = new ConcurrentHashMap(2);
                concurrentHashMap.put(aq1, obj);
            }
            ((Map) obj).put(c8364wN, m35802S);
        }
        Integer num = (Integer) ((Map) m35802S).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* renamed from: B */
    public static final int m4346B(AQ1 aq1, AbstractC13190tB0 abstractC13190tB0, String str, String str2) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "suffix");
        int m4345A = m4345A(aq1, abstractC13190tB0, str);
        if (m4345A != -3) {
            return m4345A;
        }
        throw new SerializationException(aq1.mo113i() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* renamed from: C */
    public static final ReactContext m4347C(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        return (ReactContext) context;
    }

    /* renamed from: D */
    public static int m4348D(ParsableBitArray parsableBitArray) {
        int readBits = parsableBitArray.readBits(4);
        if (readBits == 15) {
            if (parsableBitArray.bitsLeft() >= 24) {
                return parsableBitArray.readBits(24);
            }
            throw ParserException.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (readBits < 13) {
            return f8716b[readBits];
        }
        throw ParserException.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    /* renamed from: E */
    public static final int m4349E(Context context) {
        if (context instanceof S92) {
            return ((S92) context).f13720b;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public static final int m4350F(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view instanceof AB1) {
            AB1 ab1 = (AB1) view;
            if (ab1.getUIManagerType() == 2) {
                return ((EB1) ab1).getRootViewTag();
            }
        } else {
            int id = view.getId();
            if (AbstractC10351bp2.m10729a(id) != 1) {
                Context context = view.getContext();
                if (!(context instanceof S92) && (context instanceof ContextWrapper)) {
                    context = ((ContextWrapper) context).getBaseContext();
                }
                int m4349E = m4349E(context);
                if (m4349E == -1) {
                    ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(GD0.m2526h(id, "Fabric View [", "] does not have SurfaceId associated with it")));
                }
                return m4349E;
            }
        }
        return -1;
    }

    /* renamed from: G */
    public static final UIManager m4351G(ReactContext reactContext, int i) {
        AbstractC10379bz0.m10865q(reactContext, "context");
        return m4352H(reactContext, i, true);
    }

    /* renamed from: H */
    public static final UIManager m4352H(ReactContext reactContext, int i, boolean z) {
        if (reactContext.isBridgeless()) {
            UIManager fabricUIManager = reactContext.getFabricUIManager();
            if (fabricUIManager != null) {
                return fabricUIManager;
            }
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the instance hasn't been initialized yet."));
            return null;
        }
        YM0[] ym0Arr = YM0.f18507a;
        if (!reactContext.hasCatalystInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain a CatalystInstance."));
            return null;
        }
        if (!reactContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException("Cannot get UIManager because the context doesn't contain an active CatalystInstance."));
            if (z) {
                return null;
            }
        }
        CatalystInstance catalystInstance = reactContext.getCatalystInstance();
        AbstractC10379bz0.m10864p(catalystInstance, "getCatalystInstance(...)");
        try {
            return i == 2 ? reactContext.getFabricUIManager() : (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        } catch (IllegalArgumentException unused) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException(AbstractC9327Mm1.m4805l(i, "Cannot get UIManager for UIManagerType: ")));
            return (UIManager) catalystInstance.getNativeModule(UIManagerModule.class);
        }
    }

    /* renamed from: I */
    public static final UIManager m4353I(ReactContext reactContext, int i) {
        AbstractC10379bz0.m10865q(reactContext, "context");
        return m4352H(reactContext, AbstractC10351bp2.m10729a(i), true);
    }

    /* renamed from: J */
    public static final void m4354J(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        Throwable runtimeException;
        Iterator it = AbstractC0887NG.f10044a.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC0823MG) it.next()).handleException(interfaceC0481HG, th);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    C90.m1089h(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            C90.m1089h(th, new DiagnosticCoroutineContextException(interfaceC0481HG));
        } catch (Throwable unused2) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    /* renamed from: K */
    public static boolean m4355K(int i) {
        if (i == 0) {
            return false;
        }
        ThreadLocal threadLocal = AbstractC1459Vz.f16602a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i);
        int green = Color.green(i);
        int blue = Color.blue(i);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = red / 255.0d;
        double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = green / 255.0d;
        double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = blue / 255.0d;
        double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d4 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d4;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d4 / 100.0d > 0.5d;
    }

    /* renamed from: L */
    public static final C14217zZ1 m4356L(Function1 function1) {
        C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
        C10469ca2 c10469ca2 = new C10469ca2(function1, null);
        c8663Ae1.getClass();
        return C8663Ae1.m258b(c10469ca2);
    }

    /* renamed from: M */
    public static int m4357M(float f, int i, int i2) {
        return AbstractC1459Vz.m7802c(AbstractC1459Vz.m7804e(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    /* renamed from: N */
    public static final void m4358N(AbstractC13190tB0 abstractC13190tB0, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10859k(aq1.mo106b(), H12.f5431f);
    }

    /* renamed from: O */
    public static final void m4359O(KG1 kg1) {
        ArrayList arrayList = kg1.f6464b;
        if (!arrayList.isEmpty()) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!(((InterfaceC8578zZ) it.next()) instanceof C0365FZ)) {
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) it2.next();
                AbstractC10379bz0.m10863o(interfaceC8578zZ, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                ArrayList arrayList2 = ((C0365FZ) interfaceC8578zZ).f6464b;
                if (arrayList2.size() != 1) {
                    C0037AZ c0037az = new C0037AZ();
                    AbstractC8539yz.m36252x0(arrayList2, c0037az.f6464b);
                    arrayList2.clear();
                    arrayList2.add(c0037az);
                }
            }
            m4360P(kg1);
            m4392l0(kg1);
        }
        if (arrayList.size() != 1) {
            C0037AZ c0037az2 = new C0037AZ();
            AbstractC8539yz.m36252x0(arrayList, c0037az2.f6464b);
            arrayList.clear();
            arrayList.add(c0037az2);
        }
        m4360P(kg1);
        m4392l0(kg1);
    }

    /* renamed from: P */
    public static final void m4360P(AbstractC0565IZ abstractC0565IZ) {
        ArrayList arrayList = abstractC0565IZ.f6464b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) it.next();
            if (interfaceC8578zZ instanceof AbstractC0565IZ) {
                m4360P((AbstractC0565IZ) interfaceC8578zZ);
            }
        }
        C9752Uj0 c9752Uj0 = (C9752Uj0) abstractC0565IZ.mo208b().foldIn(null, C12312nr0.f53552B);
        AbstractC0900NT abstractC0900NT = C0836MT.f9364a;
        if (((c9752Uj0 != null ? c9752Uj0.f15685a : abstractC0900NT) instanceof C0836MT) && (arrayList == null || !arrayList.isEmpty())) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C9752Uj0 c9752Uj02 = (C9752Uj0) ((InterfaceC8578zZ) it2.next()).mo208b().foldIn(null, C12312nr0.f53554D);
                if ((c9752Uj02 != null ? c9752Uj02.f15685a : null) instanceof C0769LT) {
                    abstractC0565IZ.mo207a(abstractC0565IZ.mo208b().mo28858b(new C9752Uj0(C0769LT.f8696a)));
                    break;
                }
            }
        }
        Xs2 xs2 = (Xs2) abstractC0565IZ.mo208b().foldIn(null, C12312nr0.f53553C);
        if (xs2 != null) {
            abstractC0900NT = xs2.f18057a;
        }
        if (abstractC0900NT instanceof C0836MT) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Xs2 xs22 = (Xs2) ((InterfaceC8578zZ) it3.next()).mo208b().foldIn(null, C12312nr0.f53555E);
                    if ((xs22 != null ? xs22.f18057a : null) instanceof C0769LT) {
                        abstractC0565IZ.mo207a(AbstractC13032sC2.m34198v(abstractC0565IZ.mo208b()));
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: Q */
    public static C7930q m4361Q(ParsableBitArray parsableBitArray, boolean z) {
        int readBits = parsableBitArray.readBits(5);
        if (readBits == 31) {
            readBits = parsableBitArray.readBits(6) + 32;
        }
        int m4348D = m4348D(parsableBitArray);
        int readBits2 = parsableBitArray.readBits(4);
        String m4805l = AbstractC9327Mm1.m4805l(readBits, "mp4a.40.");
        if (readBits == 5 || readBits == 29) {
            m4348D = m4348D(parsableBitArray);
            int readBits3 = parsableBitArray.readBits(5);
            if (readBits3 == 31) {
                readBits3 = parsableBitArray.readBits(6) + 32;
            }
            readBits = readBits3;
            if (readBits == 22) {
                readBits2 = parsableBitArray.readBits(4);
            }
        }
        if (z) {
            if (readBits != 1 && readBits != 2 && readBits != 3 && readBits != 4 && readBits != 6 && readBits != 7 && readBits != 17) {
                switch (readBits) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported audio object type: " + readBits);
                }
            }
            if (parsableBitArray.readBit()) {
                Log.m10132w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (parsableBitArray.readBit()) {
                parsableBitArray.skipBits(14);
            }
            boolean readBit = parsableBitArray.readBit();
            if (readBits2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (readBits == 6 || readBits == 20) {
                parsableBitArray.skipBits(3);
            }
            if (readBit) {
                if (readBits == 22) {
                    parsableBitArray.skipBits(16);
                }
                if (readBits == 17 || readBits == 19 || readBits == 20 || readBits == 23) {
                    parsableBitArray.skipBits(3);
                }
                parsableBitArray.skipBits(1);
            }
            switch (readBits) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int readBits4 = parsableBitArray.readBits(2);
                    if (readBits4 == 2 || readBits4 == 3) {
                        throw ParserException.createForUnsupportedContainerFeature("Unsupported epConfig: " + readBits4);
                    }
            }
        }
        int i = f8717c[readBits2];
        if (i != -1) {
            return new C7930q(m4348D, i, m4805l);
        }
        throw ParserException.createForMalformedContainer(null, null);
    }

    /* renamed from: R */
    public static final void m4362R(JSONObject jSONObject, Map map) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = JSONObject.NULL;
            }
            jSONObject.put(str, value);
        }
    }

    /* renamed from: S */
    public static int[] m4363S(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            iArr[i3] = i2;
        }
        return iArr;
    }

    /* renamed from: T */
    public static C6761iT[] m4364T(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C6761iT[] c6761iTArr) {
        byte[] bArr3 = AbstractC1609YI.f18468q;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, AbstractC1609YI.f18469r)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int m34161O = (int) AbstractC13032sC2.m34161O(2, fileInputStream);
            byte[] m34160N = AbstractC13032sC2.m34160N(fileInputStream, (int) AbstractC13032sC2.m34161O(4, fileInputStream), (int) AbstractC13032sC2.m34161O(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m34160N);
            try {
                C6761iT[] m4366V = m4366V(byteArrayInputStream, bArr2, m34161O, c6761iTArr);
                byteArrayInputStream.close();
                return m4366V;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(AbstractC1609YI.f18463l, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int m34161O2 = (int) AbstractC13032sC2.m34161O(1, fileInputStream);
        byte[] m34160N2 = AbstractC13032sC2.m34160N(fileInputStream, (int) AbstractC13032sC2.m34161O(4, fileInputStream), (int) AbstractC13032sC2.m34161O(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(m34160N2);
        try {
            C6761iT[] m4365U = m4365U(byteArrayInputStream2, m34161O2, c6761iTArr);
            byteArrayInputStream2.close();
            return m4365U;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* renamed from: U */
    public static C6761iT[] m4365U(ByteArrayInputStream byteArrayInputStream, int i, C6761iT[] c6761iTArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C6761iT[0];
        }
        if (i != c6761iTArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int m34161O = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            iArr[i2] = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            strArr[i2] = new String(AbstractC13032sC2.m34159M(m34161O, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            C6761iT c6761iT = c6761iTArr[i3];
            if (!c6761iT.f47123b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            c6761iT.f47126e = i4;
            c6761iT.f47129h = m4363S(byteArrayInputStream, i4);
        }
        return c6761iTArr;
    }

    /* renamed from: V */
    public static C6761iT[] m4366V(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, C6761iT[] c6761iTArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C6761iT[0];
        }
        if (i != c6761iTArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            String str = new String(AbstractC13032sC2.m34159M((int) AbstractC13032sC2.m34161O(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long m34161O = AbstractC13032sC2.m34161O(4, byteArrayInputStream);
            int m34161O2 = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            C6761iT c6761iT = null;
            if (c6761iTArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i3 = 0;
                while (true) {
                    if (i3 >= c6761iTArr.length) {
                        break;
                    }
                    if (c6761iTArr[i3].f47123b.equals(substring)) {
                        c6761iT = c6761iTArr[i3];
                        break;
                    }
                    i3++;
                }
            }
            if (c6761iT == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c6761iT.f47125d = m34161O;
            int[] m4363S = m4363S(byteArrayInputStream, m34161O2);
            if (Arrays.equals(bArr, AbstractC1609YI.f18467p)) {
                c6761iT.f47126e = m34161O2;
                c6761iT.f47129h = m4363S;
            }
        }
        return c6761iTArr;
    }

    /* renamed from: W */
    public static C6761iT[] m4367W(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, AbstractC1609YI.f18464m)) {
            throw new IllegalStateException("Unsupported version");
        }
        int m34161O = (int) AbstractC13032sC2.m34161O(1, fileInputStream);
        byte[] m34160N = AbstractC13032sC2.m34160N(fileInputStream, (int) AbstractC13032sC2.m34161O(4, fileInputStream), (int) AbstractC13032sC2.m34161O(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m34160N);
        try {
            C6761iT[] m4368X = m4368X(byteArrayInputStream, str, m34161O);
            byteArrayInputStream.close();
            return m4368X;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: X */
    public static C6761iT[] m4368X(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C6761iT[0];
        }
        C6761iT[] c6761iTArr = new C6761iT[i];
        for (int i3 = 0; i3 < i; i3++) {
            int m34161O = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            int m34161O2 = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
            c6761iTArr[i3] = new C6761iT(str, new String(AbstractC13032sC2.m34159M(m34161O, byteArrayInputStream), StandardCharsets.UTF_8), AbstractC13032sC2.m34161O(4, byteArrayInputStream), m34161O2, (int) AbstractC13032sC2.m34161O(4, byteArrayInputStream), (int) AbstractC13032sC2.m34161O(4, byteArrayInputStream), new int[m34161O2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            C6761iT c6761iT = c6761iTArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = c6761iT.f47127f;
            int i6 = c6761iT.f47128g;
            TreeMap treeMap = c6761iT.f47130i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i8), 1);
                int m34161O3 = (int) AbstractC13032sC2.m34161O(2, byteArrayInputStream);
                while (m34161O3 > 0) {
                    AbstractC13032sC2.m34161O(2, byteArrayInputStream);
                    int m34161O4 = (int) AbstractC13032sC2.m34161O(1, byteArrayInputStream);
                    if (m34161O4 != 6 && m34161O4 != 7) {
                        while (m34161O4 > 0) {
                            AbstractC13032sC2.m34161O(1, byteArrayInputStream);
                            int i9 = i2;
                            int i10 = i4;
                            for (int m34161O5 = (int) AbstractC13032sC2.m34161O(1, byteArrayInputStream); m34161O5 > 0; m34161O5--) {
                                AbstractC13032sC2.m34161O(2, byteArrayInputStream);
                            }
                            m34161O4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    m34161O3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c6761iT.f47129h = m4363S(byteArrayInputStream, c6761iT.f47126e);
            BitSet valueOf = BitSet.valueOf(AbstractC13032sC2.m34159M((((i6 * 2) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return c6761iTArr;
    }

    /* renamed from: Y */
    public static int m4369Y(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? context.getColor(i) : typedValue.data;
    }

    /* renamed from: Z */
    public static final void m4370Z(InterfaceC13254te0 interfaceC13254te0) {
        C10633da2 c10633da2 = new C10633da2(interfaceC13254te0, null);
        C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
        C11122ga2 c11122ga2 = new C11122ga2(c10633da2, null);
        c8663Ae1.getClass();
        C8663Ae1.m259c(c11122ga2);
    }

    /* renamed from: a */
    public static C7482jd m4371a(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return new C7482jd(AbstractC13100sh0.f57139b, Float.valueOf(f), new C7621ld(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* renamed from: a0 */
    public static final Boolean m4372a0(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        if (jSONObject.has(str)) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        return null;
    }

    /* renamed from: b */
    public static final C6413d8 m4373b(C0402G9 c0402g9) {
        Canvas canvas = AbstractC6476e8.f43842a;
        C6413d8 c6413d8 = new C6413d8();
        c6413d8.f43164a = new Canvas(AbstractC13019s81.m34102j(c0402g9));
        return c6413d8;
    }

    /* renamed from: b0 */
    public static final Double m4374b0(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        return null;
    }

    /* renamed from: c */
    public static final void m4375c(InterfaceC10978fh0 interfaceC10978fh0, int i, int i2, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i3, int i4) {
        int i5;
        int i6;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1883910253);
        int i7 = (c6548fC.m29349f(interfaceC10978fh0) ? 4 : 2) | i3;
        int i8 = i4 & 2;
        if (i8 != 0) {
            i5 = i7 | 48;
        } else {
            i5 = i7 | (c6548fC.m29345d(i) ? 32 : 16);
        }
        int i9 = i4 & 4;
        if (i9 != 0) {
            i6 = i5 | 384;
        } else {
            i6 = i5 | (c6548fC.m29345d(i2) ? 256 : 128);
        }
        if ((i6 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (i8 != 0) {
                i = 0;
            }
            if (i9 != 0) {
                i2 = 0;
            }
            C1524Wz c1524Wz = C1524Wz.f17337b;
            c6548fC.m29338Z(578571862);
            c6548fC.m29338Z(-548224868);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1524Wz);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC10978fh0, C0039Ab.f331u);
            C90.m1074Z(c6548fC, new C7514k7(i2), C0039Ab.f332v);
            C90.m1074Z(c6548fC, new C7655m7(i), C0039Ab.f333w);
            c8352wB.invoke(C1998cA.f22299a, c6548fC, 54);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        int i10 = i;
        int i11 = i2;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1588Xz(interfaceC10978fh0, i10, i11, c8352wB, i3, i4);
        }
    }

    /* renamed from: c0 */
    public static final Integer m4376c0(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        if (jSONObject.has(str)) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        return null;
    }

    /* renamed from: d0 */
    public static final JSONObject m4377d0(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getJSONObject(str);
        }
        return null;
    }

    /* renamed from: e */
    public static final void m4378e(C0169CY c0169cy, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1977781714);
        if (((i | 2) & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                c0169cy = (C0169CY) c6548fC.m29357j(AbstractC1149RC.f12944e);
            } else {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC1149RC.f12944e.mo1432a(c0169cy)}, c8352wB, c6548fC, 48);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1931b7(c0169cy, c8352wB, i, 6);
        }
    }

    /* renamed from: e0 */
    public static final Long m4379e0(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        return null;
    }

    /* renamed from: f0 */
    public static final String m4380f0(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x012a, code lost:
    
        if (r1 != null) goto L61;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C0402G9 m4381g(int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LV1.m4381g(int, int, int):G9");
    }

    /* renamed from: g0 */
    public static final void m4382g0(Function1 function1) {
        C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
        C10959fa2 c10959fa2 = new C10959fa2(function1, null);
        c8663Ae1.getClass();
        C8663Ae1.m258b(c10959fa2);
    }

    /* renamed from: h */
    public static final InterfaceC11202h11 m4383h(InterfaceC11202h11 interfaceC11202h11, C6719hq c6719hq) {
        return interfaceC11202h11.then(new C6737i6(c6719hq));
    }

    /* renamed from: h0 */
    public static final void m4384h0(Function1 function1, boolean z) {
        (z ? new C11448ia2(C8663Ae1.f381a) : new C11611ja2(C8663Ae1.f381a)).invoke(new C11285ha2(function1, null, null));
    }

    /* renamed from: i */
    public static final void m4385i(AbstractC12305no2 abstractC12305no2, EL1 el1, HN0 hn0) {
        AbstractC10379bz0.m10865q(el1, "registry");
        AbstractC10379bz0.m10865q(hn0, "lifecycle");
        C14027yL1 c14027yL1 = (C14027yL1) abstractC12305no2.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (c14027yL1 == null || c14027yL1.f61047c) {
            return;
        }
        c14027yL1.m36066c(hn0, el1);
        FN0 fn0 = ((ZN0) hn0).f19234d;
        if (fn0 == FN0.f4189b || fn0.compareTo(FN0.f4191d) >= 0) {
            el1.m1860d();
        } else {
            hn0.mo3078a(new C1289TO(hn0, el1));
        }
    }

    /* renamed from: i0 */
    public static final ArrayList m4386i0(JSONArray jSONArray) {
        AbstractC10379bz0.m10865q(jSONArray, "<this>");
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (JSONObject.NULL.equals(opt)) {
                arrayList.add(null);
            } else if (opt instanceof JSONArray) {
                arrayList.add(m4386i0((JSONArray) opt));
            } else if (opt instanceof JSONObject) {
                arrayList.add(m4388j0((JSONObject) opt));
            } else {
                arrayList.add(opt);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4387j(p000.InterfaceC14273zs1 r4, p000.InterfaceC13254te0 r5, p000.AbstractC0017AF r6) {
        /*
            boolean r0 = r6 instanceof p000.C13134ss1
            if (r0 == 0) goto L13
            r0 = r6
            ss1 r0 = (p000.C13134ss1) r0
            int r1 = r0.f57286h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57286h = r1
            goto L18
        L13:
            ss1 r0 = new ss1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f57285g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57286h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            te0 r5 = r0.f57284f
            p000.AbstractC13426uh0.m34954S(r6)     // Catch: java.lang.Throwable -> L29
            goto L65
        L29:
            r4 = move-exception
            goto L6b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            HG r6 = r0.get$context()
            V81 r2 = p000.V81.f16067h
            FG r6 = r6.get(r2)
            if (r6 != r4) goto L6f
            r0.f57284f = r5     // Catch: java.lang.Throwable -> L29
            r0.f57286h = r3     // Catch: java.lang.Throwable -> L29
            nu r6 = new nu     // Catch: java.lang.Throwable -> L29
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.m32863t()     // Catch: java.lang.Throwable -> L29
            H r0 = new H     // Catch: java.lang.Throwable -> L29
            r2 = 25
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L29
            ws1 r4 = (p000.C13786ws1) r4     // Catch: java.lang.Throwable -> L29
            r4.mo30059k(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.m32862s()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L65
            return r1
        L65:
            r5.invoke()
            Ti2 r4 = p000.Ti2.f14964a
            return r4
        L6b:
            r5.invoke()
            throw r4
        L6f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LV1.m4387j(zs1, te0, AF):java.lang.Object");
    }

    /* renamed from: j0 */
    public static final HashMap m4388j0(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            AbstractC10379bz0.m10862n(next);
            if (JSONObject.NULL.equals(obj)) {
                obj = null;
            } else if (obj instanceof JSONObject) {
                obj = m4388j0((JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                obj = m4386i0((JSONArray) obj);
            }
            hashMap.put(next, obj);
        }
        return hashMap;
    }

    /* renamed from: k */
    public static Object m4389k(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(LV1.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: k0 */
    public static boolean m4390k0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C6761iT[] c6761iTArr) {
        long j;
        int length;
        byte[] bArr2 = AbstractC1609YI.f18467p;
        byte[] bArr3 = AbstractC1609YI.f18466o;
        byte[] bArr4 = AbstractC1609YI.f18463l;
        int i = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                AbstractC13032sC2.m34176b0(byteArrayOutputStream2, c6761iTArr.length);
                int i2 = 2;
                int i3 = 2;
                for (C6761iT c6761iT : c6761iTArr) {
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream2, c6761iT.f47124c, 4);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream2, c6761iT.f47125d, 4);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream2, c6761iT.f47128g, 4);
                    String m4409w = m4409w(c6761iT.f47122a, c6761iT.f47123b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = m4409w.getBytes(charset).length;
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream2, length2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(m4409w.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
                }
                Ov2 ov2 = new Ov2(1, byteArray, false);
                byteArrayOutputStream2.close();
                arrayList.add(ov2);
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i4 = 0;
                int i5 = 0;
                while (i4 < c6761iTArr.length) {
                    try {
                        C6761iT c6761iT2 = c6761iTArr[i4];
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream3, i4);
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream3, c6761iT2.f47126e);
                        i5 = i5 + 4 + (c6761iT2.f47126e * i2);
                        int[] iArr = c6761iT2.f47129h;
                        int length3 = iArr.length;
                        int i6 = i;
                        int i7 = i2;
                        int i8 = i6;
                        while (i8 < length3) {
                            int i9 = iArr[i8];
                            AbstractC13032sC2.m34176b0(byteArrayOutputStream3, i9 - i6);
                            i8++;
                            i6 = i9;
                        }
                        i4++;
                        i2 = i7;
                        i = 0;
                    } catch (Throwable th) {
                    }
                }
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                if (i5 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                Ov2 ov22 = new Ov2(3, byteArray2, true);
                byteArrayOutputStream3.close();
                arrayList.add(ov22);
                byteArrayOutputStream3 = new ByteArrayOutputStream();
                int i10 = 0;
                int i11 = 0;
                while (i10 < c6761iTArr.length) {
                    try {
                        C6761iT c6761iT3 = c6761iTArr[i10];
                        Iterator it = c6761iT3.f47130i.entrySet().iterator();
                        int i12 = 0;
                        while (it.hasNext()) {
                            i12 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            m4402q0(byteArrayOutputStream4, i12, c6761iT3);
                            byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            byteArrayOutputStream4 = new ByteArrayOutputStream();
                            try {
                                m4404r0(byteArrayOutputStream4, c6761iT3);
                                byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                byteArrayOutputStream4.close();
                                AbstractC13032sC2.m34176b0(byteArrayOutputStream3, i10);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i13 = i11 + 6;
                                int i14 = i10;
                                AbstractC13032sC2.m34174a0(byteArrayOutputStream3, length4, 4);
                                AbstractC13032sC2.m34176b0(byteArrayOutputStream3, i12);
                                byteArrayOutputStream3.write(byteArray3);
                                byteArrayOutputStream3.write(byteArray4);
                                i11 = i13 + length4;
                                i10 = i14 + 1;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                        try {
                            byteArrayOutputStream3.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
                if (i11 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
                }
                Ov2 ov23 = new Ov2(4, byteArray5, true);
                byteArrayOutputStream3.close();
                arrayList.add(ov23);
                long j2 = 4;
                long size = j2 + j2 + 4 + (arrayList.size() * 16);
                AbstractC13032sC2.m34174a0(byteArrayOutputStream, arrayList.size(), 4);
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    Ov2 ov24 = (Ov2) arrayList.get(i15);
                    int i16 = ov24.f11256a;
                    byte[] bArr5 = ov24.f11257b;
                    if (i16 == 1) {
                        j = 0;
                    } else if (i16 == 2) {
                        j = 1;
                    } else if (i16 == 3) {
                        j = 2;
                    } else if (i16 == 4) {
                        j = 3;
                    } else {
                        if (i16 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, j, 4);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, size, 4);
                    if (ov24.f11258c) {
                        long length5 = bArr5.length;
                        byte[] m34189m = AbstractC13032sC2.m34189m(bArr5);
                        arrayList2.add(m34189m);
                        AbstractC13032sC2.m34174a0(byteArrayOutputStream, m34189m.length, 4);
                        AbstractC13032sC2.m34174a0(byteArrayOutputStream, length5, 4);
                        length = m34189m.length;
                    } else {
                        arrayList2.add(bArr5);
                        AbstractC13032sC2.m34174a0(byteArrayOutputStream, bArr5.length, 4);
                        AbstractC13032sC2.m34174a0(byteArrayOutputStream, 0L, 4);
                        length = bArr5.length;
                    }
                    size += length;
                }
                for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i17));
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream2.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } else {
            byte[] bArr6 = AbstractC1609YI.f18464m;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] m4401q = m4401q(c6761iTArr, bArr6);
                AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iTArr.length, 1);
                AbstractC13032sC2.m34174a0(byteArrayOutputStream, m4401q.length, 4);
                byte[] m34189m2 = AbstractC13032sC2.m34189m(m4401q);
                AbstractC13032sC2.m34174a0(byteArrayOutputStream, m34189m2.length, 4);
                byteArrayOutputStream.write(m34189m2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iTArr.length, 1);
                for (C6761iT c6761iT4 : c6761iTArr) {
                    int size2 = c6761iT4.f47130i.size() * 4;
                    String m4409w2 = m4409w(c6761iT4.f47122a, c6761iT4.f47123b, bArr3);
                    Charset charset2 = StandardCharsets.UTF_8;
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream, m4409w2.getBytes(charset2).length);
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream, c6761iT4.f47129h.length);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, size2, 4);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iT4.f47124c, 4);
                    byteArrayOutputStream.write(m4409w2.getBytes(charset2));
                    Iterator it2 = c6761iT4.f47130i.keySet().iterator();
                    while (it2.hasNext()) {
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream, 0);
                    }
                    for (int i18 : c6761iT4.f47129h) {
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream, i18);
                    }
                }
            } else {
                byte[] bArr7 = AbstractC1609YI.f18465n;
                if (Arrays.equals(bArr, bArr7)) {
                    byte[] m4401q2 = m4401q(c6761iTArr, bArr7);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iTArr.length, 1);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, m4401q2.length, 4);
                    byte[] m34189m3 = AbstractC13032sC2.m34189m(m4401q2);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, m34189m3.length, 4);
                    byteArrayOutputStream.write(m34189m3);
                    return true;
                }
                if (!Arrays.equals(bArr, bArr2)) {
                    return false;
                }
                AbstractC13032sC2.m34176b0(byteArrayOutputStream, c6761iTArr.length);
                for (C6761iT c6761iT5 : c6761iTArr) {
                    String str = c6761iT5.f47122a;
                    TreeMap treeMap = c6761iT5.f47130i;
                    String m4409w3 = m4409w(str, c6761iT5.f47123b, bArr2);
                    Charset charset3 = StandardCharsets.UTF_8;
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream, m4409w3.getBytes(charset3).length);
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream, treeMap.size());
                    AbstractC13032sC2.m34176b0(byteArrayOutputStream, c6761iT5.f47129h.length);
                    AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iT5.f47124c, 4);
                    byteArrayOutputStream.write(m4409w3.getBytes(charset3));
                    Iterator it3 = treeMap.keySet().iterator();
                    while (it3.hasNext()) {
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream, ((Integer) it3.next()).intValue());
                    }
                    for (int i19 : c6761iT5.f47129h) {
                        AbstractC13032sC2.m34176b0(byteArrayOutputStream, i19);
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: l */
    public static final C7841or m4391l(C9120Ir0 c9120Ir0, C7841or c7841or, C7841or c7841or2, C13133ss0 c13133ss0) {
        AbstractC10379bz0.m10865q(c9120Ir0, "imageRequest");
        EnumC9012Gr0 enumC9012Gr0 = c9120Ir0.f6635a;
        if (enumC9012Gr0 == EnumC9012Gr0.f5309a) {
            return c7841or;
        }
        if (enumC9012Gr0 == EnumC9012Gr0.f5310b) {
            return c7841or2;
        }
        return null;
    }

    /* renamed from: l0 */
    public static final void m4392l0(AbstractC0565IZ abstractC0565IZ) {
        C7952qL c7952qL = C7952qL.f55457H;
        Iterator it = abstractC0565IZ.f6464b.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) c7952qL.invoke((InterfaceC8578zZ) next);
            abstractC0565IZ.f6464b.set(i, interfaceC8578zZ);
            if (interfaceC8578zZ instanceof AbstractC0565IZ) {
                m4392l0((AbstractC0565IZ) interfaceC8578zZ);
            }
            i = i2;
        }
    }

    /* renamed from: m */
    public static final InterfaceC10978fh0 m4393m(InterfaceC10978fh0 interfaceC10978fh0, KZ1 kz1) {
        return interfaceC10978fh0.mo28858b(new C1005P3(kz1));
    }

    /* renamed from: m0 */
    public static final LinkedHashMap m4394m0(AbstractC0565IZ abstractC0565IZ) {
        ArrayList arrayList = abstractC0565IZ.f6464b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) next;
            InterfaceC10978fh0 mo208b = interfaceC8578zZ.mo208b();
            Pair pair = mo208b.any(C7952qL.f55455F) ? (Pair) mo208b.foldIn(new Pair(null, C10652dh0.f43526a), C12312nr0.f53580z) : new Pair(null, mo208b);
            C1005P3 c1005p3 = (C1005P3) pair.f51157a;
            InterfaceC10978fh0 interfaceC10978fh0 = (InterfaceC10978fh0) pair.f51158b;
            InterfaceC8077s3 interfaceC8077s3 = c1005p3 != null ? c1005p3.f11319a : null;
            Pair pair2 = interfaceC8077s3 instanceof FI0 ? new Pair(interfaceC8077s3, interfaceC10978fh0) : new Pair(null, interfaceC10978fh0);
            if (interfaceC8578zZ instanceof AbstractC0565IZ) {
                for (Map.Entry entry : m4394m0((AbstractC0565IZ) interfaceC8578zZ).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Object obj = linkedHashMap.get(str);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(str, obj);
                    }
                    ((List) obj).addAll(list);
                }
            }
            i = i2;
        }
        return linkedHashMap;
    }

    /* renamed from: n */
    public static final InterfaceC10978fh0 m4395n(ArrayList arrayList) {
        InterfaceC10978fh0 mo28858b;
        Iterator it = arrayList.iterator();
        C10652dh0 c10652dh0 = C10652dh0.f43526a;
        while (it.hasNext()) {
            InterfaceC10978fh0 interfaceC10978fh0 = (InterfaceC10978fh0) it.next();
            if (interfaceC10978fh0 != null && (mo28858b = c10652dh0.mo28858b(interfaceC10978fh0)) != null) {
                c10652dh0 = mo28858b;
            }
        }
        return c10652dh0;
    }

    /* renamed from: n0 */
    public static final void m4396n0(QP1 qp1, int i, C1488WR c1488wr) {
        QP1 qp12;
        X31 x31 = new X31(new QP1[16]);
        List m6024i = qp1.m6024i(false, false);
        while (true) {
            x31.m8109d(x31.f17380c, m6024i);
            while (true) {
                int i2 = x31.f17380c;
                if (i2 == 0) {
                    return;
                }
                qp12 = (QP1) x31.m8116l(i2 - 1);
                boolean m5957K = QF0.m5957K(qp12);
                KP1 kp1 = qp12.f12459d;
                O31 o31 = kp1.f7900a;
                if (!m5957K && !o31.m5131c(UP1.f15417i)) {
                    AbstractC11715k91 m6019d = qp12.m6019d();
                    if (m6019d == null) {
                        throw AbstractC0804Lz.m4600q("Expected semantics node to have a coordinator.");
                    }
                    C8808Cx0 m3496u0 = IK1.m3496u0(AbstractC13263th0.m34719j(m6019d, true));
                    if (m3496u0.f2320a < m3496u0.f2322c && m3496u0.f2321b < m3496u0.f2323d) {
                        Object m5135g = kp1.f7900a.m5135g(JP1.f7109e);
                        if (m5135g == null) {
                            m5135g = null;
                        }
                        Function2 function2 = (Function2) m5135g;
                        Object m5135g2 = o31.m5135g(UP1.f15430v);
                        C12728qN1 c12728qN1 = (C12728qN1) (m5135g2 != null ? m5135g2 : null);
                        if (function2 != null && c12728qN1 != null && ((Number) c12728qN1.f55498b.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            int i3 = 1 + i;
                            c1488wr.invoke(new C12891rN1(qp12, i3, m3496u0, m6019d));
                            m4396n0(qp12, i3, c1488wr);
                        }
                    }
                }
            }
            m6024i = qp12.m6024i(false, false);
        }
    }

    /* renamed from: o */
    public static C7482jd m4397o(C7482jd c7482jd, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) c7482jd.f50150b.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((C7621ld) c7482jd.f50151c).f51675a;
        }
        return new C7482jd(c7482jd.f50149a, Float.valueOf(f), new C7621ld(f2), c7482jd.f50152d, c7482jd.f50153e, c7482jd.f50154f);
    }

    /* renamed from: o0 */
    public static void m4398o0(ByteArrayOutputStream byteArrayOutputStream, C6761iT c6761iT) {
        m4404r0(byteArrayOutputStream, c6761iT);
        int i = c6761iT.f47128g;
        int[] iArr = c6761iT.f47129h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            AbstractC13032sC2.m34176b0(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c6761iT.f47130i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i5 = intValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i6 = intValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        if (r2 != p000.EnumC11410iI0.f47037i) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
    
        if (r0.f45442d != null) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.EF1 m4399p(java.lang.Class r14) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.LV1.m4399p(java.lang.Class):EF1");
    }

    /* renamed from: p0 */
    public static void m4400p0(ByteArrayOutputStream byteArrayOutputStream, C6761iT c6761iT, String str) {
        Charset charset = StandardCharsets.UTF_8;
        AbstractC13032sC2.m34176b0(byteArrayOutputStream, str.getBytes(charset).length);
        AbstractC13032sC2.m34176b0(byteArrayOutputStream, c6761iT.f47126e);
        AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iT.f47127f, 4);
        AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iT.f47124c, 4);
        AbstractC13032sC2.m34174a0(byteArrayOutputStream, c6761iT.f47128g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* renamed from: q */
    public static byte[] m4401q(C6761iT[] c6761iTArr, byte[] bArr) {
        int i = 0;
        int i2 = 0;
        for (C6761iT c6761iT : c6761iTArr) {
            i2 += ((((c6761iT.f47128g * 2) + 7) & (-8)) / 8) + (c6761iT.f47126e * 2) + m4409w(c6761iT.f47122a, c6761iT.f47123b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + c6761iT.f47127f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, AbstractC1609YI.f18465n)) {
            int length = c6761iTArr.length;
            while (i < length) {
                C6761iT c6761iT2 = c6761iTArr[i];
                m4400p0(byteArrayOutputStream, c6761iT2, m4409w(c6761iT2.f47122a, c6761iT2.f47123b, bArr));
                m4398o0(byteArrayOutputStream, c6761iT2);
                i++;
            }
        } else {
            for (C6761iT c6761iT3 : c6761iTArr) {
                m4400p0(byteArrayOutputStream, c6761iT3, m4409w(c6761iT3.f47122a, c6761iT3.f47123b, bArr));
            }
            int length2 = c6761iTArr.length;
            while (i < length2) {
                m4398o0(byteArrayOutputStream, c6761iTArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    /* renamed from: q0 */
    public static void m4402q0(ByteArrayOutputStream byteArrayOutputStream, int i, C6761iT c6761iT) {
        int i2 = c6761iT.f47128g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c6761iT.f47130i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & intValue2) == i4) {
                        int i5 = (i3 * i2) + intValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: r */
    public static Bitmap m4403r(int i, byte[] bArr) {
        int i2 = 0;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, null);
        if (decodeByteArray == null) {
            throw ParserException.createForMalformedContainer("Could not decode image data", new IllegalStateException());
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            C10555d30 c10555d30 = new C10555d30(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (c10555d30.m28659c()) {
                case 3:
                case 4:
                    i2 = 180;
                    break;
                case 5:
                case 8:
                    i2 = 270;
                    break;
                case 6:
                case 7:
                    i2 = 90;
                    break;
            }
            if (i2 == 0) {
                return decodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i2);
            return Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, false);
        } finally {
        }
    }

    /* renamed from: r0 */
    public static void m4404r0(ByteArrayOutputStream byteArrayOutputStream, C6761iT c6761iT) {
        int i = 0;
        for (Map.Entry entry : c6761iT.f47130i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                AbstractC13032sC2.m34176b0(byteArrayOutputStream, intValue - i);
                AbstractC13032sC2.m34176b0(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }

    /* renamed from: s */
    public static final C13486v10 m4405s(Enum[] enumArr) {
        AbstractC10379bz0.m10865q(enumArr, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        return new C13486v10(enumArr);
    }

    /* renamed from: t */
    public static final void m4406t(JSONObject jSONObject, String str, Function1 function1) {
        AbstractC10379bz0.m10865q(jSONObject, "<this>");
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
            function1.invoke(jSONObject2);
        }
    }

    /* renamed from: u */
    public static final boolean m4407u(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) && Float.isNaN(f2) : Math.abs(f2 - f) < 1.0E-5f;
    }

    /* renamed from: v */
    public static K12 m4408v(MotionEvent motionEvent) {
        double atan;
        double d = 1.5707963267948966d;
        double axisValue = 1.5707963267948966d - motionEvent.getAxisValue(25);
        double pressure = motionEvent.getPressure(0);
        double orientation = (motionEvent.getOrientation(0) + 1.5707963267948966d) % 6.283185307179586d;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (orientation != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && Math.signum(orientation) != Math.signum(6.283185307179586d)) {
            orientation += 6.283185307179586d;
        }
        double d3 = orientation;
        if (axisValue < 1.0E-9d) {
            double d4 = (d3 < 1.0E-9d || Math.abs(d3 - 6.283185307179586d) < 1.0E-9d) ? 1.5707963267948966d : 0.0d;
            double d5 = d3 - 1.5707963267948966d;
            if (Math.abs(d5) < 1.0E-9d) {
                d2 = 1.5707963267948966d;
            }
            double d6 = d3 - 3.141592653589793d;
            atan = -1.5707963267948966d;
            if (Math.abs(d6) < 1.0E-9d) {
                d4 = -1.5707963267948966d;
            }
            double d7 = d3 - 4.71238898038469d;
            if (Math.abs(d7) < 1.0E-9d) {
                d2 = -1.5707963267948966d;
            }
            if (d3 > 1.0E-9d && Math.abs(d5) < 1.0E-9d) {
                d2 = 1.5707963267948966d;
                d4 = 1.5707963267948966d;
            }
            if (Math.abs(d5) > 1.0E-9d && Math.abs(d6) < 1.0E-9d) {
                d2 = 1.5707963267948966d;
                d4 = -1.5707963267948966d;
            }
            if (Math.abs(d6) > 1.0E-9d && Math.abs(d7) < 1.0E-9d) {
                d2 = -1.5707963267948966d;
                d4 = -1.5707963267948966d;
            }
            if (Math.abs(d7) <= 1.0E-9d || Math.abs(d3 - 6.283185307179586d) >= 1.0E-9d) {
                atan = d2;
                d = d4;
            }
        } else {
            double tan = Math.tan(axisValue);
            d = Math.atan(Math.cos(d3) / tan);
            atan = Math.atan(Math.sin(d3) / tan);
        }
        return new K12(Double.valueOf(Math.rint(d * 57.29577951308232d)).doubleValue(), Double.valueOf(Math.rint(atan * 57.29577951308232d)).doubleValue(), axisValue, d3, pressure);
    }

    /* renamed from: w */
    public static String m4409w(String str, String str2, byte[] bArr) {
        byte[] bArr2 = AbstractC1609YI.f18466o;
        byte[] bArr3 = AbstractC1609YI.f18467p;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return AbstractC0804Lz.m4595l((Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2, AbstractC8323vk.m35205p(str));
            }
        }
        return str2;
    }

    /* renamed from: x */
    public static final Rect m4410x(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int nextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        textPaint2.getTextBounds(charSequence, i3, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            textPaint.getTextBounds(charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    /* renamed from: y */
    public static final EventDispatcher m4411y(ReactContext reactContext, int i) {
        AbstractC10379bz0.m10865q(reactContext, "context");
        if (!reactContext.isBridgeless()) {
            UIManager m4352H = m4352H(reactContext, i, false);
            if (m4352H == null) {
                ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new ReactNoCrashSoftException(AbstractC9327Mm1.m4805l(i, "Unable to find UIManager for UIManagerType ")));
                return null;
            }
            EventDispatcher eventDispatcher = m4352H.getEventDispatcher();
            if (eventDispatcher == null) {
                ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Cannot get EventDispatcher for UIManagerType ")));
            }
            return eventDispatcher;
        }
        boolean z = reactContext instanceof S92;
        Object obj = reactContext;
        if (z) {
            obj = ((S92) reactContext).f13719a;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.facebook.react.uimanager.events.EventDispatcherProvider");
        ReactInstance reactInstance = ((C8127sq) ((InterfaceC11204h20) obj)).f57264a.f26814l;
        if (reactInstance == null) {
            return Z81.f19034c;
        }
        EventDispatcher eventDispatcher2 = reactInstance.f26835f.getEventDispatcher();
        AbstractC10379bz0.m10864p(eventDispatcher2, "<get-eventDispatcher>(...)");
        return eventDispatcher2;
    }

    /* renamed from: z */
    public static final EventDispatcher m4412z(ReactContext reactContext, int i) {
        AbstractC10379bz0.m10865q(reactContext, "context");
        EventDispatcher m4411y = m4411y(reactContext, AbstractC10351bp2.m10729a(i));
        if (m4411y == null) {
            ReactSoftExceptionLogger.logSoftException("UIManagerHelper", new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Cannot get EventDispatcher for reactTag ")));
        }
        return m4411y;
    }

    @Override // p000.MV1
    /* renamed from: d */
    public final float mo4064d(ViewGroup viewGroup, View view) {
        switch (this.f8726a) {
            case 0:
                return view.getTranslationY() - viewGroup.getHeight();
            default:
                return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    @Override // p000.MV1
    /* renamed from: f */
    public float mo4139f(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }
}
