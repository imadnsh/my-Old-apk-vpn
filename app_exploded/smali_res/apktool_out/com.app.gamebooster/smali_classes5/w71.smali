.class final Lw71;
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
        "Lw71;",
        "Ll11;",
        "Lz71;",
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
.field public final a:Ls71;

.field public final b:Lv71;


# direct methods
.method public constructor <init>(Ls71;Lv71;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw71;->a:Ls71;

    iput-object p2, p0, Lw71;->b:Lv71;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, Lz71;

    iget-object v1, p0, Lw71;->a:Ls71;

    iget-object v2, p0, Lw71;->b:Lv71;

    invoke-direct {v0, v1, v2}, Lz71;-><init>(Ls71;Lv71;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lw71;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    check-cast p1, Lw71;

    iget-object v0, p1, Lw71;->a:Ls71;

    iget-object v2, p0, Lw71;->a:Ls71;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    return v1

    :cond_1
    iget-object p1, p1, Lw71;->b:Lv71;

    iget-object v0, p0, Lw71;->b:Lv71;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v1

    :cond_2
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lw71;->a:Ls71;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lw71;->b:Lv71;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "nestedScroll"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v0, "connection"

    iget-object v1, p0, Lw71;->a:Ls71;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatcher"

    iget-object v1, p0, Lw71;->b:Lv71;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 3

    check-cast p1, Lz71;

    iget-object v0, p0, Lw71;->a:Ls71;

    iput-object v0, p1, Lz71;->a:Ls71;

    iget-object v0, p1, Lz71;->b:Lv71;

    iget-object v1, v0, Lv71;->a:Lz71;

    const/4 v2, 0x0

    if-ne v1, p1, :cond_0

    iput-object v2, v0, Lv71;->a:Lz71;

    :cond_0
    iget-object v1, p0, Lw71;->b:Lv71;

    if-nez v1, :cond_1

    new-instance v0, Lv71;

    invoke-direct {v0}, Lv71;-><init>()V

    iput-object v0, p1, Lz71;->b:Lv71;

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iput-object v1, p1, Lz71;->b:Lv71;

    :cond_2
    :goto_0
    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p1, Lz71;->b:Lv71;

    iput-object p1, v0, Lv71;->a:Lz71;

    iput-object v2, v0, Lv71;->b:Lz71;

    iput-object v2, p1, Lz71;->c:Lz71;

    new-instance v1, Lma;

    const/16 v2, 0x14

    invoke-direct {v1, p1, v2}, Lma;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, Lv71;->c:LEI0;

    invoke-virtual {p1}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    iput-object p1, v0, Lv71;->d:LSG;

    :cond_3
    return-void
.end method
