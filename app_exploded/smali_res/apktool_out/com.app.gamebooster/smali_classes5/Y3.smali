.class public final synthetic LY3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    iput p2, p0, LY3;->a:I

    iput-object p1, p0, LY3;->b:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    move-object/from16 v1, p0

    iget v0, v1, LY3;->a:I

    const-string v2, "getWindow(...)"

    const/16 v3, 0x1c

    const/16 v4, 0x1b

    const/4 v5, 0x0

    const/4 v6, 0x1

    iget-object v7, v1, LY3;->b:Landroid/app/Activity;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    sget-object v2, LYY;->a:Ljava/util/LinkedHashMap;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LYY;->a(Landroid/view/Window;)LWt2;

    move-result-object v2

    invoke-static {v0, v5}, Let2;->b(Landroid/view/Window;Z)V

    invoke-virtual {v0, v5}, Landroid/view/Window;->setStatusBarColor(I)V

    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    if-gt v8, v4, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v4

    new-instance v9, LXY;

    invoke-direct {v9, v0}, LXY;-><init>(Landroid/view/Window;)V

    invoke-virtual {v4, v9}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V

    :cond_0
    const v4, 0x7f040205

    invoke-static {v7, v4}, LYY;->c(Landroid/app/Activity;I)Z

    move-result v4

    const/16 v9, 0x1d

    if-nez v4, :cond_1

    invoke-virtual {v0, v5}, Landroid/view/Window;->setNavigationBarColor(I)V

    if-lt v8, v9, :cond_4

    invoke-static {v0}, Lzt2;->o(Landroid/view/Window;)V

    invoke-static {v0}, LxD;->r(Landroid/view/Window;)V

    goto :goto_1

    :cond_1
    invoke-static {v7}, LYY;->b(Landroid/app/Activity;)Z

    move-result v4

    if-lt v8, v9, :cond_2

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_3

    sget v5, LZY;->a:I

    goto :goto_0

    :cond_3
    sget v5, LZY;->b:I

    :goto_0
    invoke-virtual {v0, v5}, Landroid/view/Window;->setNavigationBarColor(I)V

    iget-object v2, v2, LWt2;->a:LVt2;

    invoke-virtual {v2, v4}, LVt2;->l(Z)V

    if-lt v8, v9, :cond_4

    invoke-static {v0}, Lzt2;->o(Landroid/view/Window;)V

    invoke-static {v0}, Lzt2;->x(Landroid/view/Window;)V

    :cond_4
    :goto_1
    if-lt v8, v3, :cond_6

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    const/16 v2, 0x1e

    if-lt v8, v2, :cond_5

    const/4 v6, 0x3

    :cond_5
    invoke-static {v0, v6}, Li72;->t(Landroid/view/WindowManager$LayoutParams;I)V

    :cond_6
    return-void

    :pswitch_0
    sget-object v0, LYY;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LYY;->a(Landroid/view/Window;)LWt2;

    return-void

    :pswitch_1
    sget-object v0, LYY;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LYY;->a(Landroid/view/Window;)LWt2;

    return-void

    :pswitch_2
    invoke-virtual {v7}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_e

    sget-object v2, LC4;->g:Landroid/os/Handler;

    sget-object v0, LC4;->f:Ljava/lang/reflect/Method;

    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v8, v3, :cond_7

    invoke-virtual {v7}, Landroid/app/Activity;->recreate()V

    goto/16 :goto_6

    :cond_7
    if-ne v8, v4, :cond_8

    if-nez v0, :cond_8

    goto/16 :goto_5

    :cond_8
    sget-object v3, LC4;->e:Ljava/lang/reflect/Method;

    if-nez v3, :cond_9

    sget-object v3, LC4;->d:Ljava/lang/reflect/Method;

    if-nez v3, :cond_9

    goto/16 :goto_5

    :cond_9
    :try_start_0
    sget-object v3, LC4;->c:Ljava/lang/reflect/Field;

    invoke-virtual {v3, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_a

    goto :goto_5

    :cond_a
    sget-object v3, LC4;->b:Ljava/lang/reflect/Field;

    invoke-virtual {v3, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_b

    goto :goto_5

    :cond_b
    invoke-virtual {v7}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v10

    new-instance v11, LB4;

    invoke-direct {v11, v7}, LB4;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v10, v11}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    new-instance v12, Lpf0;

    const/16 v13, 0xf

    invoke-direct {v12, v13, v11, v9}, Lpf0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v12}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-ne v8, v4, :cond_c

    goto :goto_2

    :cond_c
    move v6, v5

    :goto_2
    const/16 v4, 0x10

    if-eqz v6, :cond_d

    :try_start_1
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object v5, v10

    const/4 v10, 0x0

    move-object v6, v11

    const/4 v11, 0x0

    move-object/from16 v16, v13

    move-object/from16 v17, v13

    :try_start_2
    filled-new-array/range {v9 .. v17}, [Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v0, v3, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object v5, v10

    move-object v6, v11

    goto :goto_4

    :cond_d
    move-object v5, v10

    move-object v6, v11

    invoke-virtual {v7}, Landroid/app/Activity;->recreate()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    :try_start_3
    new-instance v0, Lpf0;

    invoke-direct {v0, v4, v5, v6}, Lpf0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_6

    :goto_4
    new-instance v3, Lpf0;

    invoke-direct {v3, v4, v5, v6}, Lpf0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    :goto_5
    invoke-virtual {v7}, Landroid/app/Activity;->recreate()V

    :cond_e
    :goto_6
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
