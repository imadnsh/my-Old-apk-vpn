.class public final enum Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/element/TextFieldElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "AutoCapitalization"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0087\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "LnG0;",
        "toCompose-IUNYP9k",
        "()I",
        "toCompose",
        "NEVER",
        "SENTENCES",
        "WORDS",
        "CHARACTERS",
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
.field private static final synthetic $VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

.field public static final enum CHARACTERS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

.field public static final enum NEVER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

.field public static final enum SENTENCES:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

.field public static final enum WORDS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;


# direct methods
.method private static final synthetic $values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
    .locals 4

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->NEVER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    sget-object v1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->SENTENCES:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    sget-object v2, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->WORDS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    sget-object v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->CHARACTERS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    filled-new-array {v0, v1, v2, v3}, [Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    const-string v1, "NEVER"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->NEVER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    const-string v1, "SENTENCES"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->SENTENCES:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    const-string v1, "WORDS"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->WORDS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    const-string v1, "CHARACTERS"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->CHARACTERS:Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    invoke-static {}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->$values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->$VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
    .locals 1

    const-class v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object p0
.end method

.method public static values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;->$VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;

    return-object v0
.end method


# virtual methods
.method public final toCompose-IUNYP9k()I
    .locals 4

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v2, 0x3

    const/4 v3, 0x2

    if-eq v0, v3, :cond_2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x4

    if-ne v0, v2, :cond_0

    return v1

    :cond_0
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_1
    return v3

    :cond_2
    return v2

    :cond_3
    const/4 v0, 0x0

    return v0
.end method
