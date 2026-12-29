.class public final LS82;
.super LHw0;
.source "SourceFile"


# instance fields
.field public final synthetic e:LKU0;

.field public final synthetic f:LHw0;

.field public final synthetic g:LnV;


# direct methods
.method public constructor <init>(LKU0;LHw0;LnV;)V
    .locals 0

    iput-object p1, p0, LS82;->e:LKU0;

    iput-object p2, p0, LS82;->f:LHw0;

    iput-object p3, p0, LS82;->g:LnV;

    const/16 p1, 0x15

    invoke-direct {p0, p1}, LHw0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final F(LKU0;)Ljava/lang/Object;
    .locals 13

    iget v0, p1, LKU0;->a:F

    iget v1, p1, LKU0;->b:F

    iget-object v2, p1, LKU0;->f:Ljava/lang/Object;

    check-cast v2, LnV;

    iget-object v2, v2, LnV;->a:Ljava/lang/String;

    iget-object v3, p1, LKU0;->g:Ljava/lang/Object;

    check-cast v3, LnV;

    iget-object v3, v3, LnV;->a:Ljava/lang/String;

    iget v4, p1, LKU0;->c:F

    iget v5, p1, LKU0;->d:F

    iget v6, p1, LKU0;->e:F

    iget-object v7, p0, LS82;->e:LKU0;

    iput v0, v7, LKU0;->a:F

    iput v1, v7, LKU0;->b:F

    iput-object v2, v7, LKU0;->f:Ljava/lang/Object;

    iput-object v3, v7, LKU0;->g:Ljava/lang/Object;

    iput v4, v7, LKU0;->c:F

    iput v5, v7, LKU0;->d:F

    iput v6, v7, LKU0;->e:F

    iget-object v0, p0, LS82;->f:LHw0;

    iget-object v0, v0, LHw0;->c:Ljava/lang/Object;

    check-cast v0, LwU1;

    check-cast v0, Ljava/lang/String;

    iget v1, p1, LKU0;->d:F

    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v1, v1, v2

    if-nez v1, :cond_0

    iget-object p1, p1, LKU0;->g:Ljava/lang/Object;

    :goto_0
    check-cast p1, LnV;

    goto :goto_1

    :cond_0
    iget-object p1, p1, LKU0;->f:Ljava/lang/Object;

    goto :goto_0

    :goto_1
    iget-object v1, p1, LnV;->b:Ljava/lang/String;

    iget v2, p1, LnV;->c:F

    iget v3, p1, LnV;->d:I

    iget v4, p1, LnV;->e:I

    iget v5, p1, LnV;->f:F

    iget v6, p1, LnV;->g:F

    iget v7, p1, LnV;->h:I

    iget v8, p1, LnV;->i:I

    iget v9, p1, LnV;->j:F

    iget-boolean v10, p1, LnV;->k:Z

    iget-object v11, p1, LnV;->l:Landroid/graphics/PointF;

    iget-object p1, p1, LnV;->m:Landroid/graphics/PointF;

    iget-object v12, p0, LS82;->g:LnV;

    iput-object v0, v12, LnV;->a:Ljava/lang/String;

    iput-object v1, v12, LnV;->b:Ljava/lang/String;

    iput v2, v12, LnV;->c:F

    iput v3, v12, LnV;->d:I

    iput v4, v12, LnV;->e:I

    iput v5, v12, LnV;->f:F

    iput v6, v12, LnV;->g:F

    iput v7, v12, LnV;->h:I

    iput v8, v12, LnV;->i:I

    iput v9, v12, LnV;->j:F

    iput-boolean v10, v12, LnV;->k:Z

    iput-object v11, v12, LnV;->l:Landroid/graphics/PointF;

    iput-object p1, v12, LnV;->m:Landroid/graphics/PointF;

    return-object v12
.end method
