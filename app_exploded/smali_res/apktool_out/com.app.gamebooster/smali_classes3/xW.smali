.class public final LxW;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LzW;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LzW;JLyF;)V
    .locals 0

    iput-object p1, p0, LxW;->h:LzW;

    iput-wide p2, p0, LxW;->i:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LxW;

    iget-object v1, p0, LxW;->h:LzW;

    iget-wide v2, p0, LxW;->i:J

    invoke-direct {v0, v1, v2, v3, p2}, LxW;-><init>(LzW;JLyF;)V

    iput-object p1, v0, LxW;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LxW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LxW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LxW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LxW;->f:I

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

    iget-object p1, p0, LxW;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v1, p0, LxW;->h:LzW;

    iget-object v1, v1, LzW;->x:LHe0;

    new-instance v3, Lsd1;

    iget-wide v4, p0, LxW;->i:J

    invoke-direct {v3, v4, v5}, Lsd1;-><init>(J)V

    iput v2, p0, LxW;->f:I

    invoke-interface {v1, p1, v3, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
