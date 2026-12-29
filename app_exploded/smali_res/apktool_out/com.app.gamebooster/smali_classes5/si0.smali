.class final Lsi0;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lsi0;",
        "Ll11;",
        "LBU1;",
        "ui"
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
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:J

.field public final g:LAS1;

.field public final h:Z

.field public final i:J

.field public final j:J


# direct methods
.method public constructor <init>(FFFFFJLAS1;ZJJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lsi0;->a:F

    iput p2, p0, Lsi0;->b:F

    iput p3, p0, Lsi0;->c:F

    iput p4, p0, Lsi0;->d:F

    iput p5, p0, Lsi0;->e:F

    iput-wide p6, p0, Lsi0;->f:J

    iput-object p8, p0, Lsi0;->g:LAS1;

    iput-boolean p9, p0, Lsi0;->h:Z

    iput-wide p10, p0, Lsi0;->i:J

    iput-wide p12, p0, Lsi0;->j:J

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LBU1;

    invoke-direct {v0}, Lg11;-><init>()V

    iget v1, p0, Lsi0;->a:F

    iput v1, v0, LBU1;->a:F

    iget v1, p0, Lsi0;->b:F

    iput v1, v0, LBU1;->b:F

    iget v1, p0, Lsi0;->c:F

    iput v1, v0, LBU1;->c:F

    iget v1, p0, Lsi0;->d:F

    iput v1, v0, LBU1;->d:F

    iget v1, p0, Lsi0;->e:F

    iput v1, v0, LBU1;->e:F

    const/high16 v1, 0x41000000    # 8.0f

    iput v1, v0, LBU1;->f:F

    iget-wide v1, p0, Lsi0;->f:J

    iput-wide v1, v0, LBU1;->g:J

    iget-object v1, p0, Lsi0;->g:LAS1;

    iput-object v1, v0, LBU1;->h:LAS1;

    iget-boolean v1, p0, Lsi0;->h:Z

    iput-boolean v1, v0, LBU1;->i:Z

    iget-wide v1, p0, Lsi0;->i:J

    iput-wide v1, v0, LBU1;->j:J

    iget-wide v1, p0, Lsi0;->j:J

    iput-wide v1, v0, LBU1;->k:J

    const/4 v1, 0x3

    iput v1, v0, LBU1;->l:I

    new-instance v1, LUc1;

    const/16 v2, 0x8

    invoke-direct {v1, v0, v2}, LUc1;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LBU1;->m:LUc1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    goto/16 :goto_1

    :cond_0
    instance-of v0, p1, Lsi0;

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    check-cast p1, Lsi0;

    iget v0, p0, Lsi0;->a:F

    iget v1, p1, Lsi0;->a:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_2

    goto/16 :goto_0

    :cond_2
    iget v0, p0, Lsi0;->b:F

    iget v1, p1, Lsi0;->b:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_3

    goto/16 :goto_0

    :cond_3
    iget v0, p0, Lsi0;->c:F

    iget v1, p1, Lsi0;->c:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_4

    goto/16 :goto_0

    :cond_4
    const/4 v0, 0x0

    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_5

    goto/16 :goto_0

    :cond_5
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_0

    :cond_6
    iget v1, p0, Lsi0;->d:F

    iget v2, p1, Lsi0;->d:F

    invoke-static {v1, v2}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_7

    goto :goto_0

    :cond_7
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_0

    :cond_8
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_9

    goto :goto_0

    :cond_9
    iget v0, p0, Lsi0;->e:F

    iget v1, p1, Lsi0;->e:F

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_0

    :cond_a
    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-eqz v0, :cond_b

    goto :goto_0

    :cond_b
    iget-wide v0, p0, Lsi0;->f:J

    iget-wide v2, p1, Lsi0;->f:J

    invoke-static {v0, v1, v2, v3}, LGd2;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_c

    goto :goto_0

    :cond_c
    iget-object v0, p0, Lsi0;->g:LAS1;

    iget-object v1, p1, Lsi0;->g:LAS1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_0

    :cond_d
    iget-boolean v0, p0, Lsi0;->h:Z

    iget-boolean v1, p1, Lsi0;->h:Z

    if-eq v0, v1, :cond_e

    goto :goto_0

    :cond_e
    iget-wide v0, p0, Lsi0;->i:J

    iget-wide v2, p1, Lsi0;->i:J

    invoke-static {v0, v1, v2, v3}, Lzz;->c(JJ)Z

    move-result v0

    if-nez v0, :cond_f

    goto :goto_0

    :cond_f
    iget-wide v0, p0, Lsi0;->j:J

    iget-wide v2, p1, Lsi0;->j:J

    invoke-static {v0, v1, v2, v3}, Lzz;->c(JJ)Z

    move-result p1

    if-nez p1, :cond_10

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_10
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget v0, p0, Lsi0;->a:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lsi0;->b:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Lsi0;->c:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v3, p0, Lsi0;->d:F

    invoke-static {v3, v0, v1}, LxM;->b(FII)I

    move-result v0

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Lsi0;->e:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    sget v2, LGd2;->c:I

    iget-wide v2, p0, Lsi0;->f:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v2, p0, Lsi0;->g:LAS1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, Lsi0;->h:Z

    const/16 v3, 0x3c1

    invoke-static {v2, v3, v0}, Lt92;->e(IIZ)I

    move-result v0

    sget v2, Lzz;->h:I

    iget-wide v2, p0, Lsi0;->i:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, Lsi0;->j:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    const/4 v2, 0x3

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 4

    const-string v0, "graphicsLayer"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget v0, p0, Lsi0;->a:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "scaleX"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lsi0;->b:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "scaleY"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lsi0;->c:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "alpha"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "translationX"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "translationY"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, p0, Lsi0;->d:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const-string v2, "shadowElevation"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "rotationX"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "rotationY"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lsi0;->e:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "rotationZ"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const-string v1, "cameraDistance"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGd2;

    iget-wide v1, p0, Lsi0;->f:J

    invoke-direct {v0, v1, v2}, LGd2;-><init>(J)V

    const-string v1, "transformOrigin"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "shape"

    iget-object v1, p0, Lsi0;->g:LAS1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lsi0;->h:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "clip"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const-string v1, "renderEffect"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lzz;

    iget-wide v2, p0, Lsi0;->i:J

    invoke-direct {v1, v2, v3}, Lzz;-><init>(J)V

    const-string v2, "ambientShadowColor"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lzz;

    iget-wide v2, p0, Lsi0;->j:J

    invoke-direct {v1, v2, v3}, Lzz;-><init>(J)V

    const-string v2, "spotShadowColor"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LtC;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-string v2, "compositingStrategy"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LOo;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-string v2, "blendMode"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "colorFilter"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GraphicsLayerElement(scaleX="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lsi0;->a:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", scaleY="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lsi0;->b:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", alpha="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lsi0;->c:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", translationX=0.0, translationY=0.0, shadowElevation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lsi0;->d:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", rotationX=0.0, rotationY=0.0, rotationZ="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lsi0;->e:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", cameraDistance=8.0, transformOrigin="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lsi0;->f:J

    invoke-static {v1, v2}, LGd2;->d(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", shape="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsi0;->g:LAS1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", clip="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lsi0;->h:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", renderEffect=null, ambientShadowColor="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lsi0;->i:J

    const-string v3, ", spotShadowColor="

    invoke-static {v1, v2, v3, v0}, LGD0;->r(JLjava/lang/String;Ljava/lang/StringBuilder;)V

    iget-wide v1, p0, Lsi0;->j:J

    invoke-static {v1, v2}, Lzz;->i(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", compositingStrategy=CompositingStrategy(value=0), blendMode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v1, 0x3

    invoke-static {v1}, LOo;->a(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", colorFilter=null)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, LBU1;

    iget v0, p0, Lsi0;->a:F

    iput v0, p1, LBU1;->a:F

    iget v0, p0, Lsi0;->b:F

    iput v0, p1, LBU1;->b:F

    iget v0, p0, Lsi0;->c:F

    iput v0, p1, LBU1;->c:F

    iget v0, p0, Lsi0;->d:F

    iput v0, p1, LBU1;->d:F

    iget v0, p0, Lsi0;->e:F

    iput v0, p1, LBU1;->e:F

    const/high16 v0, 0x41000000    # 8.0f

    iput v0, p1, LBU1;->f:F

    iget-wide v0, p0, Lsi0;->f:J

    iput-wide v0, p1, LBU1;->g:J

    iget-object v0, p0, Lsi0;->g:LAS1;

    iput-object v0, p1, LBU1;->h:LAS1;

    iget-boolean v0, p0, Lsi0;->h:Z

    iput-boolean v0, p1, LBU1;->i:Z

    iget-wide v0, p0, Lsi0;->i:J

    iput-wide v0, p1, LBU1;->j:J

    iget-wide v0, p0, Lsi0;->j:J

    iput-wide v0, p1, LBU1;->k:J

    const/4 v0, 0x3

    iput v0, p1, LBU1;->l:I

    iget-object v0, p1, LBU1;->m:LUc1;

    invoke-interface {p1}, LJQ;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    invoke-static {p1, v1}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object p1

    iget-object p1, p1, Lk91;->p:Lk91;

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lk91;->s1(Lkotlin/jvm/functions/Function1;Z)V

    :cond_1
    :goto_0
    return-void
.end method
