package p000;

import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.events.EventDispatcher;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I01 implements InterfaceC11041g20 {

    /* renamed from: a */
    public final C2024cZ f6145a;

    /* renamed from: b */
    public final S92 f6146b;

    /* renamed from: c */
    public final C10917fG0 f6147c;

    /* renamed from: d */
    public final C7870p8 f6148d;

    /* renamed from: e */
    public final UIManager f6149e;

    /* renamed from: f */
    public final EventDispatcher f6150f;

    public I01(C2024cZ c2024cZ, S92 s92, C10917fG0 c10917fG0, C7870p8 c7870p8) {
        this.f6145a = c2024cZ;
        this.f6146b = s92;
        this.f6147c = c10917fG0;
        this.f6148d = c7870p8;
        this.f6149e = LV1.m4352H(s92, 2, true);
        this.f6150f = LV1.m4411y(s92, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // p000.InterfaceC11041g20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEventDispatch(p000.AbstractC10552d20 r8) {
        /*
            r7 = this;
            java.lang.String r0 = r8.internal_getEventNameCompat()
            java.lang.String r1 = "topShow"
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r1)
            if (r0 != 0) goto Le
            goto Laa
        Le:
            r0 = 0
            com.facebook.react.bridge.UIManager r1 = r7.f6149e     // Catch: java.lang.Exception -> L24
            if (r1 == 0) goto L1c
            int r2 = r8.getViewTag()     // Catch: java.lang.Exception -> L24
            android.view.View r1 = r1.resolveView(r2)     // Catch: java.lang.Exception -> L24
            goto L1d
        L1c:
            r1 = r0
        L1d:
            boolean r2 = r1 instanceof com.facebook.react.views.modal.ReactModalHostView     // Catch: java.lang.Exception -> L24
            if (r2 == 0) goto L3d
            com.facebook.react.views.modal.ReactModalHostView r1 = (com.facebook.react.views.modal.ReactModalHostView) r1     // Catch: java.lang.Exception -> L24
            goto L3e
        L24:
            boolean r1 = p000.J01.f6797a
            int r8 = r8.getViewTag()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Can not resolve view for Modal#"
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r1 = "message"
            p000.AbstractC10379bz0.m10865q(r8, r1)
        L3d:
            r1 = r0
        L3e:
            if (r1 != 0) goto L41
            goto Laa
        L41:
            mB r8 = r1.getDialog()
            if (r8 == 0) goto L4c
            android.view.Window r1 = r8.getWindow()
            goto L4d
        L4c:
            r1 = r0
        L4d:
            if (r1 == 0) goto L59
            android.view.View r2 = r1.getDecorView()
            if (r2 == 0) goto L59
            android.view.View r0 = r2.getRootView()
        L59:
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto Laa
            TC1 r2 = new TC1
            S92 r3 = r7.f6146b
            r2.<init>(r3)
            android.view.ViewGroup$LayoutParams r4 = new android.view.ViewGroup$LayoutParams
            r5 = 0
            r4.<init>(r5, r5)
            r2.setLayoutParams(r4)
            eG0 r4 = new eG0
            cZ r5 = r7.f6145a
            fG0 r6 = r7.f6147c
            r4.<init>(r5, r0, r3, r6)
            r0.addView(r2)
            boolean r3 = p000.J01.f6797a
            if (r3 == 0) goto L99
            p8 r3 = r7.f6148d
            java.lang.Object r3 = r3.invoke()
            eG0 r3 = (p000.C10754eG0) r3
            if (r3 == 0) goto L8a
            r6 = 1
            r3.f43994n = r6
        L8a:
            p000.AbstractC13935xn2.m35859s(r0, r4)
            p000.AbstractC12631pn2.m33424m(r2, r4)
            oV0 r0 = new oV0
            r3 = 7
            r0.<init>(r4, r3)
            r5.post(r0)
        L99:
            if (r8 == 0) goto La3
            H01 r0 = new H01
            r0.<init>()
            r8.setOnDismissListener(r0)
        La3:
            if (r1 == 0) goto Laa
            r8 = 48
            r1.setSoftInputMode(r8)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.I01.onEventDispatch(d20):void");
    }
}
