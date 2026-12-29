.class final Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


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
        "Lte0;"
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
.field public static final INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;

    invoke-direct {v0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;-><init>()V

    sput-object v0, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/event/EventHandlerSubscriptionKt$rememberActiveAnimations$processedSequences$3;->invoke()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    return-object v0
.end method
