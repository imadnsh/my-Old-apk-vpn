package p000;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* renamed from: vy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C13641vy1 extends AbstractC13332u40 {

    /* renamed from: u */
    public static final HashMap f59425u;

    /* renamed from: v */
    public static int f59426v;

    /* renamed from: w */
    public static final int f59427w;

    /* renamed from: q */
    public final View f59428q;

    /* renamed from: r */
    public final HandlerC12989ry1 f59429r;

    /* renamed from: s */
    public final HashMap f59430s;

    /* renamed from: t */
    public View f59431t;

    static {
        HashMap hashMap = new HashMap();
        f59425u = hashMap;
        f59426v = 1056964608;
        f59427w = 2;
        hashMap.put("activate", Integer.valueOf(C1267T2.f14329g.m6904a()));
        hashMap.put("longpress", Integer.valueOf(C1267T2.f14330h.m6904a()));
        hashMap.put("increment", Integer.valueOf(C1267T2.f14333k.m6904a()));
        hashMap.put("decrement", Integer.valueOf(C1267T2.f14334l.m6904a()));
        hashMap.put("expand", Integer.valueOf(C1267T2.f14335m.m6904a()));
        hashMap.put("collapse", Integer.valueOf(C1267T2.f14336n.m6904a()));
    }

    public C13641vy1(View view, int i, boolean z) {
        super(view);
        this.f59428q = view;
        this.f59430s = new HashMap();
        this.f59429r = new HandlerC12989ry1();
        view.setFocusable(z);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        view.setImportantForAccessibility(i);
    }

    /* renamed from: A */
    public static boolean m35249A(C1592Y2 c1592y2, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int importantForAccessibility = view.getImportantForAccessibility();
        if (importantForAccessibility != 4) {
            int i = 2;
            if (importantForAccessibility != 2 || accessibilityNodeInfo.getChildCount() > 0) {
                AccessibilityNodeInfo.CollectionInfo collectionInfo = accessibilityNodeInfo.getCollectionInfo();
                if ((collectionInfo != null ? new C13132sr2(collectionInfo, i) : null) == null && (!TextUtils.isEmpty(c1592y2.m8366h()) || !TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription()) || !TextUtils.isEmpty(accessibilityNodeInfo.getHintText()))) {
                    return true;
                }
                if (!TextUtils.isEmpty(Build.VERSION.SDK_INT >= 30 ? AbstractC1331U2.m7217d(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY")) || accessibilityNodeInfo.isCheckable()) {
                    return true;
                }
                AccessibilityNodeInfo.RangeInfo rangeInfo = accessibilityNodeInfo.getRangeInfo();
                C1528X2 c1528x2 = rangeInfo != null ? new C1528X2(rangeInfo) : null;
                if (c1528x2 != null) {
                    AccessibilityNodeInfo.RangeInfo rangeInfo2 = (AccessibilityNodeInfo.RangeInfo) c1528x2.f17369a;
                    float max = rangeInfo2.getMax();
                    float min = rangeInfo2.getMin();
                    float current = rangeInfo2.getCurrent();
                    if (max - min > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && current >= min && current <= max) {
                        return true;
                    }
                }
                if (accessibilityNodeInfo.isCheckable()) {
                    return true;
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != null) {
                            C1592Y2 m8359i = C1592Y2.m8359i();
                            AccessibilityNodeInfo accessibilityNodeInfo2 = m8359i.f18207a;
                            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                            childAt.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo2);
                            if (accessibilityNodeInfo2.isVisibleToUser() && !m35252z(m8359i, childAt) && m35249A(m8359i, childAt)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: B */
    public static void m35250B(C1592Y2 c1592y2, EnumC13315ty1 enumC13315ty1, Context context) {
        c1592y2.m8371n(EnumC13315ty1.m34774c(enumC13315ty1));
        if (enumC13315ty1.equals(EnumC13315ty1.f58100d)) {
            c1592y2.m8377t(context.getString(2131951919));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58102f)) {
            c1592y2.m8377t(context.getString(2131951911));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58103g)) {
            c1592y2.m8377t(context.getString(2131951912));
            c1592y2.m8372o(true);
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58098b)) {
            c1592y2.m8372o(true);
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58099c)) {
            c1592y2.m8372o(true);
            c1592y2.m8370m(true);
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58105i)) {
            c1592y2.m8377t(context.getString(2131952242));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58106j)) {
            c1592y2.m8376s(true);
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58107k)) {
            c1592y2.m8377t(context.getString(2131951676));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58109m)) {
            c1592y2.m8377t(context.getString(2131951768));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58110n)) {
            c1592y2.m8377t(context.getString(2131952037));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58111o)) {
            c1592y2.m8377t(context.getString(2131952038));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58112p)) {
            c1592y2.m8377t(context.getString(2131952039));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58113q)) {
            c1592y2.m8377t(context.getString(2131952202));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58115s)) {
            c1592y2.m8377t(context.getString(2131952206));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58116t)) {
            c1592y2.m8377t(context.getString(2131952219));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58117u)) {
            c1592y2.m8377t(context.getString(2131952230));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58119w)) {
            c1592y2.m8377t(context.getString(2131952211));
            return;
        }
        if (enumC13315ty1.equals(EnumC13315ty1.f58120x)) {
            c1592y2.m8377t(context.getString(2131952245));
        } else if (enumC13315ty1.equals(EnumC13315ty1.f58121y)) {
            c1592y2.m8377t(context.getString(2131952248));
        } else if (enumC13315ty1.equals(EnumC13315ty1.f58095B)) {
            c1592y2.m8377t(context.getString(2131952249));
        }
    }

    /* renamed from: y */
    public static CharSequence m35251y(C1592Y2 c1592y2, View view) {
        C1592Y2 c1592y22;
        if (c1592y2 == null) {
            if (view != null) {
                c1592y22 = C1592Y2.m8359i();
                try {
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    view.onInitializeAccessibilityNodeInfo(c1592y22.f18207a);
                } catch (NullPointerException unused) {
                }
            }
            c1592y22 = null;
        } else {
            c1592y22 = new C1592Y2(AccessibilityNodeInfo.obtain(c1592y2.f18207a));
        }
        if (c1592y22 != null) {
            CharSequence contentDescription = c1592y22.f18207a.getContentDescription();
            CharSequence m8366h = c1592y22.m8366h();
            boolean isEmpty = TextUtils.isEmpty(m8366h);
            boolean z = view instanceof EditText;
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(contentDescription) && (!z || isEmpty)) {
                sb.append(contentDescription);
            } else if (!isEmpty) {
                sb.append(m8366h);
            } else if (view instanceof ViewGroup) {
                StringBuilder sb2 = new StringBuilder();
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    C1592Y2 m8359i = C1592Y2.m8359i();
                    WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                    childAt.onInitializeAccessibilityNodeInfo(m8359i.f18207a);
                    if (m35249A(m8359i, childAt) && !m35252z(m8359i, childAt)) {
                        CharSequence m35251y = m35251y(null, childAt);
                        if (!TextUtils.isEmpty(m35251y)) {
                            sb2.append(((Object) m35251y) + ", ");
                        }
                    }
                }
                int length = sb2.length();
                if (length > 0) {
                    sb2.delete(length - f59427w, length);
                }
                return sb2.toString();
            }
            return sb;
        }
        return null;
    }

    /* renamed from: z */
    public static boolean m35252z(C1592Y2 c1592y2, View view) {
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        if (accessibilityNodeInfo.isVisibleToUser()) {
            if (!(Build.VERSION.SDK_INT >= 28 ? accessibilityNodeInfo.isScreenReaderFocusable() : c1592y2.m8364f(1))) {
                if (!accessibilityNodeInfo.isClickable() && !accessibilityNodeInfo.isLongClickable() && !accessibilityNodeInfo.isFocusable()) {
                    ArrayList m8363d = c1592y2.m8363d();
                    if (!m8363d.contains(16) && !m8363d.contains(32) && !m8363d.contains(1)) {
                        z = false;
                        if (!z) {
                        }
                    }
                }
                z = true;
                if (!z) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: C */
    public final C8418x8 m35253C(View view) {
        return (C8418x8) super.mo988b(view);
    }

    @Override // p000.AbstractC13332u40, p000.C0134C2
    /* renamed from: b */
    public C0941O5 mo988b(View view) {
        return null;
    }

    @Override // p000.C0134C2
    /* renamed from: c */
    public final void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo989c(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(2131361852);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey(AppLovinMediationProvider.MAX)) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic(AppLovinMediationProvider.MAX);
            if (dynamic != null) {
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic2 != null && dynamic2.getType() == readableType && dynamic3 != null && dynamic3.getType() == readableType) {
                    int asInt = dynamic.asInt();
                    int asInt2 = dynamic2.asInt();
                    int asInt3 = dynamic3.asInt();
                    if (asInt3 <= asInt || asInt2 < asInt || asInt3 < asInt2) {
                        return;
                    }
                    accessibilityEvent.setItemCount(asInt3 - asInt);
                    accessibilityEvent.setCurrentItemIndex(asInt2);
                }
            }
        }
    }

    @Override // p000.AbstractC13332u40, p000.C0134C2
    /* renamed from: d */
    public void mo990d(C1592Y2 c1592y2, View view) {
        super.mo990d(c1592y2, view);
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        if (view.getTag(2131361851) != null) {
            c1592y2.m8360a(((Boolean) view.getTag(2131361851)).booleanValue() ? 524288 : 262144);
        }
        EnumC13315ty1 m34773b = EnumC13315ty1.m34773b(view);
        String str = (String) view.getTag(2131361844);
        if (m34773b != null) {
            m35250B(c1592y2, m34773b, view.getContext());
        }
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                accessibilityNodeInfo.setTooltipText(str);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", str);
            }
        }
        Object tag = view.getTag(2131362286);
        if (tag != null) {
            View m35023a = AbstractC13481uz1.m35023a(view.getRootView(), (String) tag);
            this.f59431t = m35023a;
            if (m35023a != null) {
                accessibilityNodeInfo.setLabeledBy(m35023a);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(2131361850);
        boolean z = true;
        if (readableMap != null) {
            view.getContext();
            ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
            while (keySetIterator.hasNextKey()) {
                String nextKey = keySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(nextKey);
                if (nextKey.equals("selected") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setSelected(dynamic.asBoolean());
                } else if (nextKey.equals(C5266r2.f37147e) && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setEnabled(!dynamic.asBoolean());
                } else if (nextKey.equals("checked") && dynamic.getType() == ReadableType.Boolean) {
                    boolean asBoolean = dynamic.asBoolean();
                    c1592y2.m8370m(true);
                    accessibilityNodeInfo.setChecked(asBoolean);
                }
            }
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(2131361809);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(2131361811);
        if (readableMap2 != null) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int i = 0;
            while (i < readableArray.size()) {
                ReadableMap map = readableArray.getMap(i);
                if (!map.hasKey("name")) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                int i2 = f59426v;
                String string = map.hasKey("label") ? map.getString("label") : null;
                String string2 = map.getString("name");
                boolean z2 = z;
                HashMap hashMap = f59425u;
                if (hashMap.containsKey(string2)) {
                    i2 = ((Integer) hashMap.get(map.getString("name"))).intValue();
                } else {
                    f59426v++;
                }
                this.f59430s.put(Integer.valueOf(i2), map.getString("name"));
                c1592y2.m8361b(new C1267T2(i2, string));
                i++;
                z = z2;
            }
        }
        boolean z3 = z;
        ReadableMap readableMap3 = (ReadableMap) view.getTag(2131361852);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey(AppLovinMediationProvider.MAX)) {
            Dynamic dynamic2 = readableMap3.getDynamic("min");
            Dynamic dynamic3 = readableMap3.getDynamic("now");
            Dynamic dynamic4 = readableMap3.getDynamic(AppLovinMediationProvider.MAX);
            if (dynamic2 != null) {
                ReadableType type = dynamic2.getType();
                ReadableType readableType = ReadableType.Number;
                if (type == readableType && dynamic3 != null && dynamic3.getType() == readableType && dynamic4 != null && dynamic4.getType() == readableType) {
                    int asInt = dynamic2.asInt();
                    int asInt2 = dynamic3.asInt();
                    int asInt3 = dynamic4.asInt();
                    if (asInt3 > asInt && asInt2 >= asInt && asInt3 >= asInt2) {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, asInt, asInt3, asInt2));
                    }
                }
            }
        }
        String str2 = (String) view.getTag(2131362458);
        if (str2 != null) {
            accessibilityNodeInfo.setViewIdResourceName(str2);
        }
        boolean z4 = (TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription()) && TextUtils.isEmpty(c1592y2.m8366h())) ? z3 : false;
        boolean z5 = (readableArray == null && readableMap == null && tag == null && m34773b == null) ? false : z3;
        if (z4 && z5) {
            c1592y2.m8375r(m35251y(c1592y2, view));
        }
    }

    @Override // p000.C0134C2
    /* renamed from: g */
    public boolean mo993g(View view, int i, Bundle bundle) {
        if (i == 524288) {
            view.setTag(2131361851, Boolean.FALSE);
        }
        if (i == 262144) {
            view.setTag(2131361851, Boolean.TRUE);
        }
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.f59430s;
        if (!hashMap.containsKey(valueOf)) {
            return super.mo993g(view, i, bundle);
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString(C5126m4.i.f36002y0, (String) hashMap.get(Integer.valueOf(i)));
        ReactContext reactContext = (ReactContext) view.getContext();
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int m4349E = LV1.m4349E(reactContext);
            UIManager m4352H = LV1.m4352H(reactContext, AbstractC10351bp2.m10729a(id), true);
            if (m4352H != null) {
                m4352H.getEventDispatcher().mo85g(new C13152sy1(m4349E, id, createMap, 0));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        EnumC13315ty1 enumC13315ty1 = (EnumC13315ty1) view.getTag(2131361849);
        ReadableMap readableMap = (ReadableMap) view.getTag(2131361852);
        if (enumC13315ty1 != EnumC13315ty1.f58104h || (i != C1267T2.f14333k.m6904a() && i != C1267T2.f14334l.m6904a())) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            HandlerC12989ry1 handlerC12989ry1 = this.f59429r;
            if (handlerC12989ry1.hasMessages(1, view)) {
                handlerC12989ry1.removeMessages(1, view);
            }
            handlerC12989ry1.sendMessageDelayed(handlerC12989ry1.obtainMessage(1, view), 200L);
        }
        return super.mo993g(view, i, bundle);
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: n */
    public int mo3760n(float f, float f2) {
        return Integer.MIN_VALUE;
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: o */
    public void mo3761o(ArrayList arrayList) {
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: s */
    public boolean mo3762s(int i, int i2) {
        return false;
    }

    @Override // p000.AbstractC13332u40
    /* renamed from: u */
    public void mo3763u(int i, C1592Y2 c1592y2) {
        c1592y2.m8375r("");
        c1592y2.m8368k(new Rect(0, 0, 1, 1));
    }
}
