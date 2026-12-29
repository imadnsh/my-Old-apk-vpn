.class public final Lxl2;
.super Lxm;
.source "SourceFile"


# instance fields
.field public final i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHw0;Ljava/lang/Object;)V
    .locals 1

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {p0, v0}, Lxm;-><init>(Ljava/util/List;)V

    invoke-virtual {p0, p1}, Lxm;->j(LHw0;)V

    iput-object p2, p0, Lxl2;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b()F
    .locals 1

    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lxm;->e:LHw0;

    iget-object v3, p0, Lxl2;->i:Ljava/lang/Object;

    iget v5, p0, Lxm;->d:F

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v4, v3

    move v6, v5

    move v7, v5

    invoke-virtual/range {v0 .. v7}, LHw0;->G(FFLjava/lang/Object;Ljava/lang/Object;FFF)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final f(LRG0;F)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lxm;->e:LHw0;

    if-eqz v0, :cond_0

    invoke-super {p0}, Lxm;->h()V

    :cond_0
    return-void
.end method

.method public final i(F)V
    .locals 0

    iput p1, p0, Lxm;->d:F

    return-void
.end method
