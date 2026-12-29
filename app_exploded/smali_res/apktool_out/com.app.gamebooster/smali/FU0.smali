.class public final synthetic LFU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHU0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LIU0;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(LIU0;FI)V
    .locals 0

    iput p3, p0, LFU0;->a:I

    iput-object p1, p0, LFU0;->b:LIU0;

    iput p2, p0, LFU0;->c:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LFU0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFU0;->b:LIU0;

    iget v1, p0, LFU0;->c:F

    invoke-virtual {v0, v1}, LIU0;->w(F)V

    return-void

    :pswitch_0
    iget-object v0, p0, LFU0;->b:LIU0;

    iget-object v1, v0, LIU0;->a:LuU0;

    iget v2, p0, LFU0;->c:F

    if-nez v1, :cond_0

    iget-object v1, v0, LIU0;->f:Ljava/util/ArrayList;

    new-instance v3, LFU0;

    const/4 v4, 0x1

    invoke-direct {v3, v0, v2, v4}, LFU0;-><init>(LIU0;FI)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget v3, v1, LuU0;->l:F

    iget v1, v1, LuU0;->m:F

    invoke-static {v3, v1, v2}, Lz01;->f(FFF)F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {v0, v1}, LIU0;->u(I)V

    :goto_0
    return-void

    :pswitch_1
    iget-object v0, p0, LFU0;->b:LIU0;

    iget-object v1, v0, LIU0;->a:LuU0;

    iget v2, p0, LFU0;->c:F

    if-nez v1, :cond_1

    iget-object v1, v0, LIU0;->f:Ljava/util/ArrayList;

    new-instance v3, LFU0;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v2, v4}, LFU0;-><init>(LIU0;FI)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object v0, v0, LIU0;->b:LSU0;

    iget v3, v1, LuU0;->l:F

    iget v1, v1, LuU0;->m:F

    invoke-static {v3, v1, v2}, Lz01;->f(FFF)F

    move-result v1

    iget v2, v0, LSU0;->j:F

    invoke-virtual {v0, v2, v1}, LSU0;->i(FF)V

    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
