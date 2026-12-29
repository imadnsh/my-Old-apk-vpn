.class public interface abstract Lcom/adapty/ui/internal/store/Effect;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;,
        Lcom/adapty/ui/internal/store/Effect$SetJSValue;,
        Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;,
        Lcom/adapty/ui/internal/store/Effect$LoadProducts;,
        Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;,
        Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;,
        Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;,
        Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;,
        Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;,
        Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;,
        Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;,
        Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;,
        Lcom/adapty/ui/internal/store/Effect$NotifyListener;,
        Lcom/adapty/ui/internal/store/Effect$LogShowFlow;,
        Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;,
        Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;,
        Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;,
        Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;,
        Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;,
        Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;,
        Lcom/adapty/ui/internal/store/Effect$PreviewRestore;,
        Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;,
        Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;,
        Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;,
        Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;,
        Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;,
        Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;,
        Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;,
        Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;,
        Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008p\u0018\u00002\u00020\u0001:\u001e\u0002\u0003\u0004\u0005\u0006\u0007\u0008\t\n\u000b\u000c\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f\u0082\u0001\u001e !\"#$%&\'()*+,-./0123456789:;<=\u00a8\u0006>"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/Effect;",
        "",
        "AwaitPurchaseParams",
        "ClearActionHandler",
        "ExecuteJSActions",
        "InitiateObserverModePurchase",
        "InitiateObserverModeRestore",
        "InvokeJSAlertCallback",
        "InvokeJSPermissionCallback",
        "InvokeJSPurchaseCallback",
        "InvokeJSRestoreCallback",
        "InvokeTimerCallback",
        "LoadProducts",
        "LoadRemoteImage",
        "LogFlowEvent",
        "LogShowFlow",
        "NotifyListener",
        "ObserverModeWarning",
        "PreviewPurchase",
        "PreviewRestore",
        "PublishCustomEvents",
        "RefreshStateCache",
        "ResolveTimerCommand",
        "ScheduleTimerCallback",
        "SendSDKEvent",
        "SetJSValue",
        "StartPurchaseFlow",
        "StartRestoreFlow",
        "StartWebPurchase",
        "UpdateJSProducts",
        "UpdateTagResolver",
        "VerifyFocusLost",
        "Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;",
        "Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;",
        "Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;",
        "Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;",
        "Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;",
        "Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;",
        "Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;",
        "Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;",
        "Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;",
        "Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;",
        "Lcom/adapty/ui/internal/store/Effect$LoadProducts;",
        "Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;",
        "Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;",
        "Lcom/adapty/ui/internal/store/Effect$LogShowFlow;",
        "Lcom/adapty/ui/internal/store/Effect$NotifyListener;",
        "Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;",
        "Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;",
        "Lcom/adapty/ui/internal/store/Effect$PreviewRestore;",
        "Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;",
        "Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;",
        "Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;",
        "Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;",
        "Lcom/adapty/ui/internal/store/Effect$SendSDKEvent;",
        "Lcom/adapty/ui/internal/store/Effect$SetJSValue;",
        "Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;",
        "Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;",
        "Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;",
        "Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;",
        "Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;",
        "Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;",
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
