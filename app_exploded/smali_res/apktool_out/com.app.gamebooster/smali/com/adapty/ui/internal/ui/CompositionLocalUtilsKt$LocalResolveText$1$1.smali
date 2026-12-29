.class final Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1;->invoke()LIe0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0008\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u000b\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adapty/ui/internal/text/StringId;",
        "<anonymous parameter 0>",
        "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;",
        "<anonymous parameter 1>",
        "",
        "invoke",
        "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Ljava/lang/Void;",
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x4

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/ui/internal/text/StringId;

    check-cast p2, Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;

    check-cast p3, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adapty/ui/internal/ui/CompositionLocalUtilsKt$LocalResolveText$1$1;->invoke(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Ljava/lang/Void;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Ljava/lang/Void;
    .locals 0

    const-string p2, "$anonymous$parameter$0$"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const p1, 0x1c23b48c

    check-cast p3, LfC;

    invoke-virtual {p3, p1}, LfC;->Z(I)V

    .line 2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "LocalResolveText not provided"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
