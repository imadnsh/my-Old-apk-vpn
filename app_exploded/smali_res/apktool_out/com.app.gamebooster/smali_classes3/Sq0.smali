.class public final LSq0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LKR1;


# direct methods
.method public constructor <init>(LKR1;LyF;)V
    .locals 0

    iput-object p1, p0, LSq0;->g:LKR1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LSq0;

    iget-object v0, p0, LSq0;->g:LKR1;

    invoke-direct {p1, v0, p2}, LSq0;-><init>(LKR1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LSq0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LSq0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LSq0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LSq0;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, p0, LSq0;->f:I

    iget-object p1, p0, LSq0;->g:LKR1;

    invoke-virtual {p1, p0}, LKR1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v2, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object v2
.end method
