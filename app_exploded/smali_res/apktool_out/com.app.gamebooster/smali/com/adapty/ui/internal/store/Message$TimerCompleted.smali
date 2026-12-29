.class public final Lcom/adapty/ui/internal/store/Message$TimerCompleted;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/Message;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Message;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TimerCompleted"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\'\u0008\u0000\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0008H\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0008H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Message$TimerCompleted;",
        "Lcom/adapty/ui/internal/store/Message;",
        "timerId",
        "",
        "actions",
        "",
        "Lcom/adapty/ui/internal/ui/element/Action;",
        "screen",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V",
        "getActions",
        "()Ljava/util/List;",
        "getScreen",
        "()Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "getTimerId",
        "()Ljava/lang/String;",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
        "",
        "hashCode",
        "",
        "toString",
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
.field private final actions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation
.end field

.field private final screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field private final timerId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")V"
        }
    .end annotation

    const-string v0, "actions"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screen"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/Message$TimerCompleted;Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/Message$TimerCompleted;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->copy(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final component3()Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)Lcom/adapty/ui/internal/store/Message$TimerCompleted;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            ")",
            "Lcom/adapty/ui/internal/store/Message$TimerCompleted;"
        }
    .end annotation

    const-string v0, "actions"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "screen"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    invoke-direct {v0, p1, p2, p3}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;-><init>(Ljava/lang/String;Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    iget-object v3, p1, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getActions()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/ui/element/Action;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    return-object v0
.end method

.method public final getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object v0
.end method

.method public final getTimerId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    :goto_0
    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/NavigationEntry;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->timerId:Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->actions:Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->screen:Lcom/adapty/ui/internal/ui/NavigationEntry;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "TimerCompleted(timerId="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", actions="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", screen="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
