.class public final Lgc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Leo1;II)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lgc;->i:I

    .line 1
    iput p2, p0, Lgc;->j:I

    iput-object p1, p0, Lgc;->l:Ljava/lang/Object;

    iput p3, p0, Lgc;->k:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>([Leo1;Lhc;II)V
    .locals 0

    const/4 p2, 0x0

    iput p2, p0, Lgc;->i:I

    .line 2
    iput-object p1, p0, Lgc;->l:Ljava/lang/Object;

    iput p3, p0, Lgc;->j:I

    iput p4, p0, Lgc;->k:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    iget v1, v0, Lgc;->i:I

    sget-object v2, LTi2;->a:LTi2;

    iget v3, v0, Lgc;->k:I

    const/high16 v4, 0x40000000    # 2.0f

    iget-object v5, v0, Lgc;->l:Ljava/lang/Object;

    iget v6, v0, Lgc;->j:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ldo1;

    check-cast v5, Leo1;

    iget v7, v5, Leo1;->a:I

    sub-int/2addr v6, v7

    int-to-float v6, v6

    div-float/2addr v6, v4

    invoke-static {v6}, Lfk0;->l0(F)I

    move-result v6

    iget v7, v5, Leo1;->b:I

    sub-int/2addr v3, v7

    int-to-float v3, v3

    div-float/2addr v3, v4

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v3

    invoke-static {v1, v5, v6, v3}, Ldo1;->m(Ldo1;Leo1;II)V

    return-object v2

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Ldo1;

    check-cast v5, [Leo1;

    array-length v7, v5

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v7, :cond_1

    aget-object v9, v5, v8

    if-eqz v9, :cond_0

    iget v10, v9, Leo1;->a:I

    iget v11, v9, Leo1;->b:I

    int-to-long v12, v10

    const/16 v10, 0x20

    shl-long/2addr v12, v10

    int-to-long v14, v11

    const-wide v16, 0xffffffffL

    and-long v14, v14, v16

    or-long v11, v12, v14

    int-to-long v13, v6

    shl-long/2addr v13, v10

    move v15, v4

    move-object/from16 p1, v5

    int-to-long v4, v3

    and-long v4, v4, v16

    or-long/2addr v4, v13

    sget-object v13, LbJ0;->a:LbJ0;

    shr-long v13, v4, v10

    long-to-int v13, v13

    move v14, v10

    move-wide/from16 v18, v11

    shr-long v10, v18, v14

    long-to-int v10, v10

    sub-int/2addr v13, v10

    int-to-float v10, v13

    div-float/2addr v10, v15

    and-long v4, v4, v16

    long-to-int v4, v4

    and-long v11, v18, v16

    long-to-int v5, v11

    sub-int/2addr v4, v5

    int-to-float v4, v4

    div-float/2addr v4, v15

    sget-object v5, LbJ0;->a:LbJ0;

    const/4 v5, 0x1

    int-to-float v5, v5

    const/high16 v11, -0x40800000    # -1.0f

    add-float v12, v5, v11

    mul-float/2addr v12, v10

    add-float/2addr v5, v11

    mul-float/2addr v5, v4

    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    move-result v4

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    int-to-long v10, v4

    shl-long/2addr v10, v14

    int-to-long v4, v5

    and-long v4, v4, v16

    or-long/2addr v4, v10

    shr-long v10, v4, v14

    long-to-int v10, v10

    and-long v4, v4, v16

    long-to-int v4, v4

    invoke-static {v1, v9, v10, v4}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_1

    :cond_0
    move v15, v4

    move-object/from16 p1, v5

    :goto_1
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v5, p1

    move v4, v15

    goto :goto_0

    :cond_1
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
