package p000;

import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* renamed from: qK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12722qK1 {

    /* renamed from: a */
    public final WeakReference f55442a;

    /* renamed from: b */
    public final WeakReference f55443b;

    /* renamed from: c */
    public final D11 f55444c = new D11(new WeakReference(this));

    /* renamed from: d */
    public JSIContext f55445d;

    /* renamed from: e */
    public final C13650w11 f55446e;

    /* renamed from: f */
    public final JNIDeallocator f55447f;

    /* renamed from: g */
    public final C0473H9 f55448g;

    /* renamed from: h */
    public final Ow2 f55449h;

    public C12722qK1(C6709hg c6709hg, WeakReference weakReference) {
        this.f55442a = weakReference;
        this.f55443b = new WeakReference(c6709hg);
        C1476WF c1476wf = new C1476WF();
        c1476wf.f52875a = this;
        this.f55446e = new C13650w11(c1476wf);
        this.f55447f = new JNIDeallocator(0);
        this.f55448g = new C0473H9(this);
        Ow2 ow2 = new Ow2();
        ow2.f11278a = new LinkedHashMap();
        this.f55449h = ow2;
    }

    /* renamed from: a */
    public final JSIContext m33519a() {
        JSIContext jSIContext = this.f55445d;
        if (jSIContext != null) {
            return jSIContext;
        }
        AbstractC10379bz0.m10851d0("jsiContext");
        throw null;
    }
}
