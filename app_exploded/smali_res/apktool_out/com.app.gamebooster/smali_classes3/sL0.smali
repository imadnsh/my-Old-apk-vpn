.class final LsL0;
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
        "LsL0;",
        "Ll11;",
        "LvL0;",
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
.field public final a:LwL0;

.field public final b:LxZ1;

.field public final c:LFg1;


# direct methods
.method public constructor <init>(LwL0;LxZ1;LFg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsL0;->a:LwL0;

    iput-object p2, p0, LsL0;->b:LxZ1;

    iput-object p3, p0, LsL0;->c:LFg1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LvL0;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, LsL0;->a:LwL0;

    iput-object v1, v0, LvL0;->a:LwL0;

    iget-object v1, p0, LsL0;->b:LxZ1;

    iput-object v1, v0, LvL0;->b:LxZ1;

    iget-object v1, p0, LsL0;->c:LFg1;

    iput-object v1, v0, LvL0;->c:LFg1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LsL0;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LsL0;

    iget-object v0, p1, LsL0;->a:LwL0;

    iget-object v1, p0, LsL0;->a:LwL0;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LsL0;->b:LxZ1;

    iget-object v1, p1, LsL0;->b:LxZ1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LsL0;->c:LFg1;

    iget-object p1, p1, LsL0;->c:LFg1;

    if-eq v0, p1, :cond_4

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_4
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LsL0;->a:LwL0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LsL0;->b:LxZ1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    const/4 v0, 0x0

    invoke-static {v2, v1, v0}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v1, p0, LsL0;->c:LFg1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LvL0;

    iget-object v0, p0, LsL0;->a:LwL0;

    iput-object v0, p1, LvL0;->a:LwL0;

    iget-object v0, p0, LsL0;->b:LxZ1;

    iput-object v0, p1, LvL0;->b:LxZ1;

    iget-object v0, p0, LsL0;->c:LFg1;

    iput-object v0, p1, LvL0;->c:LFg1;

    return-void
.end method
