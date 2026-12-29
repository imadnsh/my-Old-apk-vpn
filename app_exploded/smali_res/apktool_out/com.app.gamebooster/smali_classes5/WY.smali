.class public final synthetic LWY;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LWY;->a:I

    iput-object p1, p0, LWY;->b:Landroid/app/Activity;

    iput-object p2, p0, LWY;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, LWY;->a:I

    const/4 v1, 0x1

    const-string v2, "dark-content"

    const/4 v3, 0x0

    const-string v4, "light-content"

    const-string v5, "getWindow(...)"

    iget-object v6, p0, LWY;->c:Ljava/lang/String;

    iget-object v7, p0, LWY;->b:Landroid/app/Activity;

    packed-switch v0, :pswitch_data_0

    invoke-static {v7, v6}, Lcom/facebook/react/modules/statusbar/StatusBarModule;->b(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :pswitch_0
    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const-string v1, "getDecorView(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    new-instance v2, LzX1;

    invoke-direct {v2, v0}, LzX1;-><init>(Landroid/view/View;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x23

    if-lt v0, v3, :cond_0

    new-instance v0, LUt2;

    invoke-direct {v0, v1, v2}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    goto :goto_0

    :cond_0
    const/16 v3, 0x1e

    if-lt v0, v3, :cond_1

    new-instance v0, LTt2;

    invoke-direct {v0, v1, v2}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    goto :goto_0

    :cond_1
    new-instance v0, LRt2;

    invoke-direct {v0, v1, v2}, LRt2;-><init>(Landroid/view/Window;LzX1;)V

    :goto_0
    const-string v1, "dark"

    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0, v1}, LVt2;->m(Z)V

    return-void

    :pswitch_1
    sget-object v0, LYY;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LYY;->a(Landroid/view/Window;)LWt2;

    move-result-object v0

    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    move v1, v3

    goto :goto_1

    :cond_2
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {v7}, LYY;->b(Landroid/app/Activity;)Z

    move-result v1

    :goto_1
    iget-object v0, v0, LWt2;->a:LVt2;

    invoke-virtual {v0, v1}, LVt2;->l(Z)V

    return-void

    :pswitch_2
    sget-object v0, LYY;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v7}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LYY;->a(Landroid/view/Window;)LWt2;

    move-result-object v0

    invoke-virtual {v6, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    move v1, v3

    goto :goto_2

    :cond_4
    invoke-virtual {v6, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    invoke-static {v7}, LYY;->b(Landroid/app/Activity;)Z

    move-result v1

    :goto_2
    invoke-virtual {v0, v1}, LWt2;->b(Z)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
