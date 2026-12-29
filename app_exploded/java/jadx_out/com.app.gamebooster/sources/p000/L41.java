package p000;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L41 implements InterfaceC11041g20 {

    /* renamed from: a */
    public final ReactApplicationContext f8411a;

    /* renamed from: f */
    public int f8416f;

    /* renamed from: h */
    public boolean f8418h;

    /* renamed from: i */
    public boolean f8419i;

    /* renamed from: j */
    public boolean f8420j;

    /* renamed from: b */
    public final SparseArray f8412b = new SparseArray();

    /* renamed from: c */
    public final SparseArray f8413c = new SparseArray();

    /* renamed from: d */
    public final SparseArray f8414d = new SparseArray();

    /* renamed from: e */
    public final ArrayList f8415e = new ArrayList();

    /* renamed from: g */
    public final LinkedList f8417g = new LinkedList();

    public L41(ReactApplicationContext reactApplicationContext) {
        this.f8411a = reactApplicationContext;
    }

    /* renamed from: a */
    public final void m4242a(int i, String str, ReadableMap readableMap) {
        int i2 = readableMap.getInt("animatedValueTag");
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i2);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i2, "addAnimatedEventToView: Animated node with tag [", "] does not exist"));
        }
        if (!(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i + "] connected to event handler (" + str + ") should be of type " + C13766wl2.class.getName());
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        if (array == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i3 = 0; i3 < size; i3++) {
            String string = array.getString(i3);
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(string);
        }
        if (E12.m1735v0(str, "on", false)) {
            String substring = str.substring(2);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            str = "top".concat(substring);
        }
        this.f8415e.add(new EventAnimationDriver(str, i, arrayList, (C13766wl2) abstractC0239Dc));
        if (AbstractC10379bz0.m10859k(str, "topScroll")) {
            m4242a(i, "topScrollEnded", readableMap);
        }
    }

    /* renamed from: b */
    public final void m4243b(int i, int i2) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "connectAnimatedNodeToView: Animated node with tag [", "] does not exist"));
        }
        if (!(abstractC0239Dc instanceof C9179Jt1)) {
            throw new JSApplicationIllegalArgumentException(AbstractC8432xM.m35717c(i2, "connectAnimatedNodeToView: Animated node connected to view [", "] should be of type ", C9179Jt1.class.getName()));
        }
        UIManager m4353I = LV1.m4353I(this.f8411a, i2);
        if (m4353I == null) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(AbstractC9327Mm1.m4805l(i2, "connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: ")));
            return;
        }
        C9179Jt1 c9179Jt1 = (C9179Jt1) abstractC0239Dc;
        if (c9179Jt1.f7494f != -1) {
            throw new JSApplicationIllegalArgumentException(GD0.m2524f(c9179Jt1.f2785d, "Animated node ", c9179Jt1.f7494f, " is already attached to a view: "));
        }
        c9179Jt1.f7494f = i2;
        c9179Jt1.f7497i = m4353I;
        this.f8414d.put(i, abstractC0239Dc);
    }

    /* renamed from: c */
    public final void m4244c(int i, int i2) {
        SparseArray sparseArray = this.f8412b;
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) sparseArray.get(i);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "connectAnimatedNodes: Animated node with tag (parent) [", "] does not exist"));
        }
        AbstractC0239Dc abstractC0239Dc2 = (AbstractC0239Dc) sparseArray.get(i2);
        if (abstractC0239Dc2 == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i2, "connectAnimatedNodes: Animated node with tag (child) [", "] does not exist"));
        }
        ArrayList arrayList = abstractC0239Dc.f2782a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            abstractC0239Dc.f2782a = arrayList;
        }
        arrayList.add(abstractC0239Dc2);
        abstractC0239Dc2.mo1426a(abstractC0239Dc);
        this.f8414d.put(i2, abstractC0239Dc2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: d */
    public final void m4245d(int i, ReadableMap readableMap) {
        AbstractC0239Dc c7586l6;
        SparseArray sparseArray = this.f8412b;
        if (sparseArray.get(i) != null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "createAnimatedNode: Animated node [", "] already exists"));
        }
        String string = readableMap.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        c7586l6 = new C7586l6(readableMap, this, 3);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        c7586l6 = new C7586l6(readableMap, this, 0);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        c7586l6 = new C9415Oc1(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals(C5126m4.i.f35949V)) {
                        c7586l6 = new C0065Az(readableMap, this, this.f8411a);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        c7586l6 = new C9179Jt1(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        c7586l6 = new J12(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        c7586l6 = new C13766wl2(readableMap);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        c7586l6 = new C7586l6(readableMap, this, 1);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        c7586l6 = new C8810Cy0(readableMap);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        c7586l6 = new C7586l6(readableMap, this, 2);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        c7586l6 = new Ad2(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        c7586l6 = new I11(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        c7586l6 = new C11783kd2(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        c7586l6 = new C0430GT(readableMap, this);
                        c7586l6.f2785d = i;
                        sparseArray.put(i, c7586l6);
                        this.f8414d.put(i, c7586l6);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException(AbstractC8323vk.m35202m("Unsupported node type: ", string));
    }

    /* renamed from: e */
    public final void m4246e(int i, int i2) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "disconnectAnimatedNodeFromView: Animated node with tag [", "] does not exist"));
        }
        if (!(abstractC0239Dc instanceof C9179Jt1)) {
            throw new JSApplicationIllegalArgumentException(AbstractC8432xM.m35717c(i2, "disconnectAnimatedNodeFromView: Animated node connected to view [", "] should be of type ", C9179Jt1.class.getName()));
        }
        C9179Jt1 c9179Jt1 = (C9179Jt1) abstractC0239Dc;
        int i3 = c9179Jt1.f7494f;
        if (i3 != i2 && i3 != -1) {
            throw new JSApplicationIllegalArgumentException(GD0.m2524f(i2, "Attempting to disconnect view that has not been connected with the given animated node: ", c9179Jt1.f7494f, " but is connected to view "));
        }
        c9179Jt1.f7494f = -1;
    }

    /* renamed from: f */
    public final void m4247f(int i, int i2) {
        SparseArray sparseArray = this.f8412b;
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) sparseArray.get(i);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "disconnectAnimatedNodes: Animated node with tag (parent) [", "] does not exist"));
        }
        AbstractC0239Dc abstractC0239Dc2 = (AbstractC0239Dc) sparseArray.get(i2);
        if (abstractC0239Dc2 == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i2, "disconnectAnimatedNodes: Animated node with tag (child) [", "] does not exist"));
        }
        ArrayList arrayList = abstractC0239Dc.f2782a;
        if (arrayList != null) {
            abstractC0239Dc2.mo1427b(abstractC0239Dc);
            arrayList.remove(abstractC0239Dc2);
        }
        this.f8414d.put(i2, abstractC0239Dc2);
    }

    /* renamed from: g */
    public final void m4248g(int i) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "extractAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        C13766wl2 c13766wl2 = (C13766wl2) abstractC0239Dc;
        c13766wl2.f59944f += c13766wl2.f59943e;
        c13766wl2.f59943e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: h */
    public final void m4249h(int i) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "flattenAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        C13766wl2 c13766wl2 = (C13766wl2) abstractC0239Dc;
        c13766wl2.f59943e += c13766wl2.f59944f;
        c13766wl2.f59944f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: i */
    public final AbstractC0239Dc m4250i(int i) {
        return (AbstractC0239Dc) this.f8412b.get(i);
    }

    /* renamed from: j */
    public final void m4251j(int i, Callback callback) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "getValue: Animated node with tag [", "] does not exist or is not a 'value' node"));
        }
        double m35503f = ((C13766wl2) abstractC0239Dc).m35503f();
        if (callback != null) {
            callback.invoke(Double.valueOf(m35503f));
            return;
        }
        ReactApplicationContext reactApplicationContext = this.f8411a;
        if (reactApplicationContext == null) {
            return;
        }
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("tag", i);
        readableMapBuilder.put("value", m35503f);
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleGetValue", createMap);
    }

    /* renamed from: k */
    public final void m4252k(AbstractC10552d20 abstractC10552d20) {
        LinkedList linkedList;
        ArrayList arrayList = this.f8415e;
        if (arrayList.isEmpty()) {
            return;
        }
        InterfaceC10225b20 eventAnimationDriverMatchSpec = abstractC10552d20.getEventAnimationDriverMatchSpec();
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (true) {
            boolean hasNext = it.hasNext();
            linkedList = this.f8417g;
            if (!hasNext) {
                break;
            }
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) it.next();
            if (eventAnimationDriverMatchSpec != null && eventAnimationDriverMatchSpec.mo3676a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                m4261t(eventAnimationDriver.valueNode);
                abstractC10552d20.dispatchModern(eventAnimationDriver);
                linkedList.add(eventAnimationDriver.valueNode);
                z = true;
            }
        }
        if (z) {
            m4264w(linkedList);
            linkedList.clear();
        }
    }

    /* renamed from: l */
    public final void m4253l(int i, int i2, String str) {
        Object obj;
        if (E12.m1735v0(str, "on", false)) {
            String substring = str.substring(2);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            str = "top".concat(substring);
        }
        ArrayList arrayList = this.f8415e;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) obj;
            if (AbstractC10379bz0.m10859k(str, eventAnimationDriver.eventName) && i == eventAnimationDriver.viewTag && i2 == eventAnimationDriver.valueNode.f2785d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) obj;
        if (eventAnimationDriver2 != null) {
            arrayList.remove(eventAnimationDriver2);
        }
        if (AbstractC10379bz0.m10859k(str, "topScroll")) {
            m4253l(i, i2, "topScrollEnded");
        }
    }

    /* renamed from: m */
    public final void m4254m(int i) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null) {
            return;
        }
        if (!(abstractC0239Dc instanceof C9179Jt1)) {
            throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type ".concat(C9179Jt1.class.getName()));
        }
        C9179Jt1 c9179Jt1 = (C9179Jt1) abstractC0239Dc;
        JavaOnlyMap javaOnlyMap = c9179Jt1.f7496h;
        int i2 = c9179Jt1.f7494f;
        if (i2 == -1 || AbstractC10351bp2.m10729a(i2) == 2) {
            return;
        }
        ReadableMapKeySetIterator keySetIterator = javaOnlyMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            javaOnlyMap.putNull(keySetIterator.nextKey());
        }
        UIManager uIManager = c9179Jt1.f7497i;
        if (uIManager != null) {
            uIManager.synchronouslyUpdateViewOnUIThread(c9179Jt1.f7494f, javaOnlyMap);
        }
    }

    /* renamed from: n */
    public final void m4255n(long j) {
        LinkedList linkedList;
        UiThreadUtil.assertOnUiThread();
        SparseArray sparseArray = this.f8414d;
        int size = sparseArray.size();
        int i = 0;
        while (true) {
            linkedList = this.f8417g;
            if (i >= size) {
                break;
            }
            AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) sparseArray.valueAt(i);
            AbstractC10379bz0.m10862n(abstractC0239Dc);
            linkedList.add(abstractC0239Dc);
            i++;
        }
        sparseArray.clear();
        SparseArray sparseArray2 = this.f8413c;
        int size2 = sparseArray2.size();
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            AbstractC1500Wc abstractC1500Wc = (AbstractC1500Wc) sparseArray2.valueAt(i2);
            abstractC1500Wc.mo3603b(j);
            C13766wl2 c13766wl2 = abstractC1500Wc.f17044b;
            if (c13766wl2 != null) {
                linkedList.add(c13766wl2);
            }
            if (abstractC1500Wc.f17043a) {
                z = true;
            }
        }
        m4264w(linkedList);
        linkedList.clear();
        if (z) {
            WritableArray writableArray = null;
            for (int size3 = sparseArray2.size() - 1; -1 < size3; size3--) {
                AbstractC1500Wc abstractC1500Wc2 = (AbstractC1500Wc) sparseArray2.valueAt(size3);
                if (abstractC1500Wc2.f17043a) {
                    C13766wl2 c13766wl22 = abstractC1500Wc2.f17044b;
                    if (c13766wl22 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (abstractC1500Wc2.f17045c != null) {
                        WritableMap createMap = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", c13766wl22.f59943e);
                        readableMapBuilder.put("offset", c13766wl22.f59944f);
                        Callback callback = abstractC1500Wc2.f17045c;
                        if (callback != null) {
                            callback.invoke(createMap);
                        }
                    } else {
                        WritableMap createMap2 = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                        readableMapBuilder2.put("animationId", abstractC1500Wc2.f17046d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", c13766wl22.f59943e);
                        readableMapBuilder2.put("offset", c13766wl22.f59944f);
                        if (writableArray == null) {
                            writableArray = Arguments.createArray();
                            AbstractC10379bz0.m10864p(writableArray, "createArray(...)");
                        }
                        writableArray.pushMap(createMap2);
                    }
                    sparseArray2.removeAt(size3);
                }
            }
            if (writableArray != null) {
                this.f8411a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
            }
        }
    }

    /* renamed from: o */
    public final void m4256o(int i, double d) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "setAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        ((C13766wl2) abstractC0239Dc).f59944f = d;
        this.f8414d.put(i, abstractC0239Dc);
    }

    @Override // p000.InterfaceC11041g20
    public final void onEventDispatch(AbstractC10552d20 abstractC10552d20) {
        if (UiThreadUtil.isOnUiThread()) {
            m4252k(abstractC10552d20);
        } else {
            UiThreadUtil.runOnUiThread(new RunnableC10383c01(2, this, abstractC10552d20));
        }
    }

    /* renamed from: p */
    public final void m4257p(int i, double d) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "setAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        m4261t(abstractC0239Dc);
        ((C13766wl2) abstractC0239Dc).f59943e = d;
        this.f8414d.put(i, abstractC0239Dc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [IY1] */
    /* JADX WARN: Type inference failed for: r12v4, types: [iM, java.lang.Object] */
    /* renamed from: q */
    public final void m4258q(int i, ReadableMap readableMap, Callback callback, int i2) {
        C9416Od0 c9416Od0;
        AbstractC10379bz0.m10865q(readableMap, "animationConfig");
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i2);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i2, "startAnimatingNode: Animated node [", "] does not exist"));
        }
        if (!(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(AbstractC8432xM.m35717c(i2, "startAnimatingNode: Animated node [", "] should be of type ", C13766wl2.class.getName()));
        }
        SparseArray sparseArray = this.f8413c;
        AbstractC1500Wc abstractC1500Wc = (AbstractC1500Wc) sparseArray.get(i);
        if (abstractC1500Wc != null) {
            abstractC1500Wc.mo3602a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            int hashCode = string.hashCode();
            if (hashCode != -1266514778) {
                if (hashCode != -895679987) {
                    if (hashCode == 95459258 && string.equals("decay")) {
                        ?? c6754iM = new C6754iM();
                        c6754iM.f47077g = -1L;
                        c6754iM.f47080j = 1;
                        c6754iM.f47081k = 1;
                        c6754iM.mo3602a(readableMap);
                        c9416Od0 = c6754iM;
                        c9416Od0.f17046d = i;
                        c9416Od0.f17045c = callback;
                        c9416Od0.f17044b = (C13766wl2) abstractC0239Dc;
                        sparseArray.put(i, c9416Od0);
                        return;
                    }
                } else if (string.equals("spring")) {
                    c9416Od0 = new IY1(readableMap);
                    c9416Od0.f17046d = i;
                    c9416Od0.f17045c = callback;
                    c9416Od0.f17044b = (C13766wl2) abstractC0239Dc;
                    sparseArray.put(i, c9416Od0);
                    return;
                }
            } else if (string.equals("frames")) {
                C9416Od0 c9416Od02 = new C9416Od0();
                c9416Od02.f11000e = -1L;
                c9416Od02.f11001f = new double[0];
                c9416Od02.f11004i = 1;
                c9416Od02.f11005j = 1;
                c9416Od02.mo3602a(readableMap);
                c9416Od0 = c9416Od02;
                c9416Od0.f17046d = i;
                c9416Od0.f17045c = callback;
                c9416Od0.f17044b = (C13766wl2) abstractC0239Dc;
                sparseArray.put(i, c9416Od0);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException(AbstractC8432xM.m35717c(i2, "startAnimatingNode: Unsupported animation type [", "]: ", string));
    }

    /* renamed from: r */
    public final void m4259r(int i, C13659w41 c13659w41) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "startListeningToAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        ((C13766wl2) abstractC0239Dc).f59945g = c13659w41;
    }

    /* renamed from: s */
    public final void m4260s(int i) {
        ReactApplicationContext reactApplicationContext;
        WritableArray writableArray;
        SparseArray sparseArray = this.f8413c;
        int size = sparseArray.size();
        int i2 = 0;
        while (true) {
            reactApplicationContext = this.f8411a;
            writableArray = null;
            if (i2 >= size) {
                break;
            }
            AbstractC1500Wc abstractC1500Wc = (AbstractC1500Wc) sparseArray.valueAt(i2);
            if (abstractC1500Wc.f17046d == i) {
                if (abstractC1500Wc.f17045c != null) {
                    WritableMap createMap = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                    readableMapBuilder.put("finished", false);
                    C13766wl2 c13766wl2 = abstractC1500Wc.f17044b;
                    if (c13766wl2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("value", c13766wl2.f59943e);
                    C13766wl2 c13766wl22 = abstractC1500Wc.f17044b;
                    if (c13766wl22 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder.put("offset", c13766wl22.f59944f);
                    Callback callback = abstractC1500Wc.f17045c;
                    if (callback == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    callback.invoke(createMap);
                } else if (reactApplicationContext != null) {
                    WritableMap createMap2 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                    readableMapBuilder2.put("animationId", abstractC1500Wc.f17046d);
                    readableMapBuilder2.put("finished", false);
                    C13766wl2 c13766wl23 = abstractC1500Wc.f17044b;
                    if (c13766wl23 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("value", c13766wl23.f59943e);
                    C13766wl2 c13766wl24 = abstractC1500Wc.f17044b;
                    if (c13766wl24 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    readableMapBuilder2.put("offset", c13766wl24.f59944f);
                    writableArray = Arguments.createArray();
                    AbstractC10379bz0.m10864p(writableArray, "createArray(...)");
                    writableArray.pushMap(createMap2);
                }
                sparseArray.removeAt(i2);
            } else {
                i2++;
            }
        }
        if (writableArray == null || reactApplicationContext == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
    }

    /* renamed from: t */
    public final void m4261t(AbstractC0239Dc abstractC0239Dc) {
        WritableArray writableArray = null;
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f8413c;
            int size = sparseArray.size();
            ReactApplicationContext reactApplicationContext = this.f8411a;
            if (i >= size) {
                if (writableArray == null || reactApplicationContext == null) {
                    return;
                }
                reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArray);
                return;
            }
            AbstractC1500Wc abstractC1500Wc = (AbstractC1500Wc) sparseArray.valueAt(i);
            if (AbstractC10379bz0.m10859k(abstractC0239Dc, abstractC1500Wc.f17044b)) {
                C13766wl2 c13766wl2 = abstractC1500Wc.f17044b;
                if (c13766wl2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (abstractC1500Wc.f17045c != null) {
                    WritableMap createMap = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", c13766wl2.f59943e);
                    readableMapBuilder.put("offset", c13766wl2.f59944f);
                    Callback callback = abstractC1500Wc.f17045c;
                    if (callback != null) {
                        callback.invoke(createMap);
                    }
                } else if (reactApplicationContext != null) {
                    WritableMap createMap2 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                    readableMapBuilder2.put("animationId", abstractC1500Wc.f17046d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", c13766wl2.f59943e);
                    readableMapBuilder2.put("offset", c13766wl2.f59944f);
                    if (writableArray == null) {
                        writableArray = Arguments.createArray();
                        AbstractC10379bz0.m10864p(writableArray, "createArray(...)");
                    }
                    writableArray.pushMap(createMap2);
                }
                sparseArray.removeAt(i);
                i--;
            }
            i++;
        }
    }

    /* renamed from: u */
    public final void m4262u(int i) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null || !(abstractC0239Dc instanceof C13766wl2)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "startListeningToAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
        }
        ((C13766wl2) abstractC0239Dc).f59945g = null;
    }

    /* renamed from: v */
    public final void m4263v(int i, ReadableMap readableMap) {
        AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) this.f8412b.get(i);
        if (abstractC0239Dc == null) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "updateAnimatedNode: Animated node [", "] does not exist"));
        }
        if (abstractC0239Dc instanceof C0065Az) {
            m4261t(abstractC0239Dc);
            ((C0065Az) abstractC0239Dc).m403f(readableMap);
            this.f8414d.put(i, abstractC0239Dc);
        }
    }

    /* renamed from: w */
    public final void m4264w(LinkedList linkedList) {
        ArrayList arrayList;
        C13766wl2 c13766wl2;
        C13659w41 c13659w41;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        ArrayList arrayList2;
        int i = this.f8416f;
        int i2 = i + 1;
        this.f8416f = i2;
        if (i2 == 0) {
            this.f8416f = i + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = linkedList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            AbstractC0239Dc abstractC0239Dc = (AbstractC0239Dc) it.next();
            int i4 = abstractC0239Dc.f2784c;
            int i5 = this.f8416f;
            if (i4 != i5) {
                abstractC0239Dc.f2784c = i5;
                i3++;
                arrayDeque.add(abstractC0239Dc);
            }
        }
        while (!arrayDeque.isEmpty()) {
            AbstractC0239Dc abstractC0239Dc2 = (AbstractC0239Dc) arrayDeque.poll();
            if (abstractC0239Dc2 != null && (arrayList2 = abstractC0239Dc2.f2782a) != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    AbstractC0239Dc abstractC0239Dc3 = (AbstractC0239Dc) it2.next();
                    abstractC0239Dc3.f2783b++;
                    int i6 = abstractC0239Dc3.f2784c;
                    int i7 = this.f8416f;
                    if (i6 != i7) {
                        abstractC0239Dc3.f2784c = i7;
                        i3++;
                        arrayDeque.add(abstractC0239Dc3);
                    }
                }
            }
        }
        int i8 = this.f8416f;
        int i9 = i8 + 1;
        this.f8416f = i9;
        if (i9 == 0) {
            this.f8416f = i8 + 2;
        }
        Iterator it3 = linkedList.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            AbstractC0239Dc abstractC0239Dc4 = (AbstractC0239Dc) it3.next();
            if (abstractC0239Dc4.f2783b == 0) {
                int i11 = abstractC0239Dc4.f2784c;
                int i12 = this.f8416f;
                if (i11 != i12) {
                    abstractC0239Dc4.f2784c = i12;
                    i10++;
                    arrayDeque.add(abstractC0239Dc4);
                }
            }
        }
        int i13 = 0;
        while (!arrayDeque.isEmpty()) {
            AbstractC0239Dc abstractC0239Dc5 = (AbstractC0239Dc) arrayDeque.poll();
            if (abstractC0239Dc5 != null) {
                try {
                    abstractC0239Dc5.mo1428d();
                } catch (JSApplicationCausedNativeException e) {
                    AbstractC13498v50.m35063i("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e);
                }
            }
            if (abstractC0239Dc5 instanceof C9179Jt1) {
                ((C9179Jt1) abstractC0239Dc5).m3921e();
            }
            if ((abstractC0239Dc5 instanceof C13766wl2) && (c13659w41 = (c13766wl2 = (C13766wl2) abstractC0239Dc5).f59945g) != null) {
                double m35503f = c13766wl2.m35503f();
                double d = c13766wl2.f59944f;
                double d2 = m35503f - d;
                switch (c13659w41.f59508a) {
                    case 0:
                        NativeAnimatedModule.startListeningToAnimatedNodeValue$lambda$6(c13659w41.f59509b, c13659w41.f59510c, d2, d);
                        break;
                    default:
                        NativeAnimatedModule nativeAnimatedModule = c13659w41.f59509b;
                        int i14 = c13659w41.f59510c;
                        WritableMap createMap = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                        readableMapBuilder.put("tag", i14);
                        readableMapBuilder.put("value", d2);
                        readableMapBuilder.put("offset", d);
                        reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
                        if (reactApplicationContextIfActiveOrWarn != null) {
                            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", createMap);
                            break;
                        }
                        break;
                }
            }
            if (abstractC0239Dc5 != null && (arrayList = abstractC0239Dc5.f2782a) != null) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    AbstractC0239Dc abstractC0239Dc6 = (AbstractC0239Dc) it4.next();
                    int i15 = abstractC0239Dc6.f2783b - 1;
                    abstractC0239Dc6.f2783b = i15;
                    int i16 = abstractC0239Dc6.f2784c;
                    int i17 = this.f8416f;
                    if (i16 != i17 && i15 == 0) {
                        abstractC0239Dc6.f2784c = i17;
                        i10++;
                        arrayDeque.add(abstractC0239Dc6);
                    } else if (i16 == i17) {
                        i13++;
                    }
                }
            }
        }
        if (i3 == i10) {
            this.f8420j = false;
            return;
        }
        if (this.f8420j) {
            return;
        }
        this.f8420j = true;
        AbstractC13498v50.m35062h("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            AbstractC0239Dc abstractC0239Dc7 = (AbstractC0239Dc) it5.next();
            ArrayList arrayList3 = abstractC0239Dc7.f2782a;
            String m34802X0 = arrayList3 != null ? AbstractC8207tz.m34802X0(arrayList3, " ", null, null, null, 62) : null;
            AbstractC13498v50.m35062h("NativeAnimatedNodesManager", abstractC0239Dc7.mo256c() + ((m34802X0 == null || AbstractC13814x12.m35599K0(m34802X0)) ? "" : " children: ".concat(m34802X0)));
        }
        StringBuilder m35206q = AbstractC8323vk.m35206q("Looks like animated nodes graph has ", i13 > 0 ? GD0.m2526h(i13, "cycles (", ")") : "disconnected regions", ", there are ", i3, " but toposort visited only ");
        m35206q.append(i10);
        IllegalStateException illegalStateException = new IllegalStateException(m35206q.toString());
        boolean z = this.f8418h;
        if (z && i13 == 0) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!z) {
                throw illegalStateException;
            }
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        }
    }
}
