.class public final LCi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Ljh2;

.field public final c:Lkotlin/jvm/functions/Function1;

.field public final d:LOl1;

.field public e:Z


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/Object;Ljh2;LHS;Lkotlin/jvm/functions/Function1;LB9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCi;->a:Ljava/util/List;

    iput-object p3, p0, LCi;->b:Ljh2;

    iput-object p5, p0, LCi;->c:Lkotlin/jvm/functions/Function1;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LCi;->d:LOl1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LCi;->e:Z

    return-void
.end method


# virtual methods
.method public final b(LAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p1, LBi;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LBi;

    iget v1, v0, LBi;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LBi;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LBi;

    invoke-direct {v0, p0, p1}, LBi;-><init>(LCi;LAF;)V

    :goto_0
    iget-object p1, v0, LBi;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LBi;->l:I

    sget-object v3, LTi2;->a:LTi2;

    iget-object v4, p0, LCi;->c:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, LCi;->d:LOl1;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_5

    const/4 v8, 0x2

    if-eq v2, v6, :cond_2

    if-ne v2, v8, :cond_1

    iget v1, v0, LBi;->i:I

    iget v2, v0, LBi;->h:I

    iget-object v8, v0, LBi;->f:Ljava/util/List;

    check-cast v8, Ljava/util/List;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget v2, v0, LBi;->i:I

    iget v9, v0, LBi;->h:I

    iget-object v10, v0, LBi;->g:LX7;

    iget-object v11, v0, LBi;->f:Ljava/util/List;

    check-cast v11, Ljava/util/List;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p1, :cond_3

    iget-object v1, p0, LCi;->b:Ljh2;

    iget v2, v1, Ljh2;->d:I

    iget-object v6, v1, Ljh2;->b:Loc0;

    iget v1, v1, Ljh2;->c:I

    invoke-static {v2, p1, v10, v6, v1}, LpY0;->J(ILjava/lang/Object;LX7;Loc0;I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v5, p1}, LOl1;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->C(LHG;)Z

    move-result p1

    iput-boolean v7, p0, LCi;->e:Z

    new-instance v0, Llh2;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Llh2;-><init>(Ljava/lang/Object;Z)V

    :goto_1
    invoke-interface {v4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3

    :cond_3
    :try_start_2
    move-object p1, v11

    check-cast p1, Ljava/util/List;

    iput-object p1, v0, LBi;->f:Ljava/util/List;

    const/4 p1, 0x0

    iput-object p1, v0, LBi;->g:LX7;

    iput v9, v0, LBi;->h:I

    iput v2, v0, LBi;->i:I

    iput v8, v0, LBi;->l:I

    invoke-static {v0}, Lap2;->c(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move v1, v2

    move v2, v9

    move-object v8, v11

    goto :goto_3

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_3
    iget-object p1, p0, LCi;->a:Ljava/util/List;

    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move-object v8, p1

    move v2, v7

    :goto_2
    if-ge v2, v1, :cond_6

    invoke-interface {v8, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LX7;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_3
    add-int/2addr v2, v6

    goto :goto_2

    :cond_6
    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->C(LHG;)Z

    move-result p1

    iput-boolean v7, p0, LCi;->e:Z

    new-instance v0, Llh2;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Llh2;-><init>(Ljava/lang/Object;Z)V

    goto :goto_1

    :goto_4
    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object v0

    invoke-static {v0}, Luh0;->C(LHG;)Z

    move-result v0

    iput-boolean v7, p0, LCi;->e:Z

    new-instance v1, Llh2;

    invoke-virtual {v5}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Llh2;-><init>(Ljava/lang/Object;Z)V

    invoke-interface {v4, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    throw p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LCi;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
