.class public final LKc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LA90;LHG;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LKc;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, LKc;->b:Ljava/lang/Object;

    .line 6
    invoke-static {p2}, LHP;->S(LHG;)Ljava/lang/Object;

    move-result-object p2

    iput-object p2, p0, LKc;->c:Ljava/lang/Object;

    .line 7
    new-instance p2, LLi2;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, LLi2;-><init>(LA90;LyF;)V

    iput-object p2, p0, LKc;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LTE1;LA90;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LKc;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKc;->b:Ljava/lang/Object;

    iput-object p2, p0, LKc;->c:Ljava/lang/Object;

    check-cast p3, LP32;

    iput-object p3, p0, LKc;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LKc;->a:I

    iput-object p1, p0, LKc;->b:Ljava/lang/Object;

    iput-object p2, p0, LKc;->c:Ljava/lang/Object;

    iput-object p3, p0, LKc;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljj1;Lnj1;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LKc;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LP32;

    iput-object p1, p0, LKc;->b:Ljava/lang/Object;

    iput-object p2, p0, LKc;->c:Ljava/lang/Object;

    iput-object p3, p0, LKc;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(LyF;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    instance-of v2, v1, Lej1;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Lej1;

    iget v3, v2, Lej1;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Lej1;->h:I

    goto :goto_0

    :cond_0
    new-instance v2, Lej1;

    invoke-direct {v2, v0, v1}, Lej1;-><init>(LKc;LyF;)V

    :goto_0
    iget-object v1, v2, Lej1;->f:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v2, Lej1;->h:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v1, v0, LKc;->b:Ljava/lang/Object;

    check-cast v1, LP32;

    iput v5, v2, Lej1;->h:I

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_3

    return-object v3

    :cond_3
    :goto_1
    move-object v7, v1

    check-cast v7, Lvj1;

    iget-object v1, v0, LKc;->c:Ljava/lang/Object;

    check-cast v1, Ljj1;

    iget-object v2, v1, Ljj1;->b:Lg02;

    iget-object v3, v0, LKc;->d:Ljava/lang/Object;

    check-cast v3, Lnj1;

    :goto_2
    invoke-virtual {v2}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LXh1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "state"

    invoke-static {v7, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    if-eqz v8, :cond_a

    if-eq v8, v5, :cond_9

    const/4 v9, 0x2

    if-eq v8, v9, :cond_8

    const/4 v9, 0x4

    if-eq v8, v9, :cond_7

    const/4 v9, 0x5

    if-eq v8, v9, :cond_6

    const/4 v9, 0x6

    if-eq v8, v9, :cond_5

    const/16 v9, 0x8

    if-eq v8, v9, :cond_4

    :goto_3
    move-object v9, v6

    move-object v8, v7

    goto/16 :goto_5

    :cond_4
    const/16 v23, 0x0

    const v24, 0x3fffb

    move-object v8, v7

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    move-object v8, v9

    :goto_4
    move-object v9, v6

    goto/16 :goto_5

    :cond_5
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3ffbf

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v13, v12

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    move-object v9, v6

    move-object v8, v13

    goto/16 :goto_5

    :cond_6
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3fffd

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    goto :goto_4

    :cond_7
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3ffdf

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    move-object v9, v6

    move-object v8, v12

    goto/16 :goto_5

    :cond_8
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3fffe

    move-object v9, v8

    const/4 v8, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    move-object v12, v11

    const/4 v11, 0x0

    move-object v13, v12

    const/4 v12, 0x0

    move-object v7, v13

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    goto/16 :goto_3

    :cond_9
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3ffef

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    move-object v9, v6

    move-object v8, v11

    goto :goto_5

    :cond_a
    move-object v8, v7

    const/16 v23, 0x0

    const v24, 0x3fff7

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v10, v9

    const/4 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v6 .. v24}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    move-object v8, v10

    goto/16 :goto_4

    :goto_5
    invoke-virtual {v1}, Ljj1;->d()Ljava/util/LinkedHashMap;

    move-result-object v20

    const/16 v26, 0x0

    const v27, 0x3f7ff

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-static/range {v9 .. v27}, LXh1;->a(LXh1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;Lvj1;ZLXn1;LwD;Ljava/util/LinkedHashMap;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;II)LXh1;

    move-result-object v6

    invoke-virtual {v2, v4, v6}, Lg02;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_b

    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :cond_b
    move-object v7, v8

    goto/16 :goto_2
.end method

.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LKc;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LKc;->b:Ljava/lang/Object;

    check-cast v0, LHG;

    iget-object v1, p0, LKc;->d:Ljava/lang/Object;

    check-cast v1, LLi2;

    iget-object v2, p0, LKc;->c:Ljava/lang/Object;

    invoke-static {v0, p1, v2, v1, p2}, Lth0;->d0(LHG;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, LTi2;

    invoke-virtual {p0, p2}, LKc;->a(LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_1
    instance-of v0, p2, Lra0;

    if-eqz v0, :cond_1

    move-object v0, p2

    check-cast v0, Lra0;

    iget v1, v0, Lra0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_1

    sub-int/2addr v1, v2

    iput v1, v0, Lra0;->j:I

    goto :goto_1

    :cond_1
    new-instance v0, Lra0;

    invoke-direct {v0, p0, p2}, Lra0;-><init>(LKc;LyF;)V

    :goto_1
    iget-object p2, v0, Lra0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lra0;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v4, :cond_3

    if-ne v2, v3, :cond_2

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    iget-object p1, v0, Lra0;->g:LYE1;

    iget-object v2, v0, Lra0;->f:LKc;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LKc;->b:Ljava/lang/Object;

    check-cast p2, LYE1;

    iget-object v2, p0, LKc;->c:Ljava/lang/Object;

    check-cast v2, LHe0;

    iget-object v5, p2, LYE1;->a:Ljava/lang/Object;

    iput-object p0, v0, Lra0;->f:LKc;

    iput-object p2, v0, Lra0;->g:LYE1;

    iput v4, v0, Lra0;->j:I

    invoke-interface {v2, v5, p1, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_4

    :cond_5
    move-object v2, p2

    move-object p2, p1

    move-object p1, v2

    move-object v2, p0

    :goto_2
    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    iget-object p1, v2, LKc;->d:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object p2, v2, LKc;->b:Ljava/lang/Object;

    check-cast p2, LYE1;

    iget-object p2, p2, LYE1;->a:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v0, Lra0;->f:LKc;

    iput-object v2, v0, Lra0;->g:LYE1;

    iput v3, v0, Lra0;->j:I

    invoke-interface {p1, p2, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_4

    :cond_6
    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    :goto_4
    return-object v1

    :pswitch_2
    iget-object v0, p0, LKc;->c:Ljava/lang/Object;

    check-cast v0, LA90;

    instance-of v1, p2, LU90;

    if-eqz v1, :cond_7

    move-object v1, p2

    check-cast v1, LU90;

    iget v2, v1, LU90;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_7

    sub-int/2addr v2, v3

    iput v2, v1, LU90;->h:I

    goto :goto_5

    :cond_7
    new-instance v1, LU90;

    invoke-direct {v1, p0, p2}, LU90;-><init>(LKc;LyF;)V

    :goto_5
    iget-object p2, v1, LU90;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LU90;->h:I

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v3, :cond_b

    if-eq v3, v6, :cond_8

    if-ne v3, v5, :cond_a

    :cond_8
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :cond_9
    move-object v2, v4

    goto :goto_6

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_b
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LKc;->b:Ljava/lang/Object;

    check-cast p2, LWE1;

    iget v3, p2, LWE1;->a:I

    add-int/2addr v3, v6

    iput v3, p2, LWE1;->a:I

    if-ge v3, v6, :cond_c

    iput v6, v1, LU90;->h:I

    invoke-interface {v0, p1, v1}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_9

    goto :goto_6

    :cond_c
    iput v5, v1, LU90;->h:I

    iget-object p2, p0, LKc;->d:Ljava/lang/Object;

    invoke-static {v0, p1, p2, v1}, LeM;->c(LA90;Ljava/lang/Object;Ljava/lang/Object;LAF;)V

    :goto_6
    return-object v2

    :pswitch_3
    instance-of v0, p2, LR90;

    if-eqz v0, :cond_d

    move-object v0, p2

    check-cast v0, LR90;

    iget v1, v0, LR90;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_d

    sub-int/2addr v1, v2

    iput v1, v0, LR90;->j:I

    goto :goto_7

    :cond_d
    new-instance v0, LR90;

    invoke-direct {v0, p0, p2}, LR90;-><init>(LKc;LyF;)V

    :goto_7
    iget-object p2, v0, LR90;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LR90;->j:I

    const/4 v3, 0x3

    const/4 v4, 0x2

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x1

    if-eqz v2, :cond_12

    if-eq v2, v6, :cond_e

    if-eq v2, v4, :cond_11

    if-ne v2, v3, :cond_10

    :cond_e
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :cond_f
    move-object v1, v5

    goto :goto_9

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    iget-object p1, v0, LR90;->g:Ljava/lang/Object;

    iget-object v2, v0, LR90;->f:LKc;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_8

    :cond_12
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p2, p0, LKc;->b:Ljava/lang/Object;

    check-cast p2, LTE1;

    iget-boolean p2, p2, LTE1;->a:Z

    if-eqz p2, :cond_13

    iget-object p2, p0, LKc;->c:Ljava/lang/Object;

    check-cast p2, LA90;

    iput v6, v0, LR90;->j:I

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_f

    goto :goto_9

    :cond_13
    iget-object p2, p0, LKc;->d:Ljava/lang/Object;

    check-cast p2, LP32;

    iput-object p0, v0, LR90;->f:LKc;

    iput-object p1, v0, LR90;->g:Ljava/lang/Object;

    iput v4, v0, LR90;->j:I

    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_14

    goto :goto_9

    :cond_14
    move-object v2, p0

    :goto_8
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_f

    iget-object p2, v2, LKc;->b:Ljava/lang/Object;

    check-cast p2, LTE1;

    iput-boolean v6, p2, LTE1;->a:Z

    iget-object p2, v2, LKc;->c:Ljava/lang/Object;

    check-cast p2, LA90;

    const/4 v2, 0x0

    iput-object v2, v0, LR90;->f:LKc;

    iput-object v2, v0, LR90;->g:Ljava/lang/Object;

    iput v3, v0, LR90;->j:I

    invoke-interface {p2, p1, v0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_f

    :goto_9
    return-object v1

    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object p2, p0, LKc;->c:Ljava/lang/Object;

    check-cast p2, Lde2;

    iget-object v0, p0, LKc;->b:Ljava/lang/Object;

    check-cast v0, Lts1;

    if-eqz p1, :cond_15

    iget-object p1, p0, LKc;->d:Ljava/lang/Object;

    check-cast p1, LV31;

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    invoke-virtual {p2}, Lde2;->c()Ljava/lang/Object;

    move-result-object v1

    iget-object p2, p2, Lde2;->d:LOl1;

    invoke-virtual {p2}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, v1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_a

    :cond_15
    const/4 p1, 0x0

    :goto_a
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, Lts1;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
