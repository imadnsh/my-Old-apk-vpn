.class public final synthetic LuY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LwY0;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:LYP0;

.field public final synthetic e:LhY0;


# direct methods
.method public synthetic constructor <init>(LwY0;LxY0;LYP0;LhY0;I)V
    .locals 0

    iput p5, p0, LuY0;->a:I

    iput-object p1, p0, LuY0;->b:LwY0;

    iput-object p2, p0, LuY0;->c:Ljava/lang/Object;

    iput-object p3, p0, LuY0;->d:LYP0;

    iput-object p4, p0, LuY0;->e:LhY0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LuY0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LuY0;->b:LwY0;

    iget v1, v0, LwY0;->a:I

    iget-object v0, v0, LwY0;->b:LrY0;

    iget-object v2, p0, LuY0;->c:Ljava/lang/Object;

    iget-object v3, p0, LuY0;->d:LYP0;

    iget-object v4, p0, LuY0;->e:LhY0;

    invoke-interface {v2, v1, v0, v3, v4}, LxY0;->z(ILrY0;LYP0;LhY0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LuY0;->b:LwY0;

    iget v1, v0, LwY0;->a:I

    iget-object v0, v0, LwY0;->b:LrY0;

    iget-object v2, p0, LuY0;->c:Ljava/lang/Object;

    iget-object v3, p0, LuY0;->d:LYP0;

    iget-object v4, p0, LuY0;->e:LhY0;

    invoke-interface {v2, v1, v0, v3, v4}, LxY0;->C(ILrY0;LYP0;LhY0;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LuY0;->b:LwY0;

    iget v1, v0, LwY0;->a:I

    iget-object v0, v0, LwY0;->b:LrY0;

    iget-object v2, p0, LuY0;->c:Ljava/lang/Object;

    iget-object v3, p0, LuY0;->d:LYP0;

    iget-object v4, p0, LuY0;->e:LhY0;

    invoke-interface {v2, v1, v0, v3, v4}, LxY0;->w(ILrY0;LYP0;LhY0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
