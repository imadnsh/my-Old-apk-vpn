.class public final Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\" \u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0002\u0010\u0003\u001a\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Ldv1;",
        "Lcom/adapty/ui/internal/ui/event/EventDispatcher;",
        "LocalEventDispatcher",
        "Ldv1;",
        "getLocalEventDispatcher",
        "()Ldv1;",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final LocalEventDispatcher:Ldv1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ldv1;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt$LocalEventDispatcher$1;->INSTANCE:Lcom/adapty/ui/internal/ui/event/EventDispatcherKt$LocalEventDispatcher$1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;->LocalEventDispatcher:Ldv1;

    return-void
.end method

.method public static final getLocalEventDispatcher()Ldv1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldv1;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/event/EventDispatcherKt;->LocalEventDispatcher:Ldv1;

    return-object v0
.end method
