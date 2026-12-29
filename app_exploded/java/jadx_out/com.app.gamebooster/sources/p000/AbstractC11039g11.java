package p000;

import androidx.compose.p003ui.ModifierNodeDetachedCancellationException;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: g11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11039g11 implements InterfaceC0620JQ {
    public static final int $stable = 8;
    private AbstractC11039g11 child;
    private AbstractC11715k91 coordinator;
    private InterfaceC13254te0 detachedListener;
    private boolean insertedNodeAwaitingAttachForInvalidation;
    private boolean isAttached;
    private int kindSet;
    private boolean onAttachRunExpected;
    private boolean onDetachRunExpected;
    private C12436od1 ownerScope;
    private AbstractC11039g11 parent;
    private InterfaceC1218SG scope;
    private boolean updatedNodeAwaitingAttachForInvalidation;
    private AbstractC11039g11 node = this;
    private int aggregateChildKindSet = -1;

    public static /* synthetic */ void getNode$annotations() {
    }

    public static /* synthetic */ void getShouldAutoInvalidate$annotations() {
    }

    /* renamed from: Q */
    public boolean m29684Q() {
        return isAttached();
    }

    public final int getAggregateChildKindSet$ui() {
        return this.aggregateChildKindSet;
    }

    public final AbstractC11039g11 getChild$ui() {
        return this.child;
    }

    public final AbstractC11715k91 getCoordinator$ui() {
        return this.coordinator;
    }

    public final InterfaceC1218SG getCoroutineScope() {
        InterfaceC1218SG interfaceC1218SG = this.scope;
        if (interfaceC1218SG != null) {
            return interfaceC1218SG;
        }
        C8224uF m8923b = AbstractC1676ZI.m8923b(IK1.m3495t0(this).getCoroutineContext().plus(new C10089aB0((ZA0) IK1.m3495t0(this).getCoroutineContext().get(V81.f16067h))));
        this.scope = m8923b;
        return m8923b;
    }

    public final InterfaceC13254te0 getDetachedListener$ui() {
        return this.detachedListener;
    }

    public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui() {
        return this.insertedNodeAwaitingAttachForInvalidation;
    }

    public final int getKindSet$ui() {
        return this.kindSet;
    }

    @Override // p000.InterfaceC0620JQ
    public final AbstractC11039g11 getNode() {
        return this.node;
    }

    public final C12436od1 getOwnerScope$ui() {
        return this.ownerScope;
    }

    public final AbstractC11039g11 getParent$ui() {
        return this.parent;
    }

    public boolean getShouldAutoInvalidate() {
        return true;
    }

    public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui() {
        return this.updatedNodeAwaitingAttachForInvalidation;
    }

    public final boolean isAttached() {
        return this.isAttached;
    }

    /* renamed from: isKind-H91voCI$ui, reason: not valid java name */
    public final boolean m36867isKindH91voCI$ui(int i) {
        return (i & getKindSet$ui()) != 0;
    }

    public void markAsAttached$ui() {
        if (this.isAttached) {
            AbstractC13145sw0.m34491b("node attached multiple times");
        }
        if (!(this.coordinator != null)) {
            AbstractC13145sw0.m34491b("attach invoked on a node without a coordinator");
        }
        this.isAttached = true;
        this.onAttachRunExpected = true;
    }

    public void markAsDetached$ui() {
        if (!this.isAttached) {
            AbstractC13145sw0.m34491b("Cannot detach a node that is not attached");
        }
        if (this.onAttachRunExpected) {
            AbstractC13145sw0.m34491b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.onDetachRunExpected) {
            AbstractC13145sw0.m34491b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.isAttached = false;
        InterfaceC1218SG interfaceC1218SG = this.scope;
        if (interfaceC1218SG != null) {
            AbstractC1676ZI.m8932k(interfaceC1218SG, new ModifierNodeDetachedCancellationException());
            this.scope = null;
        }
    }

    public void onAttach() {
    }

    public void onDetach() {
    }

    public void onReset() {
    }

    public void reset$ui() {
        if (!this.isAttached) {
            AbstractC13145sw0.m34491b("reset() called on an unattached node");
        }
        onReset();
    }

    public void runAttachLifecycle$ui() {
        if (!this.isAttached) {
            AbstractC13145sw0.m34491b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.onAttachRunExpected) {
            AbstractC13145sw0.m34491b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.onAttachRunExpected = false;
        onAttach();
        this.onDetachRunExpected = true;
    }

    public void runDetachLifecycle$ui() {
        if (!this.isAttached) {
            AbstractC13145sw0.m34491b("node detached multiple times");
        }
        if (this.coordinator == null) {
            AbstractC13145sw0.m34491b("detach invoked on a node without a coordinator");
        }
        if (!this.onDetachRunExpected) {
            AbstractC13145sw0.m34491b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.onDetachRunExpected = false;
        InterfaceC13254te0 interfaceC13254te0 = this.detachedListener;
        if (interfaceC13254te0 != null) {
            interfaceC13254te0.invoke();
        }
        onDetach();
    }

    public final void setAggregateChildKindSet$ui(int i) {
        this.aggregateChildKindSet = i;
    }

    public void setAsDelegateTo$ui(AbstractC11039g11 abstractC11039g11) {
        this.node = abstractC11039g11;
    }

    public final void setChild$ui(AbstractC11039g11 abstractC11039g11) {
        this.child = abstractC11039g11;
    }

    public final void setDetachedListener$ui(InterfaceC13254te0 interfaceC13254te0) {
        this.detachedListener = interfaceC13254te0;
    }

    public final void setInsertedNodeAwaitingAttachForInvalidation$ui(boolean z) {
        this.insertedNodeAwaitingAttachForInvalidation = z;
    }

    public final void setKindSet$ui(int i) {
        this.kindSet = i;
    }

    public final void setOwnerScope$ui(C12436od1 c12436od1) {
        this.ownerScope = c12436od1;
    }

    public final void setParent$ui(AbstractC11039g11 abstractC11039g11) {
        this.parent = abstractC11039g11;
    }

    public final void setUpdatedNodeAwaitingAttachForInvalidation$ui(boolean z) {
        this.updatedNodeAwaitingAttachForInvalidation = z;
    }

    public final void sideEffect(InterfaceC13254te0 interfaceC13254te0) {
        E31 e31 = ((AndroidComposeView) IK1.m3495t0(this)).f20775x0;
        if (e31.m1774g(interfaceC13254te0) >= 0) {
            return;
        }
        e31.m1768a(interfaceC13254te0);
    }

    public void updateCoordinator$ui(AbstractC11715k91 abstractC11715k91) {
        this.coordinator = abstractC11715k91;
    }
}
