package p000;

import android.R;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: ET */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DialogC0293ET extends DialogC7659mB {

    /* renamed from: d */
    public InterfaceC13254te0 f3407d;

    /* renamed from: e */
    public C0164CT f3408e;

    /* renamed from: f */
    public final View f3409f;

    /* renamed from: g */
    public final C8507yT f3410g;

    /* renamed from: h */
    public boolean f3411h;

    public DialogC0293ET(InterfaceC13254te0 interfaceC13254te0, C0164CT c0164ct, View view, EnumC10270bJ0 enumC10270bJ0, InterfaceC2015cR interfaceC2015cR, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), c0164ct.f1916e ? 2132017472 : 2132017507), 0);
        this.f3407d = interfaceC13254te0;
        this.f3408e = c0164ct;
        this.f3409f = view;
        float f = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        AbstractC10853et2.m29216b(window, this.f3408e.f1916e);
        window.setGravity(17);
        if (!this.f3408e.f1916e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                C8114se.f57112a.m34285a(attributes);
            }
            if (i >= 30) {
                C8185te c8185te = C8185te.f57875a;
                c8185te.m34673b(attributes, 0);
                c8185te.m34674c(attributes, 0);
            }
            window.setAttributes(attributes);
        }
        C8507yT c8507yT = new C8507yT(getContext(), window);
        setTitle(this.f3408e.f1917f);
        c8507yT.setTag(2131362080, "Dialog:" + uuid);
        c8507yT.setClipChildren(false);
        c8507yT.setElevation(interfaceC2015cR.mo1656f0(f));
        c8507yT.setOutlineProvider(new C0867My(1));
        this.f3410g = c8507yT;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m1889c(viewGroup);
        }
        setContentView(c8507yT);
        Yo2.m8700g(c8507yT, Yo2.m8695b(view));
        AbstractC10188ap2.m10473b(c8507yT, AbstractC10188ap2.m10472a(view));
        Zo2.m9068c(c8507yT, Zo2.m9067b(view));
        m1890d(this.f3407d, this.f3408e, enumC10270bJ0);
        AbstractC13100sh0.m34365m(this.f52188c, this, new C6477e9(this, 1));
    }

    /* renamed from: c */
    public static final void m1889c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C8507yT) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m1889c(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    /* renamed from: d */
    public final void m1890d(InterfaceC13254te0 interfaceC13254te0, C0164CT c0164ct, EnumC10270bJ0 enumC10270bJ0) {
        int i;
        this.f3407d = interfaceC13254te0;
        this.f3408e = c0164ct;
        KO1 ko1 = c0164ct.f1914c;
        boolean m36160b = AbstractC8514ya.m36160b(this.f3409f);
        int ordinal = ko1.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                m36160b = true;
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m36160b = false;
            }
        }
        Window window = getWindow();
        AbstractC10379bz0.m10862n(window);
        window.setFlags(m36160b ? 8192 : -8193, 8192);
        int ordinal2 = enumC10270bJ0.ordinal();
        if (ordinal2 == 0) {
            i = 0;
        } else {
            if (ordinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = 1;
        }
        C8507yT c8507yT = this.f3410g;
        c8507yT.setLayoutDirection(i);
        boolean z = c0164ct.f1916e;
        boolean z2 = c0164ct.f1915d;
        Window window2 = c8507yT.f61160a;
        boolean z3 = (c8507yT.f61164e && z2 == c8507yT.f61162c && z == c8507yT.f61163d) ? false : true;
        c8507yT.f61162c = z2;
        c8507yT.f61163d = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i2 = z2 ? -2 : -1;
            if (i2 != attributes.width || !c8507yT.f61164e) {
                window2.setLayout(i2, -2);
                c8507yT.f61164e = true;
            }
        }
        setCanceledOnTouchOutside(c0164ct.f1913b);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(z ? 0 : Build.VERSION.SDK_INT < 31 ? 16 : 48);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.f3408e.f1912a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.f3407d.invoke();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        if (r5 <= r1) goto L35;
     */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = super.onTouchEvent(r10)
            CT r1 = r9.f3408e
            boolean r1 = r1.f1913b
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L8b
            yT r1 = r9.f3410g
            r1.getClass()
            float r5 = r10.getX()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            float r5 = r10.getY()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            android.view.View r5 = r1.getChildAt(r3)
            if (r5 != 0) goto L39
            goto L6e
        L39:
            int r6 = r1.getLeft()
            int r7 = r5.getLeft()
            int r7 = r7 + r6
            int r6 = r5.getWidth()
            int r6 = r6 + r7
            int r1 = r1.getTop()
            int r8 = r5.getTop()
            int r8 = r8 + r1
            int r1 = r5.getHeight()
            int r1 = r1 + r8
            float r5 = r10.getX()
            int r5 = p000.C10987fk0.m29576l0(r5)
            if (r7 > r5) goto L6e
            if (r5 > r6) goto L6e
            float r5 = r10.getY()
            int r5 = p000.C10987fk0.m29576l0(r5)
            if (r8 > r5) goto L6e
            if (r5 > r1) goto L6e
            goto L8b
        L6e:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L88
            if (r10 == r4) goto L7c
            if (r10 == r2) goto L79
            goto L95
        L79:
            r9.f3411h = r3
            return r0
        L7c:
            boolean r10 = r9.f3411h
            if (r10 == 0) goto L95
            te0 r10 = r9.f3407d
            r10.invoke()
            r9.f3411h = r3
            return r4
        L88:
            r9.f3411h = r4
            return r4
        L8b:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L96
            if (r10 == r4) goto L96
            if (r10 == r2) goto L96
        L95:
            return r0
        L96:
            r9.f3411h = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DialogC0293ET.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
