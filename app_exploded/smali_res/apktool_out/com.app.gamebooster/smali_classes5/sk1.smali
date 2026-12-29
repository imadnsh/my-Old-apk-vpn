.class final Lsk1;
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
        "Lsk1;",
        "Ll11;",
        "Luk1;",
        "foundation-layout"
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
.field public final a:Lrk1;

.field public final b:LjV0;


# direct methods
.method public constructor <init>(Lrk1;LjV0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsk1;->a:Lrk1;

    iput-object p2, p0, Lsk1;->b:LjV0;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, Luk1;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Lsk1;->a:Lrk1;

    iput-object v1, v0, Luk1;->a:Lrk1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lsk1;

    if-eqz v0, :cond_0

    check-cast p1, Lsk1;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    iget-object v0, p0, Lsk1;->a:Lrk1;

    iget-object p1, p1, Lsk1;->a:Lrk1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lsk1;->a:Lrk1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 1

    iget-object v0, p0, Lsk1;->b:LjV0;

    invoke-virtual {v0, p1}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, Luk1;

    iget-object v0, p0, Lsk1;->a:Lrk1;

    iput-object v0, p1, Luk1;->a:Lrk1;

    return-void
.end method
