.class public final LDy;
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0080\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LDy;",
        "Ll11;",
        "LLy;",
        "material3_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LF7;

.field public final b:Z

.field public final c:I


# direct methods
.method public constructor <init>(LF7;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDy;->a:LF7;

    iput-boolean p2, p0, LDy;->b:Z

    iput p3, p0, LDy;->c:I

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 4

    new-instance v0, LLy;

    iget-boolean v1, p0, LDy;->b:Z

    iget v2, p0, LDy;->c:I

    iget-object v3, p0, LDy;->a:LF7;

    invoke-direct {v0, v3, v1, v2}, LLy;-><init>(LF7;ZI)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LDy;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LDy;

    iget-object v1, p0, LDy;->a:LF7;

    iget-object v3, p1, LDy;->a:LF7;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, LDy;->b:Z

    iget-boolean v3, p1, LDy;->b:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget v1, p0, LDy;->c:I

    iget p1, p1, LDy;->c:I

    if-ne v1, p1, :cond_4

    return v0

    :cond_4
    return v2
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LDy;->a:LF7;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-boolean v2, p0, LDy;->b:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget v1, p0, LDy;->c:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ClockDialModifier(state="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LDy;->a:LF7;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", autoSwitchToMinute="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LDy;->b:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", selection="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LDy;->c:I

    if-nez v1, :cond_0

    const-string v1, "Hour"

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    const-string v1, "Minute"

    goto :goto_0

    :cond_1
    const-string v1, ""

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final update(Lg11;)V
    .locals 3

    check-cast p1, LLy;

    iget-object v0, p0, LDy;->a:LF7;

    iput-object v0, p1, LLy;->c:LF7;

    iget-boolean v1, p0, LDy;->b:Z

    iput-boolean v1, p1, LLy;->d:Z

    iget v1, p1, LLy;->e:I

    iget v2, p0, LDy;->c:I

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    iput v2, p1, LLy;->e:I

    invoke-virtual {p1}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance v1, LKy;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LKy;-><init>(LF7;LyF;)V

    const/4 v0, 0x3

    invoke-static {p1, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
