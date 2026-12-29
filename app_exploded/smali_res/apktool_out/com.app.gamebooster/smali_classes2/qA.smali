.class final LqA;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LqA;",
        "Ll11;",
        "LtA;",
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
.field public final a:Ls31;

.field public final b:Lte0;


# direct methods
.method public constructor <init>(Lte0;Ls31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LqA;->a:Ls31;

    iput-object p1, p0, LqA;->b:Lte0;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, LtA;

    iget-object v1, p0, LqA;->b:Lte0;

    iget-object v2, p0, LqA;->a:Ls31;

    invoke-direct {v0, v1, v2}, LtA;-><init>(Lte0;Ls31;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const-class v1, LqA;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    if-eq v1, v2, :cond_2

    goto :goto_0

    :cond_2
    check-cast p1, LqA;

    iget-object v1, p0, LqA;->a:Ls31;

    iget-object v2, p1, LqA;->a:Ls31;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v1, p0, LqA;->b:Lte0;

    iget-object p1, p1, LqA;->b:Lte0;

    if-eq v1, p1, :cond_4

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LqA;->a:Ls31;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    mul-int/lit16 v1, v1, 0x3c1

    const/16 v2, 0x1f

    invoke-static {v1, v2, v0}, Lt92;->e(IIZ)I

    move-result v0

    const/16 v1, 0x745f

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, LqA;->b:Lte0;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    const v0, 0xe1781

    mul-int/2addr v1, v0

    invoke-static {v2}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 4

    const-string v0, "combinedClickable"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const/4 v0, 0x0

    const-string v1, "indicationNodeFactory"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "interactionSource"

    iget-object v2, p0, LqA;->a:Ls31;

    invoke-virtual {p1, v2, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "enabled"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onClickLabel"

    invoke-virtual {p1, v0, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "role"

    invoke-virtual {p1, v0, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onClick"

    iget-object v3, p0, LqA;->b:Lte0;

    invoke-virtual {p1, v3, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onDoubleClick"

    invoke-virtual {p1, v0, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLongClick"

    invoke-virtual {p1, v0, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "onLongClickLabel"

    invoke-virtual {p1, v0, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hapticFeedbackEnabled"

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 8

    move-object v0, p1

    check-cast v0, LtA;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean p1, v0, Lj0;->h:Z

    const/4 v4, 0x1

    if-eq p1, v4, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, LqA;->a:Ls31;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v7, p0, LqA;->b:Lte0;

    invoke-virtual/range {v0 .. v7}, Lj0;->F0(Ls31;LNu0;ZZLjava/lang/String;LqJ1;Lte0;)V

    if-eqz p1, :cond_1

    iget-object p1, v0, Lj0;->l:LZ32;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LZ32;->t0()V

    :cond_1
    return-void
.end method
