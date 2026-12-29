package com.ironsource;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import p000.RunnableC11336hr2;

/* renamed from: com.ironsource.Xf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3715Xf {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m20219a(WeakReference weakReference, Function1 function1) {
        Object obj = weakReference.get();
        if (obj != null) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final <T> Runnable m20220b(T t, Function1 function1) {
        return new RunnableC11336hr2(9, new WeakReference(t), function1);
    }
}
