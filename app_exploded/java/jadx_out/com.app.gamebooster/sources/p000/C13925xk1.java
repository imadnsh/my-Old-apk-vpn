package p000;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Locale;

/* renamed from: xk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13925xk1 extends Bo2 {

    /* renamed from: a */
    public final /* synthetic */ int f60564a = 0;

    /* renamed from: b */
    public final Object f60565b;

    /* renamed from: c */
    public Object f60566c;

    public C13925xk1(S92 s92, C71 c71) {
        this.f60565b = s92;
        this.f60566c = c71;
    }

    /* renamed from: a */
    private final void m35833a(int i) {
    }

    /* renamed from: b */
    private final void m35834b(int i) {
    }

    @Override // p000.Bo2
    public final void onPageScrollStateChanged(int i) {
        String str;
        switch (this.f60564a) {
            case 0:
                return;
            default:
                C71 c71 = (C71) this.f60566c;
                super.onPageScrollStateChanged(i);
                if (i == 0) {
                    str = "idle";
                } else if (i == 1) {
                    str = "dragging";
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("Unsupported pageScrollState");
                    }
                    str = "settling";
                }
                EventDispatcher m4412z = LV1.m4412z((S92) this.f60565b, c71.getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C14059yb0(c71.getId(), str));
                    return;
                }
                return;
        }
    }

    @Override // p000.Bo2
    public final void onPageScrolled(int i, float f, int i2) {
        switch (this.f60564a) {
            case 0:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f60565b;
                if (((Co2) this.f60566c) == null) {
                    return;
                }
                float f2 = -f;
                for (int i3 = 0; i3 < linearLayoutManager.m10428v(); i3++) {
                    View m10427u = linearLayoutManager.m10427u(i3);
                    if (m10427u == null) {
                        Locale locale = Locale.US;
                        throw new IllegalStateException(GD0.m2525g(i3, "LayoutManager returned a null child at pos ", linearLayoutManager.m10428v(), "/", " while transforming pages"));
                    }
                    C10338bl1 c10338bl1 = (C10338bl1) ((Co2) this.f60566c);
                    int i4 = c10338bl1.f22024b;
                    Go2 go2 = (Go2) c10338bl1.f22025c;
                    float m10401H = i4 * ((AbstractC1900l.m10401H(m10427u) - i) + f2);
                    if (go2.getOrientation() == 0) {
                        if (go2.getLayoutDirection() == 1) {
                            m10401H = -m10401H;
                        }
                        m10427u.setTranslationX(m10401H);
                    } else {
                        m10427u.setTranslationY(m10401H);
                    }
                }
                return;
            default:
                super.onPageScrolled(i, f, i2);
                S92 s92 = (S92) this.f60565b;
                C71 c71 = (C71) this.f60566c;
                EventDispatcher m4412z = LV1.m4412z(s92, c71.getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C13599vk1(c71.getId(), i, f));
                    return;
                }
                return;
        }
    }

    @Override // p000.Bo2
    public final void onPageSelected(int i) {
        switch (this.f60564a) {
            case 0:
                break;
            default:
                S92 s92 = (S92) this.f60565b;
                C71 c71 = (C71) this.f60566c;
                EventDispatcher m4412z = LV1.m4412z(s92, c71.getId());
                if (m4412z != null) {
                    m4412z.mo85g(new C7681mX(c71.getId(), i));
                    break;
                }
                break;
        }
    }

    public C13925xk1(Ao2 ao2) {
        this.f60565b = ao2;
    }
}
