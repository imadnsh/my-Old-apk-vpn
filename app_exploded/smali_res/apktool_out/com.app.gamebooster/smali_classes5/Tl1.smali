.class final LTl1;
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
        "LTl1;",
        "Ll11;",
        "LUl1;",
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
.field public final a:LLl1;


# direct methods
.method public constructor <init>(LLl1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTl1;->a:LLl1;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 2

    new-instance v0, LUl1;

    invoke-direct {v0}, Lg11;-><init>()V

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, v0, LUl1;->a:F

    iget-object v1, p0, LTl1;->a:LLl1;

    iput-object v1, v0, LUl1;->b:LLl1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    instance-of v0, p1, LTl1;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LTl1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LTl1;->a:LLl1;

    iget-object p1, p1, LTl1;->a:LLl1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LTl1;->a:LLl1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    mul-int/lit16 v0, v0, 0x3c1

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 1

    const-string v0, "fillParentMaxWidth"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iput-object v0, p1, Lcx0;->b:Ljava/lang/Object;

    return-void
.end method

.method public final update(Lg11;)V
    .locals 1

    check-cast p1, LUl1;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p1, LUl1;->a:F

    iget-object v0, p0, LTl1;->a:LLl1;

    iput-object v0, p1, LUl1;->b:LLl1;

    return-void
.end method
