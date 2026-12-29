.class public interface abstract Lcom/adapty/ui/internal/script/StateHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\'\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0008H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000bJ#\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u0007J)\u0010\u000f\u001a\u00020\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0005H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0007J-\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJA\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00082\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000c2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008!\u0010\"J\u001b\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0008H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008$\u0010\u000bJ\u001b\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0008H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008&\u0010\u000bJ1\u0010)\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00082\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008)\u0010*J1\u0010+\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00082\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008+\u0010*J1\u0010,\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00082\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008,\u0010*J1\u0010-\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00082\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000cH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008-\u0010*J#\u00100\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00082\u0006\u0010/\u001a\u00020\u0008H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00080\u00101J\u001b\u00102\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0008H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00082\u0010\u000bJ\u0019\u00105\u001a\u00020\u00052\u0008\u00104\u001a\u0004\u0018\u000103H&\u00a2\u0006\u0004\u00085\u00106R\u001e\u0010;\u001a\u0004\u0018\u00010\u00018&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R$\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010<8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006B"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "",
        "Lcom/adapty/ui/internal/script/StateAccessor;",
        "observeState",
        "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;",
        "LTi2;",
        "reset",
        "(LyF;)Ljava/lang/Object;",
        "",
        "script",
        "loadScript",
        "(Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "",
        "collectStateSnapshot",
        "snapshot",
        "applyStateSnapshot",
        "(Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "",
        "suppressed",
        "setActionsSuppressed",
        "(ZLyF;)Ljava/lang/Object;",
        "refreshState",
        "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
        "binding",
        "value",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "screen",
        "setValue",
        "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;",
        "func",
        "params",
        "Lcom/adapty/ui/internal/utils/Scope;",
        "scope",
        "executeAction",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;",
        "timerId",
        "invokeTimerCallback",
        "eventJson",
        "sendSDKEvent",
        "callbackId",
        "response",
        "invokePurchaseCallback",
        "(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;",
        "invokeRestoreCallback",
        "invokeAlertCallback",
        "invokePermissionCallback",
        "sdkEnvJson",
        "sdkProductsJson",
        "injectSDKGlobals",
        "(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "updateSDKProducts",
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "handler",
        "setActionHandler",
        "(Lcom/adapty/ui/internal/script/ActionHandler;)V",
        "getStateOwner",
        "()Ljava/lang/Object;",
        "setStateOwner",
        "(Ljava/lang/Object;)V",
        "stateOwner",
        "Lkotlin/Function0;",
        "getOnStateRefreshed",
        "()Lte0;",
        "setOnStateRefreshed",
        "(Lte0;)V",
        "onStateRefreshed",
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
.method public abstract applyStateSnapshot(Ljava/util/Map;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract collectStateSnapshot(LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract executeAction(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/adapty/ui/internal/utils/Scope;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract getOnStateRefreshed()Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation
.end method

.method public abstract getStateOwner()Ljava/lang/Object;
.end method

.method public abstract injectSDKGlobals(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract invokeAlertCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract invokePermissionCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract invokePurchaseCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract invokeRestoreCallback(Ljava/lang/String;Ljava/util/Map;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract invokeTimerCallback(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract observeState(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;
.end method

.method public abstract refreshState(LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract reset(LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract setActionHandler(Lcom/adapty/ui/internal/script/ActionHandler;)V
.end method

.method public abstract setActionsSuppressed(ZLyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract setOnStateRefreshed(Lte0;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation
.end method

.method public abstract setStateOwner(Ljava/lang/Object;)V
.end method

.method public abstract setValue(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/utils/TwoWayBinding;",
            "Ljava/lang/Object;",
            "Lcom/adapty/ui/internal/ui/NavigationEntry;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract updateSDKProducts(Ljava/lang/String;LyF;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
