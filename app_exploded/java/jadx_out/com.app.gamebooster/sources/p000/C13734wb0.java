package p000;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: wb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13734wb0 {

    /* renamed from: a */
    public int f59799a;

    /* renamed from: b */
    public final Object f59800b;

    /* renamed from: c */
    public final Object f59801c;

    /* renamed from: d */
    public final Object f59802d;

    /* renamed from: e */
    public Object f59803e;

    /* renamed from: f */
    public Object f59804f;

    /* renamed from: g */
    public Object f59805g;

    /* renamed from: h */
    public Object f59806h;

    /* renamed from: i */
    public final Object f59807i;

    /* renamed from: j */
    public final Object f59808j;

    /* renamed from: k */
    public final Object f59809k;

    /* renamed from: l */
    public final Object f59810l;

    public C13734wb0(ViewGroup viewGroup, C2024cZ c2024cZ, S92 s92) {
        this.f59800b = viewGroup;
        this.f59801c = c2024cZ;
        this.f59802d = s92;
        this.f59799a = LV1.m4350F(c2024cZ);
        this.f59804f = H02.f5429d;
        this.f59807i = new ViewOnLayoutChangeListenerC0586Iu(this, 1);
        this.f59808j = new C7507k0(this, 18);
        this.f59809k = new InterfaceC9202Ke0() { // from class: ub0
            @Override // p000.InterfaceC9202Ke0
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                double doubleValue = ((Double) obj3).doubleValue();
                double doubleValue2 = ((Double) obj4).doubleValue();
                double doubleValue3 = ((Double) obj5).doubleValue();
                double doubleValue4 = ((Double) obj6).doubleValue();
                C13734wb0 c13734wb0 = C13734wb0.this;
                EditText editText = (EditText) c13734wb0.f59803e;
                C2024cZ c2024cZ2 = (C2024cZ) c13734wb0.f59801c;
                if (editText != null) {
                    c13734wb0.m35481c();
                    T92.m6942a((S92) c13734wb0.f59802d, c2024cZ2.getId(), new C13082sb0(c13734wb0.f59799a, c2024cZ2.getId(), 1, new C13897xb0(editText.getId(), doubleValue, doubleValue2, doubleValue3, doubleValue4, intValue, intValue2)));
                }
                return Ti2.f14964a;
            }
        };
        ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0 viewTreeObserverOnGlobalFocusChangeListenerC13571vb0 = new ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0(this, 0);
        this.f59810l = viewTreeObserverOnGlobalFocusChangeListenerC13571vb0;
        viewGroup.getViewTreeObserver().addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC13571vb0);
    }

    /* renamed from: a */
    public void m35479a(C13245tb0 c13245tb0) {
        C2024cZ c2024cZ = (C2024cZ) this.f59801c;
        if (c13245tb0.equals((C13245tb0) this.f59804f)) {
            return;
        }
        this.f59804f = c13245tb0;
        T92.m6942a((S92) this.f59802d, c2024cZ.getId(), new C13082sb0(this.f59799a, c2024cZ.getId(), 0, c13245tb0));
    }

    /* renamed from: b */
    public void m35480b() {
        EditText editText = (EditText) this.f59803e;
        C6636gZ c6636gZ = (C6636gZ) this.f59805g;
        C6552fG c6552fG = (C6552fG) this.f59806h;
        this.f59803e = null;
        this.f59805g = null;
        this.f59806h = null;
        if (editText != null) {
            editText.removeOnLayoutChangeListener((ViewOnLayoutChangeListenerC0586Iu) this.f59807i);
        }
        if (editText != null && c6636gZ != null) {
            editText.post(new RunnableC1614YN(9, editText, c6636gZ));
        }
        if (c6552fG != null) {
            c6552fG.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v29, types: [iI1] */
    /* JADX WARN: Type inference failed for: r0v39, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: c */
    public void m35481c() {
        int i;
        boolean z;
        Object m34972o;
        Boolean bool;
        EditText editText = (EditText) this.f59803e;
        if (editText == null) {
            return;
        }
        int[] iArr = new int[2];
        editText.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        double m34148B = AbstractC13032sC2.m34148B(editText.getX());
        double m34148B2 = AbstractC13032sC2.m34148B(editText.getY());
        double m34148B3 = AbstractC13032sC2.m34148B(editText.getWidth());
        double m34148B4 = AbstractC13032sC2.m34148B(editText.getHeight());
        double m34148B5 = AbstractC13032sC2.m34148B(i2);
        double m34148B6 = AbstractC13032sC2.m34148B(i3);
        int id = editText.getId();
        while (true) {
            if (editText == null) {
                i = -1;
                break;
            }
            Object parent = editText.getParent();
            EditText editText2 = parent instanceof View ? (View) parent : null;
            if (editText2 != null) {
                if (editText2 instanceof KB1) {
                    z = ((KB1) editText2).getScrollEnabled();
                } else {
                    Class cls = (Class) AbstractC11232hB1.f46155a.getValue();
                    if (cls != null && cls.isInstance(editText2)) {
                        Method method = (Method) AbstractC11232hB1.f46156b.getValue();
                        if (method != null) {
                            try {
                                Object invoke = method.invoke(editText2, null);
                                AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Boolean");
                                m34972o = (Boolean) invoke;
                            } catch (Throwable th) {
                                m34972o = AbstractC13426uh0.m34972o(th);
                            }
                            if (m34972o instanceof C11411iI1) {
                                m34972o = null;
                            }
                            Boolean bool2 = (Boolean) m34972o;
                            if (bool2 != null) {
                                z = bool2.booleanValue();
                            }
                        }
                        Field field = (Field) AbstractC11232hB1.f46157c.getValue();
                        if (field != null) {
                            try {
                                bool = Boolean.valueOf(field.getBoolean(editText2));
                            } catch (Throwable th2) {
                                bool = AbstractC13426uh0.m34972o(th2);
                            }
                            r4 = bool instanceof C11411iI1 ? null : bool;
                        }
                        if (r4 != null) {
                            z = r4.booleanValue();
                        }
                    }
                    z = false;
                }
                if (z) {
                    i = editText2.getId();
                    break;
                }
            }
            editText = editText2;
        }
        m35479a(new C13245tb0(m34148B, m34148B2, m34148B3, m34148B4, m34148B5, m34148B6, id, i));
    }

    public C13734wb0(Context context, String str, Intent intent, C12336nz0 c12336nz0, Executor executor) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(intent, "serviceIntent");
        AbstractC10379bz0.m10865q(executor, "executor");
        this.f59800b = str;
        this.f59801c = c12336nz0;
        this.f59802d = executor;
        Context applicationContext = context.getApplicationContext();
        this.f59803e = applicationContext;
        this.f59806h = new M21(this);
        this.f59807i = new AtomicBoolean(false);
        N21 n21 = new N21(this, 0);
        this.f59808j = n21;
        final int i = 0;
        this.f59809k = new Runnable(this) { // from class: K21

            /* renamed from: b */
            public final /* synthetic */ C13734wb0 f7567b;

            {
                this.f7567b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        C13734wb0 c13734wb0 = this.f7567b;
                        try {
                            InterfaceC13118sn0 interfaceC13118sn0 = (InterfaceC13118sn0) c13734wb0.f59805g;
                            if (interfaceC13118sn0 != null) {
                                c13734wb0.f59799a = interfaceC13118sn0.mo5110b((M21) c13734wb0.f59806h, (String) c13734wb0.f59800b);
                                C12336nz0 c12336nz02 = (C12336nz0) c13734wb0.f59801c;
                                L21 l21 = (L21) c13734wb0.f59804f;
                                if (l21 != null) {
                                    c12336nz02.m32882a(l21);
                                    return;
                                } else {
                                    AbstractC10379bz0.m10851d0("observer");
                                    throw null;
                                }
                            }
                            return;
                        } catch (RemoteException e) {
                            AbstractC6925S.m30742A("ROOM", "Cannot register multi-instance invalidation callback", e);
                            return;
                        }
                    default:
                        C13734wb0 c13734wb02 = this.f7567b;
                        C12336nz0 c12336nz03 = (C12336nz0) c13734wb02.f59801c;
                        L21 l212 = (L21) c13734wb02.f59804f;
                        if (l212 != null) {
                            c12336nz03.m32884c(l212);
                            return;
                        } else {
                            AbstractC10379bz0.m10851d0("observer");
                            throw null;
                        }
                }
            }
        };
        final int i2 = 1;
        this.f59810l = new Runnable(this) { // from class: K21

            /* renamed from: b */
            public final /* synthetic */ C13734wb0 f7567b;

            {
                this.f7567b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        C13734wb0 c13734wb0 = this.f7567b;
                        try {
                            InterfaceC13118sn0 interfaceC13118sn0 = (InterfaceC13118sn0) c13734wb0.f59805g;
                            if (interfaceC13118sn0 != null) {
                                c13734wb0.f59799a = interfaceC13118sn0.mo5110b((M21) c13734wb0.f59806h, (String) c13734wb0.f59800b);
                                C12336nz0 c12336nz02 = (C12336nz0) c13734wb0.f59801c;
                                L21 l21 = (L21) c13734wb0.f59804f;
                                if (l21 != null) {
                                    c12336nz02.m32882a(l21);
                                    return;
                                } else {
                                    AbstractC10379bz0.m10851d0("observer");
                                    throw null;
                                }
                            }
                            return;
                        } catch (RemoteException e) {
                            AbstractC6925S.m30742A("ROOM", "Cannot register multi-instance invalidation callback", e);
                            return;
                        }
                    default:
                        C13734wb0 c13734wb02 = this.f7567b;
                        C12336nz0 c12336nz03 = (C12336nz0) c13734wb02.f59801c;
                        L21 l212 = (L21) c13734wb02.f59804f;
                        if (l212 != null) {
                            c12336nz03.m32884c(l212);
                            return;
                        } else {
                            AbstractC10379bz0.m10851d0("observer");
                            throw null;
                        }
                }
            }
        };
        Object[] array = c12336nz0.f53674d.keySet().toArray(new String[0]);
        AbstractC10379bz0.m10863o(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        this.f59804f = new L21(this, (String[]) array);
        applicationContext.bindService(intent, n21, 1);
    }
}
