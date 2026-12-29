package p000;

import expo.modules.kotlin.jni.ExpectedType;

/* renamed from: uA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13350uA0 extends AbstractC13348u91 {

    /* renamed from: a */
    public final /* synthetic */ int f58226a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f58227b;

    public C13350uA0(InterfaceC14176zF0 interfaceC14176zF0, int i) {
        this.f58226a = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
                this.f58227b = interfaceC14176zF0;
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
                this.f58227b = interfaceC14176zF0;
                break;
        }
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        switch (this.f58226a) {
        }
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f58226a) {
            case 0:
                return new ExpectedType(EnumC6422dH.f43291u);
            default:
                return new ExpectedType(EnumC6422dH.f43274d, EnumC6422dH.f43289s);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 != null) goto L15;
     */
    @Override // p000.AbstractC13348u91
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo179d(java.lang.Object r4, p000.C6709hg r5, boolean r6) {
        /*
            r3 = this;
            int r6 = r3.f58226a
            switch(r6) {
                case 0: goto L95;
                default: goto L5;
            }
        L5:
            if (r5 == 0) goto L8f
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            if (r6 != r0) goto L64
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            qK1 r5 = r5.f46451b
            java.lang.ref.WeakReference r5 = r5.f55442a
            java.lang.Object r5 = r5.get()
            com.facebook.react.bridge.ReactApplicationContext r5 = (com.facebook.react.bridge.ReactApplicationContext) r5
            r6 = 0
            if (r5 != 0) goto L2a
        L28:
            r5 = r6
            goto L38
        L2a:
            com.facebook.react.bridge.UIManager r5 = p000.LV1.m4353I(r5, r4)
            if (r5 == 0) goto L35
            android.view.View r5 = r5.resolveView(r4)
            goto L36
        L35:
            r5 = r6
        L36:
            if (r5 == 0) goto L28
        L38:
            if (r5 == 0) goto L3b
            return r5
        L3b:
            expo.modules.kotlin.exception.Exceptions$ViewNotFound r5 = new expo.modules.kotlin.exception.Exceptions$ViewNotFound
            zF0 r0 = r3.f58227b
            kE0 r0 = r0.mo492f()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.reflect.KClass<*>"
            p000.AbstractC10379bz0.m10863o(r0, r1)
            XD0 r0 = (p000.XD0) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to find the "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " view with tag "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r5.<init>(r4, r6)
            throw r5
        L64:
            expo.modules.kotlin.exception.Exceptions$IncorrectThreadException r4 = new expo.modules.kotlin.exception.Exceptions$IncorrectThreadException
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.String r5 = r5.getName()
            java.lang.String r6 = "getName(...)"
            p000.AbstractC10379bz0.m10864p(r5, r6)
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.String r0 = r0.getName()
            p000.AbstractC10379bz0.m10864p(r0, r6)
            java.lang.String r6 = "Expected to run on "
            java.lang.String r1 = " thread, but was run on "
            java.lang.String r5 = p000.AbstractC9327Mm1.m4812s(r6, r0, r1, r5)
            r6 = 0
            r4.<init>(r5, r6)
            throw r4
        L8f:
            expo.modules.kotlin.exception.Exceptions$AppContextLost r4 = new expo.modules.kotlin.exception.Exceptions$AppContextLost
            r4.<init>()
            throw r4
        L95:
            expo.modules.kotlin.jni.JavaScriptFunction r4 = (expo.modules.kotlin.jni.JavaScriptFunction) r4
            zF0 r5 = r3.f58227b
            java.util.List r5 = r5.mo493j()
            java.lang.Object r5 = p000.AbstractC8207tz.m34795Q0(r5)
            GF0 r5 = (p000.GF0) r5
            zF0 r5 = r5.f4865b
            if (r5 == 0) goto La8
            return r4
        La8:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Required value was null."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13350uA0.mo179d(java.lang.Object, hg, boolean):java.lang.Object");
    }
}
