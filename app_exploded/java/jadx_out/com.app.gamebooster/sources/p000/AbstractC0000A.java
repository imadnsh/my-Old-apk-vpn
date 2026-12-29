package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: A */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC0000A implements DD1, InterfaceC8037rd, InterfaceC1429Vb, Un2, W01, InterfaceC12786ql0 {

    /* renamed from: a */
    public final /* synthetic */ int f0a;

    /* renamed from: b */
    public Object f1b;

    public /* synthetic */ AbstractC0000A(Object obj, int i) {
        this.f0a = i;
        this.f1b = obj;
    }

    /* renamed from: D0 */
    public static long m0D0(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            AbstractC6925S.m30752i("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            AbstractC6925S.m30752i("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m1t0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i == 1) {
            objArr[1] = "getType";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 1 && i != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: u0 */
    public static /* synthetic */ void m2u0(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 1 ? 3 : 2];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 1) {
            throw new IllegalStateException(format);
        }
    }

    /* renamed from: A0 */
    public Typeface mo3A0(Context context, Typeface typeface, int i, boolean z) {
        Typeface typeface2;
        try {
            typeface2 = Ds2.m1668a(this, context, typeface, i, z);
        } catch (RuntimeException unused) {
            typeface2 = null;
        }
        return typeface2 == null ? typeface : typeface2;
    }

    /* renamed from: B0 */
    public C12922rc0 mo4B0(C12922rc0[] c12922rc0Arr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        C12922rc0 c12922rc0 = null;
        int i3 = Integer.MAX_VALUE;
        for (C12922rc0 c12922rc02 : c12922rc0Arr) {
            int abs = (Math.abs(c12922rc02.f56250c - i2) * 2) + (c12922rc02.f56251d == z ? 0 : 1);
            if (c12922rc0 == null || i3 > abs) {
                c12922rc0 = c12922rc02;
                i3 = abs;
            }
        }
        return c12922rc0;
    }

    /* renamed from: C0 */
    public List m5C0(HL0 hl0, int i, long j) {
        C12515p31 c12515p31 = (C12515p31) this.f1b;
        List list = (List) c12515p31.m35548b(i);
        if (list != null) {
            return list;
        }
        List m3060a = hl0.m3060a(i);
        int size = m3060a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((InterfaceC11440iX0) m3060a.get(i2)).mo936P(j));
        }
        c12515p31.m33137i(i, arrayList);
        return arrayList;
    }

    /* renamed from: E0 */
    public void m7E0(InterfaceC12639pq1 interfaceC12639pq1) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f1b;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(interfaceC12639pq1);
        }
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C1448Vr((InterfaceC10240b70) this.f1b, 2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.Un2
    /* renamed from: R */
    public void mo9R(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(str, "propName");
        int hashCode = str.hashCode();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        switch (hashCode) {
            case -2018402664:
                if (str.equals("mixBlendMode")) {
                    baseViewManager.setMixBlendMode(view, (String) obj);
                    break;
                }
                break;
            case -1898517556:
                if (str.equals("onPointerEnterCapture")) {
                    Boolean bool = (Boolean) obj;
                    baseViewManager.setPointerEnterCapture(view, bool != null ? bool.booleanValue() : false);
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    Double d = (Double) obj;
                    if (d != null) {
                        f = (float) d.doubleValue();
                    }
                    baseViewManager.setTranslateX(view, f);
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    Double d2 = (Double) obj;
                    if (d2 != null) {
                        f = (float) d2.doubleValue();
                    }
                    baseViewManager.setTranslateY(view, f);
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    Context context = view.getContext();
                    AbstractC10379bz0.m10864p(context, "getContext(...)");
                    baseViewManager.setShadowColor(view, ColorPropConverter.getColor(obj, context, 0));
                    break;
                }
                break;
            case -1489432511:
                if (str.equals("outlineColor")) {
                    baseViewManager.setOutlineColor(view, (Integer) obj);
                    break;
                }
                break;
            case -1474494833:
                if (str.equals("outlineStyle")) {
                    baseViewManager.setOutlineStyle(view, (String) obj);
                    break;
                }
                break;
            case -1471148380:
                if (str.equals("outlineWidth")) {
                    Double d3 = (Double) obj;
                    baseViewManager.setOutlineWidth(view, d3 != null ? (float) d3.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1351902487:
                if (str.equals("onClick")) {
                    Boolean bool2 = (Boolean) obj;
                    baseViewManager.setClick(view, bool2 != null ? bool2.booleanValue() : false);
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    baseViewManager.setFilter(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    Double d4 = (Double) obj;
                    baseViewManager.setOpacity(view, d4 != null ? (float) d4.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -1247970794:
                if (str.equals("onPointerOutCapture")) {
                    Boolean bool3 = (Boolean) obj;
                    baseViewManager.setPointerOutCapture(view, bool3 != null ? bool3.booleanValue() : false);
                    break;
                }
                break;
            case -1228066334:
                if (str.equals(Snapshot.BORDER_TOP_LEFT_RADIUS)) {
                    Double d5 = (Double) obj;
                    baseViewManager.setBorderTopLeftRadius(view, d5 != null ? (float) d5.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1219666915:
                if (str.equals("onClickCapture")) {
                    Boolean bool4 = (Boolean) obj;
                    baseViewManager.setClickCapture(view, bool4 != null ? bool4.booleanValue() : false);
                    break;
                }
                break;
            case -1036769289:
                if (str.equals("onPointerMoveCapture")) {
                    Boolean bool5 = (Boolean) obj;
                    baseViewManager.setPointerMoveCapture(view, bool5 != null ? bool5.booleanValue() : false);
                    break;
                }
                break;
            case -994557277:
                if (str.equals("screenReaderFocusable")) {
                    Boolean bool6 = (Boolean) obj;
                    baseViewManager.setScreenReaderFocusable(view, bool6 != null ? bool6.booleanValue() : false);
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    Double d6 = (Double) obj;
                    baseViewManager.setScaleX(view, d6 != null ? (float) d6.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    Double d7 = (Double) obj;
                    baseViewManager.setScaleY(view, d7 != null ? (float) d7.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    baseViewManager.setTestId(view, (String) obj);
                    break;
                }
                break;
            case -781597262:
                if (str.equals("transformOrigin")) {
                    baseViewManager.setTransformOrigin(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -731417480:
                if (str.equals("zIndex")) {
                    Double d8 = (Double) obj;
                    if (d8 != null) {
                        f = (float) d8.doubleValue();
                    }
                    baseViewManager.setZIndex(view, f);
                    break;
                }
                break;
            case -112141555:
                if (str.equals("onPointerLeaveCapture")) {
                    Boolean bool7 = (Boolean) obj;
                    baseViewManager.setPointerLeaveCapture(view, bool7 != null ? bool7.booleanValue() : false);
                    break;
                }
                break;
            case -101663499:
                if (str.equals("accessibilityHint")) {
                    baseViewManager.setAccessibilityHint(view, (String) obj);
                    break;
                }
                break;
            case -101359900:
                if (str.equals("accessibilityRole")) {
                    baseViewManager.setAccessibilityRole(view, (String) obj);
                    break;
                }
                break;
            case -80891667:
                if (str.equals("renderToHardwareTextureAndroid")) {
                    Boolean bool8 = (Boolean) obj;
                    baseViewManager.setRenderToHardwareTexture(view, bool8 != null ? bool8.booleanValue() : false);
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    Double d9 = (Double) obj;
                    if (d9 != null) {
                        f = (float) d9.doubleValue();
                    }
                    baseViewManager.setRotation(view, f);
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    Double d10 = (Double) obj;
                    if (d10 != null) {
                        f = (float) d10.doubleValue();
                    }
                    baseViewManager.setElevation(view, f);
                    break;
                }
                break;
            case 3506294:
                if (str.equals("role")) {
                    baseViewManager.setRole(view, (String) obj);
                    break;
                }
                break;
            case 17941018:
                if (str.equals("onPointerEnter")) {
                    Boolean bool9 = (Boolean) obj;
                    baseViewManager.setPointerEnter(view, bool9 != null ? bool9.booleanValue() : false);
                    break;
                }
                break;
            case 24119801:
                if (str.equals("onPointerLeave")) {
                    Boolean bool10 = (Boolean) obj;
                    baseViewManager.setPointerLeave(view, bool10 != null ? bool10.booleanValue() : false);
                    break;
                }
                break;
            case 36255470:
                if (str.equals("accessibilityLiveRegion")) {
                    baseViewManager.setAccessibilityLiveRegion(view, (String) obj);
                    break;
                }
                break;
            case 132353428:
                if (str.equals("onPointerOverCapture")) {
                    Boolean bool11 = (Boolean) obj;
                    baseViewManager.setPointerOverCapture(view, bool11 != null ? bool11.booleanValue() : false);
                    break;
                }
                break;
            case 317346576:
                if (str.equals("onPointerOut")) {
                    Boolean bool12 = (Boolean) obj;
                    baseViewManager.setPointerOut(view, bool12 != null ? bool12.booleanValue() : false);
                    break;
                }
                break;
            case 333432965:
                if (str.equals(Snapshot.BORDER_TOP_RIGHT_RADIUS)) {
                    Double d11 = (Double) obj;
                    baseViewManager.setBorderTopRightRadius(view, d11 != null ? (float) d11.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 581268560:
                if (str.equals(Snapshot.BORDER_BOTTOM_LEFT_RADIUS)) {
                    Double d12 = (Double) obj;
                    baseViewManager.setBorderBottomLeftRadius(view, d12 != null ? (float) d12.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 588239831:
                if (str.equals(Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    Double d13 = (Double) obj;
                    baseViewManager.setBorderBottomRightRadius(view, d13 != null ? (float) d13.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 743055051:
                if (str.equals("boxShadow")) {
                    baseViewManager.setBoxShadow(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 746986311:
                if (str.equals("importantForAccessibility")) {
                    baseViewManager.setImportantForAccessibility(view, (String) obj);
                    break;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    baseViewManager.setTransform(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1146842694:
                if (str.equals("accessibilityLabel")) {
                    baseViewManager.setAccessibilityLabel(view, (String) obj);
                    break;
                }
                break;
            case 1153872867:
                if (str.equals("accessibilityState")) {
                    baseViewManager.setViewState(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1156088003:
                if (str.equals("accessibilityValue")) {
                    baseViewManager.setAccessibilityValue(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1247744079:
                if (str.equals("onPointerMove")) {
                    Boolean bool13 = (Boolean) obj;
                    baseViewManager.setPointerMove(view, bool13 != null ? bool13.booleanValue() : false);
                    break;
                }
                break;
            case 1247809874:
                if (str.equals("onPointerOver")) {
                    Boolean bool14 = (Boolean) obj;
                    baseViewManager.setPointerOver(view, bool14 != null ? bool14.booleanValue() : false);
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    Context context2 = view.getContext();
                    AbstractC10379bz0.m10864p(context2, "getContext(...)");
                    baseViewManager.setBackgroundColor(view, ColorPropConverter.getColor(obj, context2, 0));
                    break;
                }
                break;
            case 1349188574:
                if (str.equals(Snapshot.BORDER_RADIUS)) {
                    Double d14 = (Double) obj;
                    baseViewManager.setBorderRadius(view, d14 != null ? (float) d14.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1407295349:
                if (str.equals("outlineOffset")) {
                    Double d15 = (Double) obj;
                    baseViewManager.setOutlineOffset(view, d15 != null ? (float) d15.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1505602511:
                if (str.equals("accessibilityActions")) {
                    baseViewManager.setAccessibilityActions(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1761903244:
                if (str.equals("accessibilityCollection")) {
                    baseViewManager.setAccessibilityCollection(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1865277756:
                if (str.equals("accessibilityLabelledBy")) {
                    baseViewManager.setAccessibilityLabelledBy(view, new DynamicFromObject(obj));
                    break;
                }
                break;
            case 1993034687:
                if (str.equals("accessibilityCollectionItem")) {
                    baseViewManager.setAccessibilityCollectionItem(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 2045685618:
                if (str.equals("nativeID")) {
                    baseViewManager.setNativeId(view, (String) obj);
                    break;
                }
                break;
        }
    }

    @Override // p000.Un2
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void mo6D(View view, String str, ReadableArray readableArray) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(str, "commandName");
        AbstractC10379bz0.m10865q(readableArray, "args");
    }

    @Override // p000.InterfaceC8037rd
    public InterfaceC1368Ud getAnnotations() {
        InterfaceC1368Ud interfaceC1368Ud = (InterfaceC1368Ud) this.f1b;
        if (interfaceC1368Ud != null) {
            return interfaceC1368Ud;
        }
        m2u0(1);
        throw null;
    }

    @Override // p000.DD1
    public AbstractC13206tI0 getType() {
        AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) this.f1b;
        if (abstractC13206tI0 != null) {
            return abstractC13206tI0;
        }
        m1t0(1);
        throw null;
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: o0 */
    public List mo11o0() {
        return (List) this.f1b;
    }

    @Override // p000.InterfaceC12786ql0
    public void onDismissed(Bundle bundle) {
        ((InterfaceC12786ql0) this.f1b).onDismissed(bundle);
    }

    @Override // p000.InterfaceC12786ql0
    public void onError(Bundle bundle) {
        ((InterfaceC12786ql0) this.f1b).onError(bundle);
    }

    @Override // p000.InterfaceC12786ql0
    public void onShown(Bundle bundle) {
        ((InterfaceC12786ql0) this.f1b).onShown(bundle);
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: r0 */
    public boolean mo12r0() {
        List list = (List) this.f1b;
        return list.isEmpty() || (list.size() == 1 && ((RG0) list.get(0)).m6320c());
    }

    public String toString() {
        switch (this.f0a) {
            case 3:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.f1b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            case 10:
                return "SipMessage [headerMap=" + ((HashMap) this.f1b) + ", body=" + Arrays.toString((byte[]) null) + C5126m4.j.f36039e;
            default:
                return super.toString();
        }
    }

    /* renamed from: v0 */
    public String m13v0() {
        String str;
        StringBuilder sb = new StringBuilder();
        C12169mx2 c12169mx2 = (C12169mx2) this;
        StringBuilder sb2 = new StringBuilder();
        int i = c12169mx2.f52842d;
        if (i == 1) {
            str = "INVITE";
        } else if (i == 2) {
            str = "ACK";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "BYE";
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append((String) ((HashMap) c12169mx2.f1b).get("TO"));
        sb2.append(" SIP/2.0");
        sb.append(sb2.toString());
        sb.append("\r\n");
        for (Map.Entry entry : ((HashMap) this.f1b).entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(": ");
            sb.append((String) entry.getValue());
            sb.append("\r\n");
        }
        sb.append("Content-Length: 0\n\n\r\n");
        return sb.toString();
    }

    /* renamed from: w0 */
    public abstract Typeface mo14w0(Context context, C10310bc0 c10310bc0, Resources resources, int i);

    /* renamed from: x0 */
    public abstract Typeface mo15x0(Context context, C12922rc0[] c12922rc0Arr, int i);

    /* renamed from: y0 */
    public Typeface mo16y0(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* renamed from: z0 */
    public Typeface mo17z0(Context context, Resources resources, int i, String str, int i2) {
        File m34150D = AbstractC13032sC2.m34150D(context);
        if (m34150D == null) {
            return null;
        }
        try {
            if (AbstractC13032sC2.m34191o(m34150D, resources, i)) {
                return Typeface.createFromFile(m34150D.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            m34150D.delete();
        }
    }

    public AbstractC0000A(int i) {
        this.f0a = i;
        switch (i) {
            case 4:
                char[] cArr = AbstractC10992fl2.f45181a;
                this.f1b = new ArrayDeque(20);
                break;
            case 7:
                C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
                this.f1b = new C12515p31();
                break;
            case 9:
                this.f1b = new ConcurrentHashMap();
                break;
            case 10:
                this.f1b = new HashMap();
                break;
        }
    }

    public AbstractC0000A(BaseViewManager baseViewManager) {
        this.f0a = 5;
        AbstractC10379bz0.m10865q(baseViewManager, "mViewManager");
        this.f1b = baseViewManager;
    }

    public AbstractC0000A(InterfaceC1368Ud interfaceC1368Ud) {
        this.f0a = 2;
        if (interfaceC1368Ud != null) {
            this.f1b = interfaceC1368Ud;
        } else {
            m2u0(0);
            throw null;
        }
    }

    public AbstractC0000A(AbstractC13206tI0 abstractC13206tI0) {
        this.f0a = 1;
        if (abstractC13206tI0 != null) {
            this.f1b = abstractC13206tI0;
        } else {
            m1t0(0);
            throw null;
        }
    }
}
