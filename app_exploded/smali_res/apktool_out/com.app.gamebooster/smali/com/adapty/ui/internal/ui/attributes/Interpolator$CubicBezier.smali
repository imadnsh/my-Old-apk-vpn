.class public final Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;
.super Lcom/adapty/ui/internal/ui/attributes/Interpolator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/attributes/Interpolator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CubicBezier"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\t\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;",
        "Lcom/adapty/ui/internal/ui/attributes/Interpolator;",
        "a",
        "",
        "b",
        "c",
        "d",
        "(FFFF)V",
        "getA",
        "()F",
        "getB",
        "getC",
        "getD",
        "component1",
        "component2",
        "component3",
        "component4",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
        "",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F


# direct methods
.method public constructor <init>(FFFF)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/adapty/ui/internal/ui/attributes/Interpolator;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput p1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    iput p2, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    iput p3, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;FFFFILjava/lang/Object;)Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget p1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget p3, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget p4, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->copy(FFFF)Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    return v0
.end method

.method public final component2()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    return v0
.end method

.method public final component3()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    return v0
.end method

.method public final component4()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    return v0
.end method

.method public final copy(FFFF)Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;-><init>(FFFF)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;

    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    iget v3, p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    iget v3, p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    iget v3, p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    iget p1, p1, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    if-eqz p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getA()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    return v0
.end method

.method public final getB()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    return v0
.end method

.method public final getC()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    return v0
.end method

.method public final getD()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    return v0
.end method

.method public hashCode()I
    .locals 3

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v2, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    invoke-static {v2, v0, v1}, LxM;->b(FII)I

    move-result v0

    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget v0, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->a:F

    iget v1, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->b:F

    iget v2, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->c:F

    iget v3, p0, Lcom/adapty/ui/internal/ui/attributes/Interpolator$CubicBezier;->d:F

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "CubicBezier(a="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", b="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", c="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", d="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
