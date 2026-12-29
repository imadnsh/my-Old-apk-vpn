.class public final enum Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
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
    name = "KeyboardType"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0087\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u0082\u0002\u000f\n\u0002\u0008!\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008\u0019\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "LJG0;",
        "toCompose-PjHm6EE",
        "()I",
        "toCompose",
        "DEFAULT",
        "EMAIL",
        "NUMBER",
        "DECIMAL",
        "PHONE",
        "URL",
        "ASCII",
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
.field private static final synthetic $VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum ASCII:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum DECIMAL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum DEFAULT:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum EMAIL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum NUMBER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum PHONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

.field public static final enum URL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;


# direct methods
.method private static final synthetic $values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
    .locals 7

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DEFAULT:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v1, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->EMAIL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v2, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->NUMBER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v3, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DECIMAL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v4, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->PHONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v5, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->URL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    sget-object v6, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->ASCII:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    filled-new-array/range {v0 .. v6}, [Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DEFAULT:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "EMAIL"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->EMAIL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "NUMBER"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->NUMBER:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "DECIMAL"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->DECIMAL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "PHONE"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->PHONE:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "URL"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->URL:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    new-instance v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    const-string v1, "ASCII"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->ASCII:Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    invoke-static {}, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->$values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->$VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
    .locals 1

    const-class v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object p0
.end method

.method public static values()[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;->$VALUES:[Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;

    return-object v0
.end method


# virtual methods
.method public final toCompose-PjHm6EE()I
    .locals 2

    sget-object v0, Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :pswitch_0
    const/4 v0, 0x2

    return v0

    :pswitch_1
    const/4 v0, 0x5

    return v0

    :pswitch_2
    const/4 v0, 0x4

    return v0

    :pswitch_3
    const/16 v0, 0x9

    return v0

    :pswitch_4
    const/4 v0, 0x3

    return v0

    :pswitch_5
    const/4 v0, 0x6

    return v0

    :pswitch_6
    const/4 v0, 0x1

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
