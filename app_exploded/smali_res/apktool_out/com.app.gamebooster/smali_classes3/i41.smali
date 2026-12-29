.class public final Li41;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llu;
.implements LRq2;


# instance fields
.field public final a:Lnu;

.field public final synthetic b:Lj41;


# direct methods
.method public constructor <init>(Lj41;Lnu;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li41;->b:Lj41;

    iput-object p2, p0, Li41;->a:Lnu;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LHe0;)LpV;
    .locals 2

    check-cast p1, LTi2;

    new-instance p2, LyG;

    iget-object v0, p0, Li41;->b:Lj41;

    invoke-direct {p2, v0, p0}, LyG;-><init>(Lj41;Li41;)V

    iget-object v1, p0, Li41;->a:Lnu;

    invoke-virtual {v1, p1, p2}, Lnu;->E(Ljava/lang/Object;LHe0;)LpV;

    move-result-object p1

    if-eqz p1, :cond_0

    sget-object p2, Lj41;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-object p1
.end method

.method public final b(LcP1;I)V
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0, p1, p2}, Lnu;->b(LcP1;I)V

    return-void
.end method

.method public final f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    check-cast p1, LTi2;

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0, p1, p2}, Lnu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    iget-object v0, v0, Lnu;->e:LHG;

    return-object v0
.end method

.method public final isActive()Z
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0}, Lnu;->isActive()Z

    move-result v0

    return v0
.end method

.method public final j(Ljava/lang/Throwable;)Z
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0, p1}, Lnu;->j(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public final o(Ljava/lang/Object;LHe0;)V
    .locals 1

    sget-object p1, Lj41;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 p2, 0x0

    iget-object v0, p0, Li41;->b:Lj41;

    invoke-virtual {p1, v0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, LjV0;

    const/4 p2, 0x3

    invoke-direct {p1, p2, v0, p0}, LjV0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p2, p0, Li41;->a:Lnu;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p2, v0, p1}, Lnu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final q(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0, p1}, Lnu;->q(Ljava/lang/Object;)V

    return-void
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Li41;->a:Lnu;

    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
