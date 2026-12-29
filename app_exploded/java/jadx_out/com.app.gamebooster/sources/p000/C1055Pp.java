package p000;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: Pp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1055Pp extends AbstractC12776qh2 {

    /* renamed from: d */
    public final /* synthetic */ int f11901d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC0822MF f11902e;

    public /* synthetic */ C1055Pp(AbstractC0822MF abstractC0822MF, int i) {
        this.f11901d = i;
        this.f11902e = abstractC0822MF;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: T */
    public int mo5707T(View view) {
        switch (this.f11901d) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f11902e;
                return sideSheetBehavior.f27154l + sideSheetBehavior.f27157o;
            default:
                return super.mo5707T(view);
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: U */
    public int mo5708U() {
        switch (this.f11901d) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f11902e;
                return bottomSheetBehavior.f26979J ? bottomSheetBehavior.f26992W : bottomSheetBehavior.f26977H;
            default:
                return super.mo5708U();
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: d0 */
    public final void mo5709d0(int i) {
        switch (this.f11901d) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f11902e;
                    if (bottomSheetBehavior.f26981L) {
                        bottomSheetBehavior.m16391K(1);
                        break;
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f11902e;
                    if (sideSheetBehavior.f27149g) {
                        sideSheetBehavior.m16448s(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: e0 */
    public final void mo5710e0(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f11901d) {
            case 0:
                ((BottomSheetBehavior) this.f11902e).m16403x(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f11902e;
                WeakReference weakReference = sideSheetBehavior.f27159q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f27143a.mo2737q0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f27163u;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f27143a.mo2735j(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw GD0.m2522d(it);
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.f27143a.mo2732Y(r6) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f27143a.mo2724H()) < java.lang.Math.abs(r7 - r0.f27143a.mo2725J())) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r7 > r0.f26975F) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
    
        if (java.lang.Math.abs(r6.getTop() - r0.m16381A()) < java.lang.Math.abs(r6.getTop() - r0.f26975F)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f26974E) < java.lang.Math.abs(r7 - r0.f26977H)) goto L29;
     */
    @Override // p000.AbstractC12776qh2
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1217f0(android.view.View r6, float r7, float r8) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1055Pp.mo1217f0(android.view.View, float, float):void");
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: r */
    public final int mo1218r(int i, View view) {
        switch (this.f11901d) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f11902e;
                return C90.m1104q(i, sideSheetBehavior.f27143a.mo2727N(), sideSheetBehavior.f27143a.mo2726M());
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: s */
    public final int mo1219s(int i, View view) {
        switch (this.f11901d) {
            case 0:
                return C90.m1104q(i, ((BottomSheetBehavior) this.f11902e).m16381A(), mo5708U());
            default:
                return view.getTop();
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: u0 */
    public final boolean mo1220u0(int i, View view) {
        WeakReference weakReference;
        switch (this.f11901d) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f11902e;
                int i2 = bottomSheetBehavior.f26984O;
                if (i2 != 1 && !bottomSheetBehavior.f27005e0) {
                    if (i2 == 3 && bottomSheetBehavior.f26999b0 == i) {
                        View view2 = null;
                        if (bottomSheetBehavior.f27004e) {
                            WeakReference weakReference2 = bottomSheetBehavior.f27003d0;
                            if (weakReference2 != null) {
                                view2 = (View) weakReference2.get();
                            }
                        } else {
                            ArrayList arrayList = bottomSheetBehavior.f26994Y;
                            if (!arrayList.isEmpty()) {
                                view2 = (View) ((WeakReference) arrayList.get(0)).get();
                            }
                        }
                        if (view2 != null && view2.canScrollVertically(-1)) {
                        }
                    }
                    SystemClock.uptimeMillis();
                    WeakReference weakReference3 = bottomSheetBehavior.f26993X;
                    if (weakReference3 != null && weakReference3.get() == view) {
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f11902e;
                if (sideSheetBehavior.f27150h != 1 && (weakReference = sideSheetBehavior.f27158p) != null && weakReference.get() == view) {
                    break;
                }
                break;
        }
        return true;
    }
}
