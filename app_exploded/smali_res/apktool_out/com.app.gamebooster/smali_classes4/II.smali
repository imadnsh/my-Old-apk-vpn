.class public final synthetic LII;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAE;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LII;->a:I

    iput-object p1, p0, LII;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, LII;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LII;->b:Ljava/lang/Object;

    check-cast v0, LJI;

    check-cast p1, LGI;

    const-string v1, "client"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LJI;->e:LQz0;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LGI;->c(LzI;)LRI;

    move-result-object p1

    invoke-virtual {v0, p1}, LQz0;->F(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LII;->b:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    check-cast p1, LRI;

    if-eqz p1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, LRI;->a(Landroid/net/Uri;Ljava/util/ArrayList;)Z

    :cond_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
