.class public final synthetic LZh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p7, p0, LZh1;->a:I

    iput-object p1, p0, LZh1;->b:Ljava/lang/Object;

    iput-object p2, p0, LZh1;->c:Ljava/lang/Object;

    iput-object p3, p0, LZh1;->d:Ljava/lang/Object;

    iput-object p4, p0, LZh1;->e:Ljava/lang/Object;

    iput-object p5, p0, LZh1;->f:Ljava/lang/Object;

    iput-object p6, p0, LZh1;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    iget v0, p0, LZh1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZh1;->b:Ljava/lang/Object;

    check-cast v0, LpL1;

    iget-object v1, p0, LZh1;->c:Ljava/lang/Object;

    check-cast v1, LKL1;

    iget-object v2, p0, LZh1;->d:Ljava/lang/Object;

    check-cast v2, LtL1;

    iget-object v3, p0, LZh1;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, p0, LZh1;->g:Ljava/lang/Object;

    check-cast v4, [Ljava/lang/Object;

    iget-object v5, v0, LpL1;->b:LtL1;

    const/4 v6, 0x1

    if-eq v5, v2, :cond_0

    iput-object v2, v0, LpL1;->b:LtL1;

    move v2, v6

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iget-object v5, v0, LpL1;->c:Ljava/lang/String;

    invoke-static {v5, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    iput-object v3, v0, LpL1;->c:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move v6, v2

    :goto_1
    iput-object v1, v0, LpL1;->a:LKL1;

    iget-object v1, p0, LZh1;->f:Ljava/lang/Object;

    iput-object v1, v0, LpL1;->d:Ljava/lang/Object;

    iput-object v4, v0, LpL1;->e:[Ljava/lang/Object;

    iget-object v1, v0, LpL1;->f:LsL1;

    if-eqz v1, :cond_2

    if-eqz v6, :cond_2

    check-cast v1, LpI1;

    invoke-virtual {v1}, LpI1;->r()V

    const/4 v1, 0x0

    iput-object v1, v0, LpL1;->f:LsL1;

    invoke-virtual {v0}, LpL1;->a()V

    :cond_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LZh1;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function2;

    iget-object v1, p0, LZh1;->c:Ljava/lang/Object;

    check-cast v1, Lgz2;

    iget-object v2, p0, LZh1;->d:Ljava/lang/Object;

    check-cast v2, Lte0;

    iget-object v3, p0, LZh1;->e:Ljava/lang/Object;

    check-cast v3, LV31;

    iget-object v4, p0, LZh1;->f:Ljava/lang/Object;

    check-cast v4, LV31;

    iget-object v5, p0, LZh1;->g:Ljava/lang/Object;

    check-cast v5, LV31;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lf40;

    const/4 v7, -0x1

    if-nez v6, :cond_3

    move v6, v7

    goto :goto_2

    :cond_3
    sget-object v8, Lgi1;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v8, v6

    :goto_2
    if-eq v6, v7, :cond_6

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eq v6, v8, :cond_5

    const/4 v0, 0x2

    if-ne v6, v0, :cond_4

    new-instance v0, LHi1;

    const/4 v6, 0x0

    invoke-direct {v0, v6}, LHi1;-><init>(Z)V

    invoke-virtual {v1, v0}, Lgz2;->m(LRi1;)V

    sget-object v0, Lyi1;->a:Lyi1;

    invoke-virtual {v1, v0}, Lgz2;->m(LRi1;)V

    new-instance v0, LNi1;

    sget-object v8, LUq0;->b:LUq0;

    invoke-direct {v0, v8}, LNi1;-><init>(LUq0;)V

    invoke-virtual {v1, v0}, Lgz2;->m(LRi1;)V

    invoke-interface {v3, v7}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-static {v4, v6}, Ls81;->e(LV31;Z)V

    invoke-interface {v5, v7}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_3

    :cond_4
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_5
    invoke-static {v4, v8}, Ls81;->e(LV31;Z)V

    invoke-interface {v5, v7}, LV31;->setValue(Ljava/lang/Object;)V

    new-instance v1, LYh1;

    const/4 v2, 0x1

    invoke-direct {v1, v4, v3, v5, v2}, LYh1;-><init>(LV31;LV31;LV31;I)V

    new-instance v2, Lg40;

    const/4 v3, 0x1

    invoke-direct {v2, v4, v5, v3}, Lg40;-><init>(LV31;LV31;I)V

    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    :goto_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
