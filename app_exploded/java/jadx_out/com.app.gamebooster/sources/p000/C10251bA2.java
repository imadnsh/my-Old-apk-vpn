package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.ironsource.C5115lf;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;

/* renamed from: bA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10251bA2 implements InterfaceC0107Bd, InterfaceC0779Ld, InterfaceC1916at, LQ1, Callback, InterfaceC8944Fk0, InterfaceC13890xY0, InterfaceC8107sX, InterfaceC12681q41, InterfaceC9705Tm1, C50 {

    /* renamed from: c */
    public static C10251bA2 f21690c;

    /* renamed from: a */
    public Object f21691a;

    /* renamed from: b */
    public Object f21692b;

    public /* synthetic */ C10251bA2(Object obj, Object obj2) {
        this.f21691a = obj;
        this.f21692b = obj2;
    }

    /* renamed from: A */
    public static C10251bA2 m10591A() {
        if (f21690c == null) {
            synchronized (C10251bA2.class) {
                try {
                    if (f21690c == null) {
                        f21690c = new C10251bA2(0);
                    }
                } finally {
                }
            }
        }
        return f21690c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: J */
    public static void m10592J(LayoutNode layoutNode) {
        if (layoutNode.f20661Q > 0) {
            if (layoutNode.f20652H.f61009d == EnumC12882rJ0.f56057e && !layoutNode.m9503q() && !layoutNode.m9504r() && !layoutNode.f20662R && layoutNode.m9470K()) {
                C7954qN c7954qN = layoutNode.f20651G;
                if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 256) != 0) {
                    for (AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
                        if ((abstractC11039g11.getKindSet$ui() & 256) != 0) {
                            AbstractC0766LQ abstractC0766LQ = abstractC11039g11;
                            ?? r5 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC8938Fh0) {
                                    InterfaceC8938Fh0 interfaceC8938Fh0 = (InterfaceC8938Fh0) abstractC0766LQ;
                                    interfaceC8938Fh0.mo2338A(IK1.m3492q0(interfaceC8938Fh0, 256));
                                } else if ((abstractC0766LQ.getKindSet$ui() & 256) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g112 != null) {
                                        if ((abstractC11039g112.getKindSet$ui() & 256) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g112;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g112);
                                            }
                                        }
                                        abstractC11039g112 = abstractC11039g112.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r5);
                            }
                        }
                        if ((abstractC11039g11.getAggregateChildKindSet$ui() & 256) == 0) {
                            break;
                        }
                    }
                }
            }
            layoutNode.f20660P = false;
            X31 m9461B = layoutNode.m9461B();
            Object[] objArr = m9461B.f17378a;
            int i2 = m9461B.f17380c;
            for (int i3 = 0; i3 < i2; i3++) {
                m10592J((LayoutNode) objArr[i3]);
            }
        }
    }

    /* renamed from: B */
    public synchronized JSONObject m10593B(Context context) {
        JSONObject jSONObject;
        ArrayList m8352j = AppDatabase.m27046d(context).mo27047c().m8352j("counter_pm_total_active_time");
        if (m8352j.isEmpty()) {
            return new JSONObject();
        }
        try {
            jSONObject = new JSONObject(((Gw2) m8352j.get(0)).f5376d);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        return jSONObject;
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: C */
    public void mo7108C(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new CY0(this, m10599K, yp0, c11279hY0, 2));
        }
    }

    /* renamed from: D */
    public synchronized Long m10594D(Context context) {
        long currentTimeMillis;
        long j;
        try {
            currentTimeMillis = System.currentTimeMillis();
            JSONObject m10593B = m10593B(context);
            if (m10593B.has("F_PM_TOTAL_ACTIVE_TIME")) {
                try {
                    j = m10593B.getLong("F_PM_TOTAL_ACTIVE_TIME");
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
            }
            j = 0;
        } catch (Exception e2) {
            EDebug.m27040l(e2);
            return null;
        }
        return Long.valueOf((currentTimeMillis - ((((HashMap) this.f21691a).containsKey("F_PM_TOTAL_ACTIVE_TIME") || ((HashMap) this.f21691a).get("F_PM_TOTAL_ACTIVE_TIME") == null) ? currentTimeMillis : ((Long) ((HashMap) this.f21691a).get("F_PM_TOTAL_ACTIVE_TIME")).longValue())) + j);
    }

    /* renamed from: E */
    public void m10595E(Object obj, String str) {
        ((HashMap) this.f21691a).put((String) Assertions.checkNotNull(str), Assertions.checkNotNull(obj));
        ((ArrayList) this.f21692b).remove(str);
    }

    /* renamed from: F */
    public synchronized void m10596F(Context context, String str) {
        ((ExecutorService) this.f21692b).execute(new Xz2(str, context.getApplicationContext()));
    }

    /* renamed from: G */
    public String m10597G(int i, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f21692b;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, bArr2.length, i);
            i += bArr2.length;
            bArr = bArr3;
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        byte[] bArr4 = null;
        boolean z = false;
        int i2 = 0;
        CharBuffer charBuffer = null;
        while (!z && i2 < 4) {
            try {
                charBuffer = ((CharsetDecoder) this.f21691a).decode(wrap);
                z = true;
            } catch (CharacterCodingException unused) {
                i2++;
                wrap = ByteBuffer.wrap(bArr, 0, i - i2);
            }
        }
        if (z && i2 > 0) {
            bArr4 = new byte[i2];
            System.arraycopy(bArr, i - i2, bArr4, 0, i2);
        }
        this.f21692b = bArr4;
        if (!z) {
            AbstractC13498v50.m35073s("ReactNative", "failed to decode string from byte array");
            return "";
        }
        if (charBuffer == null) {
            return "";
        }
        char[] array = charBuffer.array();
        AbstractC10379bz0.m10864p(array, "array(...)");
        return new String(array, 0, charBuffer.length());
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: H */
    public void mo7110H(int i, C12912rY0 c12912rY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new BY0(this, m10599K, 1));
        }
    }

    /* renamed from: I */
    public void m10598I(C0552IM c0552im) {
        synchronized (c0552im) {
        }
        Handler handler = (Handler) this.f21691a;
        if (handler != null) {
            handler.post(new RunnableC1049Pj(this, c0552im, 1));
        }
    }

    /* renamed from: K */
    public Pair m10599K(int i, C12912rY0 c12912rY0) {
        C12912rY0 c12912rY02;
        EY0 ey0 = (EY0) this.f21691a;
        C12912rY0 c12912rY03 = null;
        if (c12912rY0 != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ey0.f3459c.size()) {
                    c12912rY02 = null;
                    break;
                }
                if (((C12912rY0) ey0.f3459c.get(i2)).f56199d == c12912rY0.f56199d) {
                    Object obj = c12912rY0.f56196a;
                    Object obj2 = ey0.f3458b;
                    int i3 = AbstractC7862p0.f54520c;
                    c12912rY02 = c12912rY0.m33836a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (c12912rY02 == null) {
                return null;
            }
            c12912rY03 = c12912rY02;
        }
        return Pair.create(Integer.valueOf(i + ey0.f3460d), c12912rY03);
    }

    /* renamed from: L */
    public InterfaceC12255nX0 m10600L() {
        return (InterfaceC12255nX0) ((C9433Ol1) this.f21692b).getValue();
    }

    /* renamed from: M */
    public synchronized Map m10601M() {
        try {
            if (((Map) this.f21692b) == null) {
                this.f21692b = Collections.unmodifiableMap(new HashMap((HashMap) this.f21691a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.f21692b;
    }

    /* renamed from: N */
    public C0633Jd m10602N(C9611Rt1 c9611Rt1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9611Rt1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        return ((C9076Hw0) this.f21692b).m3355f(c9611Rt1, interfaceC12681q41);
    }

    /* renamed from: O */
    public void m10603O(ReactContext reactContext) {
        Ow2 ow2 = (Ow2) this.f21691a;
        if (reactContext != null) {
            int ordinal = ((LifecycleState) this.f21692b).ordinal();
            if (ordinal == 1) {
                ow2.m5462m("ReactContext.onHostDestroy()");
                reactContext.onHostDestroy();
            } else if (ordinal == 2) {
                ow2.m5462m("ReactContext.onHostPause()");
                reactContext.onHostPause();
                ow2.m5462m("ReactContext.onHostDestroy()");
                reactContext.onHostDestroy();
            }
        }
        this.f21692b = LifecycleState.f26753a;
    }

    /* renamed from: P */
    public void m10604P(AbstractC0939O3 abstractC0939O3) {
        RQ1 rq1 = (RQ1) this.f21691a;
        ((ActionMode.Callback) rq1.f13109a).onDestroyActionMode(rq1.m6387e(abstractC0939O3));
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) this.f21692b;
        if (layoutInflaterFactory2C7823of.f54176w != null) {
            layoutInflaterFactory2C7823of.f54165l.getDecorView().removeCallbacks(layoutInflaterFactory2C7823of.f54177x);
        }
        if (layoutInflaterFactory2C7823of.f54175v != null) {
            Ko2 ko2 = layoutInflaterFactory2C7823of.f54178y;
            if (ko2 != null) {
                ko2.m4192b();
            }
            Ko2 m35842b = AbstractC13935xn2.m35842b(layoutInflaterFactory2C7823of.f54175v);
            m35842b.m4191a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            layoutInflaterFactory2C7823of.f54178y = m35842b;
            m35842b.m4194d(new C6447df(this, 2));
        }
        layoutInflaterFactory2C7823of.f54174u = null;
        ViewGroup viewGroup = layoutInflaterFactory2C7823of.f54130B;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12302nn2.m32815c(viewGroup);
        layoutInflaterFactory2C7823of.m33041J();
    }

    /* renamed from: Q */
    public boolean m10605Q(AbstractC0939O3 abstractC0939O3, Menu menu) {
        ViewGroup viewGroup = ((LayoutInflaterFactory2C7823of) this.f21692b).f54130B;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12302nn2.m32815c(viewGroup);
        RQ1 rq1 = (RQ1) this.f21691a;
        ActionMode.Callback callback = (ActionMode.Callback) rq1.f13109a;
        C12679q32 m6387e = rq1.m6387e(abstractC0939O3);
        C10456cU1 c10456cU1 = (C10456cU1) rq1.f13112d;
        Menu menu2 = (Menu) c10456cU1.get(menu);
        if (menu2 == null) {
            menu2 = new MZ0((Context) rq1.f13110b, (MenuC12588pZ0) menu);
            c10456cU1.put(menu, menu2);
        }
        return callback.onPrepareActionMode(m6387e, menu2);
    }

    /* renamed from: R */
    public void m10606R(Exception exc, boolean z) {
        this.f21692b = null;
        HashSet hashSet = (HashSet) this.f21691a;
        AbstractC12315ns0 m32843q = AbstractC12315ns0.m32843q(hashSet);
        hashSet.clear();
        C11663js0 listIterator = m32843q.listIterator(0);
        while (listIterator.hasNext()) {
            C1484WN c1484wn = (C1484WN) listIterator.next();
            c1484wn.getClass();
            c1484wn.m7916i(z ? 1 : 3, exc);
        }
    }

    /* renamed from: S */
    public void m10607S(C1484WN c1484wn) {
        ((HashSet) this.f21691a).add(c1484wn);
        if (((C1484WN) this.f21692b) != null) {
            return;
        }
        this.f21692b = c1484wn;
        c1484wn.f16913x = c1484wn.f16891b.mo6618b();
        HandlerC1288TN handlerC1288TN = (HandlerC1288TN) Util.castNonNull(c1484wn.f16907r);
        Object checkNotNull = Assertions.checkNotNull(c1484wn.f16913x);
        handlerC1288TN.getClass();
        handlerC1288TN.obtainMessage(1, new C1352UN(YP0.f18562b.getAndIncrement(), true, SystemClock.elapsedRealtime(), checkNotNull)).sendToTarget();
    }

    /* renamed from: T */
    public void m10608T(int i, int i2, int i3, int i4) {
        C0523Hu c0523Hu = (C0523Hu) this.f21692b;
        c0523Hu.f6065d.set(i, i2, i3, i4);
        Rect rect = c0523Hu.f6064c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    /* renamed from: U */
    public void m10609U(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.f21691a;
        Object parent = view.getParent();
        if (parent instanceof View) {
            m10609U((View) parent, fArr);
            VW0.m7638d(fArr2);
            VW0.m7640f(fArr2, -view.getScrollX(), -view.getScrollY());
            AbstractC0677K8.m4024d0(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            VW0.m7638d(fArr2);
            VW0.m7640f(fArr2, left, top);
            AbstractC0677K8.m4024d0(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.f21692b;
            view.getLocationInWindow(iArr);
            VW0.m7638d(fArr2);
            VW0.m7640f(fArr2, -view.getScrollX(), -view.getScrollY());
            AbstractC0677K8.m4024d0(fArr, fArr2);
            float f = iArr[0];
            float f2 = iArr[1];
            VW0.m7638d(fArr2);
            VW0.m7640f(fArr2, f, f2);
            AbstractC0677K8.m4024d0(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        FB1.m2130E0(matrix, fArr2);
        AbstractC0677K8.m4024d0(fArr, fArr2);
    }

    /* renamed from: V */
    public Ue2 m10610V(int i) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z = false;
        while (i != -1) {
            C13629vu1 c13629vu1 = (C13629vu1) ((C13792wu1) this.f21692b).f60012b.get(i);
            String str = (String) ((C13955xu1) this.f21691a).f60737b.get(c13629vu1.f59399d);
            EnumC13466uu1 enumC13466uu1 = c13629vu1.f59400e;
            AbstractC10379bz0.m10862n(enumC13466uu1);
            int ordinal = enumC13466uu1.ordinal();
            if (ordinal == 0) {
                linkedList2.addFirst(str);
            } else if (ordinal == 1) {
                linkedList.addFirst(str);
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                linkedList2.addFirst(str);
                z = true;
            }
            i = c13629vu1.f59398c;
        }
        return new Ue2(linkedList, linkedList2, Boolean.valueOf(z));
    }

    /* renamed from: W */
    public void m10611W(float f, InterfaceC2015cR interfaceC2015cR, InterfaceC1218SG interfaceC1218SG) {
        if (f <= interfaceC2015cR.mo1656f0(VL0.f16213a)) {
            return;
        }
        OW1 m29041J = AbstractC6490eM.m29041J();
        AbstractC7902pd abstractC7902pd = null;
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            float floatValue = ((Number) ((C7482jd) this.f21692b).f50150b.getValue()).floatValue();
            C14217zZ1 c14217zZ1 = (C14217zZ1) this.f21691a;
            if (c14217zZ1 != null) {
                c14217zZ1.mo8854c(null);
            }
            C7482jd c7482jd = (C7482jd) this.f21692b;
            if (c7482jd.f50154f) {
                this.f21692b = LV1.m4397o(c7482jd, floatValue - f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 30);
            } else {
                this.f21692b = new C7482jd(AbstractC13100sh0.f57139b, Float.valueOf(-f), abstractC7902pd, 60);
            }
            this.f21691a = AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new UL0(this, null), 3);
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
        } catch (Throwable th) {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            throw th;
        }
    }

    /* renamed from: X */
    public C1320Ts m10612X(C12352o41 c12352o41, String str) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        String m32911b = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return new C1320Ts(this, new C10465cZ0(m32911b.concat(str)));
    }

    @Override // p000.InterfaceC8944Fk0
    /* renamed from: a */
    public InterfaceC10027Zl1 mo2367a(C8782Ck0 c8782Ck0, C14086yk0 c14086yk0) {
        return new C9076Hw0(14, ((InterfaceC8944Fk0) this.f21691a).mo2367a(c8782Ck0, c14086yk0), (List) this.f21692b);
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: b */
    public void mo7126b(int i, C12912rY0 c12912rY0, Exception exc) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new RunnableC0400G7(this, m10599K, exc, 25));
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: c */
    public List mo4450c(AbstractC0392G abstractC0392G, C11018fu1 c11018fu1) {
        AbstractC10379bz0.m10865q(abstractC0392G, "container");
        Iterable iterable = (List) c11018fu1.m5308i(((MQ1) this.f21691a).f9329h);
        if (iterable == null) {
            iterable = C12994s00.f56619a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: d */
    public void mo7129d(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new AY0(this, m10599K, c11279hY0, 0));
        }
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: e */
    public void mo7131e(int i, C12912rY0 c12912rY0, int i2) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new RunnableC6677hB(this, m10599K, i2, 7));
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: f */
    public List mo4451f(AbstractC0392G abstractC0392G, AbstractC0200D1 abstractC0200D1, int i) {
        List list;
        MQ1 mq1 = (MQ1) this.f21691a;
        AbstractC10379bz0.m10865q(abstractC0200D1, "proto");
        AbstractC8432xM.m35732r(i, "kind");
        if (abstractC0200D1 instanceof C9935Xt1) {
            list = (List) ((C9935Xt1) abstractC0200D1).m5308i(mq1.f9323b);
        } else if (abstractC0200D1 instanceof C11833ku1) {
            list = (List) ((C11833ku1) abstractC0200D1).m5308i(mq1.f9325d);
        } else {
            if (!(abstractC0200D1 instanceof C13140su1)) {
                throw new IllegalStateException(("Unknown message: " + abstractC0200D1).toString());
            }
            int m4582A = AbstractC0804Lz.m4582A(i);
            if (m4582A == 1) {
                list = (List) ((C13140su1) abstractC0200D1).m5308i(mq1.f9326e);
            } else if (m4582A == 2) {
                list = (List) ((C13140su1) abstractC0200D1).m5308i(mq1.f9327f);
            } else {
                if (m4582A != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((C13140su1) abstractC0200D1).m5308i(mq1.f9328g);
            }
        }
        if (list == null) {
            list = C12994s00.f56619a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.LQ1
    /* renamed from: g */
    public InterfaceC14014yF0 mo4341g(XD0 xd0) {
        Object putIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f21692b;
        Class m34065H = AbstractC13019s81.m34065H(xd0);
        Object obj = concurrentHashMap.get(m34065H);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(m34065H, (obj = new C0730Ks((InterfaceC14014yF0) ((Function1) this.f21691a).invoke(xd0))))) != null) {
            obj = putIfAbsent;
        }
        return ((C0730Ks) obj).f8240a;
    }

    @Override // javax.inject.Provider
    public Object get() {
        C9695Th1 c9695Th1 = new C9695Th1();
        C9523Qc1 c9523Qc1 = new C9523Qc1(9);
        Object obj = ((Provider) this.f21691a).get();
        Provider provider = (Provider) this.f21692b;
        return new AK1(c9695Th1, c9523Qc1, C0918Nk.f10409f, (C12889rM1) obj, provider);
    }

    @Override // p000.InterfaceC12681q41
    public String getString(int i) {
        String str = (String) ((C13955xu1) this.f21691a).f60737b.get(i);
        AbstractC10379bz0.m10864p(str, "getString(...)");
        return str;
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: h */
    public ArrayList mo4452h(C8803Cu1 c8803Cu1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c8803Cu1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        Iterable iterable = (List) c8803Cu1.m5308i(((MQ1) this.f21691a).f9332k);
        if (iterable == null) {
            iterable = C12994s00.f56619a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), interfaceC12681q41));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: i */
    public void mo7138i(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0, IOException iOException, boolean z) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new RunnableC8383wg(this, m10599K, yp0, c11279hY0, iOException, z, 2));
        }
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: j */
    public void mo7140j(int i, C12912rY0 c12912rY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new BY0(this, m10599K, 2));
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: k */
    public ArrayList mo4453k(C9073Hu1 c9073Hu1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9073Hu1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        Iterable iterable = (List) c9073Hu1.m5308i(((MQ1) this.f21691a).f9333l);
        if (iterable == null) {
            iterable = C12994s00.f56619a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), interfaceC12681q41));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: l */
    public void mo7144l(int i, C12912rY0 c12912rY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new BY0(this, m10599K, 0));
        }
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: m */
    public List mo4454m(AbstractC0392G abstractC0392G, AbstractC0200D1 abstractC0200D1, int i, int i2, C9235Ku1 c9235Ku1) {
        AbstractC10379bz0.m10865q(abstractC0200D1, "callableProto");
        AbstractC8432xM.m35732r(i, "kind");
        Iterable iterable = (List) c9235Ku1.m5308i(((MQ1) this.f21691a).f9331j);
        if (iterable == null) {
            iterable = C12994s00.f56619a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC8944Fk0
    /* renamed from: n */
    public InterfaceC10027Zl1 mo2368n() {
        return new C9076Hw0(14, ((InterfaceC8944Fk0) this.f21691a).mo2368n(), (List) this.f21692b);
    }

    @Override // p000.InterfaceC12681q41
    /* renamed from: o */
    public boolean mo10613o(int i) {
        return ((Boolean) m10610V(i).f15617c).booleanValue();
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        ReactContext reactContext = (ReactContext) this.f21691a;
        String str = (String) this.f21692b;
        if (str == null) {
            str = "openDebugger error";
        }
        AbstractC9028Gz0.m2882g0(reactContext, str);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: p */
    public ArrayList mo4455p(C9613Ru1 c9613Ru1) {
        AbstractC10379bz0.m10865q(c9613Ru1, "container");
        Iterable iterable = (List) c9613Ru1.f13451e.m5308i(((MQ1) this.f21691a).f9324c);
        if (iterable == null) {
            iterable = C12994s00.f56619a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) c9613Ru1.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC0107Bd
    /* renamed from: q */
    public Object mo703q(AbstractC0392G abstractC0392G, C13140su1 c13140su1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        C9449Ot1 c9449Ot1 = (C9449Ot1) C90.m1060L(c13140su1, ((MQ1) this.f21691a).f9330i);
        if (c9449Ot1 == null) {
            return null;
        }
        return ((C9076Hw0) this.f21692b).m3347N(abstractC13206tI0, c9449Ot1, (InterfaceC12681q41) abstractC0392G.f4717b);
    }

    @Override // p000.InterfaceC12681q41
    /* renamed from: r */
    public String mo10614r(int i) {
        Ue2 m10610V = m10610V(i);
        List list = (List) m10610V.f15615a;
        String m34802X0 = AbstractC8207tz.m34802X0((List) m10610V.f15616b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return m34802X0;
        }
        return AbstractC8207tz.m34802X0(list, "/", null, null, null, 62) + IOUtils.DIR_SEPARATOR_UNIX + m34802X0;
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: s */
    public List mo4456s(AbstractC0392G abstractC0392G, C13140su1 c13140su1) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        ((MQ1) this.f21691a).getClass();
        C12994s00 c12994s00 = C12994s00.f56619a;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c12994s00, 10));
        Iterator<E> it = c12994s00.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: t */
    public List mo4457t(AbstractC0392G abstractC0392G, C13140su1 c13140su1) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        ((MQ1) this.f21691a).getClass();
        C12994s00 c12994s00 = C12994s00.f56619a;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c12994s00, 10));
        Iterator<E> it = c12994s00.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC1916at
    /* renamed from: u */
    public void mo10475u(View view, float[] fArr) {
        VW0.m7638d(fArr);
        m10609U(view, fArr);
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: v */
    public void mo7146v(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new AY0(this, m10599K, c11279hY0, 1));
        }
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: w */
    public void mo7147w(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new CY0(this, m10599K, yp0, c11279hY0, 1));
        }
    }

    @Override // p000.InterfaceC0107Bd
    /* renamed from: x */
    public Object mo704x(AbstractC0392G abstractC0392G, C13140su1 c13140su1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        return null;
    }

    @Override // p000.InterfaceC0779Ld
    /* renamed from: y */
    public List mo4458y(AbstractC0392G abstractC0392G, AbstractC0200D1 abstractC0200D1, int i) {
        MQ1 mq1 = (MQ1) this.f21691a;
        AbstractC10379bz0.m10865q(abstractC0200D1, "proto");
        AbstractC8432xM.m35732r(i, "kind");
        if (abstractC0200D1 instanceof C11833ku1) {
            mq1.getClass();
        } else {
            if (!(abstractC0200D1 instanceof C13140su1)) {
                throw new IllegalStateException(("Unknown message: " + abstractC0200D1).toString());
            }
            int m4582A = AbstractC0804Lz.m4582A(i);
            if (m4582A != 1 && m4582A != 2 && m4582A != 3) {
                throw new IllegalStateException("Unsupported callable kind with property proto for receiver annotations: ".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "PROPERTY_SETTER" : "PROPERTY_GETTER" : "PROPERTY" : "FUNCTION").toString());
            }
            mq1.getClass();
        }
        C12994s00 c12994s00 = C12994s00.f56619a;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c12994s00, 10));
        Iterator<E> it = c12994s00.iterator();
        while (it.hasNext()) {
            arrayList.add(m10602N((C9611Rt1) it.next(), (InterfaceC12681q41) abstractC0392G.f4717b));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: z */
    public void mo7150z(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        Pair m10599K = m10599K(i, c12912rY0);
        if (m10599K != null) {
            ((GY0) this.f21692b).f5062i.post(new CY0(this, m10599K, yp0, c11279hY0, 0));
        }
    }

    public /* synthetic */ C10251bA2(boolean z, Object obj, Object obj2) {
        this.f21692b = obj;
        this.f21691a = obj2;
    }

    public C10251bA2(InterfaceC12998s11 interfaceC12998s11, C1320Ts c1320Ts, MQ1 mq1) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
        AbstractC10379bz0.m10865q(mq1, "protocol");
        this.f21691a = mq1;
        this.f21692b = new C9076Hw0(interfaceC12998s11, c1320Ts);
    }

    public C10251bA2(int i) {
        switch (i) {
            case 9:
                this.f21691a = new HashMap();
                this.f21692b = new ArrayList();
                break;
            case 10:
                this.f21691a = new HashSet();
                break;
            case 16:
                this.f21691a = new HashMap();
                break;
            case 19:
                C12278nf2 c12278nf2 = AbstractC13100sh0.f57139b;
                Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.f21692b = new C7482jd(c12278nf2, valueOf, (AbstractC7902pd) c12278nf2.f53374a.invoke(valueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 20:
                this.f21691a = new HashMap();
                break;
            case 25:
                this.f21691a = new X31(new LayoutNode[16]);
                break;
            default:
                this.f21691a = new HashMap();
                this.f21692b = Executors.newSingleThreadExecutor();
                break;
        }
    }

    public C10251bA2(Function1 function1) {
        this.f21691a = function1;
        this.f21692b = new ConcurrentHashMap();
    }

    public C10251bA2(Animation animation) {
        this.f21691a = animation;
        this.f21692b = null;
    }

    public C10251bA2(Animator animator) {
        this.f21691a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f21692b = animatorSet;
        animatorSet.play(animator);
    }
}
