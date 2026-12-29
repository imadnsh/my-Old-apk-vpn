package p000;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;

/* renamed from: Rm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1187Rm extends AbstractC13348u91 {

    /* renamed from: a */
    public final Function1 f13339a;

    public AbstractC1187Rm(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "typedArrayWrapper");
        this.f13339a = function1;
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public boolean mo57b() {
        return this instanceof C10164ah2;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        return new ExpectedType(EnumC6422dH.f43284n);
    }

    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    public final Object mo179d(Object obj, C6709hg c6709hg, boolean z) {
        return (Yg2) this.f13339a.invoke((JavaScriptTypedArray) obj);
    }
}
