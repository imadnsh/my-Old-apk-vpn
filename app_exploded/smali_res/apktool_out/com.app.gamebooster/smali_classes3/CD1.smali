.class public final LCD1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LRo0;


# instance fields
.field public final a:Lnm0;

.field public final b:Lvn0;


# direct methods
.method public constructor <init>(Lnm0;Lvn0;)V
    .locals 1

    const-string v0, "_deviceService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_backend"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCD1;->a:Lnm0;

    iput-object p2, p0, LCD1;->b:Lvn0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p4, LBD1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, LBD1;

    iget v1, v0, LBD1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBD1;->h:I

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v0, LBD1;

    invoke-direct {v0, p0, p4}, LBD1;-><init>(LCD1;LyF;)V

    goto :goto_0

    :goto_1
    iget-object p4, v6, LBD1;->f:Ljava/lang/Object;

    sget-object v0, LTG;->a:LTG;

    iget v1, v6, LBD1;->h:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    :try_start_0
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p4, p0, LCD1;->a:Lnm0;

    check-cast p4, LgT;

    invoke-virtual {p4}, LgT;->a()Llm0;

    move-result-object v5

    :try_start_1
    iget-object p4, p0, LCD1;->b:Lvn0;

    iput v2, v6, LBD1;->h:I

    move-object v1, p4

    check-cast v1, LK91;

    move-object v2, p1

    move-object v4, p2

    move-object v3, p3

    invoke-virtual/range {v1 .. v6}, LK91;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_3

    return-object v0

    :goto_2
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Receive receipt failed with statusCode: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p3, p1, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " response: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lcom/onesignal/common/exceptions/BackendException;->b:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, p2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
