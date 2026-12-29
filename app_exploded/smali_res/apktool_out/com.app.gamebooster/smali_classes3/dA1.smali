.class public final LdA1;
.super Lbg0;
.source "SourceFile"


# static fields
.field public static final B:Landroid/graphics/Matrix;


# instance fields
.field public A:LKr0;

.field public final h:Lz0;

.field public final i:Ljava/lang/Object;

.field public final j:Ljava/util/ArrayList;

.field public k:LMr0;

.field public l:LMr0;

.field public m:Landroid/graphics/drawable/Drawable;

.field public n:LDk;

.field public o:I

.field public p:LWL1;

.field public q:Landroid/graphics/Shader$TileMode;

.field public r:Z

.field public s:LaA1;

.field public t:Lyz0;

.field public u:LcA1;

.field public v:LIF;

.field public w:I

.field public x:Z

.field public y:Lcom/facebook/react/bridge/ReadableMap;

.field public z:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    sput-object v0, LdA1;->B:Landroid/graphics/Matrix;

    return-void
.end method

.method public constructor <init>(LS92;Lz0;Ljava/lang/Object;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lag0;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-direct {v0, v1}, Lag0;-><init>(Landroid/content/res/Resources;)V

    new-instance v1, LbK1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x2

    iput v2, v1, LbK1;->a:I

    const/4 v2, 0x0

    iput v2, v1, LbK1;->c:I

    iput-boolean v2, v1, LbK1;->d:Z

    const/16 v2, 0x8

    new-array v2, v2, [F

    iput-object v2, v1, LbK1;->b:[F

    const/4 v3, 0x0

    invoke-static {v2, v3}, Ljava/util/Arrays;->fill([FF)V

    const/4 v2, 0x1

    iput-boolean v2, v1, LbK1;->d:Z

    iput-object v1, v0, Lag0;->g:LbK1;

    new-instance v1, LZf0;

    invoke-direct {v1, v0}, LZf0;-><init>(Lag0;)V

    invoke-direct {p0, p1}, LcX;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0, v1}, LcX;->setHierarchy(LbX;)V

    iput-object p2, p0, LdA1;->h:Lz0;

    iput-object p3, p0, LdA1;->i:Ljava/lang/Object;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LdA1;->j:Ljava/util/ArrayList;

    sget-object p1, LUL1;->j:LUL1;

    iput-object p1, p0, LdA1;->p:LWL1;

    sget-object p1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    iput-object p1, p0, LdA1;->q:Landroid/graphics/Shader$TileMode;

    const/4 p1, -0x1

    iput p1, p0, LdA1;->w:I

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LdA1;->z:F

    sget-object p1, LKr0;->a:LKr0;

    iput-object p1, p0, LdA1;->A:LKr0;

    invoke-virtual {p0, v2}, LcX;->setLegacyVisibilityHandlingEnabled(Z)V

    return-void
.end method

.method public static c(Ljava/lang/String;)LZq0;
    .locals 1

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "default"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto :goto_0

    :sswitch_1
    const-string v0, "only-if-cached"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    sget-object p0, LZq0;->d:LZq0;

    return-object p0

    :sswitch_2
    const-string v0, "reload"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto :goto_0

    :cond_1
    sget-object p0, LZq0;->b:LZq0;

    return-object p0

    :sswitch_3
    const-string v0, "force-cache"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    :goto_0
    sget-object p0, LZq0;->a:LZq0;

    return-object p0

    :cond_2
    sget-object p0, LZq0;->c:LZq0;

    return-object p0

    :cond_3
    sget-object p0, LZq0;->a:LZq0;

    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x5d3acde0 -> :sswitch_3
        -0x37b57e67 -> :sswitch_2
        0x2a216ef1 -> :sswitch_1
        0x5c13d641 -> :sswitch_0
    .end sparse-switch
.end method

.method private final getResizeOptions()LFH1;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, LdA1;->z:F

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    iget v2, p0, LdA1;->z:F

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-lez v0, :cond_1

    if-gtz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v2, LFH1;

    invoke-direct {v2, v0, v1}, LFH1;-><init>(II)V

    return-object v2

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final d()V
    .locals 23

    move-object/from16 v0, p0

    iget-boolean v1, v0, LdA1;->r:Z

    if-nez v1, :cond_0

    goto/16 :goto_8

    :cond_0
    iget-object v1, v0, LdA1;->j:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    if-lez v2, :cond_13

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-gtz v2, :cond_1

    goto/16 :goto_8

    :cond_1
    const/4 v2, 0x0

    iput-object v2, v0, LdA1;->k:LMr0;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    const-string v6, "ImagePipelineFactory was not initialized!"

    const/4 v7, 0x0

    if-eqz v4, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    const-string v8, "getContext(...)"

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, LMr0;

    sget-object v9, LZq0;->a:LZq0;

    const/16 v10, 0xc

    const-string v11, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII="

    invoke-direct {v8, v4, v11, v9, v10}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    move v2, v7

    goto/16 :goto_4

    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-le v4, v3, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v4

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v8

    const-string v9, "sources"

    invoke-static {v1, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_4

    new-instance v1, LbA2;

    invoke-direct {v1, v2, v2}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-ne v9, v3, :cond_5

    new-instance v4, LbA2;

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMr0;

    invoke-direct {v4, v1, v2}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v4

    goto/16 :goto_3

    :cond_5
    if-lez v4, :cond_d

    if-gtz v8, :cond_6

    goto/16 :goto_2

    :cond_6
    sget-object v9, LAr0;->p:LAr0;

    invoke-static {v9, v6}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, LAr0;->e()Lxr0;

    move-result-object v9

    const-string v10, "getImagePipeline(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    mul-int/2addr v4, v8

    int-to-double v10, v4

    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v10, v12

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-wide v14, 0x7fefffffffffffffL    # Double.MAX_VALUE

    move-object v4, v2

    move-object v8, v4

    move-wide/from16 v16, v14

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-wide/from16 v19, v12

    move-object/from16 v12, v18

    check-cast v12, LMr0;

    iget-wide v2, v12, LMr0;->d:D

    iget-object v13, v12, LMr0;->c:Landroid/net/Uri;

    div-double/2addr v2, v10

    sub-double v2, v19, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    move-result-wide v2

    cmpg-double v22, v2, v14

    if-gez v22, :cond_7

    move-wide v14, v2

    move-object v8, v12

    :cond_7
    cmpg-double v22, v2, v16

    if-gez v22, :cond_a

    iget-object v7, v12, LMr0;->b:LZq0;

    sget-object v5, LZq0;->b:LZq0;

    if-eq v7, v5, :cond_a

    if-nez v13, :cond_8

    const/4 v5, 0x0

    goto :goto_1

    :cond_8
    new-instance v5, Lm;

    const/16 v7, 0x1a

    invoke-direct {v5, v13, v7}, Lm;-><init>(Ljava/lang/Object;I)V

    iget-object v7, v9, Lxr0;->f:LdZ0;

    invoke-interface {v7, v5}, LdZ0;->b(Lm;)Z

    move-result v5

    :goto_1
    if-nez v5, :cond_9

    sget-object v5, LGr0;->a:LGr0;

    invoke-virtual {v9, v13, v5}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v5

    if-nez v5, :cond_9

    sget-object v5, LGr0;->b:LGr0;

    invoke-virtual {v9, v13, v5}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v5

    if-nez v5, :cond_9

    sget-object v5, LGr0;->c:LGr0;

    invoke-virtual {v9, v13, v5}, Lxr0;->b(Landroid/net/Uri;LGr0;)Z

    move-result v5

    if-eqz v5, :cond_a

    :cond_9
    move-wide/from16 v16, v2

    move-object v4, v12

    :cond_a
    move-wide/from16 v12, v19

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v7, 0x0

    goto :goto_0

    :cond_b
    if-eqz v4, :cond_c

    if-eqz v8, :cond_c

    iget-object v1, v4, LMr0;->a:Ljava/lang/String;

    iget-object v2, v8, LMr0;->a:Ljava/lang/String;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    const/4 v4, 0x0

    :cond_c
    new-instance v1, LbA2;

    invoke-direct {v1, v8, v4}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_3

    :cond_d
    :goto_2
    new-instance v1, LbA2;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v2}, LbA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_3
    iget-object v2, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v2, LMr0;

    iput-object v2, v0, LdA1;->k:LMr0;

    iget-object v1, v1, LbA2;->b:Ljava/lang/Object;

    check-cast v1, LMr0;

    iput-object v1, v0, LdA1;->l:LMr0;

    goto :goto_5

    :goto_4
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LMr0;

    iput-object v1, v0, LdA1;->k:LMr0;

    :goto_5
    iget-object v1, v0, LdA1;->k:LMr0;

    if-nez v1, :cond_e

    goto :goto_8

    :cond_e
    iget-object v2, v1, LMr0;->c:Landroid/net/Uri;

    iget-object v3, v0, LdA1;->A:LKr0;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_11

    const/4 v13, 0x1

    if-eq v3, v13, :cond_10

    :cond_f
    const/16 v21, 0x0

    goto :goto_7

    :cond_10
    :goto_6
    const/16 v21, 0x1

    goto :goto_7

    :cond_11
    invoke-static {v2}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "content"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_10

    invoke-static {v2}, LCk2;->b(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "file"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    goto :goto_6

    :goto_7
    if-eqz v21, :cond_12

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    if-lez v2, :cond_13

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-gtz v2, :cond_12

    goto :goto_8

    :cond_12
    iget-object v2, v0, LdA1;->q:Landroid/graphics/Shader$TileMode;

    sget-object v3, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    if-eq v2, v3, :cond_14

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v2

    if-lez v2, :cond_13

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-gtz v2, :cond_14

    :cond_13
    :goto_8
    return-void

    :cond_14
    invoke-virtual {v0}, LcX;->getHierarchy()LbX;

    move-result-object v2

    check-cast v2, LZf0;

    iget-object v3, v0, LdA1;->p:LWL1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v2, LZf0;->b:Landroid/content/res/Resources;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x2

    invoke-virtual {v2, v5}, LZf0;->f(I)LTL1;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v8, v7, LTL1;->d:LWL1;

    invoke-static {v8, v3}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_15

    goto :goto_9

    :cond_15
    iput-object v3, v7, LTL1;->d:LWL1;

    invoke-virtual {v7}, LTL1;->v()V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :goto_9
    iget-object v3, v2, LZf0;->e:LK50;

    iget-object v7, v0, LdA1;->m:Landroid/graphics/drawable/Drawable;

    if-eqz v7, :cond_17

    iget-object v8, v0, LdA1;->p:LWL1;

    iget-object v9, v2, LZf0;->c:LbK1;

    invoke-static {v7, v9, v4}, LNv2;->c(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    const/4 v13, 0x1

    invoke-virtual {v2, v13}, LZf0;->e(I)LPW;

    move-result-object v9

    invoke-interface {v9, v7}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2, v13}, LZf0;->f(I)LTL1;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v9, "scaleType"

    invoke-static {v8, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v9, v7, LTL1;->d:LWL1;

    invoke-static {v9, v8}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_16

    goto :goto_a

    :cond_16
    iput-object v8, v7, LTL1;->d:LWL1;

    invoke-virtual {v7}, LTL1;->v()V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_17
    :goto_a
    iget-object v7, v0, LdA1;->n:LDk;

    if-eqz v7, :cond_19

    sget-object v8, LUL1;->i:LUL1;

    iget-object v9, v2, LZf0;->c:LbK1;

    invoke-static {v7, v9, v4}, LNv2;->c(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    const/4 v13, 0x1

    invoke-virtual {v2, v13}, LZf0;->e(I)LPW;

    move-result-object v9

    invoke-interface {v9, v7}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2, v13}, LZf0;->f(I)LTL1;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v9, v7, LTL1;->d:LWL1;

    invoke-static {v9, v8}, LC90;->y(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_18

    goto :goto_b

    :cond_18
    iput-object v8, v7, LTL1;->d:LWL1;

    invoke-virtual {v7}, LTL1;->v()V

    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_19
    :goto_b
    iget-object v7, v2, LZf0;->c:LbK1;

    if-eqz v7, :cond_23

    iget v8, v0, LdA1;->o:I

    if-eqz v8, :cond_1a

    iput v8, v7, LbK1;->c:I

    const/4 v13, 0x1

    iput v13, v7, LbK1;->a:I

    goto :goto_c

    :cond_1a
    const/4 v13, 0x1

    iput v5, v7, LbK1;->a:I

    :goto_c
    iput-object v7, v2, LZf0;->c:LbK1;

    iget-object v8, v2, LZf0;->d:LyJ1;

    sget-object v9, LNv2;->a:Landroid/graphics/drawable/ColorDrawable;

    iget-object v10, v8, LEc0;->a:Landroid/graphics/drawable/Drawable;

    iget v11, v7, LbK1;->a:I

    if-ne v11, v13, :cond_1c

    instance-of v11, v10, LXJ1;

    if-eqz v11, :cond_1b

    check-cast v10, LXJ1;

    invoke-static {v10, v7}, LNv2;->b(LPJ1;LbK1;)V

    iget v7, v7, LbK1;->c:I

    iput v7, v10, LXJ1;->i:I

    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    goto :goto_d

    :cond_1b
    invoke-virtual {v8, v9}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    invoke-static {v9, v7}, LNv2;->d(Landroid/graphics/drawable/Drawable;LbK1;)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    invoke-virtual {v8, v7}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    goto :goto_d

    :cond_1c
    instance-of v7, v10, LXJ1;

    if-eqz v7, :cond_1d

    check-cast v10, LXJ1;

    invoke-virtual {v10, v9}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object v7

    invoke-virtual {v8, v7}, LEc0;->u(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    const/4 v7, 0x0

    invoke-virtual {v9, v7}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    :cond_1d
    :goto_d
    const/4 v7, 0x0

    :goto_e
    iget-object v8, v3, LK50;->c:[Landroid/graphics/drawable/Drawable;

    array-length v8, v8

    if-ge v7, v8, :cond_23

    invoke-virtual {v2, v7}, LZf0;->e(I)LPW;

    move-result-object v8

    iget-object v9, v2, LZf0;->c:LbK1;

    :goto_f
    invoke-interface {v8}, LPW;->q()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    if-eq v10, v8, :cond_1f

    instance-of v11, v10, LPW;

    if-nez v11, :cond_1e

    goto :goto_10

    :cond_1e
    move-object v8, v10

    check-cast v8, LPW;

    goto :goto_f

    :cond_1f
    :goto_10
    invoke-interface {v8}, LPW;->q()Landroid/graphics/drawable/Drawable;

    move-result-object v10

    if-eqz v9, :cond_21

    iget v11, v9, LbK1;->a:I

    if-ne v11, v5, :cond_21

    instance-of v11, v10, LPJ1;

    if-eqz v11, :cond_20

    check-cast v10, LPJ1;

    invoke-static {v10, v9}, LNv2;->b(LPJ1;LbK1;)V

    goto :goto_11

    :cond_20
    if-eqz v10, :cond_22

    sget-object v11, LNv2;->a:Landroid/graphics/drawable/ColorDrawable;

    invoke-interface {v8, v11}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    invoke-static {v10, v9, v4}, LNv2;->a(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v9

    invoke-interface {v8, v9}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    goto :goto_11

    :cond_21
    instance-of v8, v10, LPJ1;

    if-eqz v8, :cond_22

    check-cast v10, LPJ1;

    invoke-interface {v10}, LPJ1;->m()V

    invoke-interface {v10}, LPJ1;->i()V

    invoke-interface {v10}, LPJ1;->g()V

    invoke-interface {v10}, LPJ1;->h()V

    invoke-interface {v10}, LPJ1;->r()V

    const/4 v8, 0x0

    invoke-interface {v10, v8}, LPJ1;->k(Z)V

    sget v8, LQJ1;->y:I

    invoke-interface {v10}, LPJ1;->n()V

    :cond_22
    :goto_11
    add-int/lit8 v7, v7, 0x1

    goto :goto_e

    :cond_23
    iget v2, v0, LdA1;->w:I

    if-ltz v2, :cond_24

    move v1, v2

    goto :goto_12

    :cond_24
    iget-boolean v1, v1, LMr0;->e:Z

    if-eqz v1, :cond_25

    const/4 v1, 0x0

    goto :goto_12

    :cond_25
    const/16 v1, 0x12c

    :goto_12
    iput v1, v3, LK50;->l:I

    iget v1, v3, LK50;->k:I

    const/4 v13, 0x1

    if-ne v1, v13, :cond_26

    const/4 v2, 0x0

    iput v2, v3, LK50;->k:I

    :cond_26
    iget-object v1, v0, LdA1;->k:LMr0;

    if-nez v1, :cond_27

    :goto_13
    const/4 v2, 0x0

    goto/16 :goto_1a

    :cond_27
    iget-object v2, v1, LMr0;->c:Landroid/net/Uri;

    iget-object v1, v1, LMr0;->b:LZq0;

    sget-object v3, LbA1;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    const/4 v13, 0x1

    if-ne v3, v13, :cond_28

    sget-object v3, LHr0;->c:LHr0;

    goto :goto_14

    :cond_28
    sget-object v3, LHr0;->b:LHr0;

    :goto_14
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iget-object v5, v0, LdA1;->t:Lyz0;

    if-eqz v5, :cond_29

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_29
    iget-object v5, v0, LdA1;->s:LaA1;

    if-eqz v5, :cond_2a

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2a
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-eqz v5, :cond_2c

    const/4 v13, 0x1

    if-eq v5, v13, :cond_2b

    new-instance v5, LX21;

    invoke-direct {v5, v4}, LX21;-><init>(Ljava/util/ArrayList;)V

    move-object v4, v5

    goto :goto_15

    :cond_2b
    const/4 v8, 0x0

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LDq1;

    goto :goto_15

    :cond_2c
    const/4 v4, 0x0

    :goto_15
    if-eqz v21, :cond_2d

    invoke-direct {v0}, LdA1;->getResizeOptions()LFH1;

    move-result-object v5

    goto :goto_16

    :cond_2d
    const/4 v5, 0x0

    :goto_16
    sget-object v7, LZq0;->b:LZq0;

    if-ne v1, v7, :cond_2e

    sget-object v7, LAr0;->p:LAr0;

    invoke-static {v7, v6}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, LAr0;->e()Lxr0;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v7, "uri"

    invoke-static {v2, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Lm;

    const/16 v8, 0x1a

    invoke-direct {v7, v2, v8}, Lm;-><init>(Ljava/lang/Object;I)V

    iget-object v8, v6, Lxr0;->f:LdZ0;

    invoke-interface {v8, v7}, LdZ0;->a(LRq1;)I

    iget-object v8, v6, Lxr0;->g:LdZ0;

    invoke-interface {v8, v7}, LdZ0;->a(LRq1;)I

    invoke-static {v2}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object v7

    invoke-virtual {v7}, LJr0;->a()LIr0;

    move-result-object v7

    iget-object v8, v6, Lxr0;->h:LwN;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v7, LIr0;->b:Landroid/net/Uri;

    invoke-virtual {v8, v7}, LwN;->F(Landroid/net/Uri;)LtU1;

    move-result-object v7

    iget-object v6, v6, Lxr0;->c:Lm32;

    invoke-interface {v6}, Lm32;->get()Ljava/lang/Object;

    move-result-object v6

    const-string v8, "get(...)"

    invoke-static {v6, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, LsU;

    invoke-virtual {v6}, LsU;->b()Lor;

    move-result-object v8

    invoke-virtual {v8, v7}, Lor;->d(LtU1;)V

    invoke-virtual {v6}, LsU;->c()Lor;

    move-result-object v8

    invoke-virtual {v8, v7}, Lor;->d(LtU1;)V

    invoke-virtual {v6}, LsU;->a()Lss0;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_17
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lor;

    invoke-virtual {v8, v7}, Lor;->d(LtU1;)V

    goto :goto_17

    :cond_2e
    invoke-static {v2}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object v2

    iput-object v4, v2, LJr0;->k:LDq1;

    iput-object v5, v2, LJr0;->d:LFH1;

    sget-object v6, LLJ1;->b:LLJ1;

    iput-object v6, v2, LJr0;->e:LLJ1;

    iget-boolean v7, v0, LdA1;->x:Z

    iput-boolean v7, v2, LJr0;->h:Z

    iput-object v3, v2, LJr0;->b:LHr0;

    iget-object v3, v0, LdA1;->A:LKr0;

    sget-object v7, LKr0;->d:LKr0;

    if-ne v3, v7, :cond_2f

    sget-object v3, LBV;->c:LBV;

    iput-object v3, v2, LJr0;->m:LBV;

    :cond_2f
    iget-object v3, v0, LdA1;->y:Lcom/facebook/react/bridge/ReadableMap;

    new-instance v8, LiB1;

    invoke-direct {v8, v2, v3, v1}, LiB1;-><init>(LJr0;Lcom/facebook/react/bridge/ReadableMap;LZq0;)V

    const-string v1, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeControllerBuilder<*, com.facebook.imagepipeline.request.ImageRequest, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, com.facebook.imagepipeline.image.ImageInfo>"

    iget-object v2, v0, LdA1;->h:Lz0;

    invoke-static {v2, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Lz0;->b()V

    iput-object v8, v2, Lz0;->b:LIr0;

    const/4 v13, 0x1

    iput-boolean v13, v2, Lz0;->e:Z

    invoke-virtual {v0}, LcX;->getController()LYW;

    move-result-object v1

    iput-object v1, v2, Lz0;->f:LYW;

    iget-object v1, v0, LdA1;->i:Ljava/lang/Object;

    if-eqz v1, :cond_30

    iput-object v1, v2, Lz0;->a:Ljava/lang/Object;

    :cond_30
    iget-object v1, v0, LdA1;->l:LMr0;

    if-eqz v1, :cond_32

    iget-object v1, v1, LMr0;->c:Landroid/net/Uri;

    invoke-static {v1}, LJr0;->d(Landroid/net/Uri;)LJr0;

    move-result-object v1

    iput-object v4, v1, LJr0;->k:LDq1;

    iput-object v5, v1, LJr0;->d:LFH1;

    iput-object v6, v1, LJr0;->e:LLJ1;

    iget-boolean v3, v0, LdA1;->x:Z

    iput-boolean v3, v1, LJr0;->h:Z

    iget-object v3, v0, LdA1;->A:LKr0;

    if-ne v3, v7, :cond_31

    sget-object v3, LBV;->c:LBV;

    iput-object v3, v1, LJr0;->m:LBV;

    :cond_31
    invoke-virtual {v1}, LJr0;->a()LIr0;

    move-result-object v1

    iput-object v1, v2, Lz0;->c:LIr0;

    :cond_32
    iget-object v1, v0, LdA1;->u:LcA1;

    if-eqz v1, :cond_33

    iget-object v3, v0, LdA1;->v:LIF;

    if-eqz v3, :cond_33

    new-instance v1, LBc0;

    invoke-direct {v1}, LBc0;-><init>()V

    iget-object v3, v0, LdA1;->u:LcA1;

    invoke-virtual {v1, v3}, LBc0;->b(LIF;)V

    iget-object v3, v0, LdA1;->v:LIF;

    invoke-virtual {v1, v3}, LBc0;->b(LIF;)V

    iput-object v1, v2, Lz0;->d:LIF;

    goto :goto_18

    :cond_33
    iget-object v3, v0, LdA1;->v:LIF;

    if-eqz v3, :cond_34

    iput-object v3, v2, Lz0;->d:LIF;

    goto :goto_18

    :cond_34
    if-eqz v1, :cond_35

    iput-object v1, v2, Lz0;->d:LIF;

    :cond_35
    :goto_18
    iget-object v1, v0, LdA1;->u:LcA1;

    if-eqz v1, :cond_37

    invoke-virtual {v0}, LcX;->getHierarchy()LbX;

    move-result-object v1

    check-cast v1, LZf0;

    iget-object v3, v0, LdA1;->u:LcA1;

    const/4 v4, 0x3

    if-nez v3, :cond_36

    iget-object v1, v1, LZf0;->e:LK50;

    const/4 v7, 0x0

    invoke-virtual {v1, v4, v7}, LK50;->e(ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    goto :goto_19

    :cond_36
    iget-object v5, v1, LZf0;->c:LbK1;

    iget-object v6, v1, LZf0;->b:Landroid/content/res/Resources;

    invoke-static {v3, v5, v6}, LNv2;->c(Landroid/graphics/drawable/Drawable;LbK1;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    invoke-virtual {v1, v4}, LZf0;->e(I)LPW;

    move-result-object v1

    invoke-interface {v1, v3}, LPW;->e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    :cond_37
    :goto_19
    invoke-virtual {v2}, Lz0;->a()Lao1;

    move-result-object v1

    invoke-virtual {v0, v1}, LcX;->setController(LYW;)V

    invoke-virtual {v2}, Lz0;->b()V

    goto/16 :goto_13

    :goto_1a
    iput-boolean v2, v0, LdA1;->r:Z

    return-void
.end method

.method public final getImageSource$ReactAndroid_release()LMr0;
    .locals 1

    iget-object v0, p0, LdA1;->k:LMr0;

    return-object v0
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    const-string v0, "canvas"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, LGa2;->p(Landroid/view/View;Landroid/graphics/Canvas;)V

    :try_start_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    iget-object v0, p0, LdA1;->u:LcA1;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-static {v0, v1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p0}, LLV1;->F(Landroid/view/View;)I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v3

    new-instance v1, Lqr0;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v1 .. v10}, Lqr0;-><init>(IIILjava/lang/String;Ljava/lang/String;IIII)V

    invoke-interface {v0, v1}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    if-lez p1, :cond_3

    if-lez p2, :cond_3

    iget-boolean p1, p0, LdA1;->r:Z

    const/4 p2, 0x1

    if-nez p1, :cond_2

    iget-object p1, p0, LdA1;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-le p1, p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, LdA1;->q:Landroid/graphics/Shader$TileMode;

    sget-object p3, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    if-eq p1, p3, :cond_1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :cond_2
    :goto_0
    iput-boolean p2, p0, LdA1;->r:Z

    invoke-virtual {p0}, LdA1;->d()V

    :cond_3
    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0, p1}, LGa2;->h0(Landroid/view/View;Ljava/lang/Integer;)V

    return-void
.end method

.method public final setBlurRadius(F)V
    .locals 1

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    float-to-int p1, p1

    div-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Lyz0;

    invoke-direct {v0, p1}, Lyz0;-><init>(I)V

    move-object p1, v0

    :goto_0
    iput-object p1, p0, LdA1;->t:Lyz0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    return-void
.end method

.method public final setBorderColor(I)V
    .locals 1

    sget-object v0, LcT0;->b:LQS0;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p0, v0, p1}, LGa2;->j0(Landroid/view/View;LcT0;Ljava/lang/Integer;)V

    return-void
.end method

.method public final setBorderRadius(F)V
    .locals 2

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, LhN0;

    invoke-static {p1}, Lth0;->W(F)F

    move-result p1

    sget-object v1, LiN0;->a:LiN0;

    invoke-direct {v0, p1, v1}, LhN0;-><init>(FLiN0;)V

    move-object p1, v0

    :goto_0
    sget-object v0, LDp;->a:LDp;

    invoke-static {p0, v0, p1}, LGa2;->k0(Landroid/view/View;LDp;LhN0;)V

    return-void
.end method

.method public final setBorderWidth(F)V
    .locals 1

    sget-object v0, LcT0;->b:LQS0;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-static {p0, v0, p1}, LGa2;->m0(Landroid/view/View;LcT0;Ljava/lang/Float;)V

    return-void
.end method

.method public final setControllerListener(LIF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LIF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LdA1;->v:LIF;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    invoke-virtual {p0}, LdA1;->d()V

    return-void
.end method

.method public final setDefaultSource(Ljava/lang/String;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, LRH1;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    const/4 v1, 0x0

    if-lez p1, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget-object v2, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    :cond_0
    iget-object p1, p0, LdA1;->m:Landroid/graphics/drawable/Drawable;

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    iput-object v1, p0, LdA1;->m:Landroid/graphics/drawable/Drawable;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_1
    return-void
.end method

.method public final setFadeDuration(I)V
    .locals 0

    iput p1, p0, LdA1;->w:I

    return-void
.end method

.method public final setHeaders(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    iput-object p1, p0, LdA1;->y:Lcom/facebook/react/bridge/ReadableMap;

    return-void
.end method

.method public final setImageSource$ReactAndroid_release(LMr0;)V
    .locals 0

    iput-object p1, p0, LdA1;->k:LMr0;

    return-void
.end method

.method public final setLoadingIndicatorSource(Ljava/lang/String;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, p1}, LRH1;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    const/4 v1, 0x0

    if-lez p1, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    sget-object v2, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v0, p1, v1}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    const/4 v0, 0x1

    if-eqz p1, :cond_1

    new-instance v1, LDk;

    invoke-direct {v1, p1}, LEc0;-><init>(Landroid/graphics/drawable/Drawable;)V

    const/4 p1, 0x0

    iput p1, v1, LDk;->f:F

    const/4 p1, 0x0

    iput-boolean p1, v1, LDk;->g:Z

    const/16 p1, 0x3e8

    iput p1, v1, LDk;->d:I

    iput-boolean v0, v1, LDk;->e:Z

    :cond_1
    iget-object p1, p0, LdA1;->n:LDk;

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    iput-object v1, p0, LdA1;->n:LDk;

    iput-boolean v0, p0, LdA1;->r:Z

    :cond_2
    return-void
.end method

.method public final setOverlayColor(I)V
    .locals 1

    iget v0, p0, LdA1;->o:I

    if-eq v0, p1, :cond_0

    iput p1, p0, LdA1;->o:I

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_0
    return-void
.end method

.method public final setProgressiveRenderingEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LdA1;->x:Z

    return-void
.end method

.method public final setResizeMethod(LKr0;)V
    .locals 1

    const-string v0, "resizeMethod"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LdA1;->A:LKr0;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, LdA1;->A:LKr0;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_0
    return-void
.end method

.method public final setResizeMultiplier(F)V
    .locals 4

    iget v0, p0, LdA1;->z:F

    sub-float/2addr v0, p1

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    move-result-wide v0

    const-wide v2, 0x3f1a36e2e0000000L    # 9.999999747378752E-5

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    iput p1, p0, LdA1;->z:F

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_0
    return-void
.end method

.method public final setScaleType(LWL1;)V
    .locals 1

    const-string v0, "scaleType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LdA1;->p:LWL1;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, LdA1;->p:LWL1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_0
    return-void
.end method

.method public final setShouldNotifyLoadEvents(Z)V
    .locals 2

    iget-object v0, p0, LdA1;->u:LcA1;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-ne p1, v0, :cond_1

    return-void

    :cond_1
    if-nez p1, :cond_2

    const/4 p1, 0x0

    iput-object p1, p0, LdA1;->u:LcA1;

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-static {p1, v0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    new-instance v0, LcA1;

    invoke-direct {v0, p1, p0}, LcA1;-><init>(Lcom/facebook/react/uimanager/events/EventDispatcher;LdA1;)V

    iput-object v0, p0, LdA1;->u:LcA1;

    :goto_1
    iput-boolean v1, p0, LdA1;->r:Z

    return-void
.end method

.method public final setSource(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const-string v3, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII="

    const/16 v4, 0xc

    const/4 v5, 0x1

    const-string v6, "getContext(...)"

    if-eqz v1, :cond_6

    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v7

    if-nez v7, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v7

    const-string v8, "cache"

    const/4 v9, 0x0

    const-string v10, "uri"

    if-ne v7, v5, :cond_3

    invoke-interface {v1, v9}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-interface {v1, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LdA1;->c(Ljava/lang/String;)LZq0;

    move-result-object v7

    new-instance v8, LMr0;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v9

    invoke-static {v9, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v8, v9, v11, v7, v4}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V

    sget-object v7, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    iget-object v9, v8, LMr0;->c:Landroid/net/Uri;

    invoke-static {v7, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, LMr0;

    sget-object v6, LZq0;->a:LZq0;

    invoke-direct {v8, v1, v3, v6, v4}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V

    :cond_1
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Required value was null."

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v7

    :goto_0
    if-ge v9, v7, :cond_7

    invoke-interface {v1, v9}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v11

    if-nez v11, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {v11, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, LdA1;->c(Ljava/lang/String;)LZq0;

    move-result-object v20

    new-instance v13, LMr0;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v14

    invoke-static {v14, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v11, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const-string v12, "width"

    invoke-interface {v11, v12}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v16

    const-string v12, "height"

    invoke-interface {v11, v12}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v18

    invoke-direct/range {v13 .. v20}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;DDLZq0;)V

    sget-object v12, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    iget-object v14, v13, LMr0;->c:Landroid/net/Uri;

    invoke-static {v12, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-interface {v11, v10}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v11

    invoke-static {v11, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v13, LMr0;

    sget-object v12, LZq0;->a:LZq0;

    invoke-direct {v13, v11, v3, v12, v4}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V

    :cond_5
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    :cond_6
    :goto_2
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v6, LMr0;

    sget-object v7, LZq0;->a:LZq0;

    invoke-direct {v6, v1, v3, v7, v4}, LMr0;-><init>(Landroid/content/Context;Ljava/lang/String;LZq0;I)V

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    :goto_3
    iget-object v1, v0, LdA1;->j:Ljava/util/ArrayList;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    return-void

    :cond_8
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iput-boolean v5, v0, LdA1;->r:Z

    return-void
.end method

.method public final setTileMode(Landroid/graphics/Shader$TileMode;)V
    .locals 1

    const-string v0, "tileMode"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LdA1;->q:Landroid/graphics/Shader$TileMode;

    if-eq v0, p1, :cond_1

    iput-object p1, p0, LdA1;->q:Landroid/graphics/Shader$TileMode;

    sget-object v0, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    if-eq p1, v0, :cond_0

    new-instance p1, LaA1;

    invoke-direct {p1, p0}, LaA1;-><init>(LdA1;)V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, LdA1;->s:LaA1;

    const/4 p1, 0x1

    iput-boolean p1, p0, LdA1;->r:Z

    :cond_1
    return-void
.end method
