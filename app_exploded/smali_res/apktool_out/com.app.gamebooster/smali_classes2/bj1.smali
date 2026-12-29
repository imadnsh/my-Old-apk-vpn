.class public final Lbj1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f:Ljj1;

.field public final synthetic g:Landroid/content/Context;


# direct methods
.method public constructor <init>(LyF;Ljj1;Landroid/content/Context;)V
    .locals 0

    iput-object p2, p0, Lbj1;->f:Ljj1;

    iput-object p3, p0, Lbj1;->g:Landroid/content/Context;

    const/4 p2, 0x1

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Lbj1;

    iget-object v1, p0, Lbj1;->f:Ljj1;

    iget-object v2, p0, Lbj1;->g:Landroid/content/Context;

    invoke-direct {v0, p1, v1, v2}, Lbj1;-><init>(LyF;Ljj1;Landroid/content/Context;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lbj1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lbj1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lbj1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, Lbj1;->f:Ljj1;

    iget-object v2, v1, Ljj1;->k:LRh;

    iget-object v1, v1, Ljj1;->b:Lg02;

    invoke-virtual {v1}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXh1;

    iget-object v3, v1, LXh1;->j:LwD;

    iget-object v3, v3, LwD;->b:Lq81;

    sget-object v4, Lq81;->a:Lq81;

    const/4 v5, 0x6

    const v6, 0x7f13013c

    const-string v7, "context"

    iget-object v8, v0, Lbj1;->g:Landroid/content/Context;

    if-ne v3, v4, :cond_1

    sget-object v1, LvD;->a:LvD;

    iget v3, v2, LRh;->c:I

    if-ne v3, v5, :cond_0

    invoke-virtual {v2}, LRh;->removeFirst()Ljava/lang/Object;

    :cond_0
    invoke-virtual {v2, v1}, LRh;->addLast(Ljava/lang/Object;)V

    invoke-static {v2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v15

    invoke-static {v8, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, Lvj1;

    const v1, 0x7f080186

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const v1, 0x7f0600ed

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v8, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    const/16 v17, 0xc

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-object/from16 v16, v11

    invoke-direct/range {v9 .. v17}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v9

    :cond_1
    iget-object v1, v1, LXh1;->i:LXn1;

    iget v3, v1, LXn1;->a:I

    int-to-float v3, v3

    iget v1, v1, LXn1;->b:I

    int-to-float v1, v1

    invoke-static {v3, v1}, LpY0;->k(FF)LvD;

    move-result-object v1

    iget v3, v2, LRh;->c:I

    if-ne v3, v5, :cond_2

    invoke-virtual {v2}, LRh;->removeFirst()Ljava/lang/Object;

    :cond_2
    invoke-virtual {v2, v1}, LRh;->addLast(Ljava/lang/Object;)V

    invoke-static {v2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v15

    invoke-static {v8, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_7

    const/4 v2, 0x1

    if-eq v1, v2, :cond_6

    const/4 v2, 0x2

    if-eq v1, v2, :cond_5

    const/4 v2, 0x3

    if-eq v1, v2, :cond_4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_3

    const v6, 0x7f1300c6

    goto :goto_0

    :cond_3
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_4
    const v6, 0x7f130113

    goto :goto_0

    :cond_5
    const v6, 0x7f13020a

    goto :goto_0

    :cond_6
    const v6, 0x7f130056

    :cond_7
    :goto_0
    invoke-virtual {v8, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v14

    const v1, 0x7f1300ae

    invoke-virtual {v8, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v13

    new-instance v9, Lvj1;

    const v1, 0x7f080194

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    const v1, 0x7f0600ec

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    const/16 v17, 0x6

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v9 .. v17}, Lvj1;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;I)V

    return-object v9
.end method
