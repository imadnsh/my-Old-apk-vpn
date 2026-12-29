.class public final LCB1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final a:Landroid/graphics/Rect;

.field public final b:I

.field public c:Z

.field public d:I

.field public e:I

.field public final synthetic f:LEB1;


# direct methods
.method public constructor <init>(LEB1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCB1;->f:LEB1;

    const/4 v0, 0x0

    iput-boolean v0, p0, LCB1;->c:Z

    iput v0, p0, LCB1;->d:I

    iput v0, p0, LCB1;->e:I

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, LZI;->E(Landroid/content/Context;)V

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LCB1;->a:Landroid/graphics/Rect;

    const/high16 p1, 0x42700000    # 60.0f

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    float-to-int p1, p1

    iput p1, p0, LCB1;->b:I

    return-void
.end method

.method public static a(DDDD)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "height"

    invoke-interface {v1, v2, p6, p7}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p6, "screenX"

    invoke-interface {v1, p6, p2, p3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p2, "width"

    invoke-interface {v1, p2, p4, p5}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p2, "screenY"

    invoke-interface {v1, p2, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string p0, "endCoordinates"

    invoke-interface {v0, p0, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p0, "easing"

    const-string p1, "keyboard"

    invoke-interface {v0, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "duration"

    const-wide/16 p1, 0x0

    invoke-interface {v0, p0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, LCB1;->f:LEB1;

    invoke-virtual {v1}, LEB1;->g()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-virtual {v1}, LEB1;->j()Z

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_6

    :cond_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-string v6, "keyboardDidHide"

    const-string v7, "keyboardDidShow"

    iget-object v8, v0, LCB1;->a:Landroid/graphics/Rect;

    if-lt v2, v3, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    if-nez v2, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-static {}, LS2;->D()I

    move-result v3

    invoke-static {v2, v3}, Lwt2;->p(Landroid/view/WindowInsets;I)Z

    move-result v3

    iget-boolean v9, v0, LCB1;->c:Z

    if-eq v3, v9, :cond_7

    iput-boolean v3, v0, LCB1;->c:Z

    if-eqz v3, :cond_3

    invoke-static {}, LS2;->D()I

    move-result v3

    invoke-static {v2, v3}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object v3

    invoke-static {}, Lwt2;->D()I

    move-result v6

    invoke-static {v2, v6}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object v2

    invoke-static {v3}, LxD;->D(Landroid/graphics/Insets;)I

    move-result v3

    invoke-static {v2}, LxD;->D(Landroid/graphics/Insets;)I

    move-result v2

    sub-int/2addr v3, v2

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    instance-of v6, v2, Landroid/view/WindowManager$LayoutParams;

    invoke-static {v6}, LR81;->k(Z)V

    check-cast v2, Landroid/view/WindowManager$LayoutParams;

    iget v2, v2, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    const/16 v6, 0x30

    if-ne v2, v6, :cond_2

    iget v2, v8, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v2, v3

    goto :goto_0

    :cond_2
    iget v2, v8, Landroid/graphics/Rect;->bottom:I

    :goto_0
    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v9, v2

    iget v2, v8, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v11, v2

    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v13, v2

    int-to-float v2, v3

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    move-wide v15, v2

    invoke-static/range {v9 .. v16}, LCB1;->a(DDDD)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v1, v7, v2}, LEB1;->l(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto/16 :goto_2

    :cond_3
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v9, v2

    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v13, v2

    const-wide/16 v15, 0x0

    const-wide/16 v11, 0x0

    invoke-static/range {v9 .. v16}, LCB1;->a(DDDD)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v1, v6, v2}, LEB1;->l(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto/16 :goto_2

    :cond_4
    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v3

    invoke-virtual {v3, v8}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_5

    invoke-virtual {v1}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {v2}, Li72;->h(Landroid/view/WindowInsets;)Landroid/view/DisplayCutout;

    move-result-object v2

    if-eqz v2, :cond_5

    invoke-static {v2}, LFo1;->c(Landroid/view/DisplayCutout;)I

    move-result v2

    goto :goto_1

    :cond_5
    move v2, v5

    :goto_1
    invoke-static {}, LZI;->A()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    iget v9, v8, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v3, v9

    add-int/2addr v3, v2

    iget v2, v0, LCB1;->d:I

    iget v10, v0, LCB1;->b:I

    if-eq v2, v3, :cond_6

    if-le v3, v10, :cond_6

    iput v3, v0, LCB1;->d:I

    iput-boolean v4, v0, LCB1;->c:Z

    int-to-float v2, v9

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v9, v2

    iget v2, v8, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v11, v2

    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v13, v2

    iget v2, v0, LCB1;->d:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    move-wide v15, v2

    invoke-static/range {v9 .. v16}, LCB1;->a(DDDD)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v1, v7, v2}, LEB1;->l(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_2

    :cond_6
    if-eqz v2, :cond_7

    if-gt v3, v10, :cond_7

    iput v5, v0, LCB1;->d:I

    iput-boolean v5, v0, LCB1;->c:Z

    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v9, v2

    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v13, v2

    const-wide/16 v15, 0x0

    const-wide/16 v11, 0x0

    invoke-static/range {v9 .. v16}, LCB1;->a(DDDD)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-virtual {v1, v6, v2}, LEB1;->l(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_7
    :goto_2
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "window"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/WindowManager;

    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Display;->getRotation()I

    move-result v2

    iget v3, v0, LCB1;->e:I

    if-ne v3, v2, :cond_8

    goto :goto_5

    :cond_8
    iput v2, v0, LCB1;->e:I

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, LZI;->D(Landroid/content/Context;)V

    if-eqz v2, :cond_c

    if-eq v2, v4, :cond_b

    const/4 v3, 0x2

    if-eq v2, v3, :cond_a

    const/4 v3, 0x3

    if-eq v2, v3, :cond_9

    goto :goto_5

    :cond_9
    const-string v2, "landscape-secondary"

    const-wide v5, 0x4056800000000000L    # 90.0

    goto :goto_4

    :cond_a
    const-string v2, "portrait-secondary"

    const-wide v3, 0x4066800000000000L    # 180.0

    :goto_3
    move-wide/from16 v17, v3

    move v4, v5

    move-wide/from16 v5, v17

    goto :goto_4

    :cond_b
    const-string v2, "landscape-primary"

    const-wide v5, -0x3fa9800000000000L    # -90.0

    goto :goto_4

    :cond_c
    const-string v2, "portrait-primary"

    const-wide/16 v3, 0x0

    goto :goto_3

    :goto_4
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v7, "name"

    invoke-interface {v3, v7, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "rotationDegrees"

    invoke-interface {v3, v2, v5, v6}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v2, "isLandscape"

    invoke-interface {v3, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v2, "namedOrientationDidChange"

    invoke-virtual {v1, v2, v3}, LEB1;->l(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :goto_5
    invoke-virtual {v1}, LEB1;->getCurrentReactContext()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    if-nez v1, :cond_d

    goto :goto_6

    :cond_d
    const-class v2, Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;->emitUpdateDimensionsEvent()V

    :cond_e
    :goto_6
    return-void
.end method
