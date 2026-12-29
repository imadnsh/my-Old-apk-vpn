package p000;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.ArrayList;

/* renamed from: Ye */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1631Ye {

    /* renamed from: a */
    public final /* synthetic */ int f18705a;

    /* renamed from: b */
    public Object f18706b;

    /* renamed from: c */
    public Object f18707c;

    /* renamed from: d */
    public boolean f18708d;

    /* renamed from: e */
    public boolean f18709e;

    /* renamed from: f */
    public boolean f18710f;

    /* renamed from: g */
    public Object f18711g;

    public /* synthetic */ C1631Ye(TextView textView, int i) {
        this.f18705a = i;
        this.f18706b = null;
        this.f18707c = null;
        this.f18708d = false;
        this.f18709e = false;
        this.f18711g = textView;
    }

    /* renamed from: a */
    public void m8647a() {
        CompoundButton compoundButton = (CompoundButton) this.f18711g;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f18708d || this.f18709e) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.f18708d) {
                    mutate.setTintList((ColorStateList) this.f18706b);
                }
                if (this.f18709e) {
                    mutate.setTintMode((PorterDuff.Mode) this.f18707c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    /* renamed from: b */
    public void m8648b() {
        C1566Xe c1566Xe = (C1566Xe) this.f18711g;
        Drawable checkMarkDrawable = c1566Xe.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f18708d || this.f18709e) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.f18708d) {
                    mutate.setTintList((ColorStateList) this.f18706b);
                }
                if (this.f18709e) {
                    mutate.setTintMode((PorterDuff.Mode) this.f18707c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c1566Xe.getDrawableState());
                }
                c1566Xe.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m8649c() {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1631Ye.m8649c():void");
    }

    /* renamed from: d */
    public void m8650d() {
        if (this.f18709e && this.f18710f) {
            m8649c();
        } else {
            m8651e();
        }
    }

    /* renamed from: e */
    public void m8651e() {
        if (this.f18708d) {
            C1757aX c1757aX = (C1757aX) this.f18707c;
            EnumC1690ZW enumC1690ZW = EnumC1690ZW.f19316h;
            c1757aX.m9276a(enumC1690ZW);
            this.f18708d = false;
            if (m8652f()) {
                AbstractC8341w0 abstractC8341w0 = (AbstractC8341w0) ((InterfaceC1623YW) this.f18706b);
                abstractC8341w0.getClass();
                AbstractC12602pe0.m33331F();
                if (AbstractC13498v50.f58836a.m7861m(2)) {
                    AbstractC13498v50.m35067m(AbstractC8341w0.f59443s, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(abstractC8341w0)), abstractC8341w0.f59451h);
                }
                abstractC8341w0.f59444a.m9276a(enumC1690ZW);
                abstractC8341w0.f59453j = false;
                C8500yQ c8500yQ = abstractC8341w0.f59445b;
                c8500yQ.getClass();
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    synchronized (c8500yQ.f61103b) {
                        try {
                            if (!((ArrayList) c8500yQ.f61105d).contains(abstractC8341w0)) {
                                ((ArrayList) c8500yQ.f61105d).add(abstractC8341w0);
                                boolean z = ((ArrayList) c8500yQ.f61105d).size() == 1;
                                if (z) {
                                    ((Handler) c8500yQ.f61104c).post((RunnableC1464W3) c8500yQ.f61107f);
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    abstractC8341w0.m35271m();
                }
                AbstractC12602pe0.m33331F();
            }
        }
    }

    /* renamed from: f */
    public boolean m8652f() {
        InterfaceC1623YW interfaceC1623YW = (InterfaceC1623YW) this.f18706b;
        return interfaceC1623YW != null && ((AbstractC8341w0) interfaceC1623YW).f59449f == ((InterfaceC1958bX) this.f18711g);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0024, B:5:0x002a, B:8:0x0030, B:9:0x0056, B:11:0x005d, B:12:0x0064, B:14:0x006b, B:21:0x003f, B:23:0x0045, B:25:0x004b), top: B:2:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #1 {all -> 0x003c, blocks: (B:3:0x0024, B:5:0x002a, B:8:0x0030, B:9:0x0056, B:11:0x005d, B:12:0x0064, B:14:0x006b, B:21:0x003f, B:23:0x0045, B:25:0x004b), top: B:2:0x0024 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m8653g(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f18711g
            r1 = r0
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            android.content.Context r0 = r1.getContext()
            r8 = 0
            int[] r3 = p000.AbstractC10535cw1.f42931m
            pI1 r9 = p000.C12555pI1.m33194n(r12, r8, r0, r11, r3)
            java.lang.Object r0 = r9.f54707c
            android.content.res.TypedArray r0 = (android.content.res.TypedArray) r0
            android.content.Context r2 = r1.getContext()
            java.lang.Object r4 = r9.f54707c
            r5 = r4
            android.content.res.TypedArray r5 = (android.content.res.TypedArray) r5
            r7 = 0
            r4 = r11
            r6 = r12
            p000.AbstractC13935xn2.m35856p(r1, r2, r3, r4, r5, r6, r7)
            r11 = 1
            boolean r12 = r0.hasValue(r11)     // Catch: java.lang.Throwable -> L3c
            if (r12 == 0) goto L3f
            int r11 = r0.getResourceId(r11, r8)     // Catch: java.lang.Throwable -> L3c
            if (r11 == 0) goto L3f
            android.content.Context r12 = r1.getContext()     // Catch: java.lang.Throwable -> L3c android.content.res.Resources.NotFoundException -> L3f
            android.graphics.drawable.Drawable r11 = p000.AbstractC12602pe0.m33386y(r11, r12)     // Catch: java.lang.Throwable -> L3c android.content.res.Resources.NotFoundException -> L3f
            r1.setButtonDrawable(r11)     // Catch: java.lang.Throwable -> L3c android.content.res.Resources.NotFoundException -> L3f
            goto L56
        L3c:
            r0 = move-exception
            r11 = r0
            goto L7c
        L3f:
            boolean r11 = r0.hasValue(r8)     // Catch: java.lang.Throwable -> L3c
            if (r11 == 0) goto L56
            int r11 = r0.getResourceId(r8, r8)     // Catch: java.lang.Throwable -> L3c
            if (r11 == 0) goto L56
            android.content.Context r12 = r1.getContext()     // Catch: java.lang.Throwable -> L3c
            android.graphics.drawable.Drawable r11 = p000.AbstractC12602pe0.m33386y(r11, r12)     // Catch: java.lang.Throwable -> L3c
            r1.setButtonDrawable(r11)     // Catch: java.lang.Throwable -> L3c
        L56:
            r11 = 2
            boolean r12 = r0.hasValue(r11)     // Catch: java.lang.Throwable -> L3c
            if (r12 == 0) goto L64
            android.content.res.ColorStateList r11 = r9.m33196f(r11)     // Catch: java.lang.Throwable -> L3c
            r1.setButtonTintList(r11)     // Catch: java.lang.Throwable -> L3c
        L64:
            r11 = 3
            boolean r12 = r0.hasValue(r11)     // Catch: java.lang.Throwable -> L3c
            if (r12 == 0) goto L78
            r12 = -1
            int r11 = r0.getInt(r11, r12)     // Catch: java.lang.Throwable -> L3c
            r12 = 0
            android.graphics.PorterDuff$Mode r11 = p000.AbstractC1493WW.m7954c(r11, r12)     // Catch: java.lang.Throwable -> L3c
            r1.setButtonTintMode(r11)     // Catch: java.lang.Throwable -> L3c
        L78:
            r9.m33204p()
            return
        L7c:
            r9.m33204p()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1631Ye.m8653g(android.util.AttributeSet, int):void");
    }

    /* renamed from: h */
    public void m8654h(boolean z) {
        if (this.f18710f == z) {
            return;
        }
        ((C1757aX) this.f18707c).m9276a(z ? EnumC1690ZW.f19325q : EnumC1690ZW.f19326r);
        this.f18710f = z;
        m8650d();
    }

    /* renamed from: i */
    public void m8655i(InterfaceC1623YW interfaceC1623YW) {
        C1757aX c1757aX = (C1757aX) this.f18707c;
        boolean z = this.f18708d;
        if (z) {
            m8651e();
        }
        if (m8652f()) {
            c1757aX.m9276a(EnumC1690ZW.f19312d);
            ((C10184ao1) ((InterfaceC1623YW) this.f18706b)).m10468s(null);
        }
        this.f18706b = interfaceC1623YW;
        if (interfaceC1623YW != null) {
            c1757aX.m9276a(EnumC1690ZW.f19311c);
            ((C10184ao1) ((InterfaceC1623YW) this.f18706b)).m10468s((InterfaceC1958bX) this.f18711g);
        } else {
            c1757aX.m9276a(EnumC1690ZW.f19313e);
        }
        if (z) {
            m8649c();
        }
    }

    /* renamed from: j */
    public void m8656j(InterfaceC1958bX interfaceC1958bX) {
        ((C1757aX) this.f18707c).m9276a(EnumC1690ZW.f19309a);
        boolean m8652f = m8652f();
        InterfaceC1958bX interfaceC1958bX2 = (InterfaceC1958bX) this.f18711g;
        C14023yJ1 c14023yJ1 = interfaceC1958bX2 == null ? null : ((C10014Zf0) interfaceC1958bX2).f19474d;
        if (c14023yJ1 != null) {
            c14023yJ1.f61024e = null;
        }
        interfaceC1958bX.getClass();
        this.f18711g = interfaceC1958bX;
        C14023yJ1 c14023yJ12 = ((C10014Zf0) interfaceC1958bX).f19474d;
        m8654h(c14023yJ12 == null || c14023yJ12.isVisible());
        InterfaceC1958bX interfaceC1958bX3 = (InterfaceC1958bX) this.f18711g;
        C14023yJ1 c14023yJ13 = interfaceC1958bX3 != null ? ((C10014Zf0) interfaceC1958bX3).f19474d : null;
        if (c14023yJ13 != null) {
            c14023yJ13.f61024e = this;
        }
        if (m8652f) {
            ((C10184ao1) ((InterfaceC1623YW) this.f18706b)).m10468s(interfaceC1958bX);
        }
    }

    public String toString() {
        switch (this.f18705a) {
            case 2:
                C7473jU m1094j0 = C90.m1094j0(this);
                m1094j0.m31523e("controllerAttached", this.f18708d);
                m1094j0.m31523e("holderAttached", this.f18709e);
                m1094j0.m31523e("drawableVisible", this.f18710f);
                m1094j0.m31524f(((C1757aX) this.f18707c).f20114a.toString(), "events");
                return m1094j0.toString();
            default:
                return super.toString();
        }
    }

    public C1631Ye(C10014Zf0 c10014Zf0) {
        this.f18705a = 2;
        this.f18708d = false;
        this.f18709e = false;
        this.f18710f = true;
        this.f18706b = null;
        this.f18707c = C1757aX.f20113c ? new C1757aX() : C1757aX.f20112b;
        if (c10014Zf0 != null) {
            m8656j(c10014Zf0);
        }
    }
}
