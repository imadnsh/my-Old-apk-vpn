.class public abstract LAF;
.super Lkm;
.source "SourceFile"


# instance fields
.field private final _context:LHG;

.field private transient intercepted:LyF;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LyF;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LyF;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, v0}, LAF;-><init>(LyF;LHG;)V

    return-void
.end method

.method public constructor <init>(LyF;LHG;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lkm;-><init>(LyF;)V

    .line 2
    iput-object p2, p0, LAF;->_context:LHG;

    return-void
.end method


# virtual methods
.method public getContext()LHG;
    .locals 1

    iget-object v0, p0, LAF;->_context:LHG;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final intercepted()LyF;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LyF;"
        }
    .end annotation

    iget-object v0, p0, LAF;->intercepted:LyF;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LAF;->getContext()LHG;

    move-result-object v0

    sget-object v1, LV81;->e:LV81;

    invoke-interface {v0, v1}, LHG;->get(LGG;)LFG;

    move-result-object v0

    check-cast v0, LBF;

    if-eqz v0, :cond_0

    check-cast v0, LKG;

    new-instance v1, LDU;

    invoke-direct {v1, v0, p0}, LDU;-><init>(LKG;LAF;)V

    goto :goto_0

    :cond_0
    move-object v1, p0

    :goto_0
    iput-object v1, p0, LAF;->intercepted:LyF;

    return-object v1

    :cond_1
    return-object v0
.end method

.method public releaseIntercepted()V
    .locals 4

    iget-object v0, p0, LAF;->intercepted:LyF;

    if-eqz v0, :cond_2

    if-eq v0, p0, :cond_2

    invoke-virtual {p0}, LAF;->getContext()LHG;

    move-result-object v1

    sget-object v2, LV81;->e:LV81;

    invoke-interface {v1, v2}, LHG;->get(LGG;)LFG;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, LBF;

    check-cast v0, LDU;

    sget-object v1, LDU;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    :cond_0
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, Lpe0;->c:LpV;

    if-eq v2, v3, :cond_0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lnu;

    if-eqz v1, :cond_1

    check-cast v0, Lnu;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lnu;->n()V

    :cond_2
    sget-object v0, LTA;->b:LTA;

    iput-object v0, p0, LAF;->intercepted:LyF;

    return-void
.end method
