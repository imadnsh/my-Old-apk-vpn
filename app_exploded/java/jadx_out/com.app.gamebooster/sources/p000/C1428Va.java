package p000;

import android.view.View;

/* renamed from: Va */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1428Va {

    /* renamed from: a */
    public final C1497Wa f16335a;

    /* renamed from: b */
    public final C1238Sa f16336b;

    /* renamed from: c */
    public final C1238Sa f16337c;

    /* renamed from: d */
    public final View f16338d;

    public C1428Va(C1497Wa c1497Wa, C1238Sa c1238Sa, C1238Sa c1238Sa2, View view) {
        this.f16335a = c1497Wa;
        this.f16336b = c1238Sa;
        this.f16337c = c1238Sa2;
        this.f16338d = view;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
    
        if (r7 != false) goto L33;
     */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7672a(android.view.Menu r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            Sa r2 = r0.f16336b
            java.lang.Object r2 = r2.invoke()
            b72 r2 = (p000.C10242b72) r2
            r3 = 0
            boolean r3 = p000.AbstractC10379bz0.m10859k(r2, r3)
            r4 = 0
            if (r3 == 0) goto L15
            return r4
        L15:
            r1.clear()
            java.lang.Object r2 = r2.f21671a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r5 = 1
            r6 = r4
            r7 = r5
            r8 = r7
        L25:
            if (r6 >= r3) goto Ld1
            java.lang.Object r9 = r2.get(r6)
            a72 r9 = (p000.AbstractC10079a72) r9
            boolean r10 = r9 instanceof p000.C11873l72
            r11 = 2
            if (r10 == 0) goto L4e
            int r10 = r7 + 1
            r12 = r9
            l72 r12 = (p000.C11873l72) r12
            java.lang.String r12 = r12.f51371b
            android.view.MenuItem r7 = r1.add(r8, r7, r7, r12)
            r7.setShowAsAction(r11)
            Ua r11 = new Ua
            l72 r9 = (p000.C11873l72) r9
            r12 = 0
            r11.<init>()
            r7.setOnMenuItemClickListener(r11)
        L4b:
            r7 = r10
            goto Lcc
        L4e:
            boolean r10 = r9 instanceof p000.C12854r72
            if (r10 == 0) goto Lc6
            int r10 = android.os.Build.VERSION.SDK_INT
            r12 = 28
            if (r10 < r12) goto Lcc
            int r10 = r7 + 1
            android.view.View r12 = r0.f16338d
            android.content.Context r12 = r12.getContext()
            r72 r9 = (p000.C12854r72) r9
            android.view.textclassifier.TextClassification r13 = r9.f55970b
            int r9 = r9.f55971c
            r14 = 16908353(0x1020041, float:2.387741E-38)
            if (r9 >= 0) goto L87
            java.lang.CharSequence r9 = r13.getLabel()
            android.view.MenuItem r7 = r1.add(r14, r14, r7, r9)
            r7.setShowAsAction(r11)
            android.graphics.drawable.Drawable r9 = r13.getIcon()
            r7.setIcon(r9)
            Ua r9 = new Ua
            r11 = 1
            r9.<init>()
            r7.setOnMenuItemClickListener(r9)
            goto L4b
        L87:
            if (r9 != 0) goto L8b
            r15 = r5
            goto L8c
        L8b:
            r15 = r4
        L8c:
            java.util.List r13 = p000.AbstractC11384i72.m30210o(r13)
            java.lang.Object r9 = r13.get(r9)
            android.app.RemoteAction r9 = (android.app.RemoteAction) r9
            if (r15 == 0) goto L9a
            r13 = r14
            goto L9b
        L9a:
            r13 = r4
        L9b:
            java.lang.CharSequence r4 = r9.getTitle()
            android.view.MenuItem r4 = r1.add(r14, r13, r7, r4)
            if (r15 == 0) goto La6
            goto La7
        La6:
            r11 = 0
        La7:
            r4.setShowAsAction(r11)
            if (r15 != 0) goto Lb2
            boolean r7 = p000.AbstractC11384i72.m30216u(r9)
            if (r7 == 0) goto Lbd
        Lb2:
            android.graphics.drawable.Icon r7 = r9.getIcon()
            android.graphics.drawable.Drawable r7 = r7.loadDrawable(r12)
            r4.setIcon(r7)
        Lbd:
            H92 r7 = new H92
            r7.<init>()
            r4.setOnMenuItemClickListener(r7)
            goto L4b
        Lc6:
            boolean r4 = r9 instanceof p000.C12528p72
            if (r4 == 0) goto Lcc
            int r8 = r8 + 1
        Lcc:
            int r6 = r6 + 1
            r4 = 0
            goto L25
        Ld1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1428Va.m7672a(android.view.Menu):boolean");
    }
}
