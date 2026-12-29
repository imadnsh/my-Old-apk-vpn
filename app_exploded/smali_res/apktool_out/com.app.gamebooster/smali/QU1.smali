.class public final LQU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN3;
.implements Lpm2;
.implements LHx2;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LIu1;)V
    .locals 6

    const-string v0, "typeTable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iget-object v0, p1, LIu1;->c:Ljava/util/List;

    .line 4
    iget v1, p1, LIu1;->b:I

    const/4 v2, 0x1

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_4

    .line 5
    iget p1, p1, LIu1;->d:I

    .line 6
    const-string v1, "getTypeList(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v5, v3, 0x1

    if-ltz v3, :cond_2

    .line 9
    check-cast v4, LCu1;

    if-lt v3, p1, :cond_1

    .line 10
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {v4}, LCu1;->p(LCu1;)LBu1;

    move-result-object v3

    .line 12
    iget v4, v3, LBu1;->d:I

    or-int/lit8 v4, v4, 0x2

    iput v4, v3, LBu1;->d:I

    .line 13
    iput-boolean v2, v3, LBu1;->f:Z

    .line 14
    invoke-virtual {v3}, LBu1;->e()LCu1;

    move-result-object v4

    .line 15
    invoke-virtual {v4}, LCu1;->isInitialized()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_1

    .line 16
    :cond_0
    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {p1}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    .line 17
    throw p1

    .line 18
    :cond_1
    :goto_1
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v3, v5

    goto :goto_0

    :cond_2
    invoke-static {}, LUv2;->p0()V

    const/4 p1, 0x0

    throw p1

    :cond_3
    move-object v0, v1

    .line 19
    :cond_4
    const-string p1, "run(...)"

    invoke-static {v0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LQU1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/app/gamebooster/MainActivity;)V
    .locals 2

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, LtY1;

    .line 22
    invoke-direct {v0, p1}, LhJ1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LhJ1;

    invoke-direct {v0, p1}, LhJ1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    .line 24
    :goto_0
    invoke-virtual {v0}, LhJ1;->d()V

    iput-object v0, p0, LQU1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQU1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .line 2
    const-string p1, "AkamaiTest::UDP test finished!"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, LQU1;->a:Ljava/lang/Object;

    check-cast p1, Lig;

    .line 4
    iget-object v0, p1, Lig;->c:Ljava/lang/Object;

    check-cast v0, LQy2;

    .line 5
    invoke-static {p1, v0}, Lig;->a(Lig;LKx2;)V

    return-void
.end method

.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public b(Lpd;Lpd;Lpd;)J
    .locals 1

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {v0, p1, p2, p3}, LRQ1;->b(Lpd;Lpd;Lpd;)J

    move-result-wide p1

    return-wide p1
.end method

.method public c(Landroid/view/View;)Lorg/json/JSONObject;
    .locals 4

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, [I

    const/4 v1, 0x0

    if-nez p1, :cond_0

    invoke-static {v1, v1, v1, v1}, LWx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    aget p1, v0, v1

    const/4 v1, 0x1

    aget v0, v0, v1

    invoke-static {p1, v0, v2, v3}, LWx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method

.method public d(I)LCu1;
    .locals 1

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LCu1;

    return-object p1
.end method

.method public l(Lpd;Lpd;Lpd;)Lpd;
    .locals 1

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    invoke-virtual {v0, p1, p2, p3}, LRQ1;->l(Lpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public q(JLpd;Lpd;Lpd;)Lpd;
    .locals 7

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LRQ1;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, LRQ1;->q(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method

.method public t(JLpd;Lpd;Lpd;)Lpd;
    .locals 7

    iget-object v0, p0, LQU1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LRQ1;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, LRQ1;->t(JLpd;Lpd;Lpd;)Lpd;

    move-result-object p1

    return-object p1
.end method
