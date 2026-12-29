package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1900l;

/* renamed from: Gg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8991Gg1 extends AbstractC8194tm {

    /* renamed from: d */
    public final /* synthetic */ int f5177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8991Gg1(AbstractC1900l abstractC1900l, int i) {
        super(abstractC1900l);
        this.f5177d = i;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: b */
    public final int mo2764b(View view) {
        int right;
        int i;
        switch (this.f5177d) {
            case 0:
                AE1 ae1 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                right = view.getRight() + ((AE1) view.getLayoutParams()).f123b.right;
                i = ((ViewGroup.MarginLayoutParams) ae1).rightMargin;
                break;
            default:
                AE1 ae12 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                right = view.getBottom() + ((AE1) view.getLayoutParams()).f123b.bottom;
                i = ((ViewGroup.MarginLayoutParams) ae12).bottomMargin;
                break;
        }
        return right + i;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: c */
    public final int mo2765c(View view) {
        int m10400A;
        int i;
        switch (this.f5177d) {
            case 0:
                AE1 ae1 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                m10400A = AbstractC1900l.m10400A(view) + ((ViewGroup.MarginLayoutParams) ae1).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ae1).rightMargin;
                break;
            default:
                AE1 ae12 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                m10400A = AbstractC1900l.m10407z(view) + ((ViewGroup.MarginLayoutParams) ae12).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ae12).bottomMargin;
                break;
        }
        return m10400A + i;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: d */
    public final int mo2766d(View view) {
        int m10407z;
        int i;
        switch (this.f5177d) {
            case 0:
                AE1 ae1 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                m10407z = AbstractC1900l.m10407z(view) + ((ViewGroup.MarginLayoutParams) ae1).topMargin;
                i = ((ViewGroup.MarginLayoutParams) ae1).bottomMargin;
                break;
            default:
                AE1 ae12 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                m10407z = AbstractC1900l.m10400A(view) + ((ViewGroup.MarginLayoutParams) ae12).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) ae12).rightMargin;
                break;
        }
        return m10407z + i;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: e */
    public final int mo2767e(View view) {
        int left;
        int i;
        switch (this.f5177d) {
            case 0:
                AE1 ae1 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                left = view.getLeft() - ((AE1) view.getLayoutParams()).f123b.left;
                i = ((ViewGroup.MarginLayoutParams) ae1).leftMargin;
                break;
            default:
                AE1 ae12 = (AE1) view.getLayoutParams();
                ((AbstractC1900l) this.f57988b).getClass();
                left = view.getTop() - ((AE1) view.getLayoutParams()).f123b.top;
                i = ((ViewGroup.MarginLayoutParams) ae12).topMargin;
                break;
        }
        return left - i;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: f */
    public final int mo2768f() {
        switch (this.f5177d) {
            case 0:
                return ((AbstractC1900l) this.f57988b).f21457n;
            default:
                return ((AbstractC1900l) this.f57988b).f21458o;
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: g */
    public final int mo2769g() {
        int i;
        int m10413F;
        switch (this.f5177d) {
            case 0:
                AbstractC1900l abstractC1900l = (AbstractC1900l) this.f57988b;
                i = abstractC1900l.f21457n;
                m10413F = abstractC1900l.m10413F();
                break;
            default:
                AbstractC1900l abstractC1900l2 = (AbstractC1900l) this.f57988b;
                i = abstractC1900l2.f21458o;
                m10413F = abstractC1900l2.m10411D();
                break;
        }
        return i - m10413F;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: h */
    public final int mo2770h() {
        switch (this.f5177d) {
            case 0:
                return ((AbstractC1900l) this.f57988b).m10413F();
            default:
                return ((AbstractC1900l) this.f57988b).m10411D();
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: i */
    public final int mo2771i() {
        switch (this.f5177d) {
            case 0:
                return ((AbstractC1900l) this.f57988b).f21455l;
            default:
                return ((AbstractC1900l) this.f57988b).f21456m;
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: j */
    public final int mo2772j() {
        switch (this.f5177d) {
            case 0:
                return ((AbstractC1900l) this.f57988b).f21456m;
            default:
                return ((AbstractC1900l) this.f57988b).f21455l;
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: k */
    public final int mo2773k() {
        switch (this.f5177d) {
            case 0:
                return ((AbstractC1900l) this.f57988b).m10412E();
            default:
                return ((AbstractC1900l) this.f57988b).m10414G();
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: l */
    public final int mo2774l() {
        int m10412E;
        int m10413F;
        switch (this.f5177d) {
            case 0:
                AbstractC1900l abstractC1900l = (AbstractC1900l) this.f57988b;
                m10412E = abstractC1900l.f21457n - abstractC1900l.m10412E();
                m10413F = abstractC1900l.m10413F();
                break;
            default:
                AbstractC1900l abstractC1900l2 = (AbstractC1900l) this.f57988b;
                m10412E = abstractC1900l2.f21458o - abstractC1900l2.m10414G();
                m10413F = abstractC1900l2.m10411D();
                break;
        }
        return m10412E - m10413F;
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: m */
    public final int mo2775m(View view) {
        switch (this.f5177d) {
            case 0:
                AbstractC1900l abstractC1900l = (AbstractC1900l) this.f57988b;
                Rect rect = (Rect) this.f57989c;
                abstractC1900l.m10415K(view, rect);
                return rect.right;
            default:
                AbstractC1900l abstractC1900l2 = (AbstractC1900l) this.f57988b;
                Rect rect2 = (Rect) this.f57989c;
                abstractC1900l2.m10415K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: n */
    public final int mo2776n(View view) {
        switch (this.f5177d) {
            case 0:
                AbstractC1900l abstractC1900l = (AbstractC1900l) this.f57988b;
                Rect rect = (Rect) this.f57989c;
                abstractC1900l.m10415K(view, rect);
                return rect.left;
            default:
                AbstractC1900l abstractC1900l2 = (AbstractC1900l) this.f57988b;
                Rect rect2 = (Rect) this.f57989c;
                abstractC1900l2.m10415K(view, rect2);
                return rect2.top;
        }
    }

    @Override // p000.AbstractC8194tm
    /* renamed from: o */
    public final void mo2777o(int i) {
        switch (this.f5177d) {
            case 0:
                ((AbstractC1900l) this.f57988b).mo10342O(i);
                break;
            default:
                ((AbstractC1900l) this.f57988b).mo10344P(i);
                break;
        }
    }
}
