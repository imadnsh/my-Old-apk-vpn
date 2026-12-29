package p000;

import android.view.ViewGroup;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Lv2 {

    /* renamed from: a */
    public static final ViewGroup.LayoutParams f9025a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.Gv2 m4580a(p000.AbstractC7777o0 r6, p000.AbstractC0340FC r7, p000.C8352wB r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = p000.AbstractC9262Lh0.f8817a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L41
            r0 = 6
            jr r0 = p000.AbstractC13426uh0.m34960a(r2, r0, r3)
            v42 r2 = p000.C7545kb.f51001l
            java.lang.Object r2 = r2.getValue()
            HG r2 = (p000.InterfaceC0481HG) r2
            uF r2 = p000.AbstractC1676ZI.m8923b(r2)
            Kh0 r4 = new Kh0
            r4.<init>(r0, r3)
            r5 = 3
            p000.AbstractC13263th0.m34687G(r2, r3, r3, r4, r5)
            t7 r2 = new t7
            r4 = 22
            r2.<init>(r0, r4)
            java.lang.Object r0 = p000.VW1.f16303c
            monitor-enter(r0)
            java.lang.Object r4 = p000.VW1.f16309i     // Catch: java.lang.Throwable -> L3e
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L3e
            java.util.ArrayList r2 = p000.AbstractC8207tz.m34811g1(r4, r2)     // Catch: java.lang.Throwable -> L3e
            p000.VW1.f16309i = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            p000.VW1.m7641a()
            goto L41
        L3e:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L41:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L54
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof androidx.compose.p003ui.platform.AndroidComposeView
            if (r1 == 0) goto L52
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.p003ui.platform.AndroidComposeView) r0
            goto L58
        L52:
            r0 = r3
            goto L58
        L54:
            r6.removeAllViews()
            goto L52
        L58:
            if (r0 != 0) goto L70
            androidx.compose.ui.platform.AndroidComposeView r0 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r1 = r6.getContext()
            HG r2 = r7.mo2219j()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = p000.Lv2.f9025a
            r6.addView(r1, r2)
        L70:
            android.view.View r6 = r0.getView()
            r1 = 2131362667(0x7f0a036b, float:1.8345121E38)
            java.lang.Object r6 = r6.getTag(r1)
            boolean r2 = r6 instanceof p000.Gv2
            if (r2 == 0) goto L82
            r3 = r6
            Gv2 r3 = (p000.Gv2) r3
        L82:
            if (r3 != 0) goto L9e
            Gv2 r3 = new Gv2
            wi2 r6 = new wi2
            androidx.compose.ui.node.LayoutNode r2 = r0.getRoot()
            r6.<init>(r2)
            LC r2 = new LC
            r2.<init>(r7, r6)
            r3.<init>(r0, r2)
            android.view.View r6 = r0.getView()
            r6.setTag(r1, r3)
        L9e:
            r3.m2815a(r8)
            HG r6 = r0.getCoroutineContext()
            HG r8 = r7.mo2219j()
            boolean r6 = p000.AbstractC10379bz0.m10859k(r6, r8)
            if (r6 != 0) goto Lb6
            HG r6 = r7.mo2219j()
            r0.setCoroutineContext(r6)
        Lb6:
            Kv2 r6 = new Kv2
            r6.<init>(r7)
            r0.setFrameEndScheduler$ui(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Lv2.m4580a(o0, FC, wB):Gv2");
    }
}
