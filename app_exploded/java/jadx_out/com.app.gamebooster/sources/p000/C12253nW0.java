package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;

/* renamed from: nW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12253nW0 extends Mv2 {

    /* renamed from: l */
    public final boolean f53269l;

    /* renamed from: m */
    public final Timeline.Window f53270m;

    /* renamed from: n */
    public final Timeline.Period f53271n;

    /* renamed from: o */
    public C11927lW0 f53272o;

    /* renamed from: p */
    public C11764kW0 f53273p;

    /* renamed from: q */
    public boolean f53274q;

    /* renamed from: r */
    public boolean f53275r;

    /* renamed from: s */
    public boolean f53276s;

    public C12253nW0(InterfaceC13238tY0 interfaceC13238tY0, boolean z) {
        super(interfaceC13238tY0);
        this.f53269l = z && interfaceC13238tY0.mo4846e();
        this.f53270m = new Timeline.Window();
        this.f53271n = new Timeline.Period();
        Timeline mo4847f = interfaceC13238tY0.mo4847f();
        if (mo4847f == null) {
            this.f53272o = new C11927lW0(new C12090mW0(interfaceC13238tY0.mo4844a()), Timeline.Window.SINGLE_WINDOW_UID, C11927lW0.f51619d);
        } else {
            this.f53272o = new C11927lW0(mo4847f, null, null);
            this.f53276s = true;
        }
    }

    @Override // p000.Mv2
    /* renamed from: A */
    public final C12912rY0 mo4840A(C12912rY0 c12912rY0) {
        Object obj = c12912rY0.f56196a;
        Object obj2 = this.f53272o.f51621c;
        if (obj2 != null && obj2.equals(obj)) {
            obj = C11927lW0.f51619d;
        }
        return c12912rY0.m33836a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d1  */
    @Override // p000.Mv2
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4841B(androidx.media3.common.Timeline r12) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12253nW0.mo4841B(androidx.media3.common.Timeline):void");
    }

    @Override // p000.Mv2
    /* renamed from: D */
    public final void mo4843D() {
        if (this.f53269l) {
            return;
        }
        this.f53274q = true;
        m4842C();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final C11764kW0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        C11764kW0 c11764kW0 = new C11764kW0(c12912rY0, c1091qm, j);
        Assertions.checkState(c11764kW0.f50888d == null);
        c11764kW0.f50888d = this.f9746k;
        if (!this.f53275r) {
            this.f53273p = c11764kW0;
            if (!this.f53274q) {
                this.f53274q = true;
                m4842C();
            }
            return c11764kW0;
        }
        Object obj = c12912rY0.f56196a;
        if (this.f53272o.f51621c != null && obj.equals(C11927lW0.f51619d)) {
            obj = this.f53272o.f51621c;
        }
        c11764kW0.m31968a(c12912rY0.m33836a(obj));
        return c11764kW0;
    }

    /* renamed from: F */
    public final boolean m32741F(long j) {
        C11764kW0 c11764kW0 = this.f53273p;
        int indexOfPeriod = this.f53272o.getIndexOfPeriod(c11764kW0.f50885a.f56196a);
        if (indexOfPeriod == -1) {
            return false;
        }
        long j2 = this.f53272o.getPeriod(indexOfPeriod, this.f53271n).durationUs;
        if (j2 != C1848C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        c11764kW0.f50892h = j;
        return true;
    }

    @Override // p000.Mv2, p000.InterfaceC13238tY0
    /* renamed from: b */
    public final void mo4845b(MediaItem mediaItem) {
        if (this.f53276s) {
            C11927lW0 c11927lW0 = this.f53272o;
            this.f53272o = new C11927lW0(new C9089Ib2(this.f53272o.f8788a, mediaItem), c11927lW0.f51620b, c11927lW0.f51621c);
        } else {
            this.f53272o = new C11927lW0(new C12090mW0(mediaItem), Timeline.Window.SINGLE_WINDOW_UID, C11927lW0.f51619d);
        }
        this.f9746k.mo4845b(mediaItem);
    }

    @Override // p000.AbstractC7790oC, p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        return this.f9746k.mo7026g(mediaItem);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        C11764kW0 c11764kW0 = (C11764kW0) interfaceC12094mY0;
        if (c11764kW0.f50889e != null) {
            ((InterfaceC13238tY0) Assertions.checkNotNull(c11764kW0.f50888d)).mo7027h(c11764kW0.f50889e);
        }
        if (interfaceC12094mY0 == this.f53273p) {
            this.f53273p = null;
        }
    }

    @Override // p000.AbstractC7790oC, p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
        this.f53275r = false;
        this.f53274q = false;
        super.mo309s();
    }
}
