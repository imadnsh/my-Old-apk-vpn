.class public final LXK1;
.super LAF;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final f:LA90;

.field public final g:LHG;

.field public final h:I

.field public i:LHG;

.field public j:LyF;


# direct methods
.method public constructor <init>(LA90;LHG;)V
    .locals 3

    sget-object v0, LTA;->c:LTA;

    sget-object v1, Lp00;->a:Lp00;

    invoke-direct {p0, v0, v1}, LAF;-><init>(LyF;LHG;)V

    iput-object p1, p0, LXK1;->f:LA90;

    iput-object p2, p0, LXK1;->g:LHG;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    new-instance v0, LIG;

    const/16 v1, 0x13

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    invoke-interface {p2, p1, v0}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, p0, LXK1;->h:I

    return-void
.end method


# virtual methods
.method public final d(LyF;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-interface {p1}, LyF;->getContext()LHG;

    move-result-object v0

    invoke-static {v0}, Luh0;->v(LHG;)V

    iget-object v1, p0, LXK1;->i:LHG;

    if-eq v1, v0, :cond_2

    instance-of v2, v1, LFV;

    if-nez v2, :cond_1

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lca;

    const/16 v3, 0xa

    invoke-direct {v2, p0, v3}, Lca;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1, v2}, LHG;->fold(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget v2, p0, LXK1;->h:I

    if-ne v1, v2, :cond_0

    iput-object v0, p0, LXK1;->i:LHG;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Flow invariant is violated:\n\t\tFlow was collected in "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LXK1;->g:LHG;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ",\n\t\tbut emission happened in "

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    check-cast v1, LFV;

    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LFV;->b:Ljava/lang/Throwable;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", but then emission attempt of value \'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    iput-object p1, p0, LXK1;->j:LyF;

    sget-object p1, LZK1;->a:LHe0;

    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"

    iget-object v1, p0, LXK1;->f:LA90;

    invoke-static {v1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v1, p2, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    const/4 p2, 0x0

    iput-object p2, p0, LXK1;->j:LyF;

    :cond_3
    return-object p1
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 1

    :try_start_0
    invoke-virtual {p0, p2, p1}, LXK1;->d(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_0
    move-exception p1

    new-instance v0, LFV;

    invoke-interface {p2}, LyF;->getContext()LHG;

    move-result-object p2

    invoke-direct {v0, p2, p1}, LFV;-><init>(LHG;Ljava/lang/Throwable;)V

    iput-object v0, p0, LXK1;->i:LHG;

    throw p1
.end method

.method public final getCallerFrame()LUG;
    .locals 2

    iget-object v0, p0, LXK1;->j:LyF;

    instance-of v1, v0, LUG;

    if-eqz v1, :cond_0

    check-cast v0, LUG;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, LXK1;->i:LHG;

    if-nez v0, :cond_0

    sget-object v0, Lp00;->a:Lp00;

    :cond_0
    return-object v0
.end method

.method public final getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, LFV;

    invoke-virtual {p0}, LXK1;->getContext()LHG;

    move-result-object v2

    invoke-direct {v1, v2, v0}, LFV;-><init>(LHG;Ljava/lang/Throwable;)V

    iput-object v1, p0, LXK1;->i:LHG;

    :cond_0
    iget-object v0, p0, LXK1;->j:LyF;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
