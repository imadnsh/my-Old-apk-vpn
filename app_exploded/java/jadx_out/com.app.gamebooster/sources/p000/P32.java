package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class P32 extends AbstractC0017AF implements InterfaceC9526Qe0 {
    private final int arity;

    public P32(int i, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.arity = i;
    }

    @Override // p000.InterfaceC9526Qe0
    public int getArity() {
        return this.arity;
    }

    @Override // p000.AbstractC7556km
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String mo3776j = IF1.f6249a.mo3776j(this);
        AbstractC10379bz0.m10864p(mo3776j, "renderLambdaToString(...)");
        return mo3776j;
    }
}
