.class public final Llm2;
.super Lkm2;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/List;

.field public final c:I

.field public final d:LRq;

.field public final e:F

.field public final f:LRq;

.field public final g:F

.field public final h:F

.field public final i:I

.field public final j:I

.field public final k:F

.field public final l:F

.field public final m:F

.field public final n:F


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;ILRq;FLRq;FFIIFFFF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llm2;->a:Ljava/lang/String;

    iput-object p2, p0, Llm2;->b:Ljava/util/List;

    iput p3, p0, Llm2;->c:I

    iput-object p4, p0, Llm2;->d:LRq;

    iput p5, p0, Llm2;->e:F

    iput-object p6, p0, Llm2;->f:LRq;

    iput p7, p0, Llm2;->g:F

    iput p8, p0, Llm2;->h:F

    iput p9, p0, Llm2;->i:I

    iput p10, p0, Llm2;->j:I

    iput p11, p0, Llm2;->k:F

    iput p12, p0, Llm2;->l:F

    iput p13, p0, Llm2;->m:F

    iput p14, p0, Llm2;->n:F

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_6

    const-class v2, Llm2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto/16 :goto_0

    :cond_1
    check-cast p1, Llm2;

    iget-object v2, p0, Llm2;->a:Ljava/lang/String;

    iget-object v3, p1, Llm2;->a:Ljava/lang/String;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    return v1

    :cond_2
    iget-object v2, p0, Llm2;->d:LRq;

    iget-object v3, p1, Llm2;->d:LRq;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    return v1

    :cond_3
    iget v2, p0, Llm2;->e:F

    iget v3, p1, Llm2;->e:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget-object v2, p0, Llm2;->f:LRq;

    iget-object v3, p1, Llm2;->f:LRq;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    return v1

    :cond_4
    iget v2, p0, Llm2;->g:F

    iget v3, p1, Llm2;->g:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->h:F

    iget v3, p1, Llm2;->h:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->i:I

    iget v3, p1, Llm2;->i:I

    if-ne v2, v3, :cond_6

    iget v2, p0, Llm2;->j:I

    iget v3, p1, Llm2;->j:I

    if-ne v2, v3, :cond_6

    iget v2, p0, Llm2;->k:F

    iget v3, p1, Llm2;->k:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->l:F

    iget v3, p1, Llm2;->l:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->m:F

    iget v3, p1, Llm2;->m:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->n:F

    iget v3, p1, Llm2;->n:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_6

    iget v2, p0, Llm2;->c:I

    iget v3, p1, Llm2;->c:I

    if-ne v2, v3, :cond_6

    iget-object v2, p0, Llm2;->b:Ljava/util/List;

    iget-object p1, p1, Llm2;->b:Ljava/util/List;

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v1

    :cond_5
    return v0

    :cond_6
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Llm2;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Llm2;->b:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, Llm2;->d:LRq;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget v3, p0, Llm2;->e:F

    invoke-static {v3, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget-object v3, p0, Llm2;->f:LRq;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Llm2;->g:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Llm2;->h:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Llm2;->i:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Llm2;->j:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Llm2;->k:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Llm2;->l:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Llm2;->m:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Llm2;->n:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v1, p0, Llm2;->c:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
