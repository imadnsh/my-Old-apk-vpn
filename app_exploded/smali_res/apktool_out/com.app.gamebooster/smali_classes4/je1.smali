.class final Lje1;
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
        "Lje1;",
        "Ll11;",
        "Lke1;",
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
.field public final a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 7

    new-instance v0, Lke1;

    invoke-direct {v0}, Lg11;-><init>()V

    iget-object v1, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    iput-object v1, v0, Lke1;->a:Lkotlin/jvm/functions/Function1;

    const/high16 v1, -0x80000000

    int-to-long v1, v1

    const/16 v3, 0x20

    shl-long v3, v1, v3

    const-wide v5, 0xffffffffL

    and-long/2addr v1, v5

    or-long/2addr v1, v3

    iput-wide v1, v0, Lke1;->b:J

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lje1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lje1;

    iget-object p1, p1, Lje1;->a:Lkotlin/jvm/functions/Function1;

    iget-object v1, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    if-ne v1, p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 2

    const-string v0, "onSizeChanged"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    iget-object v1, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 6

    check-cast p1, Lke1;

    iget-object v0, p0, Lje1;->a:Lkotlin/jvm/functions/Function1;

    iput-object v0, p1, Lke1;->a:Lkotlin/jvm/functions/Function1;

    const/high16 v0, -0x80000000

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long v2, v0, v2

    const-wide v4, 0xffffffffL

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    iput-wide v0, p1, Lke1;->b:J

    return-void
.end method
