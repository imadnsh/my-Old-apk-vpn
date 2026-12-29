.class public interface abstract Lcom/adapty/ui/internal/ui/event/DispatchedEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;,
        Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008p\u0018\u00002\u00020\u0001:\u0002\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0005R\u0012\u0010\u0008\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000c\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u0005\u0082\u0001\u0002\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;",
        "",
        "eventKey",
        "",
        "getEventKey",
        "()Ljava/lang/String;",
        "screenInstanceId",
        "getScreenInstanceId",
        "sequence",
        "",
        "getSequence",
        "()J",
        "transitionId",
        "getTransitionId",
        "Custom",
        "Lifecycle",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;",
        "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;",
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


# virtual methods
.method public abstract getEventKey()Ljava/lang/String;
.end method

.method public abstract getScreenInstanceId()Ljava/lang/String;
.end method

.method public abstract getSequence()J
.end method

.method public abstract getTransitionId()Ljava/lang/String;
.end method
