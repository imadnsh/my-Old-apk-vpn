.class public final LeT0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LeT0$a;
    }
.end annotation


# instance fields
.field public final a:LLq0;

.field public final b:LRk2;

.field public final c:LYn0;

.field public final d:LoD;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LLq0;LRk2;LYn0;LoD;LQD0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "identityModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userSwitcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "operationRepo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModel"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "jwtTokenStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p5, "lock"

    invoke-static {p6, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LeT0;->a:LLq0;

    iput-object p2, p0, LeT0;->b:LRk2;

    iput-object p3, p0, LeT0;->c:LYn0;

    iput-object p4, p0, LeT0;->d:LoD;

    iput-object p6, p0, LeT0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LeT0$a;LAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, LfT0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LfT0;

    iget v1, v0, LfT0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LfT0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LfT0;

    invoke-direct {v0, p0, p2}, LfT0;-><init>(LeT0;LyF;)V

    :goto_0
    iget-object p2, v0, LfT0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LfT0;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v6, LoT0;

    iget-object p2, p1, LeT0$a;->a:Ljava/lang/String;

    iget-object v2, p1, LeT0$a;->b:Ljava/lang/String;

    iget-object v5, p1, LeT0$a;->c:Ljava/lang/String;

    iget-object p1, p1, LeT0$a;->d:Ljava/lang/String;

    invoke-direct {v6, p2, v2, v5, p1}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput v4, v0, LfT0;->h:I

    iget-object p1, p0, LeT0;->c:LYn0;

    move-object v5, p1

    check-cast v5, LVf1;

    invoke-virtual {v5, v6}, LVf1;->j(LSf1;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_1
    move-object p2, p1

    goto :goto_2

    :cond_3
    sget-object p1, LfS0;->DEBUG:LfS0;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "OperationRepo.enqueueAndWait(operation: "

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", force: false)"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "toString(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, p1}, LQ01;->z(Ljava/lang/String;)V

    new-instance v7, LUq2;

    invoke-direct {v7}, LUq2;-><init>()V

    iget-object p1, v5, LVf1;->f:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LSG;

    new-instance v4, Lag1;

    const/4 v9, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v4 .. v9}, Lag1;-><init>(LVf1;LSf1;LUq2;ZLyF;)V

    const/4 p2, 0x3

    invoke-static {p1, v3, v3, v4, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    iget-object p1, v7, LUq2;->a:Ljr;

    invoke-virtual {p1, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_1

    :goto_2
    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_5

    const-string p1, "Could not login user"

    invoke-static {p1, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
