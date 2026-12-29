.class public final LcT;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/io/Serializable;

.field public e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;LDs1;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, LcT;->a:Z

    .line 10
    iput-object p2, p0, LcT;->b:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, LcT;->c:Ljava/lang/Object;

    .line 12
    iput-object p4, p0, LcT;->g:Ljava/lang/Object;

    .line 13
    iput-object p5, p0, LcT;->f:Ljava/lang/Object;

    .line 14
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1f

    if-lt p1, p2, :cond_0

    .line 15
    sget-object p1, LYI;->l:[B

    goto :goto_0

    :cond_0
    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    goto :goto_0

    .line 16
    :pswitch_0
    sget-object p1, LYI;->m:[B

    goto :goto_0

    .line 17
    :pswitch_1
    sget-object p1, LYI;->n:[B

    .line 18
    :goto_0
    iput-object p1, p0, LcT;->d:Ljava/io/Serializable;

    return-void

    :pswitch_data_0
    .packed-switch 0x1b
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(LlO1;LO5;LvB;LcR;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LcT;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LcT;->c:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, LcT;->d:Ljava/io/Serializable;

    .line 5
    iput-object p4, p0, LcT;->e:Ljava/lang/Object;

    const/4 p1, 0x0

    const/4 p2, 0x6

    const p3, 0x7fffffff

    .line 6
    invoke-static {p3, p2, p1}, Luh0;->a(IILcr;)Ljr;

    move-result-object p1

    iput-object p1, p0, LcT;->f:Ljava/lang/Object;

    .line 7
    new-instance p1, Lgz2;

    const/16 p2, 0x18

    const/4 p3, 0x0

    invoke-direct {p1, p2, p3}, Lgz2;-><init>(IB)V

    iput-object p1, p0, LcT;->h:Ljava/lang/Object;

    return-void
.end method

.method public static final a(LcT;LlO1;Li21;FFLAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v5, p0

    move-object/from16 v7, p1

    move-object/from16 v0, p2

    move-object/from16 v1, p5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v1, Ll21;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Ll21;

    iget v3, v2, Ll21;->k:I

    const/high16 v4, -0x80000000

    and-int v6, v3, v4

    if-eqz v6, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Ll21;->k:I

    :goto_0
    move-object v9, v2

    goto :goto_1

    :cond_0
    new-instance v2, Ll21;

    invoke-direct {v2, v5, v1}, Ll21;-><init>(LcT;LAF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v9, Ll21;->i:Ljava/lang/Object;

    sget-object v10, LTG;->a:LTG;

    iget v2, v9, Ll21;->k:I

    const/4 v11, 0x0

    sget-object v12, LTi2;->a:LTi2;

    const/4 v13, 0x2

    const/4 v14, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v14, :cond_2

    if-ne v2, v13, :cond_1

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v12

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v9, Ll21;->h:F

    iget-object v2, v9, Ll21;->g:LVE1;

    iget-object v3, v9, Ll21;->f:LlO1;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v0, v3, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {v5, v0}, LcT;->h(Li21;)V

    iget-object v0, v5, LcT;->f:Ljava/lang/Object;

    check-cast v0, Ljr;

    invoke-static {v0}, LcT;->g(Ljr;)Li21;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v5, v0}, LcT;->h(Li21;)V

    iget-object v1, v3, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Li21;

    invoke-virtual {v1, v0}, Li21;->a(Li21;)Li21;

    move-result-object v0

    iput-object v0, v3, LYE1;->a:Ljava/lang/Object;

    :cond_4
    new-instance v1, LVE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object v0, v3, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Li21;

    iget-wide v13, v0, Li21;->a:J

    invoke-virtual {v7, v13, v14}, LlO1;->e(J)J

    move-result-wide v13

    invoke-virtual {v7, v13, v14}, LlO1;->g(J)F

    move-result v0

    iput v0, v1, LVE1;->a:F

    invoke-static {v0}, Lh21;->a(F)Z

    move-result v0

    if-eqz v0, :cond_5

    goto/16 :goto_6

    :cond_5
    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x1e

    invoke-static {v11, v11, v0}, LLV1;->a(FFI)Ljd;

    move-result-object v0

    iput-object v0, v2, LYE1;->a:Ljava/lang/Object;

    new-instance v0, Lm21;

    const/4 v8, 0x0

    move/from16 v4, p3

    move/from16 v6, p4

    invoke-direct/range {v0 .. v8}, Lm21;-><init>(LVE1;LYE1;LYE1;FLcT;FLlO1;LyF;)V

    iput-object v7, v9, Ll21;->f:LlO1;

    iput-object v1, v9, Ll21;->g:LVE1;

    iput v6, v9, Ll21;->h:F

    const/4 v15, 0x1

    iput v15, v9, Ll21;->k:I

    invoke-virtual {v5, v7, v0, v9}, LcT;->i(LlO1;Lm21;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_6

    goto/16 :goto_5

    :cond_6
    move-object v2, v1

    move v0, v6

    move-object v3, v7

    :goto_2
    iget-object v1, v5, LcT;->h:Ljava/lang/Object;

    check-cast v1, Lgz2;

    iget-object v4, v1, Lgz2;->b:Ljava/lang/Object;

    check-cast v4, Lwm2;

    const v6, 0x7f7fffff    # Float.MAX_VALUE

    invoke-virtual {v4, v6}, Lwm2;->b(F)F

    move-result v4

    iget-object v1, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Lwm2;

    invoke-virtual {v1, v6}, Lwm2;->b(F)F

    move-result v1

    invoke-static {v4, v1}, LIK1;->J(FF)J

    move-result-wide v6

    const-wide/16 v13, 0x0

    cmp-long v1, v6, v13

    if-nez v1, :cond_9

    iget v1, v2, LVE1;->a:F

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const/16 v4, 0x64

    int-to-float v4, v4

    div-float/2addr v1, v4

    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    iget v1, v2, LVE1;->a:F

    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    move-result v1

    invoke-virtual {v3, v1}, LlO1;->d(F)F

    move-result v1

    mul-float/2addr v1, v0

    const/16 v0, 0x3e8

    int-to-float v0, v0

    mul-float/2addr v1, v0

    cmpg-float v0, v1, v11

    if-nez v0, :cond_7

    move-wide v6, v13

    goto :goto_4

    :cond_7
    iget-object v0, v3, LlO1;->d:LFg1;

    sget-object v2, LFg1;->b:LFg1;

    if-ne v0, v2, :cond_8

    invoke-static {v1, v11}, LIK1;->J(FF)J

    move-result-wide v0

    :goto_3
    move-wide v6, v0

    goto :goto_4

    :cond_8
    invoke-static {v11, v1}, LIK1;->J(FF)J

    move-result-wide v0

    goto :goto_3

    :cond_9
    :goto_4
    iget-object v0, v5, LcT;->d:Ljava/io/Serializable;

    check-cast v0, LvB;

    new-instance v1, Ltm2;

    invoke-direct {v1, v6, v7}, Ltm2;-><init>(J)V

    const/4 v2, 0x0

    iput-object v2, v9, Ll21;->f:LlO1;

    iput-object v2, v9, Ll21;->g:LVE1;

    const/4 v2, 0x2

    iput v2, v9, Ll21;->k:I

    invoke-virtual {v0, v1, v9}, LvB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-ne v12, v10, :cond_a

    :goto_5
    return-object v10

    :cond_a
    :goto_6
    return-object v12
.end method

.method public static final b(LcT;LYE1;LVE1;LlO1;LYE1;JLAF;)Ljava/lang/Object;
    .locals 14

    move-wide/from16 v0, p5

    move-object/from16 v2, p7

    instance-of v3, v2, Ln21;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Ln21;

    iget v4, v3, Ln21;->l:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Ln21;->l:I

    goto :goto_0

    :cond_0
    new-instance v3, Ln21;

    invoke-direct {v3, v2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v2, v3, Ln21;->k:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Ln21;->l:I

    const/4 v6, 0x1

    if-eqz v5, :cond_2

    if-ne v5, v6, :cond_1

    iget-object p0, v3, Ln21;->j:LYE1;

    iget-object v0, v3, Ln21;->i:LlO1;

    iget-object v1, v3, Ln21;->h:LVE1;

    iget-object v4, v3, Ln21;->g:LYE1;

    iget-object v3, v3, Ln21;->f:LcT;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v9, p0

    move-object v8, v0

    move-object p0, v3

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    const-wide/16 v7, 0x0

    cmp-long v2, v0, v7

    if-gez v2, :cond_3

    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0

    :cond_3
    new-instance v2, Lo21;

    const/4 v5, 0x0

    invoke-direct {v2, p0, v5}, Lo21;-><init>(LcT;LyF;)V

    iput-object p0, v3, Ln21;->f:LcT;

    iput-object p1, v3, Ln21;->g:LYE1;

    move-object/from16 v7, p2

    iput-object v7, v3, Ln21;->h:LVE1;

    move-object/from16 v8, p3

    iput-object v8, v3, Ln21;->i:LlO1;

    move-object/from16 v9, p4

    iput-object v9, v3, Ln21;->j:LYE1;

    iput v6, v3, Ln21;->l:I

    invoke-static {v0, v1, v2, v3}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_4

    return-object v4

    :cond_4
    move-object v4, p1

    move-object v1, v7

    :goto_1
    check-cast v2, Li21;

    if-eqz v2, :cond_5

    iget-object v0, v4, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Li21;

    iget-boolean v0, v0, Li21;->c:Z

    iget-wide v10, v2, Li21;->a:J

    iget-wide v12, v2, Li21;->b:J

    new-instance v3, Li21;

    move/from16 p6, v0

    move-object p1, v3

    move-wide/from16 p2, v10

    move-wide/from16 p4, v12

    invoke-direct/range {p1 .. p6}, Li21;-><init>(JJZ)V

    move-object v0, p1

    iput-object v0, v4, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {v8, v10, v11}, LlO1;->e(J)J

    move-result-wide v3

    invoke-virtual {v8, v3, v4}, LlO1;->i(J)F

    move-result v0

    iput v0, v1, LVE1;->a:F

    const/16 v0, 0x1e

    const/4 v3, 0x0

    invoke-static {v3, v3, v0}, LLV1;->a(FFI)Ljd;

    move-result-object v0

    iput-object v0, v9, LYE1;->a:Ljava/lang/Object;

    invoke-virtual {p0, v2}, LcT;->h(Li21;)V

    iget p0, v1, LVE1;->a:F

    invoke-static {p0}, Lh21;->a(F)Z

    move-result p0

    xor-int/2addr p0, v6

    goto :goto_2

    :cond_5
    const/4 p0, 0x0

    :goto_2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static g(Ljr;)Li21;
    .locals 2

    new-instance v0, LfG;

    const/16 v1, 0x11

    invoke-direct {v0, p0, v1}, LfG;-><init>(Ljava/lang/Object;I)V

    new-instance p0, Lq21;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lq21;-><init>(LfG;LyF;)V

    invoke-static {p0}, Lbz0;->N(Lkotlin/jvm/functions/Function2;)LqQ1;

    move-result-object p0

    :goto_0
    invoke-virtual {p0}, LqQ1;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LqQ1;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li21;

    if-nez v1, :cond_0

    :goto_1
    move-object v1, v0

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v0}, Li21;->a(Li21;)Li21;

    move-result-object v0

    goto :goto_1

    :cond_1
    return-object v1
.end method


# virtual methods
.method public c(LiO1;F)F
    .locals 4

    iget-object v0, p0, LcT;->b:Ljava/lang/Object;

    check-cast v0, LlO1;

    invoke-virtual {v0, p2}, LlO1;->d(F)F

    move-result p2

    invoke-virtual {v0, p2}, LlO1;->h(F)J

    move-result-wide v1

    iget-object p1, p1, LiO1;->a:LlO1;

    iget-object p2, p1, LlO1;->k:LFN1;

    const/4 v3, 0x1

    invoke-virtual {p1, p2, v1, v2, v3}, LlO1;->c(LFN1;JI)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, LlO1;->e(J)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, LlO1;->g(J)F

    move-result p1

    return p1
.end method

.method public d(LLp1;)Z
    .locals 12

    iget-object v0, p0, LcT;->c:Ljava/lang/Object;

    check-cast v0, LO5;

    iget-object v0, v0, LO5;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/ViewConfiguration;

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledVerticalScrollFactor()F

    move-result v1

    neg-float v1, v1

    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledHorizontalScrollFactor()F

    move-result v0

    neg-float v0, v0

    iget-object v2, p1, LLp1;->a:Ljava/lang/Object;

    new-instance v3, Lsd1;

    const-wide/16 v4, 0x0

    invoke-direct {v3, v4, v5}, Lsd1;-><init>(J)V

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    iget-wide v7, v3, Lsd1;->a:J

    if-ge v6, v4, :cond_0

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUp1;

    iget-wide v9, v3, LUp1;->j:J

    invoke-static {v7, v8, v9, v10}, Lsd1;->g(JJ)J

    move-result-wide v7

    new-instance v3, Lsd1;

    invoke-direct {v3, v7, v8}, Lsd1;-><init>(J)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    const/16 v2, 0x20

    shr-long v3, v7, v2

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    mul-float/2addr v3, v0

    const-wide v9, 0xffffffffL

    and-long v6, v7, v9

    long-to-int v0, v6

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    mul-float/2addr v0, v1

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v3, v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    shl-long v2, v3, v2

    and-long/2addr v0, v9

    or-long v7, v2, v0

    iget-object v0, p0, LcT;->b:Ljava/lang/Object;

    check-cast v0, LlO1;

    invoke-virtual {v0, v7, v8}, LlO1;->e(J)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LlO1;->i(J)F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v3, v1, v2

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    cmpl-float v1, v1, v2

    if-lez v1, :cond_2

    iget-object v0, v0, LlO1;->a:LdO1;

    invoke-interface {v0}, LdO1;->d()Z

    move-result v5

    goto :goto_1

    :cond_2
    iget-object v0, v0, LlO1;->a:LdO1;

    invoke-interface {v0}, LdO1;->c()Z

    move-result v5

    :goto_1
    if-eqz v5, :cond_3

    iget-object v0, p0, LcT;->f:Ljava/lang/Object;

    check-cast v0, Ljr;

    new-instance v6, Li21;

    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUp1;

    iget-wide v9, p1, LUp1;->b:J

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Li21;-><init>(JJZ)V

    invoke-interface {v0, v6}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p1, p1, LMv;

    xor-int/lit8 p1, p1, 0x1

    return p1

    :cond_3
    iget-boolean p1, p0, LcT;->a:Z

    return p1
.end method

.method public e(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;
    .locals 0

    :try_start_0
    invoke-virtual {p1, p2}, Landroid/content/res/AssetManager;->openFd(Ljava/lang/String;)Landroid/content/res/AssetFileDescriptor;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->createInputStream()Ljava/io/FileInputStream;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string p2, "compressed"

    invoke-virtual {p1, p2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LcT;->c:Ljava/lang/Object;

    check-cast p1, LDs1;

    invoke-interface {p1}, LDs1;->e()V

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public f(ILjava/io/Serializable;)V
    .locals 3

    iget-object v0, p0, LcT;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Executor;

    new-instance v1, LhB;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, p2, v2}, LhB;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public h(Li21;)V
    .locals 7

    iget-object v0, p0, LcT;->h:Ljava/lang/Object;

    check-cast v0, Lgz2;

    iget-wide v1, p1, Li21;->b:J

    iget-wide v3, p1, Li21;->a:J

    iget-object p1, v0, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, Lwm2;

    const/16 v5, 0x20

    shr-long v5, v3, v5

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-virtual {p1, v5, v1, v2}, Lwm2;->a(FJ)V

    iget-object p1, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast p1, Lwm2;

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int v0, v3

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    invoke-virtual {p1, v0, v1, v2}, Lwm2;->a(FJ)V

    return-void
.end method

.method public i(LlO1;Lm21;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p3, Lr21;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lr21;

    iget v1, v0, Lr21;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr21;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr21;

    invoke-direct {v0, p0, p3}, Lr21;-><init>(LcT;LAF;)V

    :goto_0
    iget-object p3, v0, Lr21;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lr21;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-boolean v3, p0, LcT;->a:Z

    new-instance p3, Ls21;

    const/4 v2, 0x0

    invoke-direct {p3, p1, p2, v2}, Ls21;-><init>(LlO1;Lkotlin/jvm/functions/Function2;LyF;)V

    iput v3, v0, Lr21;->h:I

    new-instance p1, LB90;

    invoke-interface {v0}, LyF;->getContext()LHG;

    move-result-object p2

    const/4 v2, 0x1

    invoke-direct {p1, p2, v0, v2}, LB90;-><init>(LHG;LyF;I)V

    invoke-static {p1, v3, p1, p3}, LeM;->o0(LtM1;ZLtM1;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LcT;->a:Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
