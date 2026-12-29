.class public final Lcom/adapty/ui/internal/ui/event/EventHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B7\u0008\u0000\u0012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\u0010\u0005\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u00c0\u0003\u00a2\u0006\u0002\u0008\u000fJ\u0018\u0010\u0010\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u0003H\u00c0\u0003\u00a2\u0006\u0002\u0008\u0011J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0003H\u00c0\u0003\u00a2\u0006\u0002\u0008\u0013J?\u0010\u0014\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0008\u0002\u0010\u0005\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u00032\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u001e\u0010\u0005\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u001a\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/EventHandler;",
        "",
        "triggers",
        "",
        "Lcom/adapty/ui/internal/ui/event/Trigger;",
        "animations",
        "Lcom/adapty/ui/internal/ui/attributes/Animation;",
        "onAnimationsFinish",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
        "getAnimations$adapty_ui_release",
        "()Ljava/util/List;",
        "getOnAnimationsFinish$adapty_ui_release",
        "getTriggers$adapty_ui_release",
        "component1",
        "component1$adapty_ui_release",
        "component2",
        "component2$adapty_ui_release",
        "component3",
        "component3$adapty_ui_release",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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
.field public static final $stable:I = 0x8


# instance fields
.field private final animations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final onAnimationsFinish:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final triggers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/Trigger;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/Trigger;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;)V"
        }
    .end annotation

    const-string v0, "triggers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "animations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/event/EventHandler;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/event/EventHandler;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/event/EventHandler;->copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/adapty/ui/internal/ui/event/EventHandler;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/Trigger;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    return-object v0
.end method

.method public final component2$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    return-object v0
.end method

.method public final component3$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/adapty/ui/internal/ui/event/EventHandler;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/Trigger;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;)",
            "Lcom/adapty/ui/internal/ui/event/EventHandler;"
        }
    .end annotation

    const-string v0, "triggers"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "animations"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/ui/event/EventHandler;

    invoke-direct {v0, p1, p2, p3}, Lcom/adapty/ui/internal/ui/event/EventHandler;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/event/EventHandler;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/event/EventHandler;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getAnimations$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/attributes/Animation<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    return-object v0
.end method

.method public final getOnAnimationsFinish$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    return-object v0
.end method

.method public final getTriggers$adapty_ui_release()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/event/Trigger;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->triggers:Ljava/util/List;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->animations:Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/event/EventHandler;->onAnimationsFinish:Ljava/util/List;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "EventHandler(triggers="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", animations="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", onAnimationsFinish="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
