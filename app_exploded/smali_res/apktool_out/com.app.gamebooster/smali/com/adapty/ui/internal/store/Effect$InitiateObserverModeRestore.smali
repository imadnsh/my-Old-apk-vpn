.class public final Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/Effect;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/store/Effect;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "InitiateObserverModeRestore"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0008\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000cH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;",
        "Lcom/adapty/ui/internal/store/Effect;",
        "restoreHandler",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;",
        "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)V",
        "getRestoreHandler",
        "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "",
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
.field private final restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)V
    .locals 1

    const-string v0, "restoreHandler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->copy(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    return-object v0
.end method

.method public final copy(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;
    .locals 1

    const-string v0, "restoreHandler"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;-><init>(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    iget-object v1, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    iget-object p1, p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getRestoreHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->restoreHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "InitiateObserverModeRestore(restoreHandler="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
