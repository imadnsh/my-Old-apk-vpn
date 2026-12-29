.class public final Lcom/adapty/ui/internal/utils/VisualValue$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/utils/VisualValue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\u0008\t\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/VisualValue$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/adapty/ui/internal/utils/StringSource;",
        "source",
        "Lcom/adapty/ui/internal/utils/VisualValue;",
        "any",
        "(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;",
        "assetId",
        "",
        "(Ljava/lang/String;)Lcom/adapty/ui/internal/utils/VisualValue;",
        "LcG1;",
        "ColorRegex",
        "LcG1;",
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
    invoke-direct {p0}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final any(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 3

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/utils/VisualValue;

    sget-object v1, Lcom/adapty/ui/internal/utils/VisualValue$Type;->ColorLiteral:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    sget-object v2, Lcom/adapty/ui/internal/utils/VisualValue$Type;->AssetId:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    filled-new-array {v1, v2}, [Lcom/adapty/ui/internal/utils/VisualValue$Type;

    move-result-object v1

    invoke-static {v1}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/adapty/ui/internal/utils/VisualValue;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Set;)V

    return-object v0
.end method

.method public final assetId(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 2

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/adapty/ui/internal/utils/VisualValue;

    sget-object v1, Lcom/adapty/ui/internal/utils/VisualValue$Type;->AssetId:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-static {v1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/adapty/ui/internal/utils/VisualValue;-><init>(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Set;)V

    return-object v0
.end method

.method public final assetId(Ljava/lang/String;)Lcom/adapty/ui/internal/utils/VisualValue;
    .locals 1

    const-string v0, "assetId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adapty/ui/internal/utils/StringSource$Value;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/utils/StringSource$Value;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/adapty/ui/internal/utils/VisualValue$Companion;->assetId(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;

    move-result-object p1

    return-object p1
.end method
