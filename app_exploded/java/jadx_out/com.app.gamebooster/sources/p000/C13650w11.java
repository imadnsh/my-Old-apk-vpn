package p000;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.FunctionCallException;
import expo.modules.kotlin.exception.MethodNotFoundException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.Iterator;
import java.util.Map;

/* renamed from: w11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13650w11 {

    /* renamed from: a */
    public final AbstractC12180n11 f59469a;

    /* renamed from: b */
    public final C12672q11 f59470b;

    /* renamed from: c */
    public boolean f59471c;

    /* renamed from: d */
    public final C13497v42 f59472d = AbstractC13019s81.m34078U(new C6552fG(this, 16));

    public C13650w11(AbstractC12180n11 abstractC12180n11) {
        this.f59469a = abstractC12180n11;
        this.f59470b = abstractC12180n11.mo438a();
    }

    /* renamed from: a */
    public static final void m35297a(C13650w11 c13650w11, C6709hg c6709hg, C9577Rc1 c9577Rc1, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        ExpectedType[] expectedTypeArr;
        AbstractC13263th0.m34717h("[ExpoModulesCore] Exporting constants");
        try {
            WritableNativeMap makeNativeMap = Arguments.makeNativeMap((Map<String, Object>) c9577Rc1.f13239a.invoke());
            AbstractC10379bz0.m10864p(makeNativeMap, "makeNativeMap(...)");
            jSDecoratorsBridgingObject.registerConstants(makeNativeMap);
            Iterator it = c9577Rc1.f13244f.entrySet().iterator();
            while (it.hasNext()) {
                C0543ID c0543id = (C0543ID) ((Map.Entry) it.next()).getValue();
                c0543id.getClass();
                jSDecoratorsBridgingObject.registerConstant(c0543id.f6237a, new C7647m(c0543id, 10));
            }
            Trace.endSection();
            AbstractC13263th0.m34717h("[ExpoModulesCore] Attaching functions");
            try {
                C1737aD m6441a = c9577Rc1.m6441a();
                while (m6441a.hasNext()) {
                    ((AbstractC6707he) m6441a.next()).mo3654a(c6709hg, jSDecoratorsBridgingObject, str);
                }
                Trace.endSection();
                AbstractC13263th0.m34717h("[ExpoModulesCore] Attaching properties");
                try {
                    Iterator it2 = c9577Rc1.f13243e.entrySet().iterator();
                    while (it2.hasNext()) {
                        C13789wt1 c13789wt1 = (C13789wt1) ((Map.Entry) it2.next()).getValue();
                        C12845r42 c12845r42 = c13789wt1.f60007b;
                        C8585zg c8585zg = c12845r42 != null ? new C8585zg(16, c13789wt1, c6709hg) : null;
                        String str2 = c13789wt1.f60006a;
                        boolean z = c12845r42 != null && c12845r42.m30081d();
                        if (c12845r42 != null) {
                            expectedTypeArr = (ExpectedType[]) c12845r42.m30080c().toArray(new ExpectedType[0]);
                            if (expectedTypeArr == null) {
                            }
                            JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = jSDecoratorsBridgingObject;
                            jSDecoratorsBridgingObject2.registerProperty(str2, z, expectedTypeArr, c8585zg, false, new ExpectedType[0], null);
                            jSDecoratorsBridgingObject = jSDecoratorsBridgingObject2;
                        }
                        expectedTypeArr = new ExpectedType[0];
                        JSDecoratorsBridgingObject jSDecoratorsBridgingObject22 = jSDecoratorsBridgingObject;
                        jSDecoratorsBridgingObject22.registerProperty(str2, z, expectedTypeArr, c8585zg, false, new ExpectedType[0], null);
                        jSDecoratorsBridgingObject = jSDecoratorsBridgingObject22;
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: b */
    public final void m35298b(String str, Object[] objArr, ZE0 ze0) {
        CodedException codedException;
        C12672q11 c12672q11 = this.f59470b;
        try {
            AbstractC6518em abstractC6518em = (AbstractC6518em) c12672q11.f55269f.get(str);
            if (abstractC6518em == null) {
                throw new MethodNotFoundException();
            }
            if (abstractC6518em instanceof C0574Ii) {
                ((C0574Ii) abstractC6518em).mo3655g(objArr, ze0, this.f59469a.m32571b());
                return;
            }
            throw new IllegalStateException("Cannot call a " + abstractC6518em + " method in test context");
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else if (th instanceof expo.modules.core.errors.CodedException) {
                expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                codedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
            } else {
                codedException = new UnexpectedException(th);
            }
            throw new FunctionCallException(str, c12672q11.f55264a, codedException);
        }
    }

    /* renamed from: c */
    public final void m35299c(A20 a20) {
        C1510Wm c1510Wm = (C1510Wm) this.f59470b.f55267d.get(a20);
        if (c1510Wm == null) {
            return;
        }
        if (!(c1510Wm instanceof C1510Wm)) {
            c1510Wm = null;
        }
        if (c1510Wm != null) {
            c1510Wm.f17178a.invoke();
        }
    }
}
