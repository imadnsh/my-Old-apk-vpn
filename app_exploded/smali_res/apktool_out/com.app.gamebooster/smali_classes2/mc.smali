.class final Lmc;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u0000*\u0004\u0008\u0001\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u00030\u0002\u00a8\u0006\u0004"
    }
    d2 = {
        "Lmc;",
        "S",
        "Ll11;",
        "Lpc;",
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
.field public final a:LVd2;

.field public final b:LV31;

.field public final c:Lqc;


# direct methods
.method public constructor <init>(LVd2;LV31;Lqc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmc;->a:LVd2;

    iput-object p2, p0, Lmc;->b:LV31;

    iput-object p3, p0, Lmc;->c:Lqc;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 3

    new-instance v0, Lpc;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LWy0;-><init>(I)V

    iget-object v1, p0, Lmc;->a:LVd2;

    iput-object v1, v0, Lpc;->b:LVd2;

    iget-object v1, p0, Lmc;->b:LV31;

    iput-object v1, v0, Lpc;->c:LV31;

    iget-object v1, p0, Lmc;->c:Lqc;

    iput-object v1, v0, Lpc;->d:Lqc;

    sget-wide v1, Lfc;->a:J

    iput-wide v1, v0, Lpc;->e:J

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Lmc;

    if-eqz v0, :cond_0

    check-cast p1, Lmc;

    iget-object v0, p1, Lmc;->a:LVd2;

    iget-object v1, p0, Lmc;->a:LVd2;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p1, Lmc;->b:LV31;

    iget-object v0, p0, Lmc;->b:LV31;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lmc;->c:Lqc;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lmc;->a:LVd2;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lmc;->b:LV31;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 3

    const-string v0, "sizeTransform"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    const-string v1, "sizeAnimation"

    iget-object v2, p0, Lmc;->a:LVd2;

    invoke-virtual {p1, v2, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lmc;->b:LV31;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    iget-object v1, p0, Lmc;->c:Lqc;

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, Lpc;

    iget-object v0, p0, Lmc;->a:LVd2;

    iput-object v0, p1, Lpc;->b:LVd2;

    iget-object v0, p0, Lmc;->b:LV31;

    iput-object v0, p1, Lpc;->c:LV31;

    iget-object v0, p0, Lmc;->c:Lqc;

    iput-object v0, p1, Lpc;->d:Lqc;

    return-void
.end method
