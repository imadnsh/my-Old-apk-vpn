package p000;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: AW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0034AW extends RelativeLayout {

    /* renamed from: e */
    public static final int f248e;

    /* renamed from: f */
    public static final int f249f;

    /* renamed from: a */
    public InterfaceC0100BW f250a;

    /* renamed from: b */
    public final Dn2 f251b;

    /* renamed from: c */
    public boolean f252c;

    /* renamed from: d */
    public b f253d;

    /* renamed from: AW$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: AW$b */
    public static final class b {

        /* renamed from: a */
        public int f254a;

        /* renamed from: b */
        public int f255b;

        /* renamed from: c */
        public int f256c;

        /* renamed from: d */
        public int f257d;

        /* renamed from: e */
        public int f258e;

        /* renamed from: f */
        public int f259f;

        /* renamed from: g */
        public boolean f260g;

        /* renamed from: h */
        public int f261h;

        /* renamed from: i */
        public int f262i;

        /* renamed from: j */
        public int f263j;

        /* renamed from: AW$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            new a(null);
        }
    }

    static {
        new a(null);
        C11493ip2.f49568a.getClass();
        f248e = C11493ip2.m31334a(28);
        f249f = C11493ip2.m31334a(64);
    }

    public C0034AW(Context context) {
        super(context);
        setClipChildren(false);
        Dn2 dn2 = new Dn2(getContext(), this, new C0167CW(this));
        dn2.f2912b = (int) (1.0f * dn2.f2912b);
        this.f251b = dn2;
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        Dn2 dn2 = this.f251b;
        AbstractC10379bz0.m10862n(dn2);
        if (dn2.m1629g()) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC0100BW interfaceC0100BW;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (this.f252c) {
            return true;
        }
        int action = motionEvent.getAction();
        if ((action == 0 || action == 5) && (interfaceC0100BW = this.f250a) != null) {
            ((C14275zt0) interfaceC0100BW).f62098a.f57309p = false;
        }
        Dn2 dn2 = this.f251b;
        AbstractC10379bz0.m10862n(dn2);
        dn2.m1632j(motionEvent);
        return false;
    }

    public final void setListener(InterfaceC0100BW interfaceC0100BW) {
        this.f250a = interfaceC0100BW;
    }

    public final void setParams(b bVar) {
        AbstractC10379bz0.m10865q(bVar, "params");
        this.f253d = bVar;
        bVar.f262i = ((Resources.getSystem().getDisplayMetrics().heightPixels - bVar.f258e) - bVar.f254a) + bVar.f258e + bVar.f254a + f249f;
        C11493ip2.f49568a.getClass();
        int m31334a = C11493ip2.m31334a(3000);
        bVar.f261h = m31334a;
        if (bVar.f259f != 0) {
            bVar.f263j = (bVar.f255b * 2) + (bVar.f258e / 3);
        } else {
            int i = (-bVar.f258e) - f248e;
            bVar.f262i = i;
            bVar.f261h = -m31334a;
            bVar.f263j = i / 3;
        }
    }
}
