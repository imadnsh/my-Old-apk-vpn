.class public final LH40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjA1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LUA1;


# direct methods
.method public synthetic constructor <init>(LVA1;ZI)V
    .locals 0

    iput p3, p0, LH40;->a:I

    iput-object p1, p0, LH40;->b:LUA1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    iget p1, p0, LH40;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LH40;->b:LUA1;

    check-cast p1, LVA1;

    iget-object p1, p1, LVA1;->d:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/react/expo/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    return-void

    :pswitch_0
    iget-object p1, p0, LH40;->b:LUA1;

    check-cast p1, LVA1;

    iget-object p1, p1, LVA1;->d:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/react/expo/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
