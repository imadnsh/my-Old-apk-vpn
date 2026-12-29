.class public final LOQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LPQ0;


# direct methods
.method public synthetic constructor <init>(LPQ0;I)V
    .locals 0

    iput p2, p0, LOQ0;->a:I

    iput-object p1, p0, LOQ0;->b:LPQ0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    iget v0, p0, LOQ0;->a:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, LOQ0;->b:LPQ0;

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lpc1;->a:Ljava/util/ArrayList;

    iget-object v0, v2, LPQ0;->c:Lte0;

    const-string v2, "observer"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lpc1;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-object v1

    :pswitch_0
    invoke-virtual {v2}, Ln11;->b()Lhg;

    move-result-object v0

    invoke-virtual {v0}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v2}, Ln11;->b()Lhg;

    move-result-object v4

    invoke-virtual {v4}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    const v6, 0x7f13000a

    invoke-virtual {v4, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v5

    :goto_0
    invoke-virtual {v2}, Ln11;->b()Lhg;

    move-result-object v6

    invoke-virtual {v6}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v6

    if-eqz v6, :cond_1

    const v5, 0x7f130009

    invoke-virtual {v6, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    :cond_1
    const-string v6, "true"

    invoke-static {v5, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const-string v8, "RCTI18nUtil_forceRTL"

    const-string v9, "RCTI18nUtil_allowRTL"

    const-string v10, "com.facebook.react.modules.i18nmanager.I18nUtil"

    if-eqz v7, :cond_2

    invoke-virtual {v0, v10, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/4 v4, 0x1

    invoke-interface {v0, v9, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0, v8, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto :goto_1

    :cond_2
    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const-string v11, "false"

    if-nez v7, :cond_3

    invoke-static {v4, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    :cond_3
    invoke-virtual {v0, v10, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    invoke-interface {v0, v9, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-static {v5, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v0, v8, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    :cond_4
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_5
    :goto_1
    new-instance v0, LOQ0;

    invoke-direct {v0, v2, v3}, LOQ0;-><init>(LPQ0;I)V

    iput-object v0, v2, LPQ0;->c:Lte0;

    sget-object v2, Lpc1;->a:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1

    :pswitch_1
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    const-string v3, "onLocaleSettingsChanged"

    invoke-virtual {v2, v0, v3}, Ln11;->c(Landroid/os/Bundle;Ljava/lang/String;)V

    const-string v3, "onCalendarSettingsChanged"

    invoke-virtual {v2, v0, v3}, Ln11;->c(Landroid/os/Bundle;Ljava/lang/String;)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
