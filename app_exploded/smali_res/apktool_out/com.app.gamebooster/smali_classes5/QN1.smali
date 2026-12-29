.class public final LQN1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LlO1;

.field public final synthetic i:J

.field public final synthetic j:LVE1;


# direct methods
.method public constructor <init>(LlO1;JLVE1;LyF;)V
    .locals 0

    iput-object p1, p0, LQN1;->h:LlO1;

    iput-wide p2, p0, LQN1;->i:J

    iput-object p4, p0, LQN1;->j:LVE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LQN1;

    iget-wide v2, p0, LQN1;->i:J

    iget-object v4, p0, LQN1;->j:LVE1;

    iget-object v1, p0, LQN1;->h:LlO1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LQN1;-><init>(LlO1;JLVE1;LyF;)V

    iput-object p1, v0, LQN1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQN1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQN1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQN1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LQN1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LQN1;->g:Ljava/lang/Object;

    check-cast p1, LiO1;

    iget-wide v3, p0, LQN1;->i:J

    iget-object v1, p0, LQN1;->h:LlO1;

    invoke-virtual {v1, v3, v4}, LlO1;->g(J)F

    move-result v3

    new-instance v4, Lbb;

    const/4 v5, 0x4

    iget-object v6, p0, LQN1;->j:LVE1;

    invoke-direct {v4, v6, v1, p1, v5}, Lbb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LQN1;->f:I

    const/4 p1, 0x0

    const/16 v1, 0xc

    invoke-static {v3, p1, v4, p0, v1}, LeM;->g(FLid;Lkotlin/jvm/functions/Function2;LP32;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
