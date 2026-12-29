.class public abstract Lcom/adapty/ui/internal/text/StringWrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/text/StringWrapper$Str;,
        Lcom/adapty/ui/internal/text/StringWrapper$Companion;,
        Lcom/adapty/ui/internal/text/StringWrapper$Single;,
        Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000 \u00032\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\u0008\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0007\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "",
        "()V",
        "Companion",
        "ComplexStr",
        "Single",
        "Str",
        "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;",
        "Lcom/adapty/ui/internal/text/StringWrapper$Single;",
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

.field private static final CUSTOM_TAG_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;

.field public static final Companion:Lcom/adapty/ui/internal/text/StringWrapper$Companion;

.field private static final EMPTY:Lcom/adapty/ui/internal/text/StringWrapper$Str;

.field private static final PRODUCT_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Lcom/adapty/ui/internal/text/StringWrapper$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/text/StringWrapper$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/text/StringWrapper;->Companion:Lcom/adapty/ui/internal/text/StringWrapper$Companion;

    new-instance v2, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    const/4 v6, 0x6

    const/4 v7, 0x0

    const-string v3, ""

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/adapty/ui/internal/text/StringWrapper;->EMPTY:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    new-instance v3, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    const/4 v7, 0x6

    const/4 v8, 0x0

    const-string v4, ""

    const/4 v6, 0x0

    invoke-direct/range {v3 .. v8}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v3, Lcom/adapty/ui/internal/text/StringWrapper;->PRODUCT_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    new-instance v4, Lcom/adapty/ui/internal/text/StringWrapper$Str;

    const/4 v8, 0x6

    const/4 v9, 0x0

    const-string v5, ""

    const/4 v7, 0x0

    invoke-direct/range {v4 .. v9}, Lcom/adapty/ui/internal/text/StringWrapper$Str;-><init>(Ljava/lang/String;Lcom/adapty/ui/internal/text/ComposeTextAttrs;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v4, Lcom/adapty/ui/internal/text/StringWrapper;->CUSTOM_TAG_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/text/StringWrapper;-><init>()V

    return-void
.end method

.method public static final synthetic access$getCUSTOM_TAG_NOT_FOUND$cp()Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/text/StringWrapper;->CUSTOM_TAG_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    return-object v0
.end method

.method public static final synthetic access$getEMPTY$cp()Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/text/StringWrapper;->EMPTY:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    return-object v0
.end method

.method public static final synthetic access$getPRODUCT_NOT_FOUND$cp()Lcom/adapty/ui/internal/text/StringWrapper$Str;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/text/StringWrapper;->PRODUCT_NOT_FOUND:Lcom/adapty/ui/internal/text/StringWrapper$Str;

    return-object v0
.end method
