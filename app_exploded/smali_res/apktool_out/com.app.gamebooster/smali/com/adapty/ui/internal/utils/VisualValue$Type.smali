.class public final enum Lcom/adapty/ui/internal/utils/VisualValue$Type;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/utils/VisualValue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Type"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\u0008\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/VisualValue$Type;",
        "",
        "condition",
        "Lkotlin/Function1;",
        "",
        "",
        "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V",
        "getCondition",
        "()Lkotlin/jvm/functions/Function1;",
        "ColorLiteral",
        "AssetId",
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
.field private static final synthetic $VALUES:[Lcom/adapty/ui/internal/utils/VisualValue$Type;

.field public static final enum AssetId:Lcom/adapty/ui/internal/utils/VisualValue$Type;

.field public static final enum ColorLiteral:Lcom/adapty/ui/internal/utils/VisualValue$Type;


# instance fields
.field private final condition:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Lcom/adapty/ui/internal/utils/VisualValue$Type;
    .locals 2

    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->ColorLiteral:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    sget-object v1, Lcom/adapty/ui/internal/utils/VisualValue$Type;->AssetId:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    filled-new-array {v0, v1}, [Lcom/adapty/ui/internal/utils/VisualValue$Type;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    const/4 v1, 0x0

    sget-object v2, Lcom/adapty/ui/internal/utils/VisualValue$Type$1;->INSTANCE:Lcom/adapty/ui/internal/utils/VisualValue$Type$1;

    const-string v3, "ColorLiteral"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/utils/VisualValue$Type;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    sput-object v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->ColorLiteral:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    new-instance v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    const/4 v1, 0x1

    sget-object v2, Lcom/adapty/ui/internal/utils/VisualValue$Type$2;->INSTANCE:Lcom/adapty/ui/internal/utils/VisualValue$Type$2;

    const-string v3, "AssetId"

    invoke-direct {v0, v3, v1, v2}, Lcom/adapty/ui/internal/utils/VisualValue$Type;-><init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V

    sput-object v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->AssetId:Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-static {}, Lcom/adapty/ui/internal/utils/VisualValue$Type;->$values()[Lcom/adapty/ui/internal/utils/VisualValue$Type;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->$VALUES:[Lcom/adapty/ui/internal/utils/VisualValue$Type;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->condition:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adapty/ui/internal/utils/VisualValue$Type;
    .locals 1

    const-class v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/utils/VisualValue$Type;

    return-object p0
.end method

.method public static values()[Lcom/adapty/ui/internal/utils/VisualValue$Type;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->$VALUES:[Lcom/adapty/ui/internal/utils/VisualValue$Type;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/adapty/ui/internal/utils/VisualValue$Type;

    return-object v0
.end method


# virtual methods
.method public final getCondition()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/utils/VisualValue$Type;->condition:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method
