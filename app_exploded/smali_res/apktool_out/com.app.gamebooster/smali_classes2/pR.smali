.class public final synthetic LpR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LpR;->a:I

    iput-object p3, p0, LpR;->c:Ljava/lang/Object;

    iput-object p4, p0, LpR;->d:Ljava/lang/Object;

    iput-object p5, p0, LpR;->e:Ljava/lang/Object;

    iput p1, p0, LpR;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>([Leo1;LjK1;I[I)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, LpR;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpR;->c:Ljava/lang/Object;

    iput-object p2, p0, LpR;->d:Ljava/lang/Object;

    iput p3, p0, LpR;->b:I

    iput-object p4, p0, LpR;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LpR;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LpR;->c:Ljava/lang/Object;

    check-cast v0, [Leo1;

    iget-object v1, p0, LpR;->d:Ljava/lang/Object;

    check-cast v1, LjK1;

    iget-object v2, p0, LpR;->e:Ljava/lang/Object;

    check-cast v2, [I

    check-cast p1, Ldo1;

    array-length v3, v0

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v4, v3, :cond_3

    aget-object v6, v0, v4

    add-int/lit8 v7, v5, 0x1

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6}, Leo1;->t()Ljava/lang/Object;

    move-result-object v8

    instance-of v9, v8, LeK1;

    const/4 v10, 0x0

    if-eqz v9, :cond_0

    check-cast v8, LeK1;

    goto :goto_1

    :cond_0
    move-object v8, v10

    :goto_1
    if-eqz v8, :cond_1

    iget-object v10, v8, LeK1;->c:LHP;

    :cond_1
    iget v8, p0, LpR;->b:I

    if-eqz v10, :cond_2

    iget v9, v6, Leo1;->b:I

    sget-object v11, LbJ0;->a:LbJ0;

    invoke-virtual {v10, v8, v9, v11}, LHP;->h(IILbJ0;)I

    move-result v8

    goto :goto_2

    :cond_2
    iget-object v9, v1, LjK1;->b:Ln7;

    iget v10, v6, Leo1;->b:I

    check-cast v9, LCn;

    invoke-virtual {v9, v10, v8}, LCn;->a(II)I

    move-result v8

    :goto_2
    aget v5, v2, v5

    invoke-static {p1, v6, v5, v8}, Ldo1;->m(Ldo1;Leo1;II)V

    add-int/lit8 v4, v4, 0x1

    move v5, v7

    goto :goto_0

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LpR;->c:Ljava/lang/Object;

    check-cast v0, Lbl0;

    iget-object v1, p0, LpR;->d:Ljava/lang/Object;

    check-cast v1, LpX0;

    iget-object v2, p0, LpR;->e:Ljava/lang/Object;

    check-cast v2, Leo1;

    move-object v3, p1

    check-cast v3, Ldo1;

    iget v4, v0, Lbl0;->b:I

    iget-object p1, v0, Lbl0;->a:Le82;

    iget-object v5, v0, Lbl0;->c:LMd2;

    iget-object v0, v0, Lbl0;->d:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf92;

    if-eqz v0, :cond_4

    iget-object v0, v0, Lf92;->a:Le92;

    :goto_3
    move-object v6, v0

    goto :goto_4

    :cond_4
    const/4 v0, 0x0

    goto :goto_3

    :goto_4
    invoke-interface {v1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v0

    sget-object v1, LbJ0;->b:LbJ0;

    const/4 v9, 0x0

    if-ne v0, v1, :cond_5

    const/4 v0, 0x1

    move v7, v0

    goto :goto_5

    :cond_5
    move v7, v9

    :goto_5
    iget v8, v2, Leo1;->a:I

    invoke-static/range {v3 .. v8}, LU51;->i(Ldo1;ILMd2;Le92;ZI)LiE1;

    move-result-object v0

    sget-object v1, LFg1;->b:LFg1;

    iget v4, v2, Leo1;->a:I

    iget v5, p0, LpR;->b:I

    invoke-virtual {p1, v1, v0, v5, v4}, Le82;->a(LFg1;LiE1;II)V

    iget-object p1, p1, Le82;->a:LKl1;

    invoke-virtual {p1}, LKl1;->h()F

    move-result p1

    neg-float p1, p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {v3, v2, p1, v9}, Ldo1;->q(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object v0, p0, LpR;->c:Ljava/lang/Object;

    check-cast v0, LrR;

    iget-object v1, p0, LpR;->d:Ljava/lang/Object;

    check-cast v1, LDx0;

    iget-object v2, p0, LpR;->e:Ljava/lang/Object;

    check-cast v2, LA31;

    if-eq p1, v0, :cond_8

    instance-of v0, p1, Lp02;

    if-eqz v0, :cond_7

    iget v0, v1, LDx0;->a:I

    iget v1, p0, LpR;->b:I

    sub-int/2addr v0, v1

    invoke-virtual {v2, p1}, LA31;->d(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_6

    iget-object v3, v2, LA31;->c:[I

    aget v1, v3, v1

    goto :goto_6

    :cond_6
    const v1, 0x7fffffff

    :goto_6
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v2, v0, p1}, LA31;->g(ILjava/lang/Object;)V

    :cond_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "A derived state calculation cannot read itself"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
