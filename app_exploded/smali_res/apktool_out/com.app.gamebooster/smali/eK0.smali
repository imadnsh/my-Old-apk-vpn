.class public final LeK0;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LeK0;",
        "Ll11;",
        "LfK0;",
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
.field public final a:F

.field public final b:Z


# direct methods
.method public constructor <init>(FZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LeK0;->a:F

    iput-boolean p2, p0, LeK0;->b:Z

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LfK0;

    invoke-direct {v0}, Lg11;-><init>()V

    iget v1, p0, LeK0;->a:F

    iput v1, v0, LfK0;->a:F

    iget-boolean v1, p0, LeK0;->b:Z

    iput-boolean v1, v0, LfK0;->b:Z

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LeK0;

    if-eqz v1, :cond_1

    check-cast p1, LeK0;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    const/4 v1, 0x0

    if-nez p1, :cond_2

    return v1

    :cond_2
    iget v2, p0, LeK0;->a:F

    iget v3, p1, LeK0;->a:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_3

    iget-boolean v2, p0, LeK0;->b:Z

    iget-boolean p1, p1, LeK0;->b:Z

    if-ne v2, p1, :cond_3

    return v0

    :cond_3
    return v1
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LeK0;->a:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, LeK0;->b:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 3

    const-string v0, "weight"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    iget v1, p0, LeK0;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    iput-object v2, p1, Lcx0;->b:Ljava/lang/Object;

    iget-object p1, p1, Lcx0;->c:Loi;

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LeK0;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "fill"

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LfK0;

    iget v0, p0, LeK0;->a:F

    iput v0, p1, LfK0;->a:F

    iget-boolean v0, p0, LeK0;->b:Z

    iput-boolean v0, p1, LfK0;->b:Z

    return-void
.end method
