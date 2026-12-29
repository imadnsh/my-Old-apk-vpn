.class public final synthetic LES;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LJS;


# direct methods
.method public synthetic constructor <init>(LJS;I)V
    .locals 0

    iput p2, p0, LES;->a:I

    iput-object p1, p0, LES;->b:LJS;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LES;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LES;->b:LJS;

    invoke-virtual {v0}, LJS;->x()V

    return-void

    :pswitch_0
    iget-object v0, p0, LES;->b:LJS;

    check-cast v0, Lqq;

    invoke-virtual {v0}, Lqq;->u()V

    return-void

    :pswitch_1
    iget-object v0, p0, LES;->b:LJS;

    invoke-virtual {v0}, LJS;->C()V

    return-void

    :pswitch_2
    iget-object v0, p0, LES;->b:LJS;

    iget-object v1, v0, LJS;->g:LoS;

    iget-object v2, v1, LoS;->b:Landroid/content/SharedPreferences;

    const/4 v3, 0x0

    const-string v4, "inspector_debug"

    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    iget-object v1, v1, LoS;->b:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1, v4, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object v0, v0, LJS;->b:LWz1;

    invoke-virtual {v0}, LWz1;->b()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
