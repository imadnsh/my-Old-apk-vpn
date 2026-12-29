.class public final LGu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEg2;


# instance fields
.field public final a:LEg2;

.field public final b:LAx;

.field public final c:I


# direct methods
.method public constructor <init>(LEg2;LAx;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGu;->a:LEg2;

    iput-object p2, p0, LGu;->b:LAx;

    iput p3, p0, LGu;->c:I

    return-void
.end method


# virtual methods
.method public final F()LV02;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->F()LV02;

    move-result-object v0

    const-string v1, "getStorageManager(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final K()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final a()LEg2;
    .locals 1

    .line 3
    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->a()LEg2;

    move-result-object v0

    return-object v0
.end method

.method public final a()LlM;
    .locals 1

    .line 2
    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->a()LEg2;

    move-result-object v0

    return-object v0
.end method

.method public final a()Lzx;
    .locals 1

    .line 1
    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->a()LEg2;

    move-result-object v0

    return-object v0
.end method

.method public final c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0, p1, p2}, LlM;->c0(LpM;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f()LlM;
    .locals 1

    iget-object v0, p0, LGu;->b:LAx;

    return-object v0
.end method

.method public final getAnnotations()LUd;
    .locals 1

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, Lrd;->getAnnotations()LUd;

    move-result-object v0

    return-object v0
.end method

.method public final getIndex()I
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->getIndex()I

    move-result v0

    iget v1, p0, LGu;->c:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final getName()Lo41;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LlM;->getName()Lo41;

    move-result-object v0

    const-string v1, "getName(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getSource()LIX1;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LnM;->getSource()LIX1;

    move-result-object v0

    const-string v1, "getSource(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getUpperBounds()Ljava/util/List;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->getUpperBounds()Ljava/util/List;

    move-result-object v0

    const-string v1, "getUpperBounds(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final h()LKU1;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, Lzx;->h()LKU1;

    move-result-object v0

    const-string v1, "getDefaultType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final o()Lig2;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v0

    const-string v1, "getTypeConstructor(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final p()Z
    .locals 1

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->p()Z

    move-result v0

    return v0
.end method

.method public final s()LRl2;
    .locals 2

    iget-object v0, p0, LGu;->a:LEg2;

    invoke-interface {v0}, LEg2;->s()LRl2;

    move-result-object v0

    const-string v1, "getVariance(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LGu;->a:LEg2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "[inner-copy]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
