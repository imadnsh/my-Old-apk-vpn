.class public final Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/attributes/Shape;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0006\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;",
        "",
        "()V",
        "plain",
        "Lcom/adapty/ui/internal/ui/attributes/Shape;",
        "assetId",
        "",
        "plainAny",
        "value",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/attributes/Shape$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final plain(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/attributes/Shape;
    .locals 10

    const-string v0, "assetId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/attributes/Shape;

    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    invoke-virtual {v0, p1}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;->assetId(Ljava/lang/String;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    new-instance v3, Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;

    const/4 p1, 0x0

    invoke-direct {v3, p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;-><init>(Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V

    const/16 v8, 0x20

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v9}, Lcom/adapty/ui/internal/ui/attributes/Shape;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method

.method public final plainAny(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/attributes/Shape;
    .locals 10

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/attributes/Shape;

    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue;->Companion:Lcom/adapty/ui/internal/utils/VisualValue$Companion;

    new-instance v2, Lcom/adapty/ui/internal/utils/StringSource$Value;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/utils/StringSource$Value;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;->any(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object v2

    new-instance v3, Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;

    const/4 p1, 0x0

    invoke-direct {v3, p1}, Lcom/adapty/ui/internal/ui/attributes/Shape$Type$Rectangle;-><init>(Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;)V

    const/16 v8, 0x20

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v9}, Lcom/adapty/ui/internal/ui/attributes/Shape;-><init>(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$Type;Lcom/adapty/ui/internal/ui/attributes/Shape$Border;Lcom/adapty/ui/internal/ui/attributes/Shadow;Lcom/adapty/ui/internal/ui/attributes/Shadow;Ljava/lang/Float;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v1
.end method
