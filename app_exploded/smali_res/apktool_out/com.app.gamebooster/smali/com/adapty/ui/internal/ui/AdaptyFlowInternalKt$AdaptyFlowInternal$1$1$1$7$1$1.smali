.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;->INSTANCE:Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1;->invoke(J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(J)V
    .locals 0

    .line 1
    return-void
.end method
