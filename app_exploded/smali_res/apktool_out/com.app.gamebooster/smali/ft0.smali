.class public final Lft0;
.super Llt0;
.source "SourceFile"


# instance fields
.field public final b:Lbn0;


# direct methods
.method public constructor <init>(Lbn0;)V
    .locals 1

    const-string v0, "_locationManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Llt0;-><init>()V

    iput-object p1, p0, Lft0;->b:Lbn0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    const-string v0, "location"

    return-object v0
.end method

.method public final b(LAF;)Ljava/lang/Enum;
    .locals 4

    instance-of v0, p1, Let0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Let0;

    iget v1, v0, Let0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Let0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Let0;

    invoke-direct {v0, p0, p1}, Let0;-><init>(Lft0;LyF;)V

    :goto_0
    iget-object p1, v0, Let0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Let0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, v0, Let0;->h:I

    iget-object p1, p0, Lft0;->b:Lbn0;

    invoke-interface {p1, v0}, Lbn0;->b(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-ne p1, v3, :cond_4

    sget-object p1, Llt0$a;->PERMISSION_GRANTED:Llt0$a;

    return-object p1

    :cond_4
    if-nez p1, :cond_5

    sget-object p1, Llt0$a;->PERMISSION_DENIED:Llt0$a;

    return-object p1

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
