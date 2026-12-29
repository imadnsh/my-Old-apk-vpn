.class public final synthetic LDS;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LJS;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LJS;ZI)V
    .locals 0

    iput p3, p0, LDS;->a:I

    iput-object p1, p0, LDS;->b:LJS;

    iput-boolean p2, p0, LDS;->c:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LDS;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDS;->b:LJS;

    iget-object v0, v0, LJS;->g:LoS;

    iget-object v0, v0, LoS;->b:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "fps_debug"

    iget-boolean v2, p0, LDS;->c:Z

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void

    :pswitch_0
    iget-object v0, p0, LDS;->b:LJS;

    iget-object v1, v0, LJS;->g:LoS;

    iget-object v1, v1, LoS;->b:Landroid/content/SharedPreferences;

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "hot_module_replacement"

    iget-boolean v3, p0, LDS;->c:Z

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    check-cast v0, Lqq;

    invoke-virtual {v0}, Lqq;->u()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
