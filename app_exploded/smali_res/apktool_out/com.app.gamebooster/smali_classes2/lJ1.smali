.class public final LlJ1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroidx/compose/material/ripple/RippleNode;


# direct methods
.method public constructor <init>(Landroidx/compose/material/ripple/RippleNode;LyF;)V
    .locals 0

    iput-object p1, p0, LlJ1;->h:Landroidx/compose/material/ripple/RippleNode;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LlJ1;

    iget-object v1, p0, LlJ1;->h:Landroidx/compose/material/ripple/RippleNode;

    invoke-direct {v0, v1, p2}, LlJ1;-><init>(Landroidx/compose/material/ripple/RippleNode;LyF;)V

    iput-object p1, v0, LlJ1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LlJ1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LlJ1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LlJ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LlJ1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LlJ1;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, LlJ1;->h:Landroidx/compose/material/ripple/RippleNode;

    iget-object v3, v1, Landroidx/compose/material/ripple/RippleNode;->a:LSx0;

    check-cast v3, Lt31;

    iget-object v3, v3, Lt31;->a:LpT1;

    new-instance v4, LQ90;

    const/16 v5, 0x8

    invoke-direct {v4, v5, v1, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LlJ1;->f:I

    invoke-virtual {v3, v4, p0}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
