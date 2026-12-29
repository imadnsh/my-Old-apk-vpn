.class public final Lma0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ly90;

.field public final synthetic i:Lb2;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ly90;LS31;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, Lma0;->h:Ly90;

    check-cast p2, Lb2;

    iput-object p2, p0, Lma0;->i:Lb2;

    iput-object p3, p0, Lma0;->j:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, Lma0;

    iget-object v1, p0, Lma0;->i:Lb2;

    iget-object v2, p0, Lma0;->j:Ljava/lang/Object;

    iget-object v3, p0, Lma0;->h:Ly90;

    invoke-direct {v0, v3, v1, v2, p2}, Lma0;-><init>(Ly90;LS31;Ljava/lang/Object;LyF;)V

    iput-object p1, v0, Lma0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LET1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lma0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lma0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lma0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lma0;->f:I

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

    iget-object p1, p0, Lma0;->g:Ljava/lang/Object;

    check-cast p1, LET1;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    iget-object v1, p0, Lma0;->i:Lb2;

    if-eqz p1, :cond_4

    if-eq p1, v2, :cond_5

    const/4 v0, 0x2

    if-ne p1, v0, :cond_3

    sget-object p1, LU51;->e:LpV;

    iget-object v0, p0, Lma0;->j:Ljava/lang/Object;

    if-ne v0, p1, :cond_2

    invoke-interface {v1}, LS31;->c()V

    goto :goto_0

    :cond_2
    invoke-interface {v1, v0}, LS31;->b(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    iput v2, p0, Lma0;->f:I

    iget-object p1, p0, Lma0;->h:Ly90;

    invoke-interface {p1, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
