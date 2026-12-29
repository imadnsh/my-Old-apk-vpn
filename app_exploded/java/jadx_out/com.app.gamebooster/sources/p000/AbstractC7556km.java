package p000;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.apache.commons.p027io.IOUtils;

/* renamed from: km */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7556km implements InterfaceC8489yF, InterfaceC1345UG, Serializable {
    private final InterfaceC8489yF completion;

    public AbstractC7556km(InterfaceC8489yF interfaceC8489yF) {
        this.completion = interfaceC8489yF;
    }

    public InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10865q(interfaceC8489yF, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC1345UG getCallerFrame() {
        InterfaceC8489yF interfaceC8489yF = this.completion;
        if (interfaceC8489yF instanceof InterfaceC1345UG) {
            return (InterfaceC1345UG) interfaceC8489yF;
        }
        return null;
    }

    public final InterfaceC8489yF getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        InterfaceC6427dM interfaceC6427dM = (InterfaceC6427dM) getClass().getAnnotation(InterfaceC6427dM.class);
        String str2 = null;
        if (interfaceC6427dM == null) {
            return null;
        }
        int m28809v = interfaceC6427dM.m28809v();
        if (m28809v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + m28809v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? interfaceC6427dM.m28807l()[i] : -1;
        C14138z11 c14138z11 = AbstractC10379bz0.f22180b;
        C14138z11 c14138z112 = AbstractC10379bz0.f22181c;
        if (c14138z112 == null) {
            try {
                C14138z11 c14138z113 = new C14138z11(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                AbstractC10379bz0.f22181c = c14138z113;
                c14138z112 = c14138z113;
            } catch (Exception unused2) {
                AbstractC10379bz0.f22181c = c14138z11;
                c14138z112 = c14138z11;
            }
        }
        if (c14138z112 != c14138z11 && (method = c14138z112.f61599a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = c14138z112.f61600b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = c14138z112.f61601c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = interfaceC6427dM.m28805c();
        } else {
            str = str2 + IOUtils.DIR_SEPARATOR_UNIX + interfaceC6427dM.m28805c();
        }
        return new StackTraceElement(str, interfaceC6427dM.m28808m(), interfaceC6427dM.m28806f(), i2);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        InterfaceC8489yF interfaceC8489yF = this;
        while (true) {
            AbstractC7556km abstractC7556km = (AbstractC7556km) interfaceC8489yF;
            InterfaceC8489yF interfaceC8489yF2 = abstractC7556km.completion;
            AbstractC10379bz0.m10862n(interfaceC8489yF2);
            try {
                obj = abstractC7556km.invokeSuspend(obj);
                if (obj == EnumC1281TG.f14601a) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC13426uh0.m34972o(th);
            }
            abstractC7556km.releaseIntercepted();
            if (!(interfaceC8489yF2 instanceof AbstractC7556km)) {
                interfaceC8489yF2.resumeWith(obj);
                return;
            }
            interfaceC8489yF = interfaceC8489yF2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10865q(interfaceC8489yF, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
