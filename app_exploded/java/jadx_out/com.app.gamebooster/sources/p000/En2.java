package p000;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class En2 extends AbstractC8515yb {

    /* renamed from: A */
    public final View f3710A;

    /* renamed from: B */
    public final C13505v71 f3711B;

    /* renamed from: C */
    public InterfaceC13050sL1 f3712C;

    /* renamed from: D */
    public Function1 f3713D;

    /* renamed from: E */
    public Function1 f3714E;

    /* renamed from: F */
    public Function1 f3715F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public En2(android.content.Context r8, kotlin.jvm.functions.Function1 r9, p000.C6417dC r10, p000.InterfaceC13213tL1 r11, int r12, p000.InterfaceC9159Jj1 r13) {
        /*
            r7 = this;
            java.lang.Object r9 = r9.invoke(r8)
            r5 = r9
            android.view.View r5 = (android.view.View) r5
            v71 r4 = new v71
            r4.<init>()
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f3710A = r5
            r0.f3711B = r4
            r8 = 0
            r7.setClipChildren(r8)
            java.lang.String r8 = java.lang.String.valueOf(r3)
            r9 = 0
            if (r11 == 0) goto L28
            java.lang.Object r10 = r11.mo1168e(r8)
            goto L29
        L28:
            r10 = r9
        L29:
            boolean r12 = r10 instanceof android.util.SparseArray
            if (r12 == 0) goto L30
            r9 = r10
            android.util.SparseArray r9 = (android.util.SparseArray) r9
        L30:
            if (r9 == 0) goto L35
            r5.restoreHierarchyState(r9)
        L35:
            if (r11 == 0) goto L44
            xb r9 = new xb
            r10 = 2
            r9.<init>(r7, r10)
            sL1 r8 = r11.mo1164a(r8, r9)
            r7.setSavableRegistryEntry(r8)
        L44:
            i3 r8 = p000.C6734i3.f46813w
            r0.f3713D = r8
            r0.f3714E = r8
            r0.f3715F = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.En2.<init>(android.content.Context, kotlin.jvm.functions.Function1, dC, tL1, int, Jj1):void");
    }

    /* renamed from: o */
    public static final void m2002o(En2 en2) {
        en2.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC13050sL1 interfaceC13050sL1) {
        InterfaceC13050sL1 interfaceC13050sL12 = this.f3712C;
        if (interfaceC13050sL12 != null) {
            ((C12555pI1) interfaceC13050sL12).m33206r();
        }
        this.f3712C = interfaceC13050sL1;
    }

    public final C13505v71 getDispatcher() {
        return this.f3711B;
    }

    public final Function1 getReleaseBlock() {
        return this.f3715F;
    }

    public final Function1 getResetBlock() {
        return this.f3714E;
    }

    public /* bridge */ /* synthetic */ AbstractC7777o0 getSubCompositionView() {
        return null;
    }

    public final Function1 getUpdateBlock() {
        return this.f3713D;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(Function1 function1) {
        this.f3715F = function1;
        setRelease(new C8447xb(this, 3));
    }

    public final void setResetBlock(Function1 function1) {
        this.f3714E = function1;
        setReset(new C8447xb(this, 4));
    }

    public final void setUpdateBlock(Function1 function1) {
        this.f3713D = function1;
        setUpdate(new C8447xb(this, 5));
    }
}
