.class final LNN1;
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
        "LNN1;",
        "Ll11;",
        "LcO1;",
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
.field public final a:LdO1;

.field public final b:LFg1;

.field public final c:Z

.field public final d:Z

.field public final e:Ls31;


# direct methods
.method public constructor <init>(LdO1;LFg1;ZZLs31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNN1;->a:LdO1;

    iput-object p2, p0, LNN1;->b:LFg1;

    iput-boolean p3, p0, LNN1;->c:Z

    iput-boolean p4, p0, LNN1;->d:Z

    iput-object p5, p0, LNN1;->e:Ls31;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 9

    new-instance v0, LcO1;

    iget-object v4, p0, LNN1;->e:Ls31;

    const/4 v2, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    iget-object v5, p0, LNN1;->b:LFg1;

    iget-object v6, p0, LNN1;->a:LdO1;

    iget-boolean v7, p0, LNN1;->c:Z

    iget-boolean v8, p0, LNN1;->d:Z

    invoke-direct/range {v0 .. v8}, LcO1;-><init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LNN1;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LNN1;

    iget-object v0, p1, LNN1;->a:LdO1;

    iget-object v1, p0, LNN1;->a:LdO1;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LNN1;->b:LFg1;

    iget-object v1, p1, LNN1;->b:LFg1;

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_3
    iget-boolean v0, p0, LNN1;->c:Z

    iget-boolean v1, p1, LNN1;->c:Z

    if-eq v0, v1, :cond_4

    goto :goto_0

    :cond_4
    iget-boolean v0, p0, LNN1;->d:Z

    iget-boolean v1, p1, LNN1;->d:Z

    if-eq v0, v1, :cond_5

    goto :goto_0

    :cond_5
    iget-object v0, p0, LNN1;->e:Ls31;

    iget-object p1, p1, LNN1;->e:Ls31;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_6
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, LNN1;->a:LdO1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LNN1;->b:LFg1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    const/16 v0, 0x3c1

    mul-int/2addr v2, v0

    iget-boolean v3, p0, LNN1;->c:Z

    invoke-static {v2, v1, v3}, Lt92;->e(IIZ)I

    move-result v2

    iget-boolean v3, p0, LNN1;->d:Z

    invoke-static {v2, v0, v3}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, LNN1;->e:Ls31;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 3

    const-string v0, "scrollable"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "orientation"

    iget-object v1, p0, LNN1;->b:LFg1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "state"

    iget-object v1, p0, LNN1;->a:LdO1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const-string v1, "overscrollEffect"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v1, p0, LNN1;->c:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "enabled"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v1, p0, LNN1;->d:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "reverseDirection"

    invoke-virtual {p1, v1, v2}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "flingBehavior"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "interactionSource"

    iget-object v2, p0, LNN1;->e:Ls31;

    invoke-virtual {p1, v2, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "bringIntoViewSpec"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 9

    move-object v0, p1

    check-cast v0, LcO1;

    iget-object v4, p0, LNN1;->e:Ls31;

    const/4 v2, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    iget-object v5, p0, LNN1;->b:LFg1;

    iget-object v6, p0, LNN1;->a:LdO1;

    iget-boolean v7, p0, LNN1;->c:Z

    iget-boolean v8, p0, LNN1;->d:Z

    invoke-virtual/range {v0 .. v8}, LcO1;->M0(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZ)V

    return-void
.end method
