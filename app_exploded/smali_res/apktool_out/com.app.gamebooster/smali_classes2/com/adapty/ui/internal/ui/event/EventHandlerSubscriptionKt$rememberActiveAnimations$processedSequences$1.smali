.class final Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt;->rememberActiveAnimations(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;LXB;I)Ld02;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function2;"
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LLL1;

    check-cast p2, Ljava/util/Set;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$1;->invoke(LLL1;Ljava/util/Set;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(LLL1;Ljava/util/Set;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLL1;",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    const-string v0, "$this$listSaver"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    check-cast p2, Ljava/lang/Iterable;

    invoke-static {p2}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
