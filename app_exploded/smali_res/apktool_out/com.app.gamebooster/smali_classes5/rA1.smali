.class public final synthetic LrA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnShowListener;


# instance fields
.field public final synthetic a:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final synthetic b:LS92;

.field public final synthetic c:Lcom/facebook/react/views/modal/ReactModalHostView;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/uimanager/events/EventDispatcher;LS92;Lcom/facebook/react/views/modal/ReactModalHostView;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrA1;->a:Lcom/facebook/react/uimanager/events/EventDispatcher;

    iput-object p2, p0, LrA1;->b:LS92;

    iput-object p3, p0, LrA1;->c:Lcom/facebook/react/views/modal/ReactModalHostView;

    return-void
.end method


# virtual methods
.method public final onShow(Landroid/content/DialogInterface;)V
    .locals 3

    iget-object v0, p0, LrA1;->b:LS92;

    iget-object v1, p0, LrA1;->c:Lcom/facebook/react/views/modal/ReactModalHostView;

    iget-object v2, p0, LrA1;->a:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-static {v2, v0, v1, p1}, Lcom/facebook/react/views/modal/ReactModalHostManager;->a(Lcom/facebook/react/uimanager/events/EventDispatcher;LS92;Lcom/facebook/react/views/modal/ReactModalHostView;Landroid/content/DialogInterface;)V

    return-void
.end method
