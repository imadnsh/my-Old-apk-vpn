package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.javascriptengine.DataInputException;
import androidx.javascriptengine.EvaluationFailedException;
import androidx.javascriptengine.IsolateTerminatedException;
import androidx.javascriptengine.JavaScriptException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.common.util.concurrent.ListenableFuture;
import io.sentry.android.core.AbstractC6925S;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* renamed from: Te */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1306Te implements InterfaceC13317tz0, RI0 {

    /* renamed from: a */
    public int f14873a;

    /* renamed from: b */
    public Object f14874b;

    /* renamed from: c */
    public Object f14875c;

    /* renamed from: d */
    public Object f14876d;

    /* renamed from: e */
    public Object f14877e;

    /* renamed from: f */
    public Object f14878f;

    public C1306Te(View view) {
        this.f14873a = -1;
        this.f14874b = view;
        this.f14875c = C7972qf.m33567a();
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: K */
    public ListenableFuture mo7039K(String str) {
        CA0 ca0 = ((C13676wA0) this.f14874b).f59565c;
        ca0.getClass();
        if (!ca0.f1685i.contains("JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT")) {
            return AbstractC14007yB2.m36045v(new C8585zg(13, this, str));
        }
        return AbstractC14007yB2.m36045v(new C8585zg(14, this, str.getBytes(StandardCharsets.UTF_8)));
    }

    /* renamed from: a */
    public void m7040a() {
        View view = (View) this.f14874b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C7923pu) this.f14876d) != null) {
                if (((C7923pu) this.f14878f) == null) {
                    this.f14878f = new C7923pu();
                }
                C7923pu c7923pu = (C7923pu) this.f14878f;
                c7923pu.f55172c = null;
                c7923pu.f55171b = false;
                c7923pu.f55173d = null;
                c7923pu.f55170a = false;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                ColorStateList m33414c = AbstractC12631pn2.m33414c(view);
                if (m33414c != null) {
                    c7923pu.f55171b = true;
                    c7923pu.f55172c = m33414c;
                }
                PorterDuff.Mode m33415d = AbstractC12631pn2.m33415d(view);
                if (m33415d != null) {
                    c7923pu.f55170a = true;
                    c7923pu.f55173d = m33415d;
                }
                if (c7923pu.f55171b || c7923pu.f55170a) {
                    C7972qf.m33570e(background, c7923pu, view.getDrawableState());
                    return;
                }
            }
            C7923pu c7923pu2 = (C7923pu) this.f14877e;
            if (c7923pu2 != null) {
                C7972qf.m33570e(background, c7923pu2, view.getDrawableState());
                return;
            }
            C7923pu c7923pu3 = (C7923pu) this.f14876d;
            if (c7923pu3 != null) {
                C7972qf.m33570e(background, c7923pu3, view.getDrawableState());
            }
        }
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: b */
    public boolean mo7041b() {
        return true;
    }

    /* renamed from: c */
    public void m7042c(IsolateTerminatedException isolateTerminatedException) {
        Set set;
        synchronized (this.f14875c) {
            set = (Set) this.f14877e;
            this.f14877e = Collections.EMPTY_SET;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C8265ut) it.next()).m35006b(isolateTerminatedException);
        }
    }

    @Override // p000.InterfaceC13317tz0
    public void close() {
        try {
            ((C9488Pm0) ((InterfaceC9596Rm0) this.f14876d)).m5690f();
        } catch (DeadObjectException e) {
            m7046g(e);
        } catch (RemoteException e2) {
            e = e2;
            AbstractC6925S.m30752i("IsolateUsableState", "Exception was thrown during close()", e);
            m7046g(e);
        } catch (RuntimeException e3) {
            e = e3;
            AbstractC6925S.m30752i("IsolateUsableState", "Exception was thrown during close()", e);
            m7046g(e);
        }
        m7042c(new IsolateTerminatedException("isolate closed"));
    }

    /* renamed from: d */
    public ColorStateList m7043d() {
        C7923pu c7923pu = (C7923pu) this.f14877e;
        if (c7923pu != null) {
            return (ColorStateList) c7923pu.f55172c;
        }
        return null;
    }

    /* renamed from: e */
    public PorterDuff.Mode m7044e() {
        C7923pu c7923pu = (C7923pu) this.f14877e;
        if (c7923pu != null) {
            return (PorterDuff.Mode) c7923pu.f55173d;
        }
        return null;
    }

    /* renamed from: f */
    public void m7045f(C8265ut c8265ut, int i, String str) {
        if (i == 0) {
            c8265ut.m35006b(new EvaluationFailedException(str));
            return;
        }
        if (i == 1) {
            C0383Fr c0383Fr = new C0383Fr(3, str);
            ((C13676wA0) this.f14874b).m35330h(c0383Fr);
            c8265ut.m35006b(c0383Fr.m2418a());
        } else if (i != 2) {
            c8265ut.m35006b(new JavaScriptException(AbstractC8432xM.m35717c(i, "Unknown error: code ", ": ", str)));
        } else {
            c8265ut.m35006b(new DataInputException(str));
        }
    }

    /* renamed from: g */
    public C0383Fr m7046g(Exception exc) {
        C13676wA0 c13676wA0 = (C13676wA0) this.f14874b;
        c13676wA0.f59565c.m1118h(exc);
        C0383Fr m35331i = c13676wA0.m35331i();
        Objects.requireNonNull(m35331i);
        return m35331i;
    }

    /* renamed from: h */
    public void m7047h(AttributeSet attributeSet, int i) {
        ColorStateList m8183f;
        View view = (View) this.f14874b;
        Context context = view.getContext();
        int[] iArr = AbstractC10535cw1.f42917A;
        C12555pI1 m33194n = C12555pI1.m33194n(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        View view2 = (View) this.f14874b;
        AbstractC13935xn2.m35856p(view2, view2.getContext(), iArr, attributeSet, (TypedArray) m33194n.f54707c, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f14873a = typedArray.getResourceId(0, -1);
                C7972qf c7972qf = (C7972qf) this.f14875c;
                Context context2 = view.getContext();
                int i2 = this.f14873a;
                synchronized (c7972qf) {
                    m8183f = c7972qf.f55706a.m8183f(i2, context2);
                }
                if (m8183f != null) {
                    m7052m(m8183f);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC12631pn2.m33420i(view, m33194n.m33196f(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC12631pn2.m33421j(view, AbstractC1493WW.m7954c(typedArray.getInt(2, -1), null));
            }
            m33194n.m33204p();
        } catch (Throwable th) {
            m33194n.m33204p();
            throw th;
        }
    }

    /* renamed from: i */
    public void m7048i() {
        HashMap hashMap;
        UiThreadUtil.assertOnUiThread();
        ViewGroupManager viewGroupManager = (ViewGroupManager) this.f14875c;
        ViewGroup viewGroup = (ViewGroup) this.f14876d;
        View view = (View) this.f14874b;
        viewGroupManager.removeView(viewGroup, view);
        N61 n61 = (N61) this.f14878f;
        n61.dropView(view);
        Set set = (Set) this.f14877e;
        set.remove(Integer.valueOf(view.getId()));
        if (set.isEmpty()) {
            hashMap = n61.mPendingDeletionsForTag;
            hashMap.remove(Integer.valueOf(this.f14873a));
        }
    }

    /* renamed from: j */
    public void m7049j() {
        this.f14873a = -1;
        m7052m(null);
        m7040a();
    }

    /* renamed from: k */
    public void m7050k(int i) {
        ColorStateList colorStateList;
        this.f14873a = i;
        C7972qf c7972qf = (C7972qf) this.f14875c;
        if (c7972qf != null) {
            Context context = ((View) this.f14874b).getContext();
            synchronized (c7972qf) {
                colorStateList = c7972qf.f55706a.m8183f(i, context);
            }
        } else {
            colorStateList = null;
        }
        m7052m(colorStateList);
        m7040a();
    }

    /* renamed from: l */
    public void m7051l(C8265ut c8265ut) {
        synchronized (this.f14875c) {
            ((Set) this.f14877e).remove(c8265ut);
        }
    }

    /* renamed from: m */
    public void m7052m(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C7923pu) this.f14876d) == null) {
                this.f14876d = new C7923pu();
            }
            C7923pu c7923pu = (C7923pu) this.f14876d;
            c7923pu.f55172c = colorStateList;
            c7923pu.f55171b = true;
        } else {
            this.f14876d = null;
        }
        m7040a();
    }

    /* renamed from: n */
    public void m7053n(ColorStateList colorStateList) {
        if (((C7923pu) this.f14877e) == null) {
            this.f14877e = new C7923pu();
        }
        C7923pu c7923pu = (C7923pu) this.f14877e;
        c7923pu.f55172c = colorStateList;
        c7923pu.f55171b = true;
        m7040a();
    }

    /* renamed from: o */
    public void m7054o(PorterDuff.Mode mode) {
        if (((C7923pu) this.f14877e) == null) {
            this.f14877e = new C7923pu();
        }
        C7923pu c7923pu = (C7923pu) this.f14877e;
        c7923pu.f55173d = mode;
        c7923pu.f55170a = true;
        m7040a();
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: z */
    public void mo7055z(final C0383Fr c0383Fr) {
        m7042c(c0383Fr.m2418a());
        ((HashMap) this.f14878f).forEach(new BiConsumer() { // from class: uz0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((Executor) obj2).execute(new RunnableC1614YN(19, (InterfaceC0082BE) obj, C0383Fr.this));
            }
        });
    }

    public C1306Te() {
        this.f14874b = new C10174al0[32];
        this.f14875c = new float[32];
        this.f14876d = new byte[32];
        P31 p31 = YL1.f18506a;
        this.f14877e = new P31();
        this.f14878f = new P31();
    }
}
