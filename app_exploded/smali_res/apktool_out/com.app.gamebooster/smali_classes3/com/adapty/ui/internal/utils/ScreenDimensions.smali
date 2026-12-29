.class public final Lcom/adapty/ui/internal/utils/ScreenDimensions;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0081\u0008\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000c\u001a\u00020\r2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0007\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/ScreenDimensions;",
        "",
        "widthDp",
        "",
        "heightDp",
        "(FF)V",
        "getHeightDp",
        "()F",
        "getWidthDp",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
        "Companion",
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
.field public static final Companion:Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;

.field private static final Zero:Lcom/adapty/ui/internal/utils/ScreenDimensions;


# instance fields
.field private final heightDp:F

.field private final widthDp:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->Companion:Lcom/adapty/ui/internal/utils/ScreenDimensions$Companion;

    new-instance v0, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lcom/adapty/ui/internal/utils/ScreenDimensions;-><init>(FF)V

    sput-object v0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->Zero:Lcom/adapty/ui/internal/utils/ScreenDimensions;

    return-void
.end method

.method public constructor <init>(FF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    iput p2, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    return-void
.end method

.method public static final synthetic access$getZero$cp()Lcom/adapty/ui/internal/utils/ScreenDimensions;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->Zero:Lcom/adapty/ui/internal/utils/ScreenDimensions;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/utils/ScreenDimensions;FFILjava/lang/Object;)Lcom/adapty/ui/internal/utils/ScreenDimensions;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget p1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget p2, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/utils/ScreenDimensions;->copy(FF)Lcom/adapty/ui/internal/utils/ScreenDimensions;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    return v0
.end method

.method public final component2()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    return v0
.end method

.method public final copy(FF)Lcom/adapty/ui/internal/utils/ScreenDimensions;
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    invoke-direct {v0, p1, p2}, Lcom/adapty/ui/internal/utils/ScreenDimensions;-><init>(FF)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/utils/ScreenDimensions;

    iget v1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    iget v3, p1, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    invoke-static {v1, v3}, Ljava/lang/Float;->compare(FF)I

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    iget p1, p1, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    invoke-static {v1, p1}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    if-eqz p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getHeightDp()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    return v0
.end method

.method public final getWidthDp()F
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    invoke-static {v1}, Ljava/lang/Float;->hashCode(F)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget v0, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->widthDp:F

    iget v1, p0, Lcom/adapty/ui/internal/utils/ScreenDimensions;->heightDp:F

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ScreenDimensions(widthDp="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", heightDp="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
