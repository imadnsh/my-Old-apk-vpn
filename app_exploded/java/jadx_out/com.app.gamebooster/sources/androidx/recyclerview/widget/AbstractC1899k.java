package androidx.recyclerview.widget;

import java.util.ArrayList;
import p000.C13851xE1;
import p000.InterfaceC13688wE1;
import p000.Q71;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1899k {

    /* renamed from: a */
    public InterfaceC13688wE1 f21438a;

    /* renamed from: b */
    public ArrayList f21439b;

    /* renamed from: c */
    public long f21440c;

    /* renamed from: d */
    public long f21441d;

    /* renamed from: e */
    public long f21442e;

    /* renamed from: f */
    public long f21443f;

    /* renamed from: b */
    public static void m10398b(AbstractC1905q abstractC1905q) {
        int i = abstractC1905q.mFlags;
        if (!abstractC1905q.isInvalid() && (i & 4) == 0) {
            abstractC1905q.getOldPosition();
            abstractC1905q.getAbsoluteAdapterPosition();
        }
    }

    /* renamed from: a */
    public abstract boolean mo5608a(AbstractC1905q abstractC1905q, AbstractC1905q abstractC1905q2, C13851xE1 c13851xE1, C13851xE1 c13851xE12);

    /* renamed from: c */
    public final void m10399c(AbstractC1905q abstractC1905q) {
        InterfaceC13688wE1 interfaceC13688wE1 = this.f21438a;
        if (interfaceC13688wE1 != null) {
            RecyclerView recyclerView = (RecyclerView) ((Q71) interfaceC13688wE1).f12243a;
            abstractC1905q.setIsRecyclable(true);
            if (abstractC1905q.mShadowedHolder != null && abstractC1905q.mShadowingHolder == null) {
                abstractC1905q.mShadowedHolder = null;
            }
            abstractC1905q.mShadowingHolder = null;
            if (abstractC1905q.shouldBeKeptAsChild() || recyclerView.removeAnimatingView(abstractC1905q.itemView) || !abstractC1905q.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(abstractC1905q.itemView, false);
        }
    }

    /* renamed from: d */
    public abstract void mo5609d(AbstractC1905q abstractC1905q);

    /* renamed from: e */
    public abstract void mo5610e();

    /* renamed from: f */
    public abstract boolean mo5611f();
}
