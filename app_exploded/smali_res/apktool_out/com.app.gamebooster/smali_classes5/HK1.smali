.class public final synthetic LHK1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:LHK1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LHK1;

    const-string v4, "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V"

    const/4 v5, 0x1

    const/4 v1, 0x3

    const-class v2, LIK1;

    const-string v3, "handleOnInsetsChange"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LHK1;->b:LHK1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LEK1;

    check-cast p2, LUY;

    check-cast p3, LhE1;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p2"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-static {v0, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    if-eqz v1, :cond_0

    new-instance v2, LUw0;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    invoke-direct {v2, v0, p1, p2, p3}, LUw0;-><init>(IILUY;LhE1;)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
