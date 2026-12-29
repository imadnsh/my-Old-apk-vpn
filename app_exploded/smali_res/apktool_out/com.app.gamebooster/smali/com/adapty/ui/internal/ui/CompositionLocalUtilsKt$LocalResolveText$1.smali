.class final Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000j\u0002`\u0004H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lkotlin/Function2;",
        "Lcom/adapty/ui/internal/text/StringId;",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "Lcom/adapty/ui/internal/text/StringWrapper;",
        "Lcom/adapty/ui/internal/ui/element/ResolveText;",
        "invoke",
        "()LIe0;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()LIe0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LIe0;"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;->invoke()LIe0;

    move-result-object v0

    return-object v0
.end method
