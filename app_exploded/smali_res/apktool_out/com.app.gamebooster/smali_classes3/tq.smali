.class final Ltq;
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
        "Ltq;",
        "Ll11;",
        "Lwq;",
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
.field public final a:Ltb;


# direct methods
.method public constructor <init>(Ltb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltq;->a:Ltb;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, Lwq;

    iget-object v1, p0, Ltq;->a:Ltb;

    invoke-direct {v0, v1}, Lwq;-><init>(Ltb;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Ltq;

    if-eqz v0, :cond_0

    check-cast p1, Ltq;

    iget-object p1, p1, Ltq;->a:Ltb;

    iget-object v0, p0, Ltq;->a:Ltb;

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Ltq;->a:Ltb;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 1

    const-string v0, "requestRectangleBringIntoViewBridge"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    return-void
.end method

.method public final update(Lg11;)V
    .locals 2

    check-cast p1, Lwq;

    iget-object v0, p0, Ltq;->a:Ltb;

    iput-object v0, p1, Lwq;->a:Ltb;

    invoke-virtual {p1}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object p1, p1, Lwq;->b:Lt7;

    invoke-virtual {v0, p1}, Ltb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
