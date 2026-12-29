.class public final Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;",
        "Ll11;",
        "LO62;",
        "LHz;",
        "color",
        "LHz;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Lwd;

.field public final b:LF92;

.field public final c:LHb0;

.field private final color:LHz;

.field public final d:Lkotlin/jvm/functions/Function1;

.field public final e:I

.field public final f:Z

.field public final g:I

.field public final h:I

.field public final i:Ljava/util/List;

.field public final j:Lkotlin/jvm/functions/Function1;

.field public final k:LW62;

.field public final l:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lwd;LF92;LHb0;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;LHz;LW62;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    iput-object p3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    iput-object p4, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    iput p5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iput-boolean p6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iput p7, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iput p8, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iput-object p9, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iput-object p10, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    iput-object p11, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    iput-object p12, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LW62;

    iput-object p13, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LO62;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    iput-object v2, v0, LO62;->a:Lwd;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    iput-object v2, v0, LO62;->b:LF92;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    iput-object v2, v0, LO62;->c:LHb0;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    iput-object v2, v0, LO62;->d:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iput v2, v0, LO62;->e:I

    iget-boolean v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iput-boolean v2, v0, LO62;->f:Z

    iget v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iput v2, v0, LO62;->g:I

    iget v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iput v2, v0, LO62;->h:I

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iput-object v2, v0, LO62;->i:Ljava/util/List;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    iput-object v2, v0, LO62;->j:Lkotlin/jvm/functions/Function1;

    iput-object v1, v0, LO62;->k:LHz;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LW62;

    iput-object v1, v0, LO62;->l:LW62;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    iput-object v1, v0, LO62;->m:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto/16 :goto_0

    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    if-nez v0, :cond_1

    goto/16 :goto_1

    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    check-cast p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_1

    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_1

    :cond_5
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_1

    :cond_6
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    if-eq v0, v1, :cond_7

    goto :goto_1

    :cond_7
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    iget-object v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    if-eq v0, v1, :cond_8

    goto :goto_1

    :cond_8
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    iget v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    if-ne v0, v1, :cond_d

    iget-boolean v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    iget-boolean v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    if-eq v0, v1, :cond_9

    goto :goto_1

    :cond_9
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    iget v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    if-eq v0, v1, :cond_a

    goto :goto_1

    :cond_a
    iget v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    iget v1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    if-eq v0, v1, :cond_b

    goto :goto_1

    :cond_b
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    iget-object p1, p1, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    if-eq v0, p1, :cond_c

    goto :goto_1

    :cond_c
    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_d
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    invoke-virtual {v0}, Lwd;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    invoke-static {v0, v1, v2}, LMm1;->g(IILF92;)I

    move-result v0

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    const/4 v0, 0x0

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v0

    :goto_0
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    invoke-static {v3, v2, v1}, LGD0;->a(III)I

    move-result v2

    iget-boolean v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    invoke-static {v2, v1, v3}, Lt92;->e(IIZ)I

    move-result v2

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v0

    :goto_1
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_2

    :cond_2
    move v3, v0

    :goto_2
    add-int/2addr v2, v3

    mul-int/lit16 v2, v2, 0x3c1

    iget-object v3, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_3

    :cond_3
    move v3, v0

    :goto_3
    add-int/2addr v2, v3

    mul-int/2addr v2, v1

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :cond_4
    add-int/2addr v2, v0

    return v2
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 14

    check-cast p1, LO62;

    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->color:LHz;

    iget-object v1, p1, LO62;->k:LHz;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iput-object v0, p1, LO62;->k:LHz;

    if-eqz v1, :cond_1

    iget-object v0, p1, LO62;->b:LF92;

    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    if-eq v1, v0, :cond_0

    iget-object v1, v1, LF92;->a:LPX1;

    iget-object v0, v0, LF92;->a:LPX1;

    invoke-virtual {v1, v0}, LPX1;->b(LPX1;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    iget-object v1, p1, LO62;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->a:Lwd;

    iget-object v3, v2, Lwd;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, p1, LO62;->a:Lwd;

    iget-object v3, v3, Lwd;->a:Ljava/util/List;

    iget-object v4, v2, Lwd;->a:Ljava/util/List;

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v1, :cond_3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    const/4 v3, 0x0

    goto :goto_3

    :cond_3
    :goto_2
    const/4 v3, 0x1

    :goto_3
    if-eqz v3, :cond_4

    iput-object v2, p1, LO62;->a:Lwd;

    :cond_4
    if-nez v1, :cond_5

    const/4 v1, 0x0

    iput-object v1, p1, LO62;->q:LN62;

    :cond_5
    iget-object v1, p1, LO62;->b:LF92;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->b:LF92;

    invoke-virtual {v1, v2}, LF92;->c(LF92;)Z

    move-result v1

    const/4 v4, 0x1

    xor-int/2addr v1, v4

    iput-object v2, p1, LO62;->b:LF92;

    iget-object v2, p1, LO62;->i:Ljava/util/List;

    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->i:Ljava/util/List;

    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    iput-object v5, p1, LO62;->i:Ljava/util/List;

    move v1, v4

    :cond_6
    iget v2, p1, LO62;->h:I

    iget v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->h:I

    if-eq v2, v5, :cond_7

    iput v5, p1, LO62;->h:I

    move v1, v4

    :cond_7
    iget v2, p1, LO62;->g:I

    iget v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->g:I

    if-eq v2, v5, :cond_8

    iput v5, p1, LO62;->g:I

    move v1, v4

    :cond_8
    iget-boolean v2, p1, LO62;->f:Z

    iget-boolean v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->f:Z

    if-eq v2, v5, :cond_9

    iput-boolean v5, p1, LO62;->f:Z

    move v1, v4

    :cond_9
    iget-object v2, p1, LO62;->c:LHb0;

    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->c:LHb0;

    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    iput-object v5, p1, LO62;->c:LHb0;

    move v1, v4

    :cond_a
    iget v2, p1, LO62;->e:I

    iget v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->e:I

    if-ne v2, v5, :cond_b

    goto :goto_4

    :cond_b
    iput v5, p1, LO62;->e:I

    move v1, v4

    :goto_4
    iget-object v2, p1, LO62;->l:LW62;

    iget-object v5, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->k:LW62;

    invoke-static {v2, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    iput-object v5, p1, LO62;->l:LW62;

    goto :goto_5

    :cond_c
    move v4, v1

    :goto_5
    iget-object v1, p1, LO62;->d:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->d:Lkotlin/jvm/functions/Function1;

    const/4 v5, 0x1

    if-eq v1, v2, :cond_d

    iput-object v2, p1, LO62;->d:Lkotlin/jvm/functions/Function1;

    move v1, v5

    goto :goto_6

    :cond_d
    const/4 v1, 0x0

    :goto_6
    iget-object v2, p1, LO62;->j:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->j:Lkotlin/jvm/functions/Function1;

    if-eq v2, v6, :cond_e

    iput-object v6, p1, LO62;->j:Lkotlin/jvm/functions/Function1;

    move v1, v5

    :cond_e
    iget-object v2, p1, LO62;->m:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;->l:Lkotlin/jvm/functions/Function1;

    if-eq v2, v6, :cond_f

    iput-object v6, p1, LO62;->m:Lkotlin/jvm/functions/Function1;

    goto :goto_7

    :cond_f
    move v5, v1

    :goto_7
    if-nez v3, :cond_10

    if-nez v4, :cond_10

    if-eqz v5, :cond_11

    :cond_10
    invoke-virtual {p1}, LO62;->r0()LV21;

    move-result-object v1

    iget-object v2, p1, LO62;->a:Lwd;

    iget-object v6, p1, LO62;->b:LF92;

    iget-object v7, p1, LO62;->c:LHb0;

    iget v8, p1, LO62;->e:I

    iget-boolean v9, p1, LO62;->f:Z

    iget v10, p1, LO62;->g:I

    iget v11, p1, LO62;->h:I

    iget-object v12, p1, LO62;->i:Ljava/util/List;

    iget-object v13, p1, LO62;->l:LW62;

    iput-object v2, v1, LV21;->a:Lwd;

    invoke-virtual {v1, v6}, LV21;->f(LF92;)V

    iput-object v7, v1, LV21;->b:LHb0;

    iput v8, v1, LV21;->c:I

    iput-boolean v9, v1, LV21;->d:Z

    iput v10, v1, LV21;->e:I

    iput v11, v1, LV21;->f:I

    iput-object v12, v1, LV21;->g:Ljava/util/List;

    iput-object v13, v1, LV21;->h:LW62;

    iget-wide v6, v1, LV21;->s:J

    const/4 v2, 0x2

    shl-long/2addr v6, v2

    const-wide/16 v8, 0x2

    or-long/2addr v6, v8

    iput-wide v6, v1, LV21;->s:J

    const/4 v2, 0x0

    iput-object v2, v1, LV21;->m:LsN;

    iput-object v2, v1, LV21;->o:Le92;

    const/4 v6, -0x1

    iput v6, v1, LV21;->q:I

    iput v6, v1, LV21;->p:I

    iput-object v2, v1, LV21;->r:LU21;

    :cond_11
    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_8

    :cond_12
    if-nez v3, :cond_13

    if-eqz v0, :cond_14

    iget-object v1, p1, LO62;->p:LM62;

    if-eqz v1, :cond_14

    :cond_13
    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_14
    if-nez v3, :cond_15

    if-nez v4, :cond_15

    if-eqz v5, :cond_16

    :cond_15
    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->G()V

    invoke-static {p1}, Laz0;->u(LHW;)V

    :cond_16
    if-eqz v0, :cond_17

    invoke-static {p1}, Laz0;->u(LHW;)V

    :cond_17
    :goto_8
    return-void
.end method
