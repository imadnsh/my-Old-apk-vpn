.class public final LDJ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoX0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LoX0;

.field public final synthetic c:LHJ0;

.field public final synthetic d:I

.field public final synthetic e:LoX0;


# direct methods
.method public synthetic constructor <init>(LoX0;LHJ0;ILoX0;I)V
    .locals 0

    iput p5, p0, LDJ0;->a:I

    iput-object p2, p0, LDJ0;->c:LHJ0;

    iput p3, p0, LDJ0;->d:I

    iput-object p4, p0, LDJ0;->e:LoX0;

    iput-object p1, p0, LDJ0;->b:LoX0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1

    iget v0, p0, LDJ0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()V
    .locals 19

    move-object/from16 v0, p0

    iget v1, v0, LDJ0;->a:I

    packed-switch v1, :pswitch_data_0

    iget v1, v0, LDJ0;->d:I

    iget-object v2, v0, LDJ0;->c:LHJ0;

    iput v1, v2, LHJ0;->d:I

    iget-object v1, v0, LDJ0;->e:LoX0;

    invoke-interface {v1}, LoX0;->b()V

    iget-object v1, v2, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-nez v1, :cond_0

    iget v1, v2, LHJ0;->d:I

    invoke-virtual {v2, v1}, LHJ0;->g(I)V

    :cond_0
    return-void

    :pswitch_0
    iget v1, v0, LDJ0;->d:I

    iget-object v2, v0, LDJ0;->c:LHJ0;

    iput v1, v2, LHJ0;->e:I

    iget-object v1, v0, LDJ0;->e:LoX0;

    invoke-interface {v1}, LoX0;->b()V

    iget-object v1, v2, LHJ0;->m:LX31;

    iget-object v3, v2, LHJ0;->l:LO31;

    iget-object v4, v3, LO31;->a:[J

    array-length v5, v4

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_8

    const/4 v7, 0x0

    :goto_0
    aget-wide v8, v4, v7

    not-long v10, v8

    const/4 v12, 0x7

    shl-long/2addr v10, v12

    and-long/2addr v10, v8

    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v10, v12

    cmp-long v10, v10, v12

    if-eqz v10, :cond_7

    sub-int v10, v7, v5

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v11, 0x8

    rsub-int/lit8 v10, v10, 0x8

    const/4 v12, 0x0

    :goto_1
    if-ge v12, v10, :cond_6

    const-wide/16 v13, 0xff

    and-long/2addr v13, v8

    const-wide/16 v15, 0x80

    cmp-long v13, v13, v15

    if-gez v13, :cond_4

    shl-int/lit8 v13, v7, 0x3

    add-int/2addr v13, v12

    iget-object v14, v3, LO31;->b:[Ljava/lang/Object;

    aget-object v14, v14, v13

    iget-object v15, v3, LO31;->c:[Ljava/lang/Object;

    aget-object v15, v15, v13

    check-cast v15, LW12;

    invoke-virtual {v1, v14}, LX31;->j(Ljava/lang/Object;)I

    move-result v6

    move/from16 v17, v11

    if-ltz v6, :cond_1

    iget v11, v2, LHJ0;->e:I

    if-lt v6, v11, :cond_5

    :cond_1
    if-ltz v6, :cond_2

    sget-object v11, Lbv2;->j:Ljava/lang/Object;

    iget-object v0, v1, LX31;->a:[Ljava/lang/Object;

    aget-object v18, v0, v6

    aput-object v11, v0, v6

    :cond_2
    iget-object v0, v2, LHJ0;->j:LO31;

    invoke-virtual {v0, v14}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v15}, LW12;->dispose()V

    :cond_3
    invoke-virtual {v3, v13}, LO31;->l(I)Ljava/lang/Object;

    goto :goto_2

    :cond_4
    move/from16 v17, v11

    :cond_5
    :goto_2
    shr-long v8, v8, v17

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v0, p0

    move/from16 v11, v17

    goto :goto_1

    :cond_6
    move v0, v11

    if-ne v10, v0, :cond_8

    :cond_7
    if-eq v7, v5, :cond_8

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v0, p0

    goto :goto_0

    :cond_8
    iget v0, v2, LHJ0;->d:I

    invoke-virtual {v2, v0}, LHJ0;->g(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()Lkotlin/jvm/functions/Function1;
    .locals 1

    iget v0, p0, LDJ0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->c()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->c()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getHeight()I
    .locals 1

    iget v0, p0, LDJ0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->getHeight()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->getHeight()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getWidth()I
    .locals 1

    iget v0, p0, LDJ0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->getWidth()I

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LDJ0;->b:LoX0;

    invoke-interface {v0}, LoX0;->getWidth()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
