package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JE1 {

    /* renamed from: a */
    public int f6974a;

    /* renamed from: b */
    public int f6975b;

    /* renamed from: c */
    public int f6976c;

    /* renamed from: d */
    public int f6977d;

    /* renamed from: e */
    public int f6978e;

    /* renamed from: f */
    public boolean f6979f;

    /* renamed from: g */
    public boolean f6980g;

    /* renamed from: h */
    public boolean f6981h;

    /* renamed from: i */
    public boolean f6982i;

    /* renamed from: j */
    public boolean f6983j;

    /* renamed from: k */
    public boolean f6984k;

    /* renamed from: l */
    public int f6985l;

    /* renamed from: m */
    public long f6986m;

    /* renamed from: n */
    public int f6987n;

    /* renamed from: a */
    public final void m3765a(int i) {
        if ((this.f6977d & i) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f6977d));
    }

    /* renamed from: b */
    public final int m3766b() {
        return this.f6980g ? this.f6975b - this.f6976c : this.f6978e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State{mTargetPosition=");
        sb.append(this.f6974a);
        sb.append(", mData=null, mItemCount=");
        sb.append(this.f6978e);
        sb.append(", mIsMeasuring=");
        sb.append(this.f6982i);
        sb.append(", mPreviousLayoutItemCount=");
        sb.append(this.f6975b);
        sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb.append(this.f6976c);
        sb.append(", mStructureChanged=");
        sb.append(this.f6979f);
        sb.append(", mInPreLayout=");
        sb.append(this.f6980g);
        sb.append(", mRunSimpleAnimations=");
        sb.append(this.f6983j);
        sb.append(", mRunPredictiveAnimations=");
        return GD0.m2532n(sb, this.f6984k, '}');
    }
}
