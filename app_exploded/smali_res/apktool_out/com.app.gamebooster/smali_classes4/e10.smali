.class final Le10;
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
        "Le10;",
        "Ll11;",
        "Ln10;",
        "animation"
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
.field public final a:Lde2;

.field public final b:LVd2;

.field public final c:LVd2;

.field public final d:LVd2;

.field public final e:Lo10;

.field public final f:LP30;

.field public final g:Lte0;

.field public final h:Lf10;


# direct methods
.method public constructor <init>(Lde2;LVd2;LVd2;LVd2;Lo10;LP30;Lte0;Lf10;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le10;->a:Lde2;

    iput-object p2, p0, Le10;->b:LVd2;

    iput-object p3, p0, Le10;->c:LVd2;

    iput-object p4, p0, Le10;->d:LVd2;

    iput-object p5, p0, Le10;->e:Lo10;

    iput-object p6, p0, Le10;->f:LP30;

    iput-object p7, p0, Le10;->g:Lte0;

    iput-object p8, p0, Le10;->h:Lf10;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 9

    new-instance v0, Ln10;

    iget-object v7, p0, Le10;->g:Lte0;

    iget-object v8, p0, Le10;->h:Lf10;

    iget-object v1, p0, Le10;->a:Lde2;

    iget-object v2, p0, Le10;->b:LVd2;

    iget-object v3, p0, Le10;->c:LVd2;

    iget-object v4, p0, Le10;->d:LVd2;

    iget-object v5, p0, Le10;->e:Lo10;

    iget-object v6, p0, Le10;->f:LP30;

    invoke-direct/range {v0 .. v8}, Ln10;-><init>(Lde2;LVd2;LVd2;LVd2;Lo10;LP30;Lte0;Lf10;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Le10;

    if-eqz v0, :cond_0

    check-cast p1, Le10;

    iget-object v0, p1, Le10;->a:Lde2;

    iget-object v1, p0, Le10;->a:Lde2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->b:LVd2;

    iget-object v1, p0, Le10;->b:LVd2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->c:LVd2;

    iget-object v1, p0, Le10;->c:LVd2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->d:LVd2;

    iget-object v1, p0, Le10;->d:LVd2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->e:Lo10;

    iget-object v1, p0, Le10;->e:Lo10;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->f:LP30;

    iget-object v1, p0, Le10;->f:LP30;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Le10;->g:Lte0;

    iget-object v1, p0, Le10;->g:Lte0;

    if-ne v0, v1, :cond_0

    iget-object p1, p1, Le10;->h:Lf10;

    iget-object v0, p0, Le10;->h:Lf10;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Le10;->a:Lde2;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    const/4 v1, 0x0

    iget-object v2, p0, Le10;->b:LVd2;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Le10;->c:LVd2;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Le10;->d:LVd2;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_2
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Le10;->e:Lo10;

    iget-object v1, v1, Lo10;->a:Lee2;

    invoke-virtual {v1}, Lee2;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Le10;->f:LP30;

    iget-object v0, v0, LP30;->a:Lee2;

    invoke-virtual {v0}, Lee2;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Le10;->g:Lte0;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Le10;->h:Lf10;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "enterExitTransition"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "transition"

    iget-object v1, p0, Le10;->a:Lde2;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sizeAnimation"

    iget-object v1, p0, Le10;->b:LVd2;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offsetAnimation"

    iget-object v1, p0, Le10;->c:LVd2;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "slideAnimation"

    iget-object v1, p0, Le10;->d:LVd2;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enter"

    iget-object v1, p0, Le10;->e:Lo10;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "exit"

    iget-object v1, p0, Le10;->f:LP30;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "graphicsLayerBlock"

    iget-object v1, p0, Le10;->h:Lf10;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, Ln10;

    iget-object v0, p0, Le10;->a:Lde2;

    iput-object v0, p1, Ln10;->b:Lde2;

    iget-object v0, p0, Le10;->b:LVd2;

    iput-object v0, p1, Ln10;->c:LVd2;

    iget-object v0, p0, Le10;->c:LVd2;

    iput-object v0, p1, Ln10;->d:LVd2;

    iget-object v0, p0, Le10;->d:LVd2;

    iput-object v0, p1, Ln10;->e:LVd2;

    iget-object v0, p0, Le10;->e:Lo10;

    iput-object v0, p1, Ln10;->f:Lo10;

    iget-object v0, p0, Le10;->f:LP30;

    iput-object v0, p1, Ln10;->g:LP30;

    iget-object v0, p0, Le10;->g:Lte0;

    iput-object v0, p1, Ln10;->h:Lte0;

    iget-object v0, p0, Le10;->h:Lf10;

    iput-object v0, p1, Ln10;->i:Lf10;

    return-void
.end method
