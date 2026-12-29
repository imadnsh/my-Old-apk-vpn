.class public interface abstract Lcom/adapty/ui/internal/script/ActionHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/script/ActionHandler$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008`\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00042\u0008\u0010\r\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00042\u0008\u0010\r\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u00042\u0008\u0010\r\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001e\u0010\u0017J\'\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\"\u0010\u0010J5\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00042\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0010&\u001a\u0004\u0018\u00010$2\u0008\u0010\'\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008(\u0010)J\u0019\u0010+\u001a\u00020\u00062\u0008\u0010*\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008+\u0010\u000bJ-\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00042\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010-H&\u00a2\u0006\u0004\u0008/\u00100J\'\u00103\u001a\u00020\u00062\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u000401H&\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u0006H&\u00a2\u0006\u0004\u00085\u0010\u0015J;\u0010:\u001a\u00020\u00062\u0008\u00106\u001a\u0004\u0018\u00010\u00042\u0008\u00107\u001a\u0004\u0018\u00010\u00042\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u000208012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008:\u0010;J9\u0010>\u001a\u00020\u00062\u0008\u0010<\u001a\u0004\u0018\u00010\u00042\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010-2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008@\u0010\u000b\u00a8\u0006A"
    }
    d2 = {
        "Lcom/adapty/ui/internal/script/ActionHandler;",
        "",
        "Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;",
        "source",
        "",
        "openIn",
        "LTi2;",
        "onOpenUrl",
        "(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V",
        "userCustomId",
        "onUserCustomAction",
        "(Ljava/lang/String;)V",
        "productId",
        "paywallId",
        "callbackId",
        "onPurchaseProduct",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "onWebPurchaseProduct",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "onRestorePurchases",
        "onCloseAll",
        "()V",
        "onSelectProduct",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "navEntry",
        "onOpenScreen",
        "(Lcom/adapty/ui/internal/ui/NavigationEntry;)V",
        "navigatorId",
        "transitionId",
        "onCloseScreen",
        "instanceId",
        "kind",
        "value",
        "onMoveScroll",
        "timerId",
        "",
        "endAtMs",
        "durationSeconds",
        "behavior",
        "onSetTimer",
        "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V",
        "focusId",
        "onChangeFocus",
        "name",
        "",
        "params",
        "onSendAnalyticsEvent",
        "(Ljava/lang/String;Ljava/util/Map;)V",
        "",
        "eventIds",
        "onSendEvents",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "onShowAppRate",
        "title",
        "message",
        "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
        "actions",
        "onShowAlertDialog",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V",
        "permission",
        "customArgs",
        "onShowRequestPermission",
        "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V",
        "onJsError",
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
.method public abstract onChangeFocus(Ljava/lang/String;)V
.end method

.method public abstract onCloseAll()V
.end method

.method public abstract onCloseScreen(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onJsError(Ljava/lang/String;)V
.end method

.method public abstract onMoveScroll(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onOpenScreen(Lcom/adapty/ui/internal/ui/NavigationEntry;)V
.end method

.method public abstract onOpenUrl(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V
.end method

.method public abstract onPurchaseProduct(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onRestorePurchases(Ljava/lang/String;)V
.end method

.method public abstract onSelectProduct(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract onSendAnalyticsEvent(Ljava/lang/String;Ljava/util/Map;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onSendEvents(Ljava/lang/String;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onSetTimer(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V
.end method

.method public abstract onShowAlertDialog(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation
.end method

.method public abstract onShowAppRate()V
.end method

.method public abstract onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation
.end method

.method public abstract onUserCustomAction(Ljava/lang/String;)V
.end method

.method public abstract onWebPurchaseProduct(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end method
