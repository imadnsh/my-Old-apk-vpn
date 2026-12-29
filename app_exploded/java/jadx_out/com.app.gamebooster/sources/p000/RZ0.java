package p000;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RZ0 implements InterfaceC10558d40 {

    /* renamed from: a */
    public final InterfaceC10558d40 f13211a;

    /* renamed from: b */
    public final TrackGroup f13212b;

    public RZ0(InterfaceC10558d40 interfaceC10558d40, TrackGroup trackGroup) {
        this.f13211a = interfaceC10558d40;
        this.f13212b = trackGroup;
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: a */
    public final boolean mo4783a(int i, long j) {
        return this.f13211a.mo4783a(i, j);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: b */
    public final int mo101b() {
        return this.f13211a.mo101b();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: c */
    public final boolean mo6432c(long j, AbstractC8601zw abstractC8601zw, List list) {
        return this.f13211a.mo6432c(j, abstractC8601zw, list);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: d */
    public final Format mo4784d(int i) {
        return this.f13212b.getFormat(this.f13211a.mo4785e(i));
    }

    @Override // p000.InterfaceC10558d40
    public final void disable() {
        this.f13211a.disable();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: e */
    public final int mo4785e(int i) {
        return this.f13211a.mo4785e(i);
    }

    @Override // p000.InterfaceC10558d40
    public final void enable() {
        this.f13211a.enable();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RZ0)) {
            return false;
        }
        RZ0 rz0 = (RZ0) obj;
        return this.f13211a.equals(rz0.f13211a) && this.f13212b.equals(rz0.f13212b);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: f */
    public final boolean mo4786f(int i, long j) {
        return this.f13211a.mo4786f(i, j);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: g */
    public final void mo4787g(float f) {
        this.f13211a.mo4787g(f);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: h */
    public final Object mo102h() {
        return this.f13211a.mo102h();
    }

    public final int hashCode() {
        return this.f13211a.hashCode() + ((this.f13212b.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: i */
    public final void mo6433i() {
        this.f13211a.mo6433i();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: j */
    public final int mo4788j(int i) {
        return this.f13211a.mo4788j(i);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: k */
    public final void mo103k(long j, long j2, long j3, List list, FX0[] fx0Arr) {
        this.f13211a.mo103k(j, j2, j3, list, fx0Arr);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: l */
    public final TrackGroup mo4789l() {
        return this.f13212b;
    }

    @Override // p000.InterfaceC10558d40
    public final int length() {
        return this.f13211a.length();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: m */
    public final void mo6434m(boolean z) {
        this.f13211a.mo6434m(z);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: n */
    public final int mo4790n(long j, List list) {
        return this.f13211a.mo4790n(j, list);
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: o */
    public final int mo4791o() {
        return this.f13211a.mo4791o();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: p */
    public final Format mo4792p() {
        return this.f13212b.getFormat(this.f13211a.mo4791o());
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: q */
    public final int mo104q() {
        return this.f13211a.mo104q();
    }

    @Override // p000.InterfaceC10558d40
    /* renamed from: r */
    public final void mo6435r() {
        this.f13211a.mo6435r();
    }
}
