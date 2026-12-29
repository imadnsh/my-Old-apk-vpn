.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->consumePointerInput(Lh11;)Lh11;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LYp1;",
        "LTi2;",
        "<anonymous>",
        "(LYp1;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;->INSTANCE:Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYp1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1$invoke$2;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$consumePointerInput$1$invoke$2;-><init>(LyF;)V

    check-cast p1, LZ32;

    invoke-virtual {p1, v0, p2}, LZ32;->r0(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
