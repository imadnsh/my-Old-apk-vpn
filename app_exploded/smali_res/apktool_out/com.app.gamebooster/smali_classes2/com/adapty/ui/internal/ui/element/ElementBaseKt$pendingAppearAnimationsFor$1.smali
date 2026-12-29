.class final Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ElementBaseKt;->pendingAppearAnimationsFor(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ljava/util/List;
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


# instance fields
.field final synthetic $dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

.field final synthetic $instanceId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;->$instanceId:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 2

    const-string v0, "eventId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;->$dispatcher:Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;->$instanceId:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lcom/adapty/ui/internal/ui/event/EventDispatcher;->fireCount(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/ElementBaseKt$pendingAppearAnimationsFor$1;->invoke(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
