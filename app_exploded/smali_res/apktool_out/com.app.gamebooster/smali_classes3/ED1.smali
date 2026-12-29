.class public final synthetic LED1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Landroid/graphics/Bitmap;

.field public final synthetic d:LNs2;


# direct methods
.method public synthetic constructor <init>(FLandroid/graphics/Bitmap;LNs2;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LED1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LED1;->b:F

    iput-object p2, p0, LED1;->c:Landroid/graphics/Bitmap;

    iput-object p3, p0, LED1;->d:LNs2;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/graphics/Bitmap;FLNs2;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LED1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LED1;->c:Landroid/graphics/Bitmap;

    iput p2, p0, LED1;->b:F

    iput-object p3, p0, LED1;->d:LNs2;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    iget v1, v0, LED1;->a:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eq v3, v4, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    and-int/2addr v2, v5

    move-object v7, v1

    check-cast v7, LfC;

    invoke-virtual {v7, v2, v3}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_1

    iget v1, v0, LED1;->b:F

    invoke-static {v1}, LsC2;->U(F)Lfh0;

    move-result-object v2

    new-instance v3, LCa;

    const v4, 0x7f080297

    invoke-direct {v3, v4}, LCa;-><init>(I)V

    invoke-static {v2, v3}, LH02;->h(Lfh0;LCa;)Lfh0;

    move-result-object v4

    new-instance v2, LED1;

    iget-object v3, v0, LED1;->c:Landroid/graphics/Bitmap;

    iget-object v5, v0, LED1;->d:LNs2;

    invoke-direct {v2, v3, v1, v5}, LED1;-><init>(Landroid/graphics/Bitmap;FLNs2;)V

    const v1, 0x2d112fd

    invoke-static {v1, v2, v7}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v6

    const/16 v8, 0x180

    const/4 v9, 0x0

    sget-object v5, Lo7;->f:Lo7;

    invoke-static/range {v4 .. v9}, LHP;->a(Lfh0;Lo7;LwB;LXB;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {v7}, LfC;->R()V

    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x2

    if-eq v3, v6, :cond_2

    move v3, v4

    goto :goto_2

    :cond_2
    move v3, v5

    :goto_2
    and-int/2addr v2, v4

    move-object v11, v1

    check-cast v11, LfC;

    invoke-virtual {v11, v2, v3}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, v0, LED1;->c:Landroid/graphics/Bitmap;

    iget v2, v0, LED1;->b:F

    if-eqz v1, :cond_3

    const v3, -0x37ce9ddb

    invoke-virtual {v11, v3}, LfC;->Y(I)V

    new-instance v7, LBo;

    invoke-direct {v7, v1}, LBo;-><init>(Landroid/graphics/Bitmap;)V

    invoke-static {v2}, LsC2;->U(F)Lfh0;

    move-result-object v1

    int-to-float v3, v6

    div-float/2addr v2, v3

    invoke-static {v1, v2}, Lbv2;->p(Lfh0;F)Lfh0;

    move-result-object v8

    const/16 v12, 0x30

    const/16 v13, 0x10

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v13}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto :goto_3

    :cond_3
    const v1, -0x37c9a84f

    invoke-virtual {v11, v1}, LfC;->Y(I)V

    iget-object v1, v0, LED1;->d:LNs2;

    iget-object v1, v1, LNs2;->b:Ljava/lang/String;

    invoke-static {v6, v1}, Lx12;->k1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    const-string v1, "toUpperCase(...)"

    invoke-static {v7, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v9, LE92;

    sget-object v13, LLD1;->a:Lu80;

    const v1, 0x3eae147b    # 0.34f

    mul-float/2addr v2, v1

    const-wide v3, 0x100000000L

    invoke-static {v2, v3, v4}, LyB2;->Q(FJ)J

    move-result-wide v1

    new-instance v14, LM92;

    invoke-direct {v14, v1, v2}, LM92;-><init>(J)V

    new-instance v15, Lnc0;

    const/16 v1, 0x2bc

    invoke-direct {v15, v1}, Lnc0;-><init>(I)V

    const/16 v16, 0x0

    const/16 v17, 0x78

    move-object v12, v9

    invoke-direct/range {v12 .. v17}, LE92;-><init>(LIz;LM92;Lnc0;LI62;I)V

    const/4 v12, 0x0

    const/16 v13, 0xa

    const/4 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v13}, LGa2;->e(Ljava/lang/String;Lfh0;LE92;ILXB;II)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto :goto_3

    :cond_4
    invoke-virtual {v11}, LfC;->R()V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
