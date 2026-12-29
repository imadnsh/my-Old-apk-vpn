.class public Lgl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVO1;


# instance fields
.field public final synthetic a:I

.field public final b:J

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(J)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lgl;->a:I

    const-wide/16 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v1}, Lgl;-><init>(JJ)V

    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lgl;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lgl;->b:J

    .line 5
    new-instance p1, LUO1;

    const-wide/16 v0, 0x0

    cmp-long p2, p3, v0

    if-nez p2, :cond_0

    .line 6
    sget-object p2, LXO1;->c:LXO1;

    goto :goto_0

    :cond_0
    new-instance p2, LXO1;

    invoke-direct {p2, v0, v1, p3, p4}, LXO1;-><init>(JJ)V

    .line 7
    :goto_0
    invoke-direct {p1, p2, p2}, LUO1;-><init>(LXO1;LXO1;)V

    .line 8
    iput-object p1, p0, Lgl;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p4, p0, Lgl;->a:I

    iput-object p1, p0, Lgl;->c:Ljava/lang/Object;

    iput-wide p2, p0, Lgl;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final d(J)LUO1;
    .locals 18

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    iget v3, v0, Lgl;->a:I

    packed-switch v3, :pswitch_data_0

    iget-object v1, v0, Lgl;->c:Ljava/lang/Object;

    check-cast v1, LUO1;

    return-object v1

    :pswitch_0
    iget-object v3, v0, Lgl;->c:Ljava/lang/Object;

    check-cast v3, LH80;

    iget-object v4, v3, LH80;->k:LQz0;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v3, LH80;->k:LQz0;

    iget-object v5, v4, LQz0;->a:Ljava/lang/Object;

    check-cast v5, [J

    iget-object v4, v4, LQz0;->b:Ljava/lang/Object;

    check-cast v4, [J

    iget v6, v3, LH80;->e:I

    int-to-long v6, v6

    mul-long/2addr v6, v1

    const-wide/32 v8, 0xf4240

    div-long v10, v6, v8

    iget-wide v6, v3, LH80;->j:J

    const-wide/16 v12, 0x1

    sub-long v14, v6, v12

    const-wide/16 v12, 0x0

    invoke-static/range {v10 .. v15}, Landroidx/media3/common/util/Util;->constrainValue(JJJ)J

    move-result-wide v6

    const/4 v10, 0x0

    const/4 v11, 0x1

    invoke-static {v5, v6, v7, v11, v10}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v6

    const/4 v7, -0x1

    if-ne v6, v7, :cond_0

    move-wide v14, v12

    goto :goto_0

    :cond_0
    aget-wide v14, v5, v6

    :goto_0
    if-ne v6, v7, :cond_1

    goto :goto_1

    :cond_1
    aget-wide v12, v4, v6

    :goto_1
    mul-long/2addr v14, v8

    iget v3, v3, LH80;->e:I

    move-wide/from16 v16, v8

    int-to-long v8, v3

    div-long/2addr v14, v8

    iget-wide v7, v0, Lgl;->b:J

    add-long/2addr v12, v7

    new-instance v9, LXO1;

    invoke-direct {v9, v14, v15, v12, v13}, LXO1;-><init>(JJ)V

    cmp-long v1, v14, v1

    if-eqz v1, :cond_3

    array-length v1, v5

    sub-int/2addr v1, v11

    if-ne v6, v1, :cond_2

    goto :goto_2

    :cond_2
    add-int/2addr v6, v11

    aget-wide v1, v5, v6

    aget-wide v5, v4, v6

    mul-long v1, v1, v16

    int-to-long v3, v3

    div-long/2addr v1, v3

    add-long/2addr v7, v5

    new-instance v3, LXO1;

    invoke-direct {v3, v1, v2, v7, v8}, LXO1;-><init>(JJ)V

    new-instance v1, LUO1;

    invoke-direct {v1, v9, v3}, LUO1;-><init>(LXO1;LXO1;)V

    goto :goto_3

    :cond_3
    :goto_2
    new-instance v1, LUO1;

    invoke-direct {v1, v9, v9}, LUO1;-><init>(LXO1;LXO1;)V

    :goto_3
    return-object v1

    :pswitch_1
    iget-object v3, v0, Lgl;->c:Ljava/lang/Object;

    check-cast v3, Lhl;

    iget-object v4, v3, Lhl;->i:[LBw;

    const/4 v5, 0x0

    aget-object v4, v4, v5

    invoke-virtual {v4, v1, v2}, LBw;->b(J)LUO1;

    move-result-object v4

    const/4 v5, 0x1

    :goto_4
    iget-object v6, v3, Lhl;->i:[LBw;

    array-length v7, v6

    if-ge v5, v7, :cond_5

    aget-object v6, v6, v5

    invoke-virtual {v6, v1, v2}, LBw;->b(J)LUO1;

    move-result-object v6

    iget-object v7, v6, LUO1;->a:LXO1;

    iget-wide v7, v7, LXO1;->b:J

    iget-object v9, v4, LUO1;->a:LXO1;

    iget-wide v9, v9, LXO1;->b:J

    cmp-long v7, v7, v9

    if-gez v7, :cond_4

    move-object v4, v6

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_5
    return-object v4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g()Z
    .locals 1

    iget v0, p0, Lgl;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x1

    return v0

    :pswitch_1
    const/4 v0, 0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final k()J
    .locals 2

    iget v0, p0, Lgl;->a:I

    packed-switch v0, :pswitch_data_0

    iget-wide v0, p0, Lgl;->b:J

    return-wide v0

    :pswitch_0
    iget-object v0, p0, Lgl;->c:Ljava/lang/Object;

    check-cast v0, LH80;

    invoke-virtual {v0}, LH80;->b()J

    move-result-wide v0

    return-wide v0

    :pswitch_1
    iget-wide v0, p0, Lgl;->b:J

    return-wide v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
