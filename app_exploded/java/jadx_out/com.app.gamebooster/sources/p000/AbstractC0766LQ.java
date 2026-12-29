package p000;

/* renamed from: LQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0766LQ extends AbstractC11039g11 {

    /* renamed from: a */
    public final int f8681a = AbstractC12041m91.m32396f(this);

    /* renamed from: b */
    public AbstractC11039g11 f8682b;

    @Override // p000.AbstractC11039g11
    public final void markAsAttached$ui() {
        super.markAsAttached$ui();
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.updateCoordinator$ui(getCoordinator$ui());
            if (!abstractC11039g11.isAttached()) {
                abstractC11039g11.markAsAttached$ui();
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final void markAsDetached$ui() {
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.markAsDetached$ui();
        }
        super.markAsDetached$ui();
    }

    /* renamed from: r0 */
    public final void m4337r0(InterfaceC0620JQ interfaceC0620JQ) {
        AbstractC11039g11 node = interfaceC0620JQ.getNode();
        if (node != interfaceC0620JQ) {
            AbstractC11039g11 abstractC11039g11 = interfaceC0620JQ instanceof AbstractC11039g11 ? (AbstractC11039g11) interfaceC0620JQ : null;
            AbstractC11039g11 parent$ui = abstractC11039g11 != null ? abstractC11039g11.getParent$ui() : null;
            if (node != getNode() || !AbstractC10379bz0.m10859k(parent$ui, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (node.isAttached()) {
            AbstractC13145sw0.m34491b("Cannot delegate to an already attached node");
        }
        node.setAsDelegateTo$ui(getNode());
        int kindSet$ui = getKindSet$ui();
        int m32397g = AbstractC12041m91.m32397g(node);
        node.setKindSet$ui(m32397g);
        int kindSet$ui2 = getKindSet$ui();
        int i = m32397g & 2;
        if (i != 0 && (kindSet$ui2 & 2) != 0 && !(this instanceof InterfaceC12227nJ0)) {
            AbstractC13145sw0.m34491b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + node);
        }
        node.setChild$ui(this.f8682b);
        this.f8682b = node;
        node.setParent$ui(this);
        m4339t0(m32397g | getKindSet$ui(), false);
        if (isAttached()) {
            if (i == 0 || (kindSet$ui & 2) != 0) {
                updateCoordinator$ui(getCoordinator$ui());
            } else {
                C7954qN c7954qN = IK1.m3494s0(this).f20651G;
                getNode().updateCoordinator$ui(null);
                c7954qN.m33529h();
            }
            node.markAsAttached$ui();
            node.runAttachLifecycle$ui();
            AbstractC12041m91.m32391a(node);
        }
    }

    @Override // p000.AbstractC11039g11
    public final void reset$ui() {
        super.reset$ui();
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.reset$ui();
        }
    }

    @Override // p000.AbstractC11039g11
    public final void runAttachLifecycle$ui() {
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.runAttachLifecycle$ui();
        }
        super.runAttachLifecycle$ui();
    }

    @Override // p000.AbstractC11039g11
    public final void runDetachLifecycle$ui() {
        super.runDetachLifecycle$ui();
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.runDetachLifecycle$ui();
        }
    }

    /* renamed from: s0 */
    public final void m4338s0(InterfaceC0620JQ interfaceC0620JQ) {
        AbstractC11039g11 abstractC11039g11 = null;
        for (AbstractC11039g11 abstractC11039g112 = this.f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
            if (abstractC11039g112 == interfaceC0620JQ) {
                if (abstractC11039g112.isAttached()) {
                    A31 a31 = AbstractC12041m91.f52157a;
                    if (!abstractC11039g112.isAttached()) {
                        AbstractC13145sw0.m34491b("autoInvalidateRemovedNode called on unattached node");
                    }
                    AbstractC12041m91.m32392b(abstractC11039g112, -1, 2);
                    abstractC11039g112.runDetachLifecycle$ui();
                    abstractC11039g112.markAsDetached$ui();
                }
                abstractC11039g112.setAsDelegateTo$ui(abstractC11039g112);
                abstractC11039g112.setAggregateChildKindSet$ui(0);
                if (abstractC11039g11 == null) {
                    this.f8682b = abstractC11039g112.getChild$ui();
                } else {
                    abstractC11039g11.setChild$ui(abstractC11039g112.getChild$ui());
                }
                abstractC11039g112.setChild$ui(null);
                abstractC11039g112.setParent$ui(null);
                int kindSet$ui = getKindSet$ui();
                int m32397g = AbstractC12041m91.m32397g(this);
                m4339t0(m32397g, true);
                if (isAttached() && (kindSet$ui & 2) != 0 && (m32397g & 2) == 0) {
                    C7954qN c7954qN = IK1.m3494s0(this).f20651G;
                    getNode().updateCoordinator$ui(null);
                    c7954qN.m33529h();
                    return;
                }
                return;
            }
            abstractC11039g11 = abstractC11039g112;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC0620JQ).toString());
    }

    @Override // p000.AbstractC11039g11
    public final void setAsDelegateTo$ui(AbstractC11039g11 abstractC11039g11) {
        super.setAsDelegateTo$ui(abstractC11039g11);
        for (AbstractC11039g11 abstractC11039g112 = this.f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
            abstractC11039g112.setAsDelegateTo$ui(abstractC11039g11);
        }
    }

    /* renamed from: t0 */
    public final void m4339t0(int i, boolean z) {
        AbstractC11039g11 child$ui;
        int kindSet$ui = getKindSet$ui();
        setKindSet$ui(i);
        if (kindSet$ui != i) {
            if (getNode() == this) {
                setAggregateChildKindSet$ui(i);
            }
            if (isAttached()) {
                AbstractC11039g11 node = getNode();
                AbstractC11039g11 abstractC11039g11 = this;
                while (abstractC11039g11 != null) {
                    i |= abstractC11039g11.getKindSet$ui();
                    abstractC11039g11.setKindSet$ui(i);
                    if (abstractC11039g11 == node) {
                        break;
                    } else {
                        abstractC11039g11 = abstractC11039g11.getParent$ui();
                    }
                }
                if (z && abstractC11039g11 == node) {
                    i = AbstractC12041m91.m32397g(node);
                    node.setKindSet$ui(i);
                }
                int aggregateChildKindSet$ui = i | ((abstractC11039g11 == null || (child$ui = abstractC11039g11.getChild$ui()) == null) ? 0 : child$ui.getAggregateChildKindSet$ui());
                while (abstractC11039g11 != null) {
                    aggregateChildKindSet$ui |= abstractC11039g11.getKindSet$ui();
                    abstractC11039g11.setAggregateChildKindSet$ui(aggregateChildKindSet$ui);
                    abstractC11039g11 = abstractC11039g11.getParent$ui();
                }
            }
        }
    }

    @Override // p000.AbstractC11039g11
    public final void updateCoordinator$ui(AbstractC11715k91 abstractC11715k91) {
        super.updateCoordinator$ui(abstractC11715k91);
        for (AbstractC11039g11 abstractC11039g11 = this.f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
            abstractC11039g11.updateCoordinator$ui(abstractC11715k91);
        }
    }
}
